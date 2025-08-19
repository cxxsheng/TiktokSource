package X;

import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Cwz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2251101Cwz {
    public static UrlModel LIZ(ImageModel imageModel) {
        if (imageModel == null) {
            return null;
        }
        UrlModel urlModel = new UrlModel();
        urlModel.setUrlList(imageModel.getUrls());
        urlModel.setHeight(Integer.valueOf(imageModel.height));
        urlModel.setWidth(Integer.valueOf(imageModel.width));
        urlModel.setUri(imageModel.getUri());
        return urlModel;
    }

    public static ImageModel LIZJ(UrlModel urlModel) {
        if (urlModel == null) {
            return null;
        }
        ImageModel imageModel = new ImageModel();
        List<String> urlList = urlModel.getUrlList();
        Intrinsics.checkNotNull(urlList);
        imageModel.setUrls(urlList);
        Integer height = urlModel.getHeight();
        Intrinsics.checkNotNullExpressionValue(height, "getHeight(...)");
        imageModel.height = height.intValue();
        Integer width = urlModel.getWidth();
        Intrinsics.checkNotNullExpressionValue(width, "getWidth(...)");
        imageModel.width = width.intValue();
        imageModel.setUri(urlModel.getUri());
        return imageModel;
    }

    public static C2251091Cwy LIZIZ(User user) {
        int i;
        if (user == null) {
            return null;
        }
        C2251091Cwy c2251091Cwy = new C2251091Cwy();
        c2251091Cwy.LJJ(String.valueOf(user.getIdStr()));
        c2251091Cwy.LJIL(user.getSecUid());
        c2251091Cwy.LJIJJLI(user.getNickName());
        c2251091Cwy.LJIJI(LIZ(user.getAvatarThumb()));
        c2251091Cwy.LJIIZILJ(LIZ(user.getAvatarMedium()));
        c2251091Cwy.LJIJ(LIZ(user.getAvatarLarge()));
        FollowInfo followInfo = user.getFollowInfo();
        if (followInfo != null) {
            i = (int) followInfo.followStatus;
        } else {
            i = 0;
        }
        c2251091Cwy.LJIJJ(i);
        return c2251091Cwy;
    }

    public static IMUser LIZLLL(C2251091Cwy c2251091Cwy) {
        if (c2251091Cwy == null) {
            return null;
        }
        IMUser iMUser = new IMUser();
        iMUser.setUid(c2251091Cwy.LJIILIIL());
        iMUser.setSecUid(c2251091Cwy.LJIIL());
        iMUser.setUniqueId(c2251091Cwy.LJIILJJIL());
        iMUser.setNickName(c2251091Cwy.LJIIIIZZ());
        iMUser.setRemarkName(c2251091Cwy.LJIIJJI());
        iMUser.setAvatarThumb(c2251091Cwy.LIZJ());
        iMUser.setFollowStatus(c2251091Cwy.LIZLLL());
        iMUser.setFollowerStatus(c2251091Cwy.LJFF());
        return iMUser;
    }
}
