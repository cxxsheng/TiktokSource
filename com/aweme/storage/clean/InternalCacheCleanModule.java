package com.aweme.storage.clean;

import X.C1CGB;
import android.content.Context;
import com.GlobalProxyLancet;
import java.io.File;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes43.dex */
public class InternalCacheCleanModule extends C1CGB {
    public final List<String> LJFF;

    @Override // X.C1CGB
    public File LJ() {
        Context context = this.LIZ;
        if (context == null) {
            return null;
        }
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0057 A[Catch: StackOverflowError -> 0x0063, OutOfMemoryError -> 0x006f, TryCatch #2 {OutOfMemoryError -> 0x006f, StackOverflowError -> 0x0063, blocks: (B:17:0x0041, B:20:0x0049, B:24:0x0060, B:23:0x0057), top: B:38:0x0041 }] */
    @Override // X.C1CGB, X.InterfaceC2221041Bpb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZ() {
        /*
            r15 = this;
            java.io.File r14 = r15.LIZIZ()
            r12 = 0
            if (r14 == 0) goto L98
            boolean r0 = r14.exists()
            if (r0 == 0) goto L98
            java.lang.String r2 = r14.getAbsolutePath()
            java.util.List<java.lang.String> r9 = r15.LJFF
            java.lang.String r5 = "1"
            java.lang.String r4 = "gfisiwblali"
            java.lang.String r3 = "c.aw.sto1.cle.cle1"
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L78
            java.io.File r1 = new java.io.File
            r1.<init>(r2)
            boolean r0 = r1.exists()
            if (r0 == 0) goto L78
            long r10 = r1.length()
            boolean r0 = r1.isDirectory()
            if (r0 == 0) goto L6d
            java.io.File[] r8 = r1.listFiles()
            if (r8 == 0) goto L6d
            int r7 = r8.length
            r6 = 0
        L3d:
            if (r6 >= r7) goto L6d
            r2 = r8[r6]
            boolean r0 = r2.isDirectory()     // Catch: java.lang.StackOverflowError -> L63 java.lang.OutOfMemoryError -> L6f
            if (r0 == 0) goto L57
            if (r9 == 0) goto L57
            java.lang.String r1 = r2.getName()     // Catch: java.lang.StackOverflowError -> L63 java.lang.OutOfMemoryError -> L6f
            r0 = r9
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.StackOverflowError -> L63 java.lang.OutOfMemoryError -> L6f
            boolean r0 = r0.contains(r1)     // Catch: java.lang.StackOverflowError -> L63 java.lang.OutOfMemoryError -> L6f
            if (r0 == 0) goto L57
            goto L60
        L57:
            java.lang.String r0 = r2.getAbsolutePath()     // Catch: java.lang.StackOverflowError -> L63 java.lang.OutOfMemoryError -> L6f
            long r0 = X.C444090HMu.LIZ(r0)     // Catch: java.lang.StackOverflowError -> L63 java.lang.OutOfMemoryError -> L6f
            long r10 = r10 + r0
        L60:
            int r6 = r6 + 1
            goto L3d
        L63:
            r1 = move-exception
            java.lang.String r0 = "java/lang/StackOverflowError"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
            goto L78
        L6d:
            r12 = r10
            goto L78
        L6f:
            r1 = move-exception
            java.lang.String r0 = "java/lang/OutOfMemoryError"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r1, r3, r4, r0, r5)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r1)
        L78:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get workspace can delete size:"
            r2.append(r0)
            double r0 = X.C1CGB.LJI(r12)
            r2.append(r0)
            java.lang.String r0 = "MB, path:"
            r2.append(r0)
            java.lang.String r0 = r14.getAbsolutePath()
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r12
        L98:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get workspace can delete size:0, path:"
            r2.append(r0)
            if (r14 != 0) goto Lac
            java.lang.String r0 = "null"
        La5:
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r12
        Lac:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r14.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = " not exists"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto La5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aweme.storage.clean.InternalCacheCleanModule.LIZ():long");
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0054 A[Catch: Exception -> 0x0064, TryCatch #0 {Exception -> 0x0064, blocks: (B:7:0x002a, B:9:0x0030, B:11:0x0036, B:13:0x003c, B:15:0x003f, B:17:0x0042, B:19:0x0046, B:26:0x0061, B:22:0x0054, B:24:0x005a, B:25:0x005e), top: B:37:0x002a }] */
    @Override // X.C1CGB, X.InterfaceC2221041Bpb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZJ() {
        /*
            r9 = this;
            long r0 = r9.LIZ()
            double r3 = X.C1CGB.LJI(r0)
            java.io.File r5 = r9.LIZIZ()
            r8 = 0
            if (r5 == 0) goto L78
            boolean r0 = r5.exists()
            if (r0 == 0) goto L78
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "clean "
            r1.append(r0)
            java.lang.String r0 = r5.getAbsolutePath()
            r1.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r1)
            java.util.List<java.lang.String> r7 = r9.LJFF
            boolean r0 = r5.exists()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L73
            boolean r0 = r5.isDirectory()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L73
            java.io.File[] r6 = r5.listFiles()     // Catch: java.lang.Exception -> L64
            if (r6 == 0) goto L73
            int r0 = r6.length     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L73
            int r5 = r6.length     // Catch: java.lang.Exception -> L64
        L40:
            if (r8 >= r5) goto L73
            r2 = r6[r8]     // Catch: java.lang.Exception -> L64
            if (r7 == 0) goto L54
            java.lang.String r1 = r2.getName()     // Catch: java.lang.Exception -> L64
            r0 = r7
            java.util.ArrayList r0 = (java.util.ArrayList) r0     // Catch: java.lang.Exception -> L64
            boolean r0 = r0.contains(r1)     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L54
            goto L61
        L54:
            boolean r0 = r2.isDirectory()     // Catch: java.lang.Exception -> L64
            if (r0 == 0) goto L5e
            X.C444090HMu.LIZIZ(r2)     // Catch: java.lang.Exception -> L64
            goto L61
        L5e:
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(r2)     // Catch: java.lang.Exception -> L64
        L61:
            int r8 = r8 + 1
            goto L40
        L64:
            r6 = move-exception
            java.lang.String r5 = "java/lang/Exception"
            java.lang.String r2 = "1"
            java.lang.String r1 = "c.aw.sto1.cle.cle1"
            java.lang.String r0 = "remchi1dirwblali"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r6, r1, r0, r5, r2)
            com.GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(r6)
        L73:
            r9.LJFF(r3)
            r0 = 1
            return r0
        L78:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "no need clean, get workspace:"
            r2.append(r0)
            if (r5 != 0) goto L8c
            java.lang.String r0 = "null"
        L85:
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r8
        L8c:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r5.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = " not exists"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L85
        */
        throw new UnsupportedOperationException("Method not decompiled: com.aweme.storage.clean.InternalCacheCleanModule.LIZJ():boolean");
    }

    public InternalCacheCleanModule(Context context) {
        super(context, "internal_cache", ".", "CACHE");
        this.LJFF = new ArrayList<String>() { // from class: com.aweme.storage.clean.InternalCacheCleanModule.1
            {
                add("cachev2");
                add("share");
                add("picture");
            }
        };
    }

    public InternalCacheCleanModule(Context context, int i) {
        super(context, "external_cache", ".", "CACHE");
        this.LJFF = new ArrayList<String>() { // from class: com.aweme.storage.clean.InternalCacheCleanModule.1
            {
                add("cachev2");
                add("share");
                add("picture");
            }
        };
    }
}
