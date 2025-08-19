package X;

import com.bytedance.android.gamecp.host_api.model.ImageModel;
import com.bytedance.android.gamecp.host_api.model.user.User;
import com.ss.android.ugc.aweme.base.model.UrlModel;

/* renamed from: X.0AZn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269040AZn {
    public static ImageModel LIZIZ(UrlModel urlModel) {
        if (urlModel == null) {
            return null;
        }
        ImageModel imageModel = new ImageModel();
        imageModel.setWidth(urlModel.getWidth().intValue());
        imageModel.setHeight(urlModel.getHeight().intValue());
        imageModel.setUri(urlModel.getUri());
        imageModel.setUrls(urlModel.getUrlList());
        return imageModel;
    }

    public static User LIZ(com.ss.android.ugc.aweme.profile.model.User user) {
        String uid;
        User user2 = new User();
        if (user == null) {
            return user2;
        }
        user2.setNickName(user.getNickname());
        user2.setAvatarThumb(LIZIZ(user.getAvatarThumb()));
        user2.setAvatarMedium(LIZIZ(user.getAvatarMedium()));
        user2.setAvatarLarge(LIZIZ(user.getAvatarLarger()));
        user2.setIdStr(user.getUid());
        if (user.getUid() == null) {
            uid = "0";
        } else {
            uid = user.getUid();
        }
        user2.setId(uid);
        return user2;
    }
}
