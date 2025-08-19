package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.ss.android.ugc.aweme.account.AccountProxyService;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import com.ss.android.ugc.aweme.profile.model.CoverAndHeadImageInfo;
import com.ss.android.ugc.aweme.profile.model.ProfileUrlModel;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserAwemeCover;
import com.ss.android.ugc.aweme.utils.GsonProvider;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0tbX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1675920tbX {
    public static boolean LIZIZ(User user) {
        List<ProfileUrlModel> coverList;
        CoverAndHeadImageInfo coverInfo = user.getCoverInfo();
        if (coverInfo != null) {
            coverList = coverInfo.getCoverList();
        } else {
            coverList = null;
        }
        return CollectionUtils.isEmpty(coverList);
    }

    public static boolean LIZJ(User user) {
        UserAwemeCover dynamicCover = user.getDynamicCover();
        if (dynamicCover != null && dynamicCover.getAwemeInfo() != null && !user.isBlock && !user.isBlocked()) {
            return false;
        }
        return true;
    }

    public static UrlModel LIZ(User user) {
        String awemeInfo;
        CoverAndHeadImageInfo coverInfo;
        List<ProfileUrlModel> coverList;
        boolean z;
        String awemeInfo2;
        String awemeInfo3;
        Video video;
        UserAwemeCover dynamicCover = user.getDynamicCover();
        if (dynamicCover != null) {
            awemeInfo = dynamicCover.getAwemeInfo();
        } else {
            awemeInfo = null;
        }
        if (awemeInfo != null && !user.isBlock && !user.isBlocked()) {
            String uid = user.getUid();
            String secUid = user.getSecUid();
            if ((AccountProxyService.userService().isLogin() && (TextUtils.equals(uid, AccountProxyService.userService().getCurUserId()) || TextUtils.equals(secUid, AccountProxyService.userService().getCurSecUserId()))) || (!user.isBlock && !user.isBlocked())) {
                z = true;
            } else {
                z = false;
            }
            UserAwemeCover dynamicCover2 = user.getDynamicCover();
            if (dynamicCover2 != null && (awemeInfo2 = dynamicCover2.getAwemeInfo()) != null && awemeInfo2.length() != 0 && z) {
                try {
                    Gson gson = GsonProvider.CC.get().getGson();
                    UserAwemeCover dynamicCover3 = user.getDynamicCover();
                    if (dynamicCover3 != null) {
                        awemeInfo3 = dynamicCover3.getAwemeInfo();
                    } else {
                        awemeInfo3 = null;
                    }
                    Aweme aweme = (Aweme) gson.fromJson(awemeInfo3, Aweme.class);
                    if (aweme != null && (video = aweme.getVideo()) != null) {
                        return video.getCover();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.f.fa.us.use2", "gusvicov", "java/lang/Exception", ProfileManager.VERSION);
                    CrashlyticsWrapper.catchException(e);
                }
            }
            return null;
        }
        if (LIZIZ(user) || (coverInfo = user.getCoverInfo()) == null || (coverList = coverInfo.getCoverList()) == null) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        for (ProfileUrlModel profileUrlModel : coverList) {
            if (profileUrlModel.getUrlStruct() != null) {
                arrayList.add(profileUrlModel.getUrlStruct());
            }
        }
        if (arrayList.size() <= 0) {
            return null;
        }
        return (UrlModel) arrayList.get(0);
    }
}
