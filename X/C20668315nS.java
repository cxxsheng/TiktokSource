package X;

import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.share.utils.SocialShareExt;
import com.ss.android.ugc.aweme.sharer.ui.SharePackage;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.15nS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20668315nS {
    public static final SocialShareExt LIZIZ(SharePackage sharePackage) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Serializable serializable = sharePackage.getExtras().getSerializable("package_social_share_ext");
        if (serializable instanceof SocialShareExt) {
            return (SocialShareExt) serializable;
        }
        return null;
    }

    public static final String LIZJ(SharePackage sharePackage) {
        String shareId;
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        SocialShareExt socialShareExtLIZIZ = LIZIZ(sharePackage);
        if (socialShareExtLIZIZ == null || (shareId = socialShareExtLIZIZ.getShareId()) == null) {
            return "";
        }
        return shareId;
    }

    public static final SocialShareExt LIZ(SharePackage sharePackage, String scene, User user) {
        Intrinsics.checkNotNullParameter(sharePackage, "<this>");
        Intrinsics.checkNotNullParameter(scene, "scene");
        SocialShareExt socialShareExtLIZIZ = LIZIZ(sharePackage);
        if (socialShareExtLIZIZ != null) {
            return socialShareExtLIZIZ;
        }
        SocialShareExt.Companion.getClass();
        SocialShareExt socialShareExtLIZ = C20668515nU.LIZ(user, "");
        sharePackage.getExtras().putSerializable("package_social_share_ext", socialShareExtLIZ);
        return socialShareExtLIZ;
    }
}
