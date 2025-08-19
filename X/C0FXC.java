package X;

import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.im.sdk.chat.group.model.IMMember;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import java.util.List;

/* renamed from: X.0FXC, reason: invalid class name */
/* loaded from: classes54.dex */
public final class C0FXC {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(UrlModel urlModel) {
        List<String> urlList;
        if (urlModel == null || (urlList = urlModel.getUrlList()) == null || urlList.size() <= 0) {
            return false;
        }
        return true;
    }

    public static UrlModel LIZIZ(IMUser iMUser) {
        UrlModel avatarSmall;
        if (iMUser != null) {
            avatarSmall = iMUser.getAvatarSmall();
        } else {
            avatarSmall = null;
        }
        if (LIZ(avatarSmall)) {
            if (iMUser == null) {
                return null;
            }
            return iMUser.getAvatarSmall();
        }
        if (iMUser == null) {
            return null;
        }
        return iMUser.getDisplayAvatar();
    }

    public static UrlModel LIZJ(IMContact iMContact) {
        UrlModel avatarSmall;
        IMUser imUser;
        if (iMContact instanceof IMUser) {
            IMUser iMUser = (IMUser) iMContact;
            if (LIZ(iMUser.getAvatarSmall())) {
                return iMUser.getAvatarSmall();
            }
        }
        if (!(iMContact instanceof IMMember)) {
            return null;
        }
        IMMember iMMember = (IMMember) iMContact;
        IMUser imUser2 = iMMember.getImUser();
        if (imUser2 != null) {
            avatarSmall = imUser2.getAvatarSmall();
        } else {
            avatarSmall = null;
        }
        if (!LIZ(avatarSmall) || (imUser = iMMember.getImUser()) == null) {
            return null;
        }
        return imUser.getAvatarSmall();
    }
}
