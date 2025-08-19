package Y;

import X.C07F3;
import X.C1450070njG;
import X.C1450330njg;
import X.C1450660nkD;
import X.C2359291HGy;
import X.C274780Aj3;
import X.C279740Ar3;
import android.os.Bundle;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashSet;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes25.dex */
public class ARunnableS40S0101000_30 implements Runnable {
    public final int $t;
    public int i1;
    public Object l0;

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$1(ARunnableS40S0101000_30 aRunnableS40S0101000_30) {
        ViewGroup viewGroup;
        C1450660nkD c1450660nkD = (C1450660nkD) aRunnableS40S0101000_30.l0;
        int i = aRunnableS40S0101000_30.i1;
        c1450660nkD.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Profit adjustSelfSurfaceview4RandomMatch mStatusDestroyed = ");
        sb.append(c1450660nkD.c);
        sb.append(" height = ");
        sb.append(i);
        sb.append(", isSingleView = ");
        DataCenter dataCenter = c1450660nkD.h;
        Boolean bool = Boolean.FALSE;
        sb.append(dataCenter.get("cmd_what_is_single_view_mode", (String) bool));
        ALogger.d("LiveBroadcastFragment", StringBuilderCache.release(sb));
        if (!c1450660nkD.c && !((Boolean) c1450660nkD.h.get("cmd_what_is_single_view_mode", (String) bool)).booleanValue() && (viewGroup = c1450660nkD.f3345m) != null) {
            FrameLayout.LayoutParams layoutParams = (FrameLayout.LayoutParams) viewGroup.getLayoutParams();
            layoutParams.height = i;
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(c1450660nkD.f3345m, layoutParams);
        }
    }

    public static final void run$0(ARunnableS40S0101000_30 aRunnableS40S0101000_30) {
        C1450070njG c1450070njG = (C1450070njG) aRunnableS40S0101000_30.l0;
        int i = aRunnableS40S0101000_30.i1;
        if (c1450070njG.isViewValid()) {
            DataCenter dataCenter = c1450070njG.n;
            if (dataCenter != null) {
                dataCenter.lambda$put$1("cmd_dismiss_dialog_end", new Object());
            }
            c1450070njG.hideInteractionFragment();
            C1450330njg c1450330njg = c1450070njG.I;
            if (c1450330njg != null && c1450330njg.d != null) {
                boolean zContains = ((HashSet) C07F3.LIZLLL().LIZIZ).contains("record");
                Bundle bundle = new Bundle();
                bundle.putBoolean("record_panel_show", zContains);
                c1450330njg.d.e2(bundle, c1450330njg.f, c1450330njg.g, c1450330njg.h, c1450330njg.i, i);
                ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
                Boolean boolLIZ = LivePluginProperties.LIVE_COMMERCE_REPLAY_SHOW_SWITCH.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
                iLiveLoggerLIZLLL.sendLogAsync("livesdk_live_replay_product_detail_click", MapsKt__MapsKt.mapOf(TuplesKt.to("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr()), TuplesKt.to("action_type", C279740Ar3.LIZIZ(boolLIZ.booleanValue()))), Reflection.getOrCreateKotlinClass(C274780Aj3.class));
            }
        }
    }

    public ARunnableS40S0101000_30(Object obj, int i, int i2) {
        this.$t = i2;
        this.l0 = obj;
        this.i1 = i;
    }
}
