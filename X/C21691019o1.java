package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.IOException;
import java.io.ObjectInputStream;

/* renamed from: X.19o1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21691019o1 {
    public static volatile C21691019o1 LIZ;

    public static synchronized C21691019o1 LIZ() {
        if (LIZ == null) {
            LIZ = new C21691019o1();
        }
        return LIZ;
    }

    public static Object LIZIZ() throws IOException {
        ObjectInputStream objectInputStream;
        Object object = null;
        if (TextUtils.isEmpty("lite_baichuan_config")) {
            return null;
        }
        try {
            try {
                objectInputStream = new ObjectInputStream(C21690519nw.LJ.getApplicationContext().openFileInput("lite_baichuan_config"));
            } catch (Throwable th) {
                if (objectInputStream != null) {
                    try {
                        objectInputStream.close();
                        throw th;
                    } catch (IOException unused) {
                        int i = C1278940jHF.LIZ;
                        throw th;
                    }
                }
                throw th;
            }
        } catch (IOException e) {
            e = e;
            objectInputStream = null;
        } catch (ClassNotFoundException unused2) {
            objectInputStream = null;
        } catch (Throwable th2) {
            th = th2;
            objectInputStream = null;
        }
        try {
            object = objectInputStream.readObject();
            try {
                objectInputStream.close();
                return object;
            } catch (IOException unused3) {
                int i2 = C1278940jHF.LIZ;
                return object;
            }
        } catch (IOException e2) {
            e = e2;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("read object from local file exception: msg = ");
            sb.append(e.getMessage());
            StringBuilderCache.release(sb);
            int i3 = C1278940jHF.LIZ;
            if (objectInputStream != null) {
                try {
                    objectInputStream.close();
                    return null;
                } catch (IOException unused4) {
                    return object;
                }
            }
            return object;
        } catch (ClassNotFoundException unused5) {
            int i4 = C1278940jHF.LIZ;
            if (objectInputStream != null) {
                objectInputStream.close();
                return null;
            }
            return object;
        } catch (Throwable th3) {
            th = th3;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("read file exception: msg = ");
            sb2.append(th.getMessage());
            StringBuilderCache.release(sb2);
            int i5 = C1278940jHF.LIZ;
            if (objectInputStream != null) {
                objectInputStream.close();
                return null;
            }
            return object;
        }
    }

    /* JADX WARN: Code restructure failed: missing block: B:21:0x0050, code lost:
    
        if (r3 == null) goto L26;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(com.baichuan.nb_trade.model.ConfigDO r5) {
        /*
            java.lang.String r2 = "lite_baichuan_config"
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L5a
            X.19nr r0 = X.C21690019nr.LIZIZ()
            r0.LIZIZ = r5
            android.app.Application r1 = X.C21690519nw.LJ
            java.lang.Class<X.19oB> r4 = X.C21692019oB.class
            monitor-enter(r4)
            int r0 = X.C1278940jHF.LIZ     // Catch: java.lang.Throwable -> L56
            r0 = 0
            r3 = 0
            java.io.FileOutputStream r0 = r1.openFileOutput(r2, r0)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L50
            java.io.ObjectOutputStream r1 = new java.io.ObjectOutputStream     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L50
            r1.<init>(r0)     // Catch: java.lang.Throwable -> L31 java.io.IOException -> L50
            r1.writeObject(r5)     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L4f
            java.io.FileDescriptor r0 = r0.getFD()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L4f
            r0.sync()     // Catch: java.lang.Throwable -> L2e java.io.IOException -> L4f
            r1.close()     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L59
            goto L59
        L2e:
            r2 = move-exception
            r3 = r1
            goto L32
        L31:
            r2 = move-exception
        L32:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = "write file exception: msg = "
            r1.append(r0)     // Catch: java.lang.Throwable -> L48
            java.lang.String r0 = r2.getMessage()     // Catch: java.lang.Throwable -> L48
            r1.append(r0)     // Catch: java.lang.Throwable -> L48
            com.bytedance.memoryx.StringBuilderCache.release(r1)     // Catch: java.lang.Throwable -> L48
            if (r3 == 0) goto L59
            goto L52
        L48:
            r0 = move-exception
            if (r3 == 0) goto L4e
            r3.close()     // Catch: java.io.IOException -> L4e java.lang.Throwable -> L56
        L4e:
            throw r0     // Catch: java.lang.Throwable -> L56
        L4f:
            r3 = r1
        L50:
            if (r3 == 0) goto L59
        L52:
            r3.close()     // Catch: java.lang.Throwable -> L56 java.io.IOException -> L59
            goto L59
        L56:
            r0 = move-exception
            monitor-exit(r4)
            throw r0
        L59:
            monitor-exit(r4)
        L5a:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C21691019o1.LIZJ(com.baichuan.nb_trade.model.ConfigDO):void");
    }
}
