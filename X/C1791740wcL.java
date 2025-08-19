package X;

import android.content.Context;
import android.content.pm.PackageInfo;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Base64;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.helios.statichook.api.Result;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wcL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1791740wcL {
    public final Context LIZ;
    public final List<String> LIZIZ;
    public final int LIZJ;
    public int LIZLLL;

    public static long LIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101325, packageInfo)) {
            return packageInfo.firstInstallTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101325, packageInfo, objArr)) {
            return packageInfo.firstInstallTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-100961176);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.firstInstallTime;
        heliosApiHook.postInvoke(101325, "android/content/pm/PackageInfo", "firstInstallTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static long LIZIZ(PackageInfo packageInfo) {
        if (HeliosOptimize.shouldSkip(101326, packageInfo)) {
            return packageInfo.lastUpdateTime;
        }
        Object[] objArr = new Object[0];
        if (HeliosOptimize.shouldSkip(101326, packageInfo, objArr)) {
            return packageInfo.lastUpdateTime;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "J");
        extraInfo.setHashTokenValue(-100961176);
        extraInfo.psm = 1;
        Result resultPreInvoke = heliosApiHook.preInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, "long", extraInfo);
        if (resultPreInvoke.isIntercept()) {
            heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, resultPreInvoke.getReturnValue(), extraInfo, false);
            return ((Long) resultPreInvoke.getReturnValue()).longValue();
        }
        long j = packageInfo.lastUpdateTime;
        heliosApiHook.postInvoke(101326, "android/content/pm/PackageInfo", "lastUpdateTime", packageInfo, objArr, Long.valueOf(j), extraInfo, true);
        return j;
    }

    public static String LIZJ(Drawable drawable) {
        if (drawable == null) {
            return null;
        }
        try {
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap);
            drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
            drawable.draw(canvas);
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap.compress(Bitmap.CompressFormat.PNG, 20, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Intrinsics.checkNotNullExpressionValue(byteArray, "toByteArray(...)");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("data:image/png;base64,");
            sb.append(Base64.encodeToString(byteArray, 2));
            return StringBuilderCache.release(sb);
        } catch (IOException e) {
            CatcherTrace.reportThrowable(e, "c.b.a.g.hyb.js.get10", "dra1tbas2", "java/io/IOException", ProfileManager.VERSION);
            return null;
        }
    }

    public C1791740wcL(Context context, List<String> packages, int i) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(packages, "packages");
        this.LIZ = context;
        this.LIZIZ = packages;
        this.LIZJ = i;
    }
}
