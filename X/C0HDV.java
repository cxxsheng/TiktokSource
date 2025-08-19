package X;

import O.O;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import androidx.core.content.ContextCompat;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.lang.ref.WeakReference;
import java.util.WeakHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0HDV, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDV {
    public static final C439010H3g LIZ = new C439010H3g();
    public static final WeakHashMap<Context, InterfaceC439020H3h> LIZIZ = new WeakHashMap<>();
    public static final String[] LIZJ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "snap", "截屏"};
    public static boolean LIZLLL;

    public static void LIZIZ(ContentResolver contentResolver, C439010H3g c439010H3g) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c439010H3g);
            return;
        }
        Object[] objArr = {c439010H3g};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c439010H3g);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(1639217649);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c439010H3g);
    }

    public static void LIZLLL(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZLLL) {
            LIZLLL = false;
            try {
                LIZIZ(context.getApplicationContext().getContentResolver(), LIZ);
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.ut.scr32", "unregscrcapobs1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ScreenShotHelper", O.C("unRegisterScreenCaptureObserver Error", e.getMessage()));
            }
        }
    }

    public static void LIZJ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (LIZLLL) {
            return;
        }
        int i = Build.VERSION.SDK_INT;
        boolean z = false;
        if ((i >= 33 && context.getApplicationInfo().targetSdkVersion >= 33 && ContextCompat.checkSelfPermission(context, "android.permission.READ_MEDIA_IMAGES") == 0) || ContextCompat.checkSelfPermission(context, "android.permission.READ_EXTERNAL_STORAGE") == 0) {
            C439010H3g c439010H3g = LIZ;
            c439010H3g.LIZ = new WeakReference<>(context);
            try {
                ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                if (i > 28) {
                    z = true;
                }
                LIZ(contentResolver, uri, z, c439010H3g);
                LIZLLL = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.bro1.ut.scr32", "regscrcapobs1", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("ScreenShotHelper", O.C("registerScreenCaptureObserver Error", e.getMessage()));
            }
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C439010H3g c439010H3g) {
        if (c439010H3g != null) {
            CallbackContextCarrier.captureAndSet(c439010H3g);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c439010H3g};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-253100436);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c439010H3g);
    }
}
