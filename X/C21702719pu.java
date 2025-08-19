package X;

import com.GlobalProxyLancet;
import com.bytedance.lynx.webview.internal.TTWebContext;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.19pu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21702719pu {
    public static String LJFF() {
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(TTWebContext.getInstance().LIZ).getAbsolutePath();
    }

    public static String LIZ() {
        String strLJFF = LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(strLJFF);
        sb.append("/webview_bytedance/");
        return StringBuilderCache.release(sb);
    }

    public static String LIZIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ());
        sb.append(str);
        sb.append("_md5/");
        return StringBuilderCache.release(sb);
    }

    public static String LIZJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ(str));
        sb.append(str);
        sb.append("_compiled");
        return StringBuilderCache.release(sb);
    }

    public static String LIZLLL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ(str));
        sb.append("classes.dex");
        return StringBuilderCache.release(sb);
    }

    public static String LJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ(str));
        sb.append("feature.json");
        return StringBuilderCache.release(sb);
    }

    public static String LJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ(str));
        sb.append(str);
        return StringBuilderCache.release(sb);
    }

    public static String LJII(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZ());
        sb.append(str);
        sb.append(File.separator);
        String strRelease = StringBuilderCache.release(sb);
        new File(strRelease).mkdirs();
        return strRelease;
    }

    public static String LJIIIZ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ(str));
        sb.append("ttwebview_res.apk");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJ(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ(str));
        sb.append("libwebview.so");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIL(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LIZIZ(str));
        sb.append("libbytedanceweb.apk");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIJJI(String str) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(TTWebContext.getInstance().LIZ.getDir("dex", 0).getAbsolutePath());
        sb.append('/');
        sb.append(str);
        sb.append("_md5/");
        return StringBuilderCache.release(sb);
    }

    public static String LJIIIIZZ(String str, String str2) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(LJII(str));
        sb.append(str2.substring(0, 7));
        sb.append(File.separator);
        String strRelease = StringBuilderCache.release(sb);
        new File(strRelease).mkdirs();
        return strRelease;
    }
}
