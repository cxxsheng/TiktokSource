package X;

import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.WeakHashMap;

/* renamed from: X.0HDW, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HDW {
    public static final C439040H3j LIZ = new C439040H3j();
    public static final WeakHashMap<Context, InterfaceC439060H3l> LIZIZ = new WeakHashMap<>();
    public static final String[] LIZJ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "screenshots"};
    public static boolean LIZLLL;

    public static void LIZIZ(Context context) {
        boolean z;
        if (!LIZLLL && context != null) {
            C439040H3j c439040H3j = LIZ;
            c439040H3j.LIZ = context;
            try {
                ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                if (Build.VERSION.SDK_INT > 28) {
                    z = true;
                } else {
                    z = false;
                }
                LIZ(contentResolver, uri, z, c439040H3j);
                LIZLLL = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.com2.sd.ass1.uti.ecs90", "regscrcapobs1", "java/lang/Exception", ProfileManager.VERSION);
                EnsureManager.ensureNotReachHere(e, "screen_capture_observer_error");
            }
        }
    }

    public static void LIZJ(Context context) {
        Context applicationContext;
        ContentResolver contentResolver;
        if (LIZLLL) {
            LIZLLL = false;
            C439040H3j c439040H3j = LIZ;
            c439040H3j.LIZ = null;
            if (context != null && (applicationContext = context.getApplicationContext()) != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
                    Object[] objArr = {c439040H3j};
                    if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                        extraInfo.setHashTokenValue(1538577239);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                contentResolver.unregisterContentObserver(c439040H3j);
            }
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C439040H3j c439040H3j) {
        if (c439040H3j != null) {
            CallbackContextCarrier.captureAndSet(c439040H3j);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c439040H3j};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-353740846);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c439040H3j);
    }
}
