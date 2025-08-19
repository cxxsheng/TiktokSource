package X;

import android.content.Context;
import android.os.SystemClock;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.patch.monitor.Event;
import java.io.File;

/* renamed from: X.12Hq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19772712Hq {
    public final Context LIZ;
    public final File LIZIZ;
    public final File LIZJ;
    public final File LIZLLL;
    public final String LJ;
    public final C19773012Ht LJFF = new Object() { // from class: X.12Ht
    };
    public final C19772912Hs LJI = new InterfaceC19773112Hu() { // from class: X.12Hs
    };
    public final C19772812Hr LJII = new C19772812Hr();
    public final C19772612Hp LJIIIIZZ = new C12I1() { // from class: X.12Hp
        @Override // X.C12I1
        public final void i(String str) {
        }
    };

    public final Event LIZ(boolean z) {
        Event event = new Event();
        event.LIZ = "PatchRequest";
        event.LIZJ = "pkg_patch";
        event.LJIIJ = this.LJI;
        if (z) {
            event.LIZIZ = 0;
            event.LJI = true;
        } else {
            event.LIZIZ = 2;
            event.LJI = false;
        }
        event.LJ(this.LJ, "user_id");
        event.LJFF(Long.valueOf(this.LIZIZ.length()), "old_pkg_size");
        event.LJFF(Long.valueOf(this.LIZJ.length()), "diff_pkg_size");
        return event;
    }

    public final void LIZJ(long j, C19773312Hw c19773312Hw, C19590311dy c19590311dy) {
        String str;
        long jElapsedRealtime = SystemClock.elapsedRealtime() - j;
        C19772612Hp c19772612Hp = this.LJIIIIZZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("patch diff file success, cost ");
        sb.append(jElapsedRealtime);
        sb.append(" ms");
        StringBuilderCache.release(sb);
        c19772612Hp.getClass();
        Event eventLIZ = LIZ(true);
        eventLIZ.LIZLLL = j;
        eventLIZ.LJFF = true;
        if (c19773312Hw.LJ != 65536) {
            str = "Unknown";
        } else {
            str = "WP0000";
        }
        eventLIZ.LJ(str, "algorithms");
        eventLIZ.LJFF(Long.valueOf(this.LIZLLL.length()), "new_pkg_size");
        C19772812Hr c19772812Hr = this.LJII;
        long j2 = c19772812Hr.LIZ;
        if (j2 != -1 && c19772812Hr.LIZIZ != -1) {
            eventLIZ.LJFF(Long.valueOf(c19772812Hr.LIZIZ - j2), "delete_old_pkg_signature");
        }
        eventLIZ.LJI();
        c19590311dy.LIZIZ(c19773312Hw);
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x00dc  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(long r17, java.lang.Throwable r19, X.C19590311dy r20) {
        /*
            r16 = this;
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "Failed to patch diff file"
            r1.append(r0)
            java.lang.String r0 = "\n"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.lang.StringBuilder r3 = com.bytedance.memoryx.StringBuilderCache.get()
            r3.append(r0)
            java.io.StringWriter r2 = new java.io.StringWriter
            r2.<init>()
            java.io.PrintWriter r0 = new java.io.PrintWriter
            r0.<init>(r2)
            r1 = r19
            r1.printStackTrace(r0)
            java.lang.String r0 = r2.toString()
            r3.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r3)
            r2 = r16
            java.io.File r0 = r2.LIZLLL
            X.C0LY3.LIZ(r0)
            r6 = 0
            com.bytedance.patch.monitor.Event r0 = r2.LIZ(r6)
            r2 = r17
            r0.LIZLLL = r2
            boolean r2 = r1 instanceof com.bytedance.diff.core.exception.PatchException
            if (r2 == 0) goto Le1
            r2 = r1
            com.bytedance.diff.core.exception.PatchException r2 = (com.bytedance.diff.core.exception.PatchException) r2
            int r2 = r2.getErrorCode()
        L4d:
            java.lang.Integer r3 = java.lang.Integer.valueOf(r2)
            java.lang.String r2 = "error_code"
            r0.LJ(r3, r2)
            java.io.File r2 = android.os.Environment.getDataDirectory()
            android.os.StatFs r11 = new android.os.StatFs
            java.lang.String r2 = r2.getPath()
            r11.<init>(r2)
            long r4 = r11.getBlockSizeLong()
            r3 = 104012(0x1964c, float:1.45752E-40)
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r11)
            if (r2 != 0) goto Ldc
            java.lang.Object[] r12 = new java.lang.Object[r6]
            boolean r2 = com.bytedance.helios.statichook.api.HeliosOptimize.shouldSkip(r3, r11, r12)
            if (r2 != 0) goto Ldc
            com.bytedance.helios.statichook.api.HeliosApiHook r7 = new com.bytedance.helios.statichook.api.HeliosApiHook
            r7.<init>()
            com.bytedance.helios.statichook.api.ExtraInfo r14 = new com.bytedance.helios.statichook.api.ExtraInfo
            java.lang.String r2 = "()J"
            r14.<init>(r6, r2)
            r2 = 86348378(0x525925a, float:7.785143E-36)
            r14.setHashTokenValue(r2)
            r2 = 1
            r14.psm = r2
            r8 = 104012(0x1964c, float:1.45752E-40)
            java.lang.String r9 = "android/os/StatFs"
            java.lang.String r10 = "getAvailableBlocksLong"
            java.lang.String r13 = "long"
            com.bytedance.helios.statichook.api.Result r3 = r7.preInvoke(r8, r9, r10, r11, r12, r13, r14)
            boolean r2 = r3.isIntercept()
            if (r2 == 0) goto Lcb
            java.lang.String r9 = "android/os/StatFs"
            java.lang.String r10 = "getAvailableBlocksLong"
            java.lang.Object r13 = r3.getReturnValue()
            r15 = 0
            r7.postInvoke(r8, r9, r10, r11, r12, r13, r14, r15)
            java.lang.Object r2 = r3.getReturnValue()
            java.lang.Long r2 = (java.lang.Long) r2
            long r2 = r2.longValue()
        Lb6:
            long r4 = r4 * r2
            java.lang.Long r3 = java.lang.Long.valueOf(r4)
            java.lang.String r2 = "disk_free_size"
            r0.LJFF(r3, r2)
            r0.LJII = r1
            r0.LJI()
            r0 = r20
            r0.LIZ(r1)
            return
        Lcb:
            long r2 = r11.getAvailableBlocksLong()
            java.lang.String r9 = "android/os/StatFs"
            java.lang.String r10 = "getAvailableBlocksLong"
            java.lang.Long r13 = java.lang.Long.valueOf(r2)
            r15 = 1
            r7.postInvoke(r8, r9, r10, r11, r12, r13, r14, r15)
            goto Lb6
        Ldc:
            long r2 = r11.getAvailableBlocksLong()
            goto Lb6
        Le1:
            r2 = 0
            goto L4d
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C19772712Hq.LIZIZ(long, java.lang.Throwable, X.11dy):void");
    }

    /* JADX WARN: Type inference failed for: r0v0, types: [X.12Ht] */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.12Hs] */
    /* JADX WARN: Type inference failed for: r0v3, types: [X.12Hp] */
    public C19772712Hq(Context context, String str, File file, File file2, File file3) {
        this.LIZ = context;
        this.LJ = str;
        this.LIZIZ = file;
        this.LIZJ = file2;
        this.LIZLLL = file3;
    }
}
