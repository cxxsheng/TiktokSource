package X;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import com.GlobalProxyLancet;
import com.bytedance.dux.image.DuxImageView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.comment.constants.CommentColorMode;
import com.ss.android.ugc.aweme.im.IMProxy;
import com.ss.android.ugc.aweme.im.service.service.IExternalExperimentService;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e6N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1080000e6N {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str) {
        if (StringExtKt.isNotNullOrEmpty(str)) {
            IExternalExperimentService experimentService = IMProxy.get().getExperimentService();
            if (str == null) {
                str = "";
            }
            if (experimentService.LIZIZ(str)) {
                return false;
            }
            return true;
        }
        return true;
    }

    public static void LIZIZ(DuxImageView duxImageView, CommentColorMode mode) {
        int iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2;
        Intrinsics.checkNotNullParameter(mode, "mode");
        if (duxImageView == null) {
            return;
        }
        Context context = duxImageView.getContext();
        int i = C846550X2s.LIZ[mode.ordinal()];
        if (i != 1) {
            if (i != 2) {
                Intrinsics.checkNotNull(context);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C847820X7p.LIZ(R.color.__res_0x7f060187, context);
            } else {
                Intrinsics.checkNotNull(context);
                iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = C847820X7p.LIZJ(R.color.__res_0x7f060187, context);
            }
        } else {
            iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(duxImageView.getContext(), R.color.__res_0x7f060187);
        }
        duxImageView.setColorFilter(new PorterDuffColorFilter(iCom_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2, PorterDuff.Mode.SRC_IN));
    }
}
