package X;

import android.app.Application;
import android.content.ContentResolver;
import android.net.Uri;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* renamed from: X.0HEP, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HEP {
    public static final String[] LJFF = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏"};
    public static final String[] LJI = {"tmp.png"};
    public static final String[] LJII = {"_data", "datetaken"};
    public volatile boolean LIZ;
    public C0HEO LIZIZ;
    public C0HEO LIZJ;
    public final C0HEQ LIZLLL;
    public final Application LJ = C1223300hpV.LIZ();

    public static void LIZIZ(ContentResolver contentResolver, C0HEO c0heo) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c0heo);
            return;
        }
        Object[] objArr = {c0heo};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c0heo);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(300642265);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c0heo);
    }

    public C0HEP(C0HES c0hes) {
        this.LIZLLL = c0hes;
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C0HEO c0heo) {
        if (c0heo != null) {
            CallbackContextCarrier.captureAndSet(c0heo);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c0heo};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(1183734631);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c0heo);
    }
}
