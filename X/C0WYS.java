package X;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0WYS, reason: invalid class name */
/* loaded from: classes14.dex */
public final class C0WYS extends AbstractC829290WYi<C0WYQ> {
    @Override // X.AbstractC829290WYi
    public final C0WYQ LJJJJL() {
        try {
            return (C0WYQ) GsonProvider.CC.get().getGson().fromJson(GsonProvider.CC.get().getGson().toJson(this.a.LJ), C0WYQ.class);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pad.si.com3.ce.pad55", "pad", "java/lang/Exception", ProfileManager.VERSION);
            ALog.e("PadFixPosCellComponent", "error: " + e);
            return null;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0WYS(C849860XFl sContext) {
        super(sContext);
        Intrinsics.checkNotNullParameter(sContext, "sContext");
    }

    @Override // com.ss.android.ugc.aweme.sidebar.component.BaseSideBarCellComponent
    public final View LJJIJIIJI(Bundle bundle, ViewGroup viewGroup) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        int i = bundle.getInt("item_count");
        int i2 = bundle.getInt("container_width");
        C0WYO c0wyo = new C0WYO(this.a);
        final double d = (i2 - ((i - 1) * 12)) / i;
        final ConstraintLayout constraintLayout = (ConstraintLayout) c0wyo.H1(R.id.sw1);
        if (constraintLayout != null) {
            TimonTransmit.android_view_View_post(constraintLayout, new Runnable() { // from class: X.03oz
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ConstraintLayout.LayoutParams(UnitUtils.dp2px(d), UnitUtils.dp2px(90.0d)));
                }
            });
        }
        this.p = c0wyo;
        return c0wyo;
    }
}
