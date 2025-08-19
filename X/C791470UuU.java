package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.MonsterSingleTon;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.FeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.plato.business.mainarchitecture.uisize.pad.PadFeedRightAreaSizeHelper;
import com.ss.android.ugc.aweme.feed.quick.helper.uisize.FeedRightMenu;
import com.ss.android.ugc.aweme.mute.mutebusiness.ui.mutecover.YoungLayoutServiceImpl;
import com.ss.android.ugc.aweme.young.api.quick.IYoungLayoutService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C791470UuU {
    public static View LIZ(Context context, ViewGroup viewGroup) throws Throwable {
        boolean z;
        IYoungLayoutService iYoungLayoutServiceLIZIZ;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        FragmentActivity fragmentActivity;
        Intrinsics.checkNotNullParameter(context, "context");
        if (!FeedRightAreaSizeHelper.LIZ() && !PadFeedRightAreaSizeHelper.LIZLLL()) {
            z = false;
        } else {
            z = true;
        }
        Object serviceFromMap = MonsterSingleTon.getServiceFromMap(IYoungLayoutService.class, false);
        if (serviceFromMap != null) {
            iYoungLayoutServiceLIZIZ = (IYoungLayoutService) serviceFromMap;
        } else {
            iYoungLayoutServiceLIZIZ = YoungLayoutServiceImpl.LIZIZ();
        }
        iYoungLayoutServiceLIZIZ.LIZ();
        if (C791400UuN.LIZ()) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = C14L0.LIZ(context, R.layout.__res_0x7f0d4592);
        } else {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d4592, new FrameLayout(context), false);
        }
        if (z) {
            C807040VeV c807040VeV = C807040VeV.LIZ;
            Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
            FeedRightMenu feedRightMenu = FeedRightMenu.MUTE;
            C2265751DfW c2265751DfW = C2265751DfW.LIZIZ;
            if (context instanceof FragmentActivity) {
                fragmentActivity = (FragmentActivity) context;
            } else {
                fragmentActivity = null;
            }
            C807250Veq c807250VeqLIZLLL = c2265751DfW.LIZLLL(fragmentActivity);
            c807040VeV.getClass();
            C807040VeV.LIZ(feedRightMenu, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, viewGroup, c807250VeqLIZLLL);
        }
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
