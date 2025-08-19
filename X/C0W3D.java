package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.User;

/* renamed from: X.0W3D, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0W3D {
    public static UrlModel LIZ(User user) {
        if (user == null) {
            return null;
        }
        if (user.getAvatarThumb() != null) {
            return user.getAvatarThumb();
        }
        if (user.getAvatarMedium() != null) {
            return user.getAvatarMedium();
        }
        if (user.getAvatarLarger() == null) {
            return null;
        }
        CrashlyticsWrapper.catchException(new IllegalStateException("Your avatar image is too large !"));
        return user.getAvatarLarger();
    }

    public static UrlModel LIZIZ(User user) {
        if (user == null) {
            return null;
        }
        if (user.getAvatarMedium() != null) {
            return user.getAvatarMedium();
        }
        if (user.getAvatarThumb() != null) {
            return user.getAvatarThumb();
        }
        if (user.getAvatarLarger() == null) {
            return null;
        }
        return user.getAvatarLarger();
    }
}
