package X;

import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.profile.model.ShowIdentifyAuthInfo;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.model.UserProfileShowStruct;
import com.ss.android.ugc.aweme.social.relation.userinfo.remark.OtherProfileSyncContactNameShowBeat;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.List;
import java.util.Set;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.10Qh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19285610Qh {
    public static boolean LIZ(User user, boolean z) {
        String uid;
        UserProfileShowStruct userProfileShowStruct;
        String uid2;
        List<ShowIdentifyAuthInfo> identifyAuthInfos;
        Boolean boolValueOf = null;
        if (user != null) {
            uid = user.getUid();
        } else {
            uid = null;
        }
        C19343610fH c19343610fH = C19343610fH.LIZIZ;
        if (!c19343610fH.LIZIZ().LIZ()) {
            ALog.i("sync_contact_names", "other profile, not permission granted");
        } else {
            if (!new OtherProfileSyncContactNameShowBeat(uid).LIZIZ()) {
                ALog.i("sync_contact_names", "other profile, hint show beat");
                if (z) {
                    Set<String> set = C10XT.j;
                    if (CollectionsKt___CollectionsKt.contains(set, uid)) {
                        TypeIntrinsics.asMutableCollection(set).remove(uid);
                        ALog.i("sync_contact_names", "other profile, avoid OtherHomepagePVKeva");
                    }
                }
            }
            if (user != null) {
                if (!C19315810an.LIZIZ(user)) {
                    ALog.i("sync_contact_names", "other profile, not follow");
                } else {
                    if (user.isBlock) {
                        ALog.i("sync_contact_names", "other profile, block user");
                        return false;
                    }
                    if (StringExtKt.isNotNullOrEmpty(user.getRemarkName())) {
                        ALog.i("sync_contact_names", "other profile, has remark name");
                        return false;
                    }
                    String str = user.mkey;
                    if (str != null && !StringsKt__StringsKt.isBlank(str)) {
                        if (StringsKt__StringsKt.isBlank(c19343610fH.LJIILJJIL().LIZIZ(user.mkey))) {
                            ALog.i("sync_contact_names", "other profile, contact name no pass");
                            return false;
                        }
                        UserProfileShowStruct userProfileShowStruct2 = user.getUserProfileShowStruct();
                        if (userProfileShowStruct2 != null && (identifyAuthInfos = userProfileShowStruct2.getIdentifyAuthInfos()) != null) {
                            boolValueOf = Boolean.valueOf(!identifyAuthInfos.isEmpty());
                        }
                        if (C098S.LIZIZ(boolValueOf) || ((userProfileShowStruct = user.getUserProfileShowStruct()) != null && userProfileShowStruct.getIdentifyAuthInfoBeforeDouyinId() != null)) {
                            ALog.i("sync_contact_names", "other profile, has identify auth");
                            return false;
                        }
                        if (!z) {
                            Set<String> set2 = C10XT.j;
                            if (user == null || (uid2 = user.getUid()) == null) {
                                uid2 = "";
                            }
                            set2.add(uid2);
                        }
                        return true;
                    }
                    ALog.i("sync_contact_names", "other profile, mkey empty");
                    return false;
                }
            }
            return false;
        }
        return false;
    }
}
