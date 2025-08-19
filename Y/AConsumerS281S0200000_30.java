package Y;

import X.C1429700nCP;
import X.C1450730nkK;
import X.C1566205xx;
import X.C615460NyH;
import X.InterfaceC18593079w;
import android.content.Intent;
import android.view.View;
import com.bytedance.android.annie.bridge.FetchTimingSession;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcastgame.openplatform.behavior.ToolbarOpenPlatformBehavior;
import io.reactivex.functions.Consumer;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public class AConsumerS281S0200000_30 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS281S0200000_30 aConsumerS281S0200000_30, Object obj) {
        C1450730nkK c1450730nkK = (C1450730nkK) aConsumerS281S0200000_30.l0;
        Intent intent = (Intent) aConsumerS281S0200000_30.l1;
        int i = C1450730nkK.x1;
        c1450730nkK.IV(intent);
    }

    public static final void accept$2(AConsumerS281S0200000_30 aConsumerS281S0200000_30, Object obj) {
        ((AbsPreviewWidget) aConsumerS281S0200000_30.l0).fc((View) aConsumerS281S0200000_30.l1);
    }

    public static final void accept$0(AConsumerS281S0200000_30 aConsumerS281S0200000_30, Object obj) {
        ((C1429700nCP) aConsumerS281S0200000_30.l0).LJIIIZ();
        C1429700nCP c1429700nCP = (C1429700nCP) aConsumerS281S0200000_30.l0;
        JSONObject jSONObject = (JSONObject) aConsumerS281S0200000_30.l1;
        FetchTimingSession fetchTimingSession = c1429700nCP.g;
        if (fetchTimingSession != null) {
            fetchTimingSession.recordJsbEndTiming(jSONObject);
        }
        C615460NyH.LIZIZ(c1429700nCP.b, jSONObject);
        c1429700nCP.finishWithResult(jSONObject);
    }

    public static final void accept$3(AConsumerS281S0200000_30 aConsumerS281S0200000_30, Object obj) {
        InterfaceC18593079w broadcastBubbleManager;
        IBroadcastService iBroadcastService = (IBroadcastService) C1566205xx.LIZ.LIZIZ(IBroadcastService.class);
        if (iBroadcastService != null && (broadcastBubbleManager = iBroadcastService.getBroadcastBubbleManager()) != null) {
            broadcastBubbleManager.LIZIZ(((ToolbarOpenPlatformBehavior) aConsumerS281S0200000_30.l0).c, "39", (View) aConsumerS281S0200000_30.l1);
        }
    }

    public AConsumerS281S0200000_30(Object obj, Object obj2, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
    }
}
