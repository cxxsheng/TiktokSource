package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.concurrent.atomic.AtomicBoolean;

/* renamed from: X.0q5X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1540760q5X {
    public final String LIZ;
    public final String LIZIZ;
    public final String LIZJ;
    public volatile File LIZLLL;
    public volatile Long LJ;
    public volatile C1540770q5Y LJFF;
    public final AtomicBoolean LJI = new AtomicBoolean(false);

    public final void finalize() throws Throwable {
        super.finalize();
        GeckoLogger.LIZ("channel loader finalize lock");
        try {
            LJFF();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.gec5.loa.ChannelVerLoader", "fin10", "java/lang/Throwable", ProfileManager.VERSION);
            GeckoLogger.LJII("finalize:", th);
        }
    }

    public final void LJFF() {
        if (this.LJFF != null) {
            this.LJFF.getClass();
        }
        AppSettingsManager.IGeckoAppSettings geckoAppSettings = AppSettingsManager.inst().getGeckoAppSettings();
        if (geckoAppSettings != null && geckoAppSettings.ignoreLock()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(this.LIZIZ);
            sb.append(File.separator);
            sb.append(this.LIZJ);
            C1557370qWK.LIZLLL(null, StringBuilderCache.release(sb));
            return;
        }
        if (this.LJI.compareAndSet(true, false)) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(this.LIZIZ);
            sb2.append(File.separator);
            sb2.append(this.LIZJ);
            String strRelease = StringBuilderCache.release(sb2);
            C1557400qWN.LIZLLL(strRelease);
            C1557370qWK.LIZLLL(null, strRelease);
        }
    }

    public final boolean LIZ(String str) {
        return LIZLLL(this.LIZJ, false).LIZ(LJ(this.LIZJ, str));
    }

    public final String LIZIZ(String str) {
        return LIZLLL(this.LIZJ, true).LIZJ(LJ(this.LIZJ, str));
    }

    public final synchronized File LIZJ(String str) {
        if (this.LIZLLL != null) {
            return this.LIZLLL;
        }
        if (this.LJ == null) {
            this.LJ = C1540780q5Z.LIZIZ(new File(this.LIZIZ, str));
        }
        if (this.LJ == null) {
            return null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LIZIZ);
        sb.append(File.separator);
        sb.append(this.LIZJ);
        String strRelease = StringBuilderCache.release(sb);
        AppSettingsManager.IGeckoAppSettings geckoAppSettings = AppSettingsManager.inst().getGeckoAppSettings();
        if (geckoAppSettings != null && geckoAppSettings.ignoreLock()) {
            this.LIZLLL = new File(strRelease, String.valueOf(this.LJ));
            return this.LIZLLL;
        }
        this.LJI.set(C1557400qWN.LIZJ(strRelease));
        if (!this.LJI.get()) {
            return null;
        }
        this.LIZLLL = new File(strRelease, String.valueOf(this.LJ));
        return this.LIZLLL;
    }

    public static String LJ(String str, String str2) {
        return str2.substring(str.length() + 1);
    }

    public final synchronized C1540770q5Y LIZLLL(String str, boolean z) {
        if (this.LJFF != null) {
            return this.LJFF;
        }
        File fileLIZJ = LIZJ(str);
        if (fileLIZJ == null) {
            if (z) {
                C1557500qWX c1557500qWX = C1557500qWX.LIZ;
                String str2 = this.LIZ;
                c1557500qWX.getClass();
                C1557500qWX.LIZIZ(null, str2, str, ProfileManager.VERSION);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("channel no exist，channel:");
            sb.append(str);
            throw new FileNotFoundException(StringBuilderCache.release(sb));
        }
        File file = new File(fileLIZJ, "res");
        if (file.exists() && file.isDirectory()) {
            this.LJFF = new C1540770q5Y(fileLIZJ);
            this.LJFF.LIZIZ = this.LIZ;
            this.LJFF.LIZJ = str;
            if (z) {
                String name = fileLIZJ.getName();
                C1557500qWX c1557500qWX2 = C1557500qWX.LIZ;
                String str3 = this.LIZ;
                Long lValueOf = Long.valueOf(Long.parseLong(name));
                c1557500qWX2.getClass();
                C1557500qWX.LIZIZ(lValueOf, str3, str, ProfileManager.VERSION);
            }
            return this.LJFF;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("can not find res, dir:");
        sb2.append(fileLIZJ.getAbsolutePath());
        throw new RuntimeException(StringBuilderCache.release(sb2));
    }

    public C1540760q5X(String str, String str2, String str3) {
        this.LIZ = str;
        this.LIZIZ = str2;
        this.LIZJ = str3;
    }
}
