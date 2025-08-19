package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;

/* renamed from: X.1CGB, reason: invalid class name */
/* loaded from: classes43.dex */
public abstract class C1CGB implements InterfaceC2221041Bpb {
    public final Context LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public File LJ;

    public abstract File LJ();

    @Override // X.InterfaceC2221041Bpb
    public final String getModule() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2221041Bpb
    public final File LIZIZ() {
        if (this.LJ == null) {
            File fileLJ = LJ();
            if (fileLJ == null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("can not get work space parent dir, path:");
                sb.append(this.LIZLLL);
                StringBuilderCache.release(sb);
                return null;
            }
            this.LJ = new File(fileLJ, this.LIZLLL);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("get work space path:");
            sb2.append(this.LJ.getAbsolutePath());
            StringBuilderCache.release(sb2);
        }
        return this.LJ;
    }

    @Override // X.InterfaceC2221041Bpb
    public boolean LIZJ() {
        String strRelease;
        File fileLIZIZ = LIZIZ();
        if (fileLIZIZ != null && fileLIZIZ.exists()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("clean ");
            sb.append(fileLIZIZ.getAbsolutePath());
            StringBuilderCache.release(sb);
            if (fileLIZIZ.isDirectory()) {
                C444090HMu.LIZIZ(fileLIZIZ);
                return true;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(fileLIZIZ);
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("no need clean, get workspace:");
        if (fileLIZIZ == null) {
            strRelease = "null";
        } else {
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(fileLIZIZ.getAbsolutePath());
            sb3.append(" not exists");
            strRelease = StringBuilderCache.release(sb3);
        }
        sb2.append(strRelease);
        StringBuilderCache.release(sb2);
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x004d  */
    @Override // X.InterfaceC2221041Bpb
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public long LIZ() {
        /*
            r8 = this;
            java.io.File r7 = r8.LIZIZ()
            r5 = 0
            if (r7 == 0) goto L75
            boolean r0 = r7.exists()
            if (r0 == 0) goto L75
            java.lang.String r1 = r7.getAbsolutePath()
            java.lang.String r0 = "offlineX"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L3e
            java.lang.String r1 = r7.getAbsolutePath()
            java.lang.String r0 = "luckycat_gecko_root_dir"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L3e
            java.lang.String r1 = r7.getAbsolutePath()
            java.lang.String r0 = "cjpayWebData"
            boolean r0 = r1.contains(r0)
            if (r0 != 0) goto L3e
            java.lang.String r1 = r7.getAbsolutePath()
            java.lang.String r0 = "webofflinex"
            boolean r0 = r1.contains(r0)
            if (r0 == 0) goto L4d
        L3e:
            java.lang.String r0 = r7.getAbsolutePath()
            long r3 = LIZLLL(r0)
            r0 = 1024(0x400, double:5.06E-321)
            long r3 = r3 * r0
            int r0 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r0 != 0) goto L55
        L4d:
            java.lang.String r0 = r7.getAbsolutePath()
            long r3 = X.C444090HMu.LIZ(r0)
        L55:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get workspace can delete size:"
            r2.append(r0)
            double r0 = LJI(r3)
            r2.append(r0)
            java.lang.String r0 = "MB,, path:"
            r2.append(r0)
            java.lang.String r0 = r7.getAbsolutePath()
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r3
        L75:
            java.lang.StringBuilder r2 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "get workspace can delete size:0, path:"
            r2.append(r0)
            if (r7 != 0) goto L89
            java.lang.String r0 = "null"
        L82:
            r2.append(r0)
            com.bytedance.memoryx.StringBuilderCache.release(r2)
            return r5
        L89:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = r7.getAbsolutePath()
            r1.append(r0)
            java.lang.String r0 = " not exists"
            r1.append(r0)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            goto L82
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1CGB.LIZ():long");
    }

    public static double LJI(long j) {
        return Math.round((j / 1048576.0d) * 100.0d) / 100.0d;
    }

    public final void LJFF(double d) {
        String str;
        if ("CACHE".equals(this.LIZJ)) {
            str = "clean_temp_file";
        } else if ("RESOURCE".equals(this.LIZJ)) {
            str = "clean_resource_file";
        } else {
            return;
        }
        if (str != null) {
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            eventMapBuilderNewBuilder.appendParam("clean_module", this.LIZIZ);
            eventMapBuilderNewBuilder.appendParam("clean_size", Double.valueOf(d));
            TrackerAttributionWrapper.mobClickHelperOnEventV3(str, eventMapBuilderNewBuilder.builder(), "com.aweme.storage.clean.BaseCleanModule", "com.aweme.storage.clean.BaseCleanModule", "reportCleanSize", "(D)V", "0");
        }
    }

    public static long LIZLLL(String str) throws IOException {
        long j = 0;
        if (TextUtils.isEmpty(str)) {
            return 0L;
        }
        BufferedReader bufferedReader = null;
        try {
            Runtime runtime = Runtime.getRuntime();
            StringBuilder sb = StringBuilderCache.get();
            sb.append("du -d 0 ");
            sb.append(str);
            BufferedReader bufferedReader2 = new BufferedReader(new InputStreamReader(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ExecLancet_exec(runtime, StringBuilderCache.release(sb)).getInputStream()));
            try {
                String line = bufferedReader2.readLine();
                if (line != null) {
                    String[] strArrSplit = line.split("\t");
                    if (strArrSplit.length == 2 && str.equals(strArrSplit[1])) {
                        j = Long.parseLong(strArrSplit[0]);
                    }
                }
                bufferedReader2.close();
                try {
                    bufferedReader2.close();
                    return j;
                } catch (IOException e) {
                    CatcherTrace.reportThrowable(e, "c.aw.sto1.cle.bas25", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                    return j;
                }
            } catch (Throwable th) {
                th = th;
                bufferedReader = bufferedReader2;
                try {
                    CatcherTrace.reportThrowable(th, "c.aw.sto1.cle.bas25", "gori1si", "java/lang/Throwable", ProfileManager.VERSION);
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            return j;
                        } catch (IOException e2) {
                            CatcherTrace.reportThrowable(e2, "c.aw.sto1.cle.bas25", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                            return j;
                        }
                    }
                    return j;
                } catch (Throwable th2) {
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                            throw th2;
                        } catch (IOException e3) {
                            CatcherTrace.reportThrowable(e3, "c.aw.sto1.cle.bas25", "gori1si", "java/io/IOException", ProfileManager.VERSION);
                            throw th2;
                        }
                    }
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
        }
    }

    public C1CGB(Context context, String str, String str2, String str3) {
        this.LIZ = context;
        this.LIZIZ = str;
        this.LIZLLL = str2;
        this.LIZJ = str3;
    }
}
