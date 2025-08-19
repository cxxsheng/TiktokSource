package X;

import android.app.Activity;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import bytedance.io.BdFileSystem;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.openplatform.settings.OPShareFixConfig;
import com.ss.android.ugc.aweme.video.FileHelper;
import com.ss.android.ugc.tools.utils.FileAdapterUtils;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.Iterator;
import java.util.List;
import kotlin.io.CloseableKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0KwB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C537720KwB {
    public static final /* synthetic */ int LIZ = 0;

    public static Uri LIZJ(String uriString) {
        Intrinsics.checkNotNullParameter(uriString, "uriString");
        Uri uri = Uri.parse(uriString);
        Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
        return uri;
    }

    public static File LIZ(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (FileHelper.LJIILL() && FileHelper.LJIILLIIL() && !TextUtils.isEmpty("head")) {
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(activity);
            if (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir == null && (fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir(activity)) == null) {
                fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalFilesDir(activity, "");
            }
            File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getExternalCacheDir, "head");
            FileHelper.LIZLLL(file);
            return file;
        }
        return null;
    }

    @JvmStatic
    public static final Uri LIZIZ(String str) {
        if (FileAdapterUtils.LJIJJLI(str)) {
            Uri uri = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(uri, "parse(...)");
            return uri;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("file://");
        sb.append(str);
        Uri uri2 = Uri.parse(StringBuilderCache.release(sb));
        Intrinsics.checkNotNullExpressionValue(uri2, "parse(...)");
        return uri2;
    }

    public static Uri LIZLLL(String url) {
        List<String> listLIZIZ;
        Intrinsics.checkNotNullParameter(url, "url");
        Uri uri = Uri.parse(url);
        String strReplace$default = null;
        if (StringsKt__StringsJVMKt.startsWith$default(url, "http://", false, 2, null)) {
            SettingsManager settingsManager = SettingsManager.getInstance();
            OPShareFixConfig oPShareFixConfig = C537740KwD.LIZ;
            OPShareFixConfig oPShareFixConfig2 = (OPShareFixConfig) settingsManager.getValueSafely("openplatform_share_fix_config", OPShareFixConfig.class, oPShareFixConfig);
            if (oPShareFixConfig2 != null) {
                oPShareFixConfig = oPShareFixConfig2;
            }
            C537730KwC autoUpgradeHttpsConfig = oPShareFixConfig.getAutoUpgradeHttpsConfig();
            if (autoUpgradeHttpsConfig != null && autoUpgradeHttpsConfig.LIZ() == 1) {
                if (autoUpgradeHttpsConfig.LIZIZ() != null && (!r0.isEmpty()) && (listLIZIZ = autoUpgradeHttpsConfig.LIZIZ()) != null) {
                    Iterator<T> it = listLIZIZ.iterator();
                    while (it.hasNext()) {
                        if (StringsKt__StringsJVMKt.startsWith$default(url, (String) it.next(), false, 2, null)) {
                        }
                    }
                }
                StringBuilder sb = StringBuilderCache.get();
                sb.append("auto upgrade https, uri=");
                sb.append(url);
                C535900KtF.LJ("MediaUtils", StringBuilderCache.release(sb));
                Uri.Builder builderBuildUpon = Uri.parse(url).buildUpon();
                String scheme = uri.getScheme();
                if (scheme != null) {
                    strReplace$default = StringsKt__StringsJVMKt.replace$default(scheme, "http", "https", false, 4, (Object) null);
                }
                builderBuildUpon.scheme(strReplace$default).build();
                Uri uriBuild = builderBuildUpon.build();
                Intrinsics.checkNotNullExpressionValue(uriBuild, "build(...)");
                return uriBuild;
            }
        }
        Intrinsics.checkNotNull(uri);
        return uri;
    }

    public static boolean LJ(Context context, Uri uri) throws IOException {
        InputStream inputStream;
        InputStream inputStreamOpenInputStream;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(uri, "uri");
        try {
            Throwable th = null;
            if (Intrinsics.areEqual(MiPushMessage.KEY_CONTENT, uri.getScheme())) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("check file exist: start=");
                sb.append(jCurrentTimeMillis);
                C535900KtF.LIZ("MediaUtils", StringBuilderCache.release(sb));
                try {
                    inputStream = BdFileSystem.getInputStream(context, uri);
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.o.ut.med22", "isMediaFileExist", "java/lang/Exception", ProfileManager.VERSION);
                    C535900KtF.LIZJ("MediaUtils", "BdFileSystem.getInputStream ", e);
                    inputStream = null;
                }
                if (inputStream != null) {
                    inputStream.close();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    C535900KtF.LIZ("MediaUtils", "check file exist: BdFileSystem totalTime= " + (jCurrentTimeMillis2 - jCurrentTimeMillis) + " end=" + jCurrentTimeMillis2);
                    return true;
                }
                C535900KtF.LIZ("MediaUtils", "check file exist: BdFileSystem time=" + (System.currentTimeMillis() - jCurrentTimeMillis));
                ContentResolver contentResolver = context.getContentResolver();
                if (contentResolver != null && (inputStreamOpenInputStream = contentResolver.openInputStream(uri)) != null) {
                    try {
                        inputStreamOpenInputStream.close();
                        long jCurrentTimeMillis3 = System.currentTimeMillis();
                        C535900KtF.LIZ("MediaUtils", "check file exist: contentResolver totalTime= " + (jCurrentTimeMillis3 - jCurrentTimeMillis) + " end=" + jCurrentTimeMillis3);
                        CloseableKt.closeFinally(inputStreamOpenInputStream, null);
                        return true;
                    } finally {
                    }
                }
            }
            CloseableKt.closeFinally(new FileInputStream(uri.toString()), null);
            return true;
        } catch (FileNotFoundException e2) {
            CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.o.ut.med22", "isMediaFileExist", "java/io/FileNotFoundException", ProfileManager.VERSION);
            C535900KtF.LIZJ("MediaUtils", "check file exist: ", e2);
            return false;
        }
    }
}
