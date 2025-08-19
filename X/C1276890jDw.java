package X;

import O.O;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager;
import com.GlobalProxyLancet;
import com.bytedance.android.sniper.NativeResourceHandler;
import com.bytedance.android.sniper.VerifyBitmapException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import java.io.File;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jDw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1276890jDw implements InterfaceC2319991Fko {
    public static final long[] LJI;
    public boolean LIZ;
    public C1276900jDx LIZIZ;
    public NativeResourceHandler LIZJ = new NativeResourceHandler();
    public boolean LIZLLL;
    public String LJ;
    public int LJFF;

    static {
        long[] jArr = new long[8];
        int i = 0;
        do {
            jArr[i] = 4294967295L;
            i++;
        } while (i < 8);
        LJI = jArr;
    }

    public final String LIZJ() {
        C1276900jDx c1276900jDx = this.LIZIZ;
        if (c1276900jDx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        c1276900jDx.getClass();
        String str = this.LJ;
        if (str != null) {
            return str;
        }
        if (this.LJFF > 5) {
            return null;
        }
        try {
            this.LJ = LIZLLL();
            if (!new File(this.LJ).exists()) {
                return null;
            }
            return this.LJ;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.sniper.Sniper", "getWorkDir$sniper_runtime_release", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            this.LJ = null;
            this.LJFF++;
            return null;
        }
    }

    public final String LIZLLL() {
        C1276900jDx c1276900jDx = this.LIZIZ;
        if (c1276900jDx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        ApplicationInfo applicationInfo = c1276900jDx.LJI.getApplicationInfo();
        C1276900jDx c1276900jDx2 = this.LIZIZ;
        if (c1276900jDx2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        if (c1276900jDx2.LJFF != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(applicationInfo.dataDir);
            sb.append("/sniper/");
            C1276900jDx c1276900jDx3 = this.LIZIZ;
            if (c1276900jDx3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            sb.append(c1276900jDx3.LJFF);
            String strRelease = StringBuilderCache.release(sb);
            new File(strRelease).mkdirs();
            return strRelease;
        }
        C1276900jDx c1276900jDx4 = this.LIZIZ;
        if (c1276900jDx4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        PackageManager packageManager = c1276900jDx4.LJI.getPackageManager();
        C1276900jDx c1276900jDx5 = this.LIZIZ;
        if (c1276900jDx5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        String str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(packageManager, c1276900jDx5.LJI.getPackageName(), 0).versionName;
        long length = new File(applicationInfo.sourceDir).length();
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(applicationInfo.dataDir);
        sb2.append("/sniper/");
        sb2.append(str);
        sb2.append('-');
        sb2.append(length);
        String strRelease2 = StringBuilderCache.release(sb2);
        new File(strRelease2).mkdirs();
        return strRelease2;
    }

    @Override // X.InterfaceC2319991Fko
    public final void LIZ(int i) {
        long[] jArr;
        if (!this.LIZ || (i & EnvExperiment.NORMAL_THREAD_COUNT_MASK) != 2130706432) {
            return;
        }
        int i2 = (16711680 & i) >>> 16;
        int i3 = i2 >>> 5;
        int i4 = i2 & 31;
        C1276900jDx c1276900jDx = this.LIZIZ;
        if (c1276900jDx == null) {
            Intrinsics.throwUninitializedPropertyAccessException("config");
        }
        if (c1276900jDx.LIZIZ) {
            jArr = LJI;
        } else {
            jArr = c1276900jDx.LIZ;
        }
        if ((jArr[i3] & (1 << i4)) != 0) {
            this.LIZJ.LIZ(i);
        }
    }

    public final File LIZIZ(boolean z) throws IOException {
        File file;
        String str;
        String strLIZJ = LIZJ();
        if (strLIZJ != null) {
            new StringBuilder();
            if (z) {
                str = ".late";
            } else {
                str = ".early";
            }
            file = new File(O.C(strLIZJ, "/upload", str, ".dat"));
            try {
                file.createNewFile();
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sniper.Sniper", "obtainUploadFile", "java/lang/Exception", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            }
        } else {
            file = null;
        }
        if (file == null) {
            return null;
        }
        try {
            C1276900jDx c1276900jDx = this.LIZIZ;
            if (c1276900jDx == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            c1276900jDx.LIZJ.LIZ(file);
            C1276900jDx c1276900jDx2 = this.LIZIZ;
            if (c1276900jDx2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            if (C1276960jE3.LIZ(z, new C1276950jE2(c1276900jDx2.LIZJ), LIZJ(), this.LIZJ instanceof NativeResourceHandler)) {
                return file;
            }
            throw new VerifyBitmapException("Assemble bitmap fail");
        } finally {
            C1276900jDx c1276900jDx3 = this.LIZIZ;
            if (c1276900jDx3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("config");
            }
            c1276900jDx3.LIZJ.end();
        }
    }
}
