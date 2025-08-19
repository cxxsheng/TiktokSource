package X;

import Y.AConsumerS136S0100000_49;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveRtcServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.tt.miniapphost.AppbrandHostConstants;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS58S2100000_49;
import kotlin.jvm.internal.ALambdaS933S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dz4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2277871Dz4 extends AbstractC2237801CbX {
    public final InterfaceC2277881Dz5 LIZIZ;
    public final FormatLiveServiceLogic LIZJ;
    public final FormatLiveRtcServiceLogic LIZLLL;
    public final FormatLiveLogServiceLogic LJ;
    public Disposable LJFF;

    @Override // X.AbstractC2237801CbX
    public final void LIZ(Map<String, ? extends Object> map) {
        InterfaceC1162204Zt<String> interfaceC1162204ZtFl1;
        String value;
        String value2;
        InterfaceC1702406ep<Integer> interfaceC1702406epGl1;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        Disposable disposable = this.LJFF;
        if (disposable != null) {
            disposable.dispose();
        }
        InterfaceC2278411Dzw interfaceC2278411Dzw = this.LIZLLL.d;
        if (interfaceC2278411Dzw != null) {
            interfaceC2278411Dzw.LIZIZ();
        }
        FormatLiveLogServiceLogic formatLiveLogServiceLogic = this.LJ;
        if (formatLiveLogServiceLogic != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put(MiPushCommandMessage.KEY_REASON, "resume");
            formatLiveLogServiceLogic.LJIJ("format_live_tech_rtc_destroy", linkedHashMap);
        }
        C2277931DzA c2277931DzA = this.LIZJ.c;
        if (c2277931DzA != null && (interfaceC1162204ZtFl1 = c2277931DzA.Fl1()) != null && (value = interfaceC1162204ZtFl1.getValue()) != null) {
            C2277931DzA c2277931DzA2 = this.LIZJ.c;
            if (c2277931DzA2 != null && (interfaceC1702306eoZl1 = c2277931DzA2.zl1()) != null) {
                value2 = interfaceC1702306eoZl1.getValue();
            } else {
                value2 = null;
            }
            C2277931DzA c2277931DzA3 = this.LIZJ.c;
            if (c2277931DzA3 != null && (interfaceC1702406epGl1 = c2277931DzA3.Gl1()) != null) {
                interfaceC1702406epGl1.getValue();
            }
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            C2271241DoN c2271241DoNLIZLLL = FormatUtil.LIZLLL(this.LIZJ.c);
            FormatLiveLogServiceLogic formatLiveLogServiceLogic2 = this.LJ;
            if (formatLiveLogServiceLogic2 != null) {
                LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                linkedHashMap2.put(AppbrandHostConstants.Schema_RESERVED_FIELD.PATH, "/webcast/format/avatar_live/resume");
                formatLiveLogServiceLogic2.LJIJI("format_live_tech_request_common", linkedHashMap2);
            }
            Observable observableLJFF = C2277901Dz7.LJFF(c2271241DoNLIZLLL);
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            this.LJFF = observableLJFF.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS933S0100000_49(this, 75), 33), new AConsumerS136S0100000_49((Function1) new ALambdaS58S2100000_49(this, value, value2, 0), 33));
        }
    }

    public C2277871Dz4(InterfaceC2277881Dz5 formatLifecycleDispatcher, FormatLiveServiceLogic formatLiveServiceLogic, FormatLiveRtcServiceLogic formatRtcServiceLogic, FormatLiveLogServiceLogic formatLiveLogServiceLogic) {
        Intrinsics.checkNotNullParameter(formatLifecycleDispatcher, "formatLifecycleDispatcher");
        Intrinsics.checkNotNullParameter(formatLiveServiceLogic, "formatLiveServiceLogic");
        Intrinsics.checkNotNullParameter(formatRtcServiceLogic, "formatRtcServiceLogic");
        this.LIZIZ = formatLifecycleDispatcher;
        this.LIZJ = formatLiveServiceLogic;
        this.LIZLLL = formatRtcServiceLogic;
        this.LJ = formatLiveLogServiceLogic;
    }
}
