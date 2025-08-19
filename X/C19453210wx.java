package X;

import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.userservice.api.UserNameUtils;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.utils.StringUtilsKt;
import java.util.HashMap;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10wx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19453210wx {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZIZ(User user) {
        String uniqueId;
        if (user == null) {
            return "";
        }
        if (TextUtils.isEmpty(user.getUniqueId())) {
            uniqueId = user.getShortId();
            if (uniqueId == null) {
                return "";
            }
        } else {
            uniqueId = user.getUniqueId();
            if (uniqueId == null) {
                return "";
            }
        }
        return uniqueId;
    }

    public static String LIZJ(User user, String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(user, "user");
        if (Intrinsics.areEqual(event, "follow_cancel")) {
            if (user.getFollowStatus() == 2) {
                return "be_followed";
            }
            return "unfollow";
        }
        if (user.getFollowerStatus() == 1) {
            return "mutual";
        }
        return "single";
    }

    public static String LIZ(User user, Pair pair, boolean z) {
        String secondaryEcomLabelType;
        String str;
        HashMap map;
        Intrinsics.checkNotNullParameter(user, "user");
        C1758110vk6 c1758110vk6LIZLLL = LIZLLL(user, pair, z);
        int i = c1758110vk6LIZLLL.LIZ;
        if (i != 13) {
            boolean z2 = true;
            switch (i) {
                case 1:
                    if (c1758110vk6LIZLLL.LIZIZ != 1) {
                        if (C928750aAQ.LIZJ(user)) {
                            return "recently_vs_live";
                        }
                        return "live";
                    }
                    return "gift";
                case 2:
                    return "online";
                case 3:
                    return "recently_online";
                case 4:
                    if (c1758110vk6LIZLLL.LIZIZ != 1) {
                        return "recently_live";
                    }
                    return "gift";
                case 5:
                    return "new_products";
                case 6:
                    return "new_video";
                case 7:
                case 8:
                    if (!z) {
                        if (StringUtilsKt.isNonNullOrEmpty(user.getSignature())) {
                            return "signature";
                        }
                        if (StringUtilsKt.isNonNullOrEmpty(user.getNickname())) {
                            if (UserNameUtils.LIZLLL(user).length() <= 0) {
                                z2 = false;
                            }
                            if (z2) {
                                return "nickname";
                            }
                            return "empty";
                        }
                        return "empty";
                    }
                    return "empty";
                default:
                    try {
                        FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct = user.getFollowingListSecondaryInfoStruct();
                        if (followingListSecondaryInfoStruct != null && (str = followingListSecondaryInfoStruct.trackInfo) != null && (map = (HashMap) GsonUtil.getGson().fromJson(str, new TypeToken<HashMap<String, String>>() { // from class: X.08AF
                        }.getType())) != null) {
                            String str2 = (String) map.get("second_info_label");
                            if (str2 != null) {
                                return str2;
                            }
                            return "empty";
                        }
                        return "empty";
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.fol.ui.ada.fol78", "gcur1msta", "java/lang/Throwable", ProfileManager.VERSION);
                        return "empty";
                    }
            }
        }
        FollowingListSecondaryInformationStruct followingListSecondaryInfoStruct2 = user.getFollowingListSecondaryInfoStruct();
        if (followingListSecondaryInfoStruct2 != null && (secondaryEcomLabelType = followingListSecondaryInfoStruct2.getSecondaryEcomLabelType()) != null) {
            return secondaryEcomLabelType;
        }
        return "empty";
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0053  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C1758110vk6 LIZLLL(com.ss.android.ugc.aweme.profile.model.User r8, kotlin.Pair r9, boolean r10) {
        /*
            java.lang.String r0 = "user"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            X.0vk6 r5 = new X.0vk6
            r4 = 0
            r6 = 8
            r3 = 3
            r7 = 2
            r2 = 1
            if (r10 == 0) goto L6d
            com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct r0 = r8.getFollowingListSecondaryInfoStruct()
            if (r0 == 0) goto L6b
            int r1 = r0.getInformationPriority()
            if (r1 != r6) goto L26
            java.lang.String r0 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZLLL(r8)
            int r0 = r0.length()
            if (r0 != 0) goto L26
            r1 = 0
        L26:
            boolean r0 = X.C084200Dd.LIZ
            if (r0 == 0) goto L64
            if (r1 == r2) goto L54
            if (r9 == 0) goto L64
            java.lang.Object r0 = r9.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto L64
            java.lang.Object r0 = r9.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto L62
            r1 = 2
        L47:
            java.lang.Object r0 = r9.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 == 0) goto L54
        L53:
            r1 = 0
        L54:
            com.ss.android.ugc.aweme.profile.model.FollowingListSecondaryInformationStruct r0 = r8.getFollowingListSecondaryInfoStruct()
            if (r0 == 0) goto L5e
            int r4 = r0.getSecondaryTextType()
        L5e:
            r5.<init>(r1, r4)
            return r5
        L62:
            r1 = 3
            goto L47
        L64:
            if (r1 == r7) goto L68
            if (r1 != r3) goto L54
        L68:
            if (r9 == 0) goto L53
            goto L47
        L6b:
            r1 = 0
            goto L26
        L6d:
            java.lang.String r0 = r8.getSignature()
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto La9
            r1 = 7
        L78:
            int r0 = r8.getFollowStatus()
            if (r0 == r2) goto L80
            if (r0 != r7) goto La7
        L80:
            java.lang.String r0 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZLLL(r8)
            int r0 = r0.length()
            if (r0 <= 0) goto La7
        L8a:
            if (r9 == 0) goto Lab
            java.lang.Object r0 = r9.getSecond()
            java.lang.String r0 = (java.lang.String) r0
            boolean r0 = android.text.TextUtils.isEmpty(r0)
            if (r0 != 0) goto Lab
            java.lang.Object r0 = r9.getFirst()
            java.lang.Boolean r0 = (java.lang.Boolean) r0
            boolean r0 = r0.booleanValue()
            if (r0 != r2) goto La5
            r3 = 2
        La5:
            r1 = r3
            goto L54
        La7:
            r6 = r1
            goto L8a
        La9:
            r1 = 0
            goto L78
        Lab:
            r1 = r6
            goto L54
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19453210wx.LIZLLL(com.ss.android.ugc.aweme.profile.model.User, kotlin.Pair, boolean):X.0vk6");
    }
}
