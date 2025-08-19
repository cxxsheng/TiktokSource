package X;

import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.feed.cache.goldhouse.DataManagerV2;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13WR, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13WR {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(C13WP awemeWrapper) {
        Intrinsics.checkNotNullParameter(awemeWrapper, "awemeWrapper");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(awemeWrapper.LIZJ);
        sb.append('#');
        sb.append(awemeWrapper.LJ);
        sb.append('#');
        sb.append(awemeWrapper.LIZLLL);
        sb.append('#');
        sb.append(awemeWrapper.LJFF);
        sb.append('#');
        sb.append(awemeWrapper.LJI);
        String strRelease = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("cacheAwemeInfo,aid:");
        sb2.append(awemeWrapper.LIZIZ);
        sb2.append(", info:");
        sb2.append(strRelease);
        C13WO.LIZ(StringBuilderCache.release(sb2));
        ((Keva) DataManagerV2.LIZIZ.getValue()).storeString(awemeWrapper.LIZIZ, strRelease);
    }

    public static Aweme LIZIZ(File file) throws IOException {
        FileInputStream fileInputStream;
        boolean zCom_ss_android_ugc_aweme_lancet_FileLancet_delete;
        StringBuilder sb;
        try {
            fileInputStream = new FileInputStream(file);
            try {
                Aweme awemeDecode = Aweme.ADAPTER.decode(fileInputStream);
                if (awemeDecode != null) {
                    if (awemeDecode.getAid() != null) {
                        C13WS.LIZ(fileInputStream);
                        return awemeDecode;
                    }
                }
                C13WS.LIZ(fileInputStream);
                zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                sb = new StringBuilder("getAwemeFromFile file:");
            } catch (Throwable th) {
                th = th;
                try {
                    CatcherTrace.reportThrowable(th, "c.s.a.u.aw.f.ca.gol2.dat34", "gawffi", "java/lang/Throwable", ProfileManager.VERSION);
                    C13WO.LIZIZ("getAwemeFromFile exception:" + th.getMessage(), th);
                    C13WS.LIZ(fileInputStream);
                    zCom_ss_android_ugc_aweme_lancet_FileLancet_delete = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file);
                    sb = new StringBuilder("getAwemeFromFile file:");
                    sb.append(file.getName());
                    sb.append(" fail, delete it：");
                    sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
                    C13WO.LIZ(sb.toString());
                    return null;
                } catch (Throwable th2) {
                    C13WS.LIZ(fileInputStream);
                    C13WO.LIZ("getAwemeFromFile file:" + file.getName() + " fail, delete it：" + GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(file));
                    throw th2;
                }
            }
        } catch (Throwable th3) {
            th = th3;
            fileInputStream = null;
        }
        sb.append(file.getName());
        sb.append(" fail, delete it：");
        sb.append(zCom_ss_android_ugc_aweme_lancet_FileLancet_delete);
        C13WO.LIZ(sb.toString());
        return null;
    }
}
