package X;

import android.media.ExifInterface;
import com.GlobalProxyLancet;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import java.io.File;

/* renamed from: X.0LAt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C542880LAt {
    public static final String LIZ;

    public static int LIZ(ExifInterface exifInterface) {
        if (HeliosOptimize.shouldSkip(100022, exifInterface)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        Object[] objArr = {"Orientation", 1};
        if (HeliosOptimize.shouldSkip(100022, exifInterface, objArr)) {
            return exifInterface.getAttributeInt("Orientation", 1);
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;I)I");
        extraInfo.setHashTokenValue(-205062040);
        extraInfo.psm = 0;
        Result resultPreInvoke = heliosApiHook.preInvoke(100022, "android/media/ExifInterface", "getAttributeInt", exifInterface, objArr, "int", extraInfo);
        return resultPreInvoke.isIntercept() ? ((Integer) resultPreInvoke.getReturnValue()).intValue() : exifInterface.getAttributeInt("Orientation", 1);
    }

    static {
        StringBuilder sb = StringBuilderCache.get();
        StringBuilder sb2 = StringBuilderCache.get();
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(C442650HHg.LIZ()).getAbsolutePath());
        String str = File.separator;
        sb3.append(str);
        sb3.append("pixaloop");
        sb2.append(StringBuilderCache.release(sb3));
        sb2.append(str);
        sb2.append("resize_bitmap_tmp");
        String strRelease = StringBuilderCache.release(sb2);
        if (!new File(strRelease).exists()) {
            new File(strRelease).mkdirs();
        }
        sb.append(strRelease);
        sb.append(str);
        String strRelease2 = StringBuilderCache.release(sb);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(strRelease2);
        sb4.append("PixelLoopResize.bmp");
        StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append(strRelease2);
        sb5.append("PixelLoopResizeForLive.bmp");
        LIZ = StringBuilderCache.release(sb5);
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x009d  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x016e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LIZIZ(android.content.Context r20, final java.lang.String r21, java.lang.String r22, final kotlin.jvm.functions.Function1 r23) {
        /*
            Method dump skipped, instructions count: 438
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C542880LAt.LIZIZ(android.content.Context, java.lang.String, java.lang.String, kotlin.jvm.functions.Function1):void");
    }
}
