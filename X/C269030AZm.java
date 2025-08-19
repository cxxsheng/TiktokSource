package X;

import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.live.LiveImageModel;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0AZm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269030AZm {
    public static LiveImageModel LIZ(IImageModel iImageModel) {
        if (iImageModel == null) {
            return null;
        }
        LiveImageModel liveImageModel = new LiveImageModel();
        liveImageModel.setUri(iImageModel.getUri());
        liveImageModel.urlList = iImageModel.getUrls();
        liveImageModel.setHeight(iImageModel.getHeight());
        liveImageModel.setWidth(iImageModel.getWidth());
        return liveImageModel;
    }

    public static UrlModel LIZIZ(IImageModel iImageModel) {
        UrlModel urlModel = new UrlModel();
        if (iImageModel != null) {
            urlModel.setUrlList(iImageModel.getUrls());
            urlModel.setHeight(Integer.valueOf(iImageModel.getHeight()));
            urlModel.setWidth(Integer.valueOf(iImageModel.getWidth()));
            urlModel.setUri(iImageModel.getUri());
        }
        return urlModel;
    }

    public static User LIZJ(IBaseUser iBaseUser) {
        boolean z;
        IImageModel avatarLarge;
        String uri = null;
        if (iBaseUser == null) {
            return null;
        }
        User user = new User();
        user.setNickname(iBaseUser.getNickName());
        user.setRemarkName(iBaseUser.getRemarkNameOrNickname());
        if (iBaseUser.getAvatarMedium() == null) {
            if (iBaseUser.getAvatarLarge() == null) {
                if (iBaseUser.getAvatarThumb() != null) {
                    avatarLarge = iBaseUser.getAvatarThumb();
                }
            } else {
                avatarLarge = iBaseUser.getAvatarLarge();
            }
            uri = avatarLarge.getUri();
        } else {
            uri = iBaseUser.getAvatarMedium().getUri();
        }
        user.avatarUri = uri;
        user.setCity(iBaseUser.getCity());
        user.setUid(iBaseUser.getIdString());
        user.setGender(iBaseUser.getGender());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iBaseUser.getShortId());
        sb.append("");
        user.setShortId(StringBuilderCache.release(sb));
        user.setNickname(iBaseUser.getNickName());
        if (iBaseUser.getSecret() == 1) {
            z = true;
        } else {
            z = false;
        }
        user.setSecret(z);
        user.setSecUid(iBaseUser.getSecUid());
        if (iBaseUser.getFollowInfo() != null) {
            user.setFollowStatus((int) iBaseUser.getFollowInfo().getFollowStatus());
        }
        user.setUniqueId(iBaseUser.getDisplayId());
        user.setAvatarLarger(LIZIZ(iBaseUser.getAvatarLarge()));
        user.setAvatarMedium(LIZIZ(iBaseUser.getAvatarMedium()));
        user.setAvatarThumb(LIZIZ(iBaseUser.getAvatarThumb()));
        return user;
    }
}
