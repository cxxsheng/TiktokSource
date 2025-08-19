package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.android.alog.Alog;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.lego.experiment.LandingPageClientInGroupValue;
import com.xiaomi.mipush.sdk.Constants;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;

/* renamed from: X.1Fo8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2322051Fo8 {
    public final Context LIZ;
    public int LIZIZ;
    public boolean LIZJ;
    public String LIZLLL;
    public String LJ;
    public String LJIIIIZZ;
    public String LJIIJJI;
    public boolean LJIJI;
    public int LJFF = 2097152;
    public int LJI = 20971520;
    public int LJII = 7;
    public int LJIIIZ = LandingPageClientInGroupValue.MICRO_GAME_IN_GROUP;
    public int LJIIJ = 196608;
    public int LJIIL = Alog.LJIIIIZZ;
    public int LJIILIIL = Alog.LJIIIZ;
    public int LJIILJJIL = Alog.LJIIJ;
    public int LJIILL = Alog.LJIIJJI;
    public int LJIILLIIL = Alog.LJIIL;
    public int LJIIZILJ = Alog.LJIILIIL;
    public String LJIJ = "b012e20c9aab1cb5257aca2069cb79a9339b3a2224f771c78d64972137936eaf0b2f7ebd8d46c2607e1d7fe7723d40b147b8ecfa8fe2eaeee05210c75822381a";

    public final Alog LIZ() {
        if (this.LIZLLL == null) {
            this.LIZLLL = "default";
        }
        ArrayList<String> arrayList = Alog.LJIILL;
        synchronized (arrayList) {
            Iterator<String> it = arrayList.iterator();
            do {
                String str = null;
                if (!it.hasNext()) {
                    Alog.LJIILL.add(this.LIZLLL);
                    if (this.LJ == null) {
                        File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(this.LIZ, null);
                        if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir != null) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir.getPath());
                            sb.append("/alog");
                            this.LJ = StringBuilderCache.release(sb);
                        } else {
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ));
                            sb2.append("/alog");
                            this.LJ = StringBuilderCache.release(sb2);
                        }
                    }
                    if (this.LJIIIIZZ == null) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(this.LIZ));
                        sb3.append("/alog");
                        this.LJIIIIZZ = StringBuilderCache.release(sb3);
                    }
                    if (this.LJIIJJI == null) {
                        Context context = this.LIZ;
                        try {
                            str = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_PackageManagerLancet_getPackageInfo(context.getPackageManager(), context.getPackageName(), 0).versionName;
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.alo.uti4", "getAppVersion", "java/lang/Exception", ProfileManager.VERSION);
                        }
                        if (TextUtils.isEmpty(str)) {
                            str = "unknown";
                        }
                        this.LJIIJJI = str;
                    }
                    int i = (this.LJIIIZ / 4096) * 4096;
                    this.LJIIIZ = i;
                    int i2 = (this.LJIIJ / 4096) * 4096;
                    this.LJIIJ = i2;
                    if (i < 4096) {
                        this.LJIIIZ = 4096;
                    }
                    int i3 = this.LJIIIZ;
                    if (i2 < i3 * 2) {
                        this.LJIIJ = i3 * 2;
                    }
                    return new Alog(this.LIZ, this.LIZIZ, this.LIZJ, this.LIZLLL, this.LJ, this.LJFF, this.LJI, this.LJII, this.LJIIIIZZ, this.LJIIIZ, this.LJIIJ, this.LJIIJJI, this.LJIIL, this.LJIILIIL, this.LJIILJJIL, this.LJIILL, this.LJIILLIIL, this.LJIIZILJ, this.LJIJ, this.LJIJI);
                }
            } while (!it.next().equals(this.LIZLLL));
            return null;
        }
    }

    public C2322051Fo8(Context context) {
        Context applicationContext = context.getApplicationContext();
        this.LIZ = applicationContext != null ? applicationContext : context;
    }

    public final void LIZIZ(String str) {
        if (!TextUtils.isEmpty(str)) {
            if (str.contains(Constants.ACCEPT_TIME_SEPARATOR_SERVER)) {
                str = str.replace(Constants.ACCEPT_TIME_SEPARATOR_SERVER, "");
            }
            if (str.contains("_")) {
                str = str.replace("_", "");
            }
            if (!TextUtils.isEmpty(str)) {
                this.LIZLLL = str;
            }
        }
    }
}
