package Y;

import X.C1430760nE7;
import X.C1596160rWt;
import X.C2359291HGy;
import X.C304710BqE;
import X.C304720BqF;
import android.os.Bundle;
import android.text.TextUtils;
import com.bytedance.android.live.base.model.message.ITextPiece;
import com.bytedance.android.live.broadcast.api.model.CounteractInfo;
import com.bytedance.android.live.broadcast.api.model.LiveDurationMissionInfoMessage;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.livesdk.log.model.RemoveStagingFlagLog;
import com.bytedance.android.livesdkapi.message.Text;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Consumer;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public class AConsumerS45S0400000_6 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;
    public Object l3;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS45S0400000_6 aConsumerS45S0400000_6, Object obj) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("fetchEndingBlockingStrategy error");
        sb.append(C304720BqF.LIZ.getValue());
        ALogger.e("LiveBroadcastFragment", StringBuilderCache.release(sb));
        ((C304710BqE) aConsumerS45S0400000_6.l0).setContentText((CharSequence) aConsumerS45S0400000_6.l1);
        C304710BqE c304710BqE = (C304710BqE) aConsumerS45S0400000_6.l0;
        HashMap map = (HashMap) aConsumerS45S0400000_6.l2;
        c304710BqE.getClass();
        C2359291HGy.LIZLLL().sendLog("anchor_close_live_popup", map, c304710BqE.d, new RemoveStagingFlagLog());
        ((C304710BqE) aConsumerS45S0400000_6.l0).LIZ((Bundle) aConsumerS45S0400000_6.l3, "timeout", (HashMap) aConsumerS45S0400000_6.l2);
        Disposable disposable = ((C304710BqE) aConsumerS45S0400000_6.l0).c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void accept$0(AConsumerS45S0400000_6 aConsumerS45S0400000_6, Object obj) {
        Text text;
        Text text2;
        List<ITextPiece> pieces;
        C1430760nE7 response = (C1430760nE7) obj;
        Intrinsics.checkNotNullParameter(response, "response");
        CounteractInfo counteractInfo = (CounteractInfo) response.data;
        ((C304710BqE) aConsumerS45S0400000_6.l0).getClass();
        if (counteractInfo != null) {
            text = counteractInfo.displayText;
        } else {
            text = null;
        }
        if (text != null && !TextUtils.isEmpty(counteractInfo.popupStrategy)) {
            ((HashMap) aConsumerS45S0400000_6.l1).put("popup_strategy", counteractInfo.popupStrategy);
            C304710BqE c304710BqE = (C304710BqE) aConsumerS45S0400000_6.l0;
            HashMap map = (HashMap) aConsumerS45S0400000_6.l1;
            c304710BqE.getClass();
            if (Intrinsics.areEqual(counteractInfo.popupStrategy, "subscribe_live_remind") && (text2 = counteractInfo.displayText) != null && (pieces = text2.getPieces()) != null && (!pieces.isEmpty())) {
                map.put("convert_member_num", counteractInfo.displayText.getPieces().get(0).getStringValue());
            }
            LiveDurationMissionInfoMessage liveDurationMissionInfoMessage = counteractInfo.liveDurationMissionInfo;
            if (liveDurationMissionInfoMessage != null) {
                ((HashMap) aConsumerS45S0400000_6.l1).put("live_duration_mission_value", liveDurationMissionInfoMessage.liveDurationMissionValue.toString());
                ((HashMap) aConsumerS45S0400000_6.l1).put("live_duration_mission_diamond", counteractInfo.liveDurationMissionInfo.liveDurationMissionDiamond.toString());
            }
            C304710BqE c304710BqE2 = (C304710BqE) aConsumerS45S0400000_6.l0;
            CharSequence charSequenceLJIIJJI = C1596160rWt.LJIIJJI(counteractInfo.displayText);
            Intrinsics.checkNotNullExpressionValue(charSequenceLJIIJJI, "parseTextWithFallback(...)");
            c304710BqE2.setContentText(charSequenceLJIIJJI);
        } else {
            ((C304710BqE) aConsumerS45S0400000_6.l0).setContentText((CharSequence) aConsumerS45S0400000_6.l2);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("fetchEndingBlockingStrategy miss");
            sb.append(C304720BqF.LIZ.getValue());
            ALogger.e("LiveBroadcastFragment", StringBuilderCache.release(sb));
        }
        C304710BqE c304710BqE3 = (C304710BqE) aConsumerS45S0400000_6.l0;
        HashMap map2 = (HashMap) aConsumerS45S0400000_6.l1;
        c304710BqE3.getClass();
        C2359291HGy.LIZLLL().sendLog("anchor_close_live_popup", map2, c304710BqE3.d, new RemoveStagingFlagLog());
        ((C304710BqE) aConsumerS45S0400000_6.l0).LIZ((Bundle) aConsumerS45S0400000_6.l3, "end", (HashMap) aConsumerS45S0400000_6.l1);
        Disposable disposable = ((C304710BqE) aConsumerS45S0400000_6.l0).c;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /*  JADX ERROR: NullPointerException in pass: InitCodeVariables
        java.lang.NullPointerException
        */
    public AConsumerS45S0400000_6(android.os.Bundle r2, X.C304710BqE r3, java.lang.CharSequence r4, java.util.HashMap r5, int r6) {
        /*
            r1 = this;
            r1.$t = r6
            if (r6 == 0) goto L11
            r0 = r1
            r0.l0 = r3
            r0.l1 = r4
            r0.l2 = r5
            r0.l3 = r2
        Ld:
            r0.<init>()
            return
        L11:
            r0 = r1
            r0.l0 = r3
            r0.l1 = r5
            r0.l2 = r4
            r0.l3 = r2
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.AConsumerS45S0400000_6.<init>(android.os.Bundle, X.0BqE, java.lang.CharSequence, java.util.HashMap, int):void");
    }
}
