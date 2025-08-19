package X;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IAuthenticationInfo;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.message.IOfficialChannelForAnchorMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rP1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1591280rP1 {
    @JvmStatic
    public static TextView LIZ(IOfficialChannelForAnchorMessage data, View itemView) {
        IImageModel avatarThumb;
        IImageModel authenticationBadge;
        IAuthenticationInfo authenticationInfo;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        ImageView imageView = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._08__res_0x7f0ab104);
        TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.amy);
        ImageView imageView2 = (ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.a_n_res_0x7f0a0ca7);
        TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.content);
        IBaseUser channelUser = data.getChannelUser();
        String nickName = null;
        if (channelUser != null) {
            avatarThumb = channelUser.getAvatarThumb();
        } else {
            avatarThumb = null;
        }
        ImageUtil.LJIIL(imageView, avatarThumb);
        IBaseUser channelUser2 = data.getChannelUser();
        if (channelUser2 != null && channelUser2.isEnterpriseVerify()) {
            IBaseUser channelUser3 = data.getChannelUser();
            if (channelUser3 != null && (authenticationInfo = channelUser3.getAuthenticationInfo()) != null) {
                authenticationBadge = authenticationInfo.getAuthenticationBadge();
            } else {
                authenticationBadge = null;
            }
            ImageUtil.LJIIL(imageView2, authenticationBadge);
        }
        if (textView != null) {
            IBaseUser channelUser4 = data.getChannelUser();
            if (channelUser4 != null) {
                nickName = channelUser4.getNickName();
            }
            textView.setText(nickName);
        }
        if (textView2 != null) {
            textView2.setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f11a7f1, 60));
        }
        return textView2;
    }
}
