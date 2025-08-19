package X;

import android.content.Context;
import android.util.Log;
import com.GlobalProxyLancet;
import com.bytedance.caijing.sdk.infra.base.api.alog.ALogService;
import com.bytedance.caijing.sdk.infra.base.core.support.CJResult;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.cjpay.helper.CJHelper;
import java.io.File;
import java.nio.charset.Charset;
import kotlin.io.FilesKt__FileReadWriteKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.0wH2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1778530wH2 {
    public static CJResult LIZ(String fdir) {
        Intrinsics.checkNotNullParameter(fdir, "fdir");
        try {
            if (!StringsKt__StringsJVMKt.endsWith$default(fdir, "/", false, 2, null)) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(fdir);
                sb.append('/');
                fdir = StringBuilderCache.release(sb);
            }
            File file = new File(fdir);
            file.setReadable(true);
            file.setWritable(true);
            file.setExecutable(true, true);
            return new CJResult(1, "", "");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.cjp.h.cjh1", "chm", "java/lang/Exception", ProfileManager.VERSION);
            ALogService aLogServiceLIZJ = CJHelper.LIZJ();
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("chmod fail:");
            sb2.append(e);
            aLogServiceLIZJ.e("CJHostFileHelper", StringBuilderCache.release(sb2));
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("changePermFail:");
            sb3.append(e);
            return new CJResult(-1, StringBuilderCache.release(sb3), "");
        }
    }

    public static CJResult LIZIZ(Context context, String fdir) {
        CJResult cJResult;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fdir, "fdir");
        if (!StringsKt__StringsJVMKt.endsWith$default(fdir, "/", false, 2, null)) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(fdir);
            sb.append('/');
            fdir = StringBuilderCache.release(sb);
        }
        try {
            File file = new File(fdir);
            if (!file.exists()) {
                file.mkdirs();
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(fdir);
            sb2.append("t99.txt");
            File file2 = new File(StringBuilderCache.release(sb2));
            Charset charset = Charsets.UTF_8;
            byte[] bytes = "123@456".getBytes(charset);
            Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
            FilesKt__FileReadWriteKt.writeBytes(file2, bytes);
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append(fdir);
            sb3.append("t99.txt");
            String str = new String(FilesKt__FileReadWriteKt.readBytes(new File(StringBuilderCache.release(sb3))), charset);
            if (Intrinsics.areEqual("123@456", str)) {
                cJResult = new CJResult(1, "", str);
            } else {
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("data not same:");
                sb4.append(str);
                sb4.append(',');
                sb4.append("123@456");
                String strRelease = StringBuilderCache.release(sb4);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(str);
                sb5.append(',');
                sb5.append("123@456");
                cJResult = new CJResult(-1, strRelease, StringBuilderCache.release(sb5));
            }
            try {
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(fdir);
                sb6.append("t99.txt");
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(StringBuilderCache.release(sb6)));
                return cJResult;
            } catch (Throwable th) {
                return cJResult;
            }
        } catch (Throwable th2) {
            try {
                CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.cjp.h.cjh1", "tesfirw", "java/lang/Throwable", ProfileManager.VERSION);
                CJHelper.LIZJ().e("CJHostFileHelper", Log.getStackTraceString(th2));
                StringBuilder sb7 = StringBuilderCache.get();
                sb7.append("exception:");
                sb7.append(th2);
                CJResult cJResult2 = new CJResult(-1, StringBuilderCache.release(sb7), "");
                try {
                    StringBuilder sb8 = StringBuilderCache.get();
                    sb8.append(fdir);
                    sb8.append("t99.txt");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(StringBuilderCache.release(sb8)));
                    return cJResult2;
                } catch (Throwable th3) {
                    return cJResult2;
                }
            } catch (Throwable th4) {
                try {
                    StringBuilder sb9 = StringBuilderCache.get();
                    sb9.append(fdir);
                    sb9.append("t99.txt");
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_FileLancet_delete(new File(StringBuilderCache.release(sb9)));
                    throw th4;
                } finally {
                    CatcherTrace.reportThrowable(th3, "c.s.a.u.aw.cjp.h.cjh1", "tesfirw", "java/lang/Throwable", ProfileManager.VERSION);
                }
            }
        }
    }
}
