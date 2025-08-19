package X;

import android.view.View;
import android.widget.ImageView;
import androidx.fragment.app.Fragment;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NrT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C611240NrT extends ViewOnClickListenerC611230NrS {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C611240NrT(Fragment fragment) {
        super(fragment);
        Intrinsics.checkNotNullParameter(fragment, "fragment");
    }

    @Override // X.ViewOnClickListenerC611230NrS
    public final void LLJLIL(C08O3 couponView, C611250NrU item) {
        Intrinsics.checkNotNullParameter(couponView, "couponView");
        Intrinsics.checkNotNullParameter(item, "item");
        C08O3.LIZ(couponView, item.LIZIZ, item.LIZ, C337620D5h.LIZJ(item.LJFF), true, 32);
        couponView.setTextColor(item.LIZJ);
        String str = item.LJI;
        if (str != null && C337620D5h.LIZJ(str)) {
            try {
                couponView.setPrefixBackgroundColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor(item.LJI));
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.wi.ba.pro14.pre.el.tag2.ECWindowProductCardTagElementExp", "dis10pos5cou1v", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e);
            }
        }
        Integer num = item.LJIIIIZZ;
        if (num != null && num.intValue() == 1) {
            ImageView imageView = couponView.c;
            if (imageView != null) {
                imageView.setVisibility(8);
            }
            View view = couponView.e;
            if (view != null) {
                view.setVisibility(8);
            }
        }
    }
}
