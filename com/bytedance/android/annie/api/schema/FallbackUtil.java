package com.bytedance.android.annie.api.schema;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes.dex */
public final class FallbackUtil {
    public static final FallbackUtil INSTANCE = new FallbackUtil();

    @JvmStatic
    public static final boolean isHttpScheme(String scheme) {
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        return StringsKt__StringsJVMKt.startsWith$default(scheme, "http", false, 2, null);
    }

    @JvmStatic
    public static final String getHttpUrl(String scheme) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        if (!isHttpScheme(scheme)) {
            try {
                objCreateFailure = Uri.parse(scheme).getQueryParameter("url");
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ann.api.sc.fal3", "ghtur", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            String str = (String) objCreateFailure;
            if (str == null) {
                return "";
            }
            return str;
        }
        return scheme;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:26:0x006d A[Catch: all -> 0x010a, TryCatch #0 {all -> 0x010a, blocks: (B:6:0x0016, B:8:0x0030, B:10:0x0036, B:14:0x003f, B:20:0x004a, B:22:0x0050, B:23:0x0054, B:24:0x0067, B:26:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0086, B:33:0x008c, B:34:0x009a, B:35:0x00a2, B:37:0x00a8, B:39:0x00ba, B:41:0x00cb, B:45:0x00db, B:47:0x00ed, B:49:0x00f3, B:52:0x00fb), top: B:62:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008c A[Catch: all -> 0x010a, LOOP:1: B:31:0x0086->B:33:0x008c, LOOP_END, TryCatch #0 {all -> 0x010a, blocks: (B:6:0x0016, B:8:0x0030, B:10:0x0036, B:14:0x003f, B:20:0x004a, B:22:0x0050, B:23:0x0054, B:24:0x0067, B:26:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0086, B:33:0x008c, B:34:0x009a, B:35:0x00a2, B:37:0x00a8, B:39:0x00ba, B:41:0x00cb, B:45:0x00db, B:47:0x00ed, B:49:0x00f3, B:52:0x00fb), top: B:62:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a8 A[Catch: all -> 0x010a, TryCatch #0 {all -> 0x010a, blocks: (B:6:0x0016, B:8:0x0030, B:10:0x0036, B:14:0x003f, B:20:0x004a, B:22:0x0050, B:23:0x0054, B:24:0x0067, B:26:0x006d, B:28:0x007c, B:30:0x0082, B:31:0x0086, B:33:0x008c, B:34:0x009a, B:35:0x00a2, B:37:0x00a8, B:39:0x00ba, B:41:0x00cb, B:45:0x00db, B:47:0x00ed, B:49:0x00f3, B:52:0x00fb), top: B:62:0x0016 }] */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00f9  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.String appendParamsToUrlAndFallbackUrl(java.lang.String r10, java.util.Map<java.lang.String, java.lang.String> r11) {
        /*
            Method dump skipped, instructions count: 298
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.api.schema.FallbackUtil.appendParamsToUrlAndFallbackUrl(java.lang.String, java.util.Map):java.lang.String");
    }
}
