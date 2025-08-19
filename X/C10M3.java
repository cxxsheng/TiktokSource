package X;

import com.ss.android.ugc.aweme.profile.model.ProfileTabItem;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10M3, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C10M3 {
    @JvmStatic
    public static final boolean LIZ(int i) {
        return i == 37 || i == 39;
    }

    @JvmStatic
    public static final boolean LIZIZ(List<ProfileTabItem> tabList) {
        Intrinsics.checkNotNullParameter(tabList, "tabList");
        for (Object obj : tabList) {
            ProfileTabItem profileTabItem = (ProfileTabItem) obj;
            if (profileTabItem.getId() == 37 || profileTabItem.getId() == 39) {
                if (obj == null) {
                    return false;
                }
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0103  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZLLL(com.ss.android.ugc.aweme.profile.model.User r9, java.lang.String r10, boolean r11) {
        /*
            Method dump skipped, instructions count: 262
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10M3.LIZLLL(com.ss.android.ugc.aweme.profile.model.User, java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:39:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00a0  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00cf  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZJ(int r7, java.lang.String r8, boolean r9, com.ss.android.ugc.aweme.profile.model.User r10) {
        /*
            r3 = 0
            if (r10 == 0) goto Ld1
            com.ss.android.ugc.aweme.profile.model.ProfileTabInfoStruct r0 = r10.getProfileTabInfoStruct()
            if (r0 == 0) goto Ld1
            java.util.List r1 = r0.getProfileTabList()
        Ld:
            r5 = 1
            r4 = 37
            if (r7 == r4) goto L97
            r0 = 39
            if (r7 != r0) goto La0
            if (r1 == 0) goto L95
            int r0 = r1.size()
            java.util.ListIterator r2 = r1.listIterator(r0)
        L20:
            boolean r0 = r2.hasPrevious()
            if (r0 == 0) goto L93
            java.lang.Object r1 = r2.previous()
            r0 = r1
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
            int r0 = r0.getId()
            if (r0 != r4) goto L20
        L33:
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r1 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r1
            if (r1 == 0) goto L95
            java.lang.Boolean r0 = r1.getTabLockVisible()
        L3b:
            boolean r5 = X.C098S.LIZIZ(r0)
        L3f:
            java.lang.String r4 = "tab_name_click"
            com.ss.android.ugc.aweme.app.event.EventMapBuilder r2 = new com.ss.android.ugc.aweme.app.event.EventMapBuilder
            r2.<init>()
            if (r9 == 0) goto L90
            java.lang.String r1 = "personal_homepage"
        L4a:
            java.lang.String r0 = "enter_from"
            r2.appendParam(r0, r1)
            java.lang.String r0 = "previous_page"
            r2.appendParam(r0, r8)
            java.lang.String r1 = "tab_name"
            java.lang.String r0 = "jiemu"
            r2.appendParam(r1, r0)
            if (r9 == 0) goto L8d
            java.lang.String r1 = "master"
        L5f:
            java.lang.String r0 = "page_type"
            r2.appendParam(r0, r1)
            if (r10 == 0) goto L6a
            java.lang.String r3 = r10.getUid()
        L6a:
            java.lang.String r0 = "author_id"
            r2.appendParam(r0, r3)
            if (r5 == 0) goto L8a
            java.lang.String r1 = "privacy"
        L73:
            java.lang.String r0 = "tab_status"
            r2.appendParam(r0, r1)
            java.util.Map r5 = r2.builder()
            java.lang.String r6 = "com.ss.android.ugc.aweme.profile.util.ProfileEntertainmentMobUtils"
            java.lang.String r7 = "com.ss.android.ugc.aweme.profile.util.ProfileEntertainmentMobUtils"
            java.lang.String r8 = "mobChangeEntertainmentProfileTab"
            java.lang.String r9 = "(ILjava/lang/String;ZLcom/ss/android/ugc/aweme/profile/model/User;)V"
            java.lang.String r10 = "1"
            com.ss.android.ugc.aweme.common.TrackerAttributionWrapper.mobClickHelperOnEventV3(r4, r5, r6, r7, r8, r9, r10)
            return
        L8a:
            java.lang.String r1 = "open"
            goto L73
        L8d:
            java.lang.String r1 = "guest"
            goto L5f
        L90:
            java.lang.String r1 = "others_homepage"
            goto L4a
        L93:
            r1 = r3
            goto L33
        L95:
            r0 = r3
            goto L3b
        L97:
            if (r9 == 0) goto La2
            boolean r0 = com.ss.android.ugc.aweme.profile.tab.entertainment.EntertainmentTabKevaUtil.LIZ()
            if (r0 != 0) goto La0
            goto L3f
        La0:
            r5 = 0
            goto L3f
        La2:
            if (r1 == 0) goto Lcf
            int r0 = r1.size()
            java.util.ListIterator r2 = r1.listIterator(r0)
        Lac:
            boolean r0 = r2.hasPrevious()
            if (r0 == 0) goto Lcd
            java.lang.Object r1 = r2.previous()
            r0 = r1
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r0 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r0
            int r0 = r0.getId()
            if (r0 != r4) goto Lac
        Lbf:
            com.ss.android.ugc.aweme.profile.model.ProfileTabItem r1 = (com.ss.android.ugc.aweme.profile.model.ProfileTabItem) r1
            if (r1 == 0) goto Lcf
            java.lang.Boolean r0 = r1.getTabLockVisible()
        Lc7:
            boolean r5 = X.C098S.LIZIZ(r0)
            goto L3f
        Lcd:
            r1 = r3
            goto Lbf
        Lcf:
            r0 = r3
            goto Lc7
        Ld1:
            r1 = r3
            goto Ld
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C10M3.LIZJ(int, java.lang.String, boolean, com.ss.android.ugc.aweme.profile.model.User):void");
    }
}
