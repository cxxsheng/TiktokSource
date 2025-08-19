package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.profile.cardentry.CardReportEvent;
import com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.FormatExtensionKtKt;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public class C1847190y3m implements InterfaceC19408910po {
    public boolean a = true;

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LIZ(IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ Object LIZLLL(C19408410pj c19408410pj, CardReportEvent cardReportEvent) {
        return null;
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJ(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public final /* synthetic */ void LJI(C19408410pj c19408410pj, C19411410qD c19411410qD) {
    }

    @Override // X.InterfaceC19408910po
    public void LJIIJ(IProfileCardEntryView iProfileCardEntryView) {
        this.a = true;
    }

    @Override // X.InterfaceC19408910po
    public final void LIZIZ(IProfileCardEntryView iProfileCardEntryView, C19408410pj c19408410pj) {
        iProfileCardEntryView.LIZJ(c19408410pj);
    }

    public static void LIZJ(int i, C19408410pj c19408410pj) {
        String uid;
        String str;
        if (c19408410pj == null) {
            return;
        }
        User user = c19408410pj.LIZJ;
        Intrinsics.checkNotNullExpressionValue(user, "getUser(...)");
        HashMap map = new HashMap();
        Map<String, Object> map2 = c19408410pj.LJ;
        Intrinsics.checkNotNullExpressionValue(map2, "getParams(...)");
        String string = FormatExtensionKtKt.getString(map2, "PARAM_ENTER_FROM");
        if (string != null) {
            map.put("previous_page", string);
        }
        Map<String, Object> map3 = c19408410pj.LJ;
        Intrinsics.checkNotNullExpressionValue(map3, "getParams(...)");
        String string2 = FormatExtensionKtKt.getString(map3, "PARAM_METHOD_FROM");
        if (string2 != null) {
            map.put("previous_enter_method", string2);
        }
        User userLIZIZ = C0FQE.LIZIZ();
        if (userLIZIZ != null) {
            uid = userLIZIZ.getUid();
        } else {
            uid = null;
        }
        if (Intrinsics.areEqual(uid, user.getUid())) {
            str = "personal_homepage";
        } else {
            map.put("relation_tag", String.valueOf(user.getFollowStatus()));
            str = "others_homepage";
        }
        map.put("enter_from", str);
        if (i == 1) {
            String str2 = C1848800y6N.LIZ;
            C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
            c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
            C1866710yZG.LJFF("show_group_entrance", c1849320y7D.builder());
            return;
        }
        String str3 = C1848800y6N.LIZ;
        C1849320y7D c1849320y7D2 = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D2.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        C1866710yZG.LJFF("click_group_entrance", c1849320y7D2.builder());
    }

    @Override // X.InterfaceC19408910po
    public final void LJII(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z) {
        if (this.a && z) {
            this.a = false;
            LIZJ(1, c19408410pj);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x001d  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0015  */
    @Override // X.InterfaceC19408910po
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJFF(X.C19408410pj r8, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView r9, androidx.fragment.app.FragmentActivity r10) {
        /*
            r7 = this;
            r3 = 0
            if (r8 == 0) goto Lb7
            com.ss.android.ugc.aweme.profile.model.User r5 = r8.LIZJ
            com.ss.android.ugc.aweme.profile.model.CardEntry r0 = r8.LIZLLL
            if (r0 == 0) goto Lb8
            java.lang.String r1 = r0.gotoUrl
        Lb:
            java.lang.String r0 = "aweme://im/FansGroup/MasterState"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            java.lang.String r4 = "others_homepage"
            if (r0 == 0) goto Lb4
            java.lang.String r6 = "personal_homepage"
        L17:
            boolean r0 = com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt.isNonNullOrEmpty(r1)
            if (r0 == 0) goto La3
            android.net.Uri r0 = android.net.Uri.parse(r1)
            android.net.Uri$Builder r2 = r0.buildUpon()
            if (r5 == 0) goto Lb1
            java.lang.String r1 = r5.getUid()
        L2b:
            java.lang.String r0 = "from_user_id"
            r2.appendQueryParameter(r0, r1)
            if (r5 == 0) goto Laf
            java.lang.String r0 = ""
            java.lang.String r1 = com.ss.android.ugc.aweme.userservice.api.UserNameUtils.LIZIZ(r5, r0)
        L38:
            java.lang.String r0 = "from_user_name"
            r2.appendQueryParameter(r0, r1)
            if (r5 == 0) goto Lad
            java.lang.String r1 = r5.getSecUid()
        L43:
            java.lang.String r0 = "from_user_sec_uid"
            r2.appendQueryParameter(r0, r1)
            java.lang.String r0 = "enter_from"
            r2.appendQueryParameter(r0, r6)
            java.lang.String r0 = "enter_method"
            r2.appendQueryParameter(r0, r6)
            java.lang.String r0 = "group_apply_enter_from"
            r2.appendQueryParameter(r0, r6)
            java.lang.String r1 = "group_apply_enter_method"
            java.lang.String r0 = "click_group_list"
            r2.appendQueryParameter(r1, r0)
            if (r8 == 0) goto Lab
            java.util.Map<java.lang.String, java.lang.Object> r1 = r8.LJ
            if (r1 == 0) goto Lab
            java.lang.String r0 = "PARAM_ENTER_FROM"
            java.lang.String r1 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.getString(r1, r0)
        L6a:
            java.lang.String r0 = "group_apply_previous_page"
            r2.appendQueryParameter(r0, r1)
            if (r5 == 0) goto La9
            int r0 = r5.getFollowStatus()
        L75:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "follow_status"
            r2.appendQueryParameter(r0, r1)
            java.lang.String r0 = "previous_page"
            r2.appendQueryParameter(r0, r4)
            if (r8 == 0) goto L8f
            java.util.Map<java.lang.String, java.lang.Object> r1 = r8.LJ
            if (r1 == 0) goto L8f
            java.lang.String r0 = "PARAM_AWEME_ID"
            java.lang.String r3 = com.ss.android.ugc.aweme.utils.FormatExtensionKtKt.getString(r1, r0)
        L8f:
            java.lang.String r0 = "last_group_id"
            r2.appendQueryParameter(r0, r3)
            android.net.Uri r0 = r2.build()
            java.lang.String r2 = r0.toString()
            java.lang.String r1 = "go_fans_group"
            java.lang.String r0 = "smart_router"
            X.C1726060uuP.LIZJ(r2, r1, r0)
        La3:
            r0 = 2
            LIZJ(r0, r8)
            r0 = 1
            return r0
        La9:
            r0 = 0
            goto L75
        Lab:
            r1 = r3
            goto L6a
        Lad:
            r1 = r3
            goto L43
        Laf:
            r1 = r3
            goto L38
        Lb1:
            r1 = r3
            goto L2b
        Lb4:
            r6 = r4
            goto L17
        Lb7:
            r5 = r3
        Lb8:
            r1 = r3
            goto Lb
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1847190y3m.LJFF(X.10pj, com.ss.android.ugc.aweme.profile.cardentry.IProfileCardEntryView, androidx.fragment.app.FragmentActivity):boolean");
    }

    @Override // X.InterfaceC19408910po
    public void LJIIIZ(C19408410pj c19408410pj, IProfileCardEntryView iProfileCardEntryView, boolean z, boolean z2, int i) {
        if (z2 && z && i == 0) {
            this.a = false;
            LIZJ(1, c19408410pj);
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onPageVisibleChanged changeType is ");
        sb.append(i);
        sb.append(" cardVisible ");
        sb.append(z);
        sb.append(" pageVisible ");
        sb.append(z2);
        IMLog.i(StringBuilderCache.release(sb));
    }
}
