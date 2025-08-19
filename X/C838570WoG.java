package X;

import android.content.Context;
import android.graphics.Typeface;
import android.util.Base64;
import android.util.Pair;
import androidx.collection.RenamedLruCache;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.evil.view.css.FontManager$loadTypeface$1;
import com.bytedance.ies.ugc.aweme.script.core.log.LogMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import java.security.NoSuchAlgorithmException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0WoG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C838570WoG {
    public static final C838570WoG LIZIZ = new C838570WoG();
    public static final RenamedLruCache<String, Typeface> LIZ = new RenamedLruCache<>(10);

    public static Typeface LIZIZ(String str, File file, LogMonitor logMonitor) {
        try {
            Typeface typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = GlobalProxyLancet.com_bytedance_sysoptimizer_TypeFaceLancet_createFromFile(file);
            if (typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile == null) {
                typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile = Typeface.defaultFromStyle(0);
            }
            Intrinsics.checkNotNullExpressionValue(typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile, "Typeface.createFromFile(…romStyle(Typeface.NORMAL)");
            return typefaceCom_bytedance_sysoptimizer_TypeFaceLancet_createFromFile;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.evi.v.css.FontManager", "safeCreateTypefaceFromFile", "java/lang/Throwable", ProfileManager.VERSION);
            if (logMonitor != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("字体资源[");
                sb.append(str);
                sb.append("]IO读取失败");
                logMonitor.logLoadWarn(-511, StringBuilderCache.release(sb), new Pair<>("name", str));
            }
            Typeface typefaceDefaultFromStyle = Typeface.defaultFromStyle(0);
            Intrinsics.checkNotNullExpressionValue(typefaceDefaultFromStyle, "Typeface.defaultFromStyle(Typeface.NORMAL)");
            return typefaceDefaultFromStyle;
        }
    }

    public static void LIZ(Context context, String uri, LogMonitor logMonitor, C838580WoH listener) throws NoSuchAlgorithmException {
        Typeface typefaceLIZIZ;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(listener, "listener");
        RenamedLruCache<String, Typeface> renamedLruCache = LIZ;
        Typeface typeface = renamedLruCache.get(uri);
        if (typeface != null) {
            listener.LIZ(typeface);
            return;
        }
        File file = new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), "tempo_font_base_dir");
        if (!file.exists()) {
            file.mkdirs();
        }
        String strLIZ = C0HG3.LIZ(uri);
        if (strLIZ == null) {
            byte[] bytes = uri.getBytes(Charsets.UTF_8);
            Intrinsics.checkNotNullExpressionValue(bytes, "(this as java.lang.String).getBytes(charset)");
            strLIZ = Base64.encodeToString(bytes, 0);
        }
        File file2 = new File(file, strLIZ);
        if (file2.exists()) {
            synchronized (LIZIZ) {
                typefaceLIZIZ = LIZIZ(uri, file2, logMonitor);
            }
            renamedLruCache.put(uri, typefaceLIZIZ);
            listener.LIZ(typefaceLIZIZ);
            return;
        }
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new FontManager$loadTypeface$1(uri, file2, logMonitor, listener, null), 2, null);
    }
}
