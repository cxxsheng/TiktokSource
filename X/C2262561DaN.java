package X;

import androidx.fragment.app.Fragment;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.profile.ui.core.BasePandaFragment;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DaN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2262561DaN {
    public static final /* synthetic */ int LIZ = 0;

    public static BasePandaFragment LIZIZ(Fragment fragment) {
        if (fragment == null) {
            return null;
        }
        if (fragment instanceof BasePandaFragment) {
            return (BasePandaFragment) fragment;
        }
        return LIZIZ(fragment.getParentFragment());
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x000b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static java.lang.String LIZ(java.lang.String r4) {
        /*
            r2 = 0
            if (r4 == 0) goto Lb
            int r0 = r4.length()     // Catch: java.lang.Exception -> L3c
            if (r0 == 0) goto Lb
            r0 = 0
            goto Lc
        Lb:
            r0 = 1
        Lc:
            if (r0 != 0) goto L48
            int r1 = r4.length()     // Catch: java.lang.Exception -> L3c
            r0 = 6
            if (r1 < r0) goto L48
            r0 = 3
            java.lang.CharSequence r3 = r4.subSequence(r2, r0)     // Catch: java.lang.Exception -> L3c
            int r1 = r4.length()     // Catch: java.lang.Exception -> L3c
            int r1 = r1 - r0
            int r0 = r4.length()     // Catch: java.lang.Exception -> L3c
            java.lang.CharSequence r2 = r4.subSequence(r1, r0)     // Catch: java.lang.Exception -> L3c
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch: java.lang.Exception -> L3c
            r1.<init>()     // Catch: java.lang.Exception -> L3c
            r1.append(r3)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = "*****"
            r1.append(r0)     // Catch: java.lang.Exception -> L3c
            r1.append(r2)     // Catch: java.lang.Exception -> L3c
            java.lang.String r0 = r1.toString()     // Catch: java.lang.Exception -> L3c
            return r0
        L3c:
            r4 = move-exception
            java.lang.String r3 = "c.s.a.u.aw.pr.pan.ut.pan53"
            java.lang.String r2 = "gmasuid"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
        L48:
            java.lang.String r0 = ""
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C2262561DaN.LIZ(java.lang.String):java.lang.String");
    }

    public static void LIZJ(C2262721Dad param) {
        String secUid;
        Intrinsics.checkNotNullParameter(param, "param");
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("tab_type", param.LIZ);
        eventMapBuilderNewBuilder.appendParam("is_self", Boolean.valueOf(param.LIZLLL));
        eventMapBuilderNewBuilder.appendParam("enter_from", param.LIZIZ);
        eventMapBuilderNewBuilder.appendParam("previous_page", param.LIZJ);
        eventMapBuilderNewBuilder.appendParam("is_main_tab", Boolean.valueOf(param.LJ));
        User user = param.LJFF;
        int i = 1;
        if (user != null) {
            String uid = user.getUid();
            if ((uid == null || uid.length() == 0) && ((secUid = user.getSecUid()) == null || secUid.length() == 0)) {
                i = 2;
            } else {
                i = 0;
            }
        }
        eventMapBuilderNewBuilder.appendParam("user_state", i);
        eventMapBuilderNewBuilder.appendParam("cur_page_name", param.LJI);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("profile_uid_error_monitor", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.profile.panda.utils.PandaLogUtils", "com.ss.android.ugc.aweme.profile.panda.utils.PandaLogUtils", "reportTabUidEmpty", "(Lcom/ss/android/ugc/aweme/profile/panda/utils/UidEmptyReportParam;)V", "0");
    }
}
