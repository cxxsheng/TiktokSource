package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.xrtc.proxy.XrtcProxyServiceImpl;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.feed.experiment.ChapterIconPriorityExperiment;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.ugc.aweme.ChapterInfo;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Vij, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C809660Vij {
    public static View LIZIZ(Context context, ViewGroup viewGroup) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        if (C791400UuN.LIZ()) {
            return C14L0.LIZIZ(context, R.layout.__res_0x7f0d081d, viewGroup);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d081d, new FrameLayout(context), false);
        Intrinsics.checkNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }

    public static int LIZ(Aweme aweme, String str) {
        List<ChapterInfo> moreChapterList;
        if (ComplianceServiceProvider.teenModeService().isTeenModeON() || ComplianceServiceProvider.businessService().isGuestMode() || XrtcProxyServiceImpl.LJJIJ().LJIIJJI() || XrtcProxyServiceImpl.LJJIJ().isInAvCall()) {
            return 8;
        }
        if (((Boolean) ChapterIconPriorityExperiment.LIZ.getValue()).booleanValue() && aweme != null && (moreChapterList = aweme.getMoreChapterList()) != null && !moreChapterList.isEmpty() && !C097B.LIZIZ(str)) {
            return 8;
        }
        return 0;
    }
}
