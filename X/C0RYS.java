package X;

import androidx.collection.RenamedLruCache;

/* renamed from: X.0RYS, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0RYS {
    public final RenamedLruCache<String, C0RYU> LIZ = new RenamedLruCache<>(5);

    /* JADX WARN: Can't wrap try/catch for region: R(26:(2:122|14)|17|(1:19)|20|(2:120|21)|24|(1:26)|27|114|28|(1:30)(1:32)|31|35|(1:37)|38|(11:40|(2:41|(3:43|(1:130)(13:126|49|(1:51)(1:69)|52|(1:54)(1:68)|55|(1:57)(1:67)|58|(1:60)(1:66)|61|(1:63)(1:65)|64|131)|127)(0))|71|(1:73)(1:75)|74|78|(1:80)|81|(3:83|(4:86|(1:137)(13:134|90|(1:92)(1:110)|93|(1:95)(1:109)|96|(1:98)(1:108)|99|(1:101)(1:107)|102|(1:104)(1:106)|105|138)|135|84)|132)(1:111)|112|113)(1:70)|118|71|(0)(0)|74|78|(0)|81|(0)(0)|112|113) */
    /* JADX WARN: Code restructure failed: missing block: B:76:0x0166, code lost:
    
        r0 = move-exception;
     */
    /* JADX WARN: Code restructure failed: missing block: B:77:0x0167, code lost:
    
        com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r0, "c.s.a.u.aw.st.mu.too6", "patoomu", "java/lang/Throwable", com.bytedance.common.profilesdk.ProfileManager.VERSION);
        r1 = kotlin.ResultKt.createFailure(r0);
        kotlin.Result.m1866constructorimpl(r1);
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:111:0x01f6  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x015c A[Catch: all -> 0x0166, TryCatch #2 {all -> 0x0166, blocks: (B:71:0x0154, B:73:0x015c, B:74:0x0160), top: B:118:0x0154 }] */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x017c  */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v2, types: [java.util.List] */
    /* JADX WARN: Type inference failed for: r8v3, types: [java.util.ArrayList] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C0RYU LIZ(java.lang.String r28) {
        /*
            Method dump skipped, instructions count: 516
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0RYS.LIZ(java.lang.String):X.0RYU");
    }

    public final C0RYU LIZIZ(String str, String str2) {
        if (str == null) {
            return null;
        }
        C0RYU c0ryu = this.LIZ.get(str);
        if (c0ryu == null) {
            C0RYU c0ryuLIZ = LIZ(str2);
            if (c0ryuLIZ == null) {
                return null;
            }
            this.LIZ.put(str, c0ryuLIZ);
            return c0ryuLIZ;
        }
        return c0ryu;
    }
}
