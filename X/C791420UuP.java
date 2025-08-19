package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791420UuP {
    public static final /* synthetic */ int LIZ = 0;

    public static View LIZ(Context context, ViewGroup viewGroup) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (C791400UuN.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C14L0.LIZ(context, R.layout.__res_0x7f0d08f6);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d08f6, new FrameLayout(context), false);
        }
        C807040VeV c807040VeV = C807040VeV.LIZ;
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        FeedRightMenu feedRightMenu = FeedRightMenu.COLLECT;
        C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
        if (context instanceof FragmentActivity) {
            fragmentActivity = (FragmentActivity) context;
        } else {
            fragmentActivity = null;
        }
        C807250Veq c807250VeqLIZLLL = c2265751DfW.LIZLLL(fragmentActivity);
        c807040VeV.getClass();
        C807040VeV.LIZ(feedRightMenu, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewGroup, c807250VeqLIZLLL);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
