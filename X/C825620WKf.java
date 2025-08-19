package X;

import android.database.sqlite.SQLiteDatabase;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;

/* renamed from: X.0WKf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C825620WKf {
    public static final C825620WKf LIZ = new C825620WKf();
    public static C825640WKh LIZIZ;

    public static SQLiteDatabase LIZIZ() {
        try {
            C825640WKh c825640WKh = LIZIZ;
            if (c825640WKh != null) {
                return c825640WKh.getWritableDatabase();
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.bdt.localstorage.dbm", "gdb", "java/lang/Exception", ProfileManager.VERSION);
            C0WBP.LIZIZ(e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0032  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0048 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0059 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LIZJ() {
        /*
            r11 = this;
            java.lang.String r1 = "settings"
            monitor-enter(r11)
            android.database.sqlite.SQLiteDatabase r2 = LIZIZ()     // Catch: java.lang.Throwable -> L7e
            r7 = 0
            if (r2 == 0) goto L26
            java.lang.String r3 = "h5_storage"
            java.lang.String r0 = "content"
            java.lang.String[] r4 = new java.lang.String[]{r0}     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r5 = "primary_key=?"
            java.lang.String[] r6 = new java.lang.String[]{r1}     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            java.lang.String r10 = "1"
            r8 = r7
            r9 = r7
            android.database.Cursor r6 = r2.query(r3, r4, r5, r6, r7, r8, r9, r10)     // Catch: java.lang.Throwable -> L21 java.lang.Exception -> L23
            goto L27
        L21:
            r5 = move-exception
            goto L57
        L23:
            r4 = move-exception
            r6 = r7
            goto L3b
        L26:
            r6 = r7
        L27:
            r2 = 0
            if (r6 == 0) goto L32
            boolean r1 = r6.moveToFirst()     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            r0 = 1
            if (r1 != r0) goto L32
            goto L33
        L32:
            r0 = 0
        L33:
            if (r0 == 0) goto L6a
            java.lang.String r7 = r6.getString(r2)     // Catch: java.lang.Exception -> L3a java.lang.Throwable -> L55
            goto L6a
        L3a:
            r4 = move-exception
        L3b:
            java.lang.String r3 = "c.b.bdt.localstorage.dbm"
            java.lang.String r2 = "q"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L52
            if (r6 == 0) goto L7c
            r6.close()     // Catch: java.lang.Throwable -> L4c
            goto L7c
        L4c:
            r4 = move-exception
            java.lang.String r3 = "c.b.bdt.localstorage.dbm"
            java.lang.String r2 = "q"
            goto L75
        L52:
            r5 = move-exception
            r7 = r6
            goto L57
        L55:
            r5 = move-exception
            r7 = r6
        L57:
            if (r7 == 0) goto L69
            r7.close()     // Catch: java.lang.Throwable -> L5d
            goto L69
        L5d:
            r4 = move-exception
            java.lang.String r3 = "c.b.bdt.localstorage.dbm"
            java.lang.String r2 = "q"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L7e
        L69:
            throw r5     // Catch: java.lang.Throwable -> L7e
        L6a:
            if (r6 == 0) goto L7c
            r6.close()     // Catch: java.lang.Throwable -> L70
            goto L7c
        L70:
            r4 = move-exception
            java.lang.String r3 = "c.b.bdt.localstorage.dbm"
            java.lang.String r2 = "q"
        L75:
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L7e
        L7c:
            monitor-exit(r11)
            return r7
        L7e:
            r0 = move-exception
            monitor-exit(r11)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C825620WKf.LIZJ():java.lang.String");
    }

    public final void LIZ(int i) {
        synchronized (this) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delete: ");
            sb.append(i);
            StringBuilderCache.release(sb);
            SQLiteDatabase sQLiteDatabaseLIZIZ = LIZIZ();
            if (sQLiteDatabaseLIZIZ != null) {
                try {
                    Integer numValueOf = Integer.valueOf(sQLiteDatabaseLIZIZ.delete("h5_storage", "id=?", new String[]{String.valueOf(i)}));
                    if (numValueOf != null) {
                        numValueOf.intValue();
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.bdt.localstorage.dbm", "del", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0082 A[Catch: all -> 0x0086, PHI: r5
      0x0082: PHI (r5v0 java.lang.Long) = (r5v1 java.lang.Long), (r5v2 java.lang.Long) binds: [B:18:0x0080, B:10:0x0061] A[DONT_GENERATE, DONT_INLINE], TRY_LEAVE, TryCatch #1 {, blocks: (B:5:0x0005, B:7:0x0046, B:9:0x0059, B:12:0x0065, B:19:0x0082, B:16:0x0074), top: B:27:0x0005 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(java.lang.String r10) {
        /*
            r9 = this;
            if (r10 == 0) goto L8a
            java.lang.String r3 = "settings"
            monitor-enter(r9)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "insertOrUpdate: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L86
            r1.append(r3)     // Catch: java.lang.Throwable -> L86
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L86
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "content: "
            r1.append(r0)     // Catch: java.lang.Throwable -> L86
            r1.append(r10)     // Catch: java.lang.Throwable -> L86
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L86
            android.content.ContentValues r7 = new android.content.ContentValues     // Catch: java.lang.Throwable -> L86
            r7.<init>()     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "primary_key"
            r7.put(r0, r3)     // Catch: java.lang.Throwable -> L86
            java.lang.String r2 = "time_stamp"
            long r0 = java.lang.System.currentTimeMillis()     // Catch: java.lang.Throwable -> L86
            java.lang.Long r0 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Throwable -> L86
            r7.put(r2, r0)     // Catch: java.lang.Throwable -> L86
            java.lang.String r0 = "content"
            r7.put(r0, r10)     // Catch: java.lang.Throwable -> L86
            android.database.sqlite.SQLiteDatabase r8 = LIZIZ()     // Catch: java.lang.Throwable -> L86
            r6 = 0
            if (r8 == 0) goto L89
            java.lang.String r2 = "h5_storage"
            java.lang.String r1 = "primary_key=?"
            java.lang.String[] r0 = new java.lang.String[]{r3}     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L86
            int r0 = r8.update(r2, r7, r1, r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L86
            long r0 = (long) r0     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L86
            java.lang.Long r5 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L73 java.lang.Throwable -> L86
            if (r5 == 0) goto L89
            long r3 = r5.longValue()     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L86
            r1 = 0
            int r0 = (r3 > r1 ? 1 : (r3 == r1 ? 0 : -1))
            if (r0 != 0) goto L82
            if (r8 == 0) goto L89
            java.lang.String r0 = "h5_storage"
            long r0 = r8.insert(r0, r6, r7)     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L86
            java.lang.Long r6 = java.lang.Long.valueOf(r0)     // Catch: java.lang.Exception -> L70 java.lang.Throwable -> L86
            goto L7f
        L70:
            r4 = move-exception
            r6 = r5
            goto L74
        L73:
            r4 = move-exception
        L74:
            java.lang.String r3 = "c.b.bdt.localstorage.dbm"
            java.lang.String r2 = "insoru"
            java.lang.String r1 = "java/lang/Exception"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)     // Catch: java.lang.Throwable -> L86
        L7f:
            r5 = r6
            if (r5 == 0) goto L89
        L82:
            r5.longValue()     // Catch: java.lang.Throwable -> L86
            goto L89
        L86:
            r0 = move-exception
            monitor-exit(r9)
            throw r0
        L89:
            monitor-exit(r9)
        L8a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C825620WKf.LIZLLL(java.lang.String):void");
    }
}
