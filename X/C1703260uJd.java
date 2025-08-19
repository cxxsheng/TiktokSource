package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.relations.core.onlinelist.model.RecommendFriendsInfo;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0uJd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1703260uJd {
    public static C555440Ljf LIZ(C555440Ljf c555440Ljf, RecommendFriendsInfo info) {
        UrlModel avatarThumb;
        Intrinsics.checkNotNullParameter(c555440Ljf, "<this>");
        Intrinsics.checkNotNullParameter(info, "info");
        if (!SettingsManager.getInstance().getBooleanValue("im_fresco_skylight_params_opt_url_model_use_cell_avatar", false)) {
            c555440Ljf.LIZ.LIZLLL = info.LJIIZILJ();
            return c555440Ljf;
        }
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZIZ = info.LJIIL();
        c0ff8.LIZIZ(UserRequestParam.Scene.CACHE);
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "SkylightTopOnline-bind";
        IMUser iMUserLJIILJJIL = IMUserRepository.LJIILJJIL(userRequestParam, null);
        if (iMUserLJIILJJIL != null && (avatarThumb = iMUserLJIILJJIL.getAvatarThumb()) != null) {
            c555440Ljf.LIZ.setUrlModel(avatarThumb);
            return c555440Ljf;
        }
        c555440Ljf.LIZ.LIZLLL = info.LJIIZILJ();
        return c555440Ljf;
    }
}
