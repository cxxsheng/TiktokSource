package com.bytedance.android.ec.core.utils;

import X.C439030H3i;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.android.ec.core.monitor.ECExceptionMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.WeakHashMap;

/* loaded from: classes3.dex */
public final class ECScreenCaptureHelper {
    public static boolean LIZJ;
    public static final ECScreenCaptureHelper INSTANCE = new ECScreenCaptureHelper();
    public static final C439030H3i LIZ = new C439030H3i();
    public static final WeakHashMap<Context, OnECScreenCaptureListener> observers = new WeakHashMap<>();
    public static final String[] LIZIZ = {"screenshot", "screen_shot", "screen-shot", "screen shot", "screencapture", "screen_capture", "screen-capture", "screen capture", "screencap", "screen_cap", "screen-cap", "screen cap", "screenshots"};

    public final void registerScreenCaptureObserver(Context context) {
        boolean z;
        if (!LIZJ && context != null) {
            C439030H3i c439030H3i = LIZ;
            c439030H3i.LIZ = context;
            try {
                ContentResolver contentResolver = context.getApplicationContext().getContentResolver();
                Uri uri = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
                if (Build.VERSION.SDK_INT > 28) {
                    z = true;
                } else {
                    z = false;
                }
                LIZ(contentResolver, uri, z, c439030H3i);
                LIZJ = true;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.e.co.ut.ecs90", "regscrcapobs1", "java/lang/Exception", ProfileManager.VERSION);
                ECExceptionMonitor.ensureNotReachHere(e, "screen_capture_observer_error");
            }
        }
    }

    public final void unRegisterScreenCaptureObserver(Context context) {
        Context applicationContext;
        ContentResolver contentResolver;
        if (LIZJ) {
            LIZJ = false;
            C439030H3i c439030H3i = LIZ;
            c439030H3i.LIZ = null;
            if (context != null && (applicationContext = context.getApplicationContext()) != null && (contentResolver = applicationContext.getContentResolver()) != null) {
                if (!HeliosOptimize.shouldSkip(100601, contentResolver)) {
                    Object[] objArr = {c439030H3i};
                    if (!HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
                        HeliosApiHook heliosApiHook = new HeliosApiHook();
                        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
                        extraInfo.setHashTokenValue(1557600546);
                        extraInfo.psm = 0;
                        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                            return;
                        }
                    }
                }
                contentResolver.unregisterContentObserver(c439030H3i);
            }
        }
    }

    public static void LIZ(ContentResolver contentResolver, Uri uri, boolean z, C439030H3i c439030H3i) {
        if (c439030H3i != null) {
            CallbackContextCarrier.captureAndSet(c439030H3i);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c439030H3i};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(-334717539);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c439030H3i);
    }
}
