package X;

import com.ss.android.ugc.aweme.userservice.BasicUserService;
import com.ss.android.ugc.aweme.userservice.settings.ProfileNicknameSpecialCharFilterSettings;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.10ef, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes33.dex */
public final class C19339810ef {
    public final InterfaceC19339910eg LIZ;

    public C19339810ef() {
        BasicUserService basicUserService = BasicUserService.LIZ;
        Intrinsics.checkNotNullParameter(basicUserService, "basicUserService");
        this.LIZ = basicUserService;
    }

    public final String LIZLLL(InterfaceC1844670xzi user) {
        Intrinsics.checkNotNullParameter(user, "user");
        return LIZ(user, true, "");
    }

    public final String LIZJ(InterfaceC1844670xzi user, String scene) {
        Intrinsics.checkNotNullParameter(user, "user");
        Intrinsics.checkNotNullParameter(scene, "scene");
        return LIZ(user, false, scene);
    }

    public static String LIZIZ(InterfaceC1844670xzi interfaceC1844670xzi, String str) {
        String nickname = interfaceC1844670xzi.getNickname();
        if (Intrinsics.areEqual(str, "profile")) {
            Map<String, String> map = ProfileNicknameSpecialCharFilterSettings.LIZ;
            if (nickname == null) {
                return null;
            }
            Map<String, String> map2 = (Map) ProfileNicknameSpecialCharFilterSettings.LIZIZ.getValue();
            if (map2 == null) {
                map2 = ProfileNicknameSpecialCharFilterSettings.LIZ;
            }
            for (Map.Entry<String, String> entry : map2.entrySet()) {
                nickname = StringsKt__StringsJVMKt.replace$default(nickname, entry.getKey(), entry.getValue(), false, 4, (Object) null);
            }
            return nickname;
        }
        return nickname;
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004e A[PHI: r1
      0x004e: PHI (r1v1 java.lang.String) = 
      (r1v0 java.lang.String)
      (r1v0 java.lang.String)
      (r1v0 java.lang.String)
      (r1v0 java.lang.String)
      (r1v0 java.lang.String)
      (r1v3 java.lang.String)
      (r1v5 java.lang.String)
     binds: [B:10:0x0027, B:12:0x002b, B:14:0x002f, B:28:0x005b, B:30:0x005f, B:33:0x0065, B:22:0x004a] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZ(X.InterfaceC1844670xzi r6, boolean r7, java.lang.String r8) {
        /*
            r5 = this;
            com.ss.android.ugc.aweme.service.RelationService r0 = com.ss.android.ugc.aweme.service.RelationService.INSTANCE
            X.10Xu r0 = r0.remarkNameService()
            boolean r0 = r0.LJII(r6)
            java.lang.String r4 = ""
            if (r0 != 0) goto L18
            if (r7 != 0) goto L17
            java.lang.String r0 = LIZIZ(r6, r8)
            if (r0 == 0) goto L17
            return r0
        L17:
            return r4
        L18:
            java.lang.String r1 = r6.getRemarkName()
            X.10eg r2 = r5.LIZ
            java.lang.String r0 = r6.getUid()
            X.10f4 r3 = r2.LIZ(r0)
            r2 = 1
            if (r3 == 0) goto L4e
            X.10f3<java.lang.String> r0 = r3.LJII
            if (r0 == 0) goto L4e
            boolean r0 = r0.LIZIZ
            if (r0 != r2) goto L4e
            java.lang.String r0 = r6.getRemarkName()
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 != 0) goto L42
            java.lang.String r2 = "UserUtilsService"
            java.lang.String r0 = "error user remarkName not equals basicUser"
            com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper.log(r2, r0)
        L42:
            boolean r0 = X.C00EW.LIZ
            if (r0 == 0) goto L57
            X.10f3<java.lang.String> r0 = r3.LJII
            if (r0 == 0) goto L6a
            T r1 = r0.LIZ
            java.lang.String r1 = (java.lang.String) r1
        L4e:
            if (r1 == 0) goto L6a
            int r0 = r1.length()
            if (r0 == 0) goto L6a
            return r1
        L57:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L4e
            boolean r0 = X.C00EX.LIZ
            if (r0 == 0) goto L4e
            X.10f3<java.lang.String> r0 = r3.LJII
            if (r0 == 0) goto L6a
            T r1 = r0.LIZ
            java.lang.String r1 = (java.lang.String) r1
            goto L4e
        L6a:
            if (r7 != 0) goto L73
            java.lang.String r0 = LIZIZ(r6, r8)
            if (r0 == 0) goto L73
            return r0
        L73:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19339810ef.LIZ(X.0xzi, boolean, java.lang.String):java.lang.String");
    }
}
