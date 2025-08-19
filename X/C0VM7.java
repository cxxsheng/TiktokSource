package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.sdk.account.impl.BDAccountDelegate;
import com.ss.android.ugc.aweme.account.experiment.AccountPassportUidReplaceSettings;
import com.ss.android.ugc.aweme.account.experiment.AccountPassportUserReplaceSettings;

/* renamed from: X.0VM7, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VM7 {
    public static final C0VM7 LIZ = new C0VM7();
    public static boolean LIZIZ;
    public static int LIZJ;
    public static C810030VjK LIZLLL;

    public static C810080VjP LIZIZ() {
        if (AccountPassportUserReplaceSettings.LIZIZ) {
            return BDAccountDelegate.instance(AppContextManager.INSTANCE.getApplicationContext()).getUserInfo();
        }
        return LIZLLL;
    }

    public static String LIZ() {
        if (AccountPassportUidReplaceSettings.LIZIZ) {
            return String.valueOf(BDAccountDelegate.instance(AppContextManager.INSTANCE.getApplicationContext()).getUserId());
        }
        C810030VjK c810030VjK = LIZLLL;
        if (c810030VjK != null) {
            return Long.valueOf(c810030VjK.LIZ).toString();
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:29:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0128  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x014c  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01a3  */
    /* JADX WARN: Type inference failed for: r0v48, types: [T, kotlin.Unit] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(X.C810080VjP r17) {
        /*
            Method dump skipped, instructions count: 437
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0VM7.LIZJ(X.0VjP):void");
    }
}
