package X;

import android.app.Application;
import android.content.ContentResolver;
import android.database.ContentObserver;
import android.net.Uri;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;

/* renamed from: X.0HEB, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HEB {
    public static final String[] LJFF = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "截屏"};
    public static final String[] LJI = {"tmp.png"};
    public static final String[] LJII = {"_data", "datetaken"};
    public volatile boolean LIZ;
    public C0HEA LIZIZ;
    public C0HEA LIZJ;
    public final C0HEG LIZLLL;
    public final Application LJ = ((BdpContextService) BdpManager.getInst().getService(BdpContextService.class)).getHostApplication();

    public static void LIZIZ(ContentResolver contentResolver, ContentObserver contentObserver) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        Object[] objArr = {contentObserver};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(contentObserver);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1677991807);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(contentObserver);
    }

    public C0HEB(C0HEE c0hee) {
        this.LIZLLL = c0hee;
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, ContentObserver contentObserver) {
        if (contentObserver != null) {
            CallbackContextCarrier.captureAndSet(contentObserver);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), contentObserver};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-794899441);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, contentObserver);
    }
}
