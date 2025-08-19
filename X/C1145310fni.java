package X;

import android.content.Context;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.utils.ResLoadUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.File;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0fni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1145310fni {
    public static boolean LIZ(Context context, String str, String str2, String str3) {
        if (!TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && context != null) {
            if (TextUtils.isEmpty(str)) {
                str = "gecko_offline_res_x";
            }
            try {
                File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context);
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append(File.separator);
                sb.append(str2);
                File file = new File(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir, StringBuilderCache.release(sb));
                if (file.exists()) {
                    File file2 = new File(file.getAbsolutePath(), str3);
                    if (file2.exists()) {
                        if (C1540780q5Z.LIZ(file2) != null) {
                            return true;
                        }
                        return false;
                    }
                    return false;
                }
                return false;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.sd.adinnovation.lok.preloadjs.PreloadUtils", "glatcha2ve", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
                return false;
            }
        }
        return false;
    }

    public static String LIZIZ(Context context, String str, String str2, String str3) {
        String strSubstring;
        if (str3 != null && !TextUtils.isEmpty(str2) && !TextUtils.isEmpty(str3) && context != null) {
            if (TextUtils.isEmpty(str)) {
                str = "gecko_offline_res_x";
            }
            if (StringsKt__StringsKt.indexOf$default((CharSequence) str3, "/", 0, false, 6, (Object) null) == 0) {
                strSubstring = str3.substring(1);
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String).substring(startIndex)");
            } else {
                strSubstring = str3;
            }
            if (StringsKt__StringsKt.lastIndexOf$default((CharSequence) str3, "/", 0, false, 6, (Object) null) == str3.length() - 1) {
                strSubstring = str3.substring(0, StringsKt__StringsKt.lastIndexOf$default((CharSequence) str3, "/", 0, false, 6, (Object) null));
                Intrinsics.checkNotNullExpressionValue(strSubstring, "this as java.lang.String…ing(startIndex, endIndex)");
            }
            return ResLoadUtils.getChannelPath(new File(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(context), str), str2, strSubstring);
        }
        return null;
    }
}
