package X;

import Y.AObjectS128S0000000_36;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.im.service.model.IMUser;

/* renamed from: X.0xxs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1843530xxs {
    public static boolean LIZ(ImageView imageView, IMUser iMUser) {
        int i;
        imageView.setVisibility(0);
        C1730410v1Q accountVerifyInfoFromUser = PlatformAbility.LIZIZ.getAccount().getAccountVerifyInfoFromUser(IMUser.toUser(iMUser), new AObjectS128S0000000_36(1));
        if (accountVerifyInfoFromUser != null && (i = accountVerifyInfoFromUser.LIZIZ) >= 0) {
            imageView.setImageResource(i);
            ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
            layoutParams.width = UnitUtils.dp2px(16.0d);
            layoutParams.height = UnitUtils.dp2px(16.0d);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(imageView, layoutParams);
            return true;
        }
        imageView.setVisibility(4);
        return false;
    }
}
