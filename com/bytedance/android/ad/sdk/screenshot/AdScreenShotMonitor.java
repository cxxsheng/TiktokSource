package com.bytedance.android.ad.sdk.screenshot;

import X.C0HDQ;
import X.C0HDR;
import X.C0HDU;
import android.content.ContentResolver;
import android.content.Context;
import android.net.Uri;
import android.os.Build;
import android.provider.MediaStore;
import com.bytedance.android.ad.sdk.api.IAppContextDepend;
import com.bytedance.android.ad.sdk.spi.BDASdkServiceManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.ALambdaS894S0100000_10;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes3.dex */
public final class AdScreenShotMonitor {
    public static final C0HDR LIZ;
    public static final C0HDR LIZIZ;
    public static final AtomicBoolean LIZJ;
    public static final CopyOnWriteArrayList<C0HDQ> LIZLLL;

    public static void LIZJ(ContentResolver contentResolver, C0HDR c0hdr) {
        if (HeliosOptimize.shouldSkip(100601, contentResolver)) {
            contentResolver.unregisterContentObserver(c0hdr);
            return;
        }
        Object[] objArr = {c0hdr};
        if (HeliosOptimize.shouldSkip(100601, contentResolver, objArr)) {
            contentResolver.unregisterContentObserver(c0hdr);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/database/ContentObserver;)V");
        extraInfo.setHashTokenValue(-1160882433);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100601, "android/content/ContentResolver", "unregisterContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        contentResolver.unregisterContentObserver(c0hdr);
    }

    public static Context LIZLLL() {
        IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
        if (iAppContextDepend == null) {
            return null;
        }
        return iAppContextDepend.getApplicationContext();
    }

    static {
        Uri INTERNAL_CONTENT_URI = MediaStore.Images.Media.INTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(INTERNAL_CONTENT_URI, "INTERNAL_CONTENT_URI");
        LIZ = new C0HDR(INTERNAL_CONTENT_URI);
        Uri EXTERNAL_CONTENT_URI = MediaStore.Images.Media.EXTERNAL_CONTENT_URI;
        Intrinsics.checkNotNullExpressionValue(EXTERNAL_CONTENT_URI, "EXTERNAL_CONTENT_URI");
        LIZIZ = new C0HDR(EXTERNAL_CONTENT_URI);
        LIZJ = new AtomicBoolean(false);
        LIZLLL = new CopyOnWriteArrayList<>();
    }

    public static void LIZ(C0HDU listener) {
        C0HDU c0hdu;
        boolean z;
        Object objCreateFailure;
        ContentResolver contentResolver;
        ContentResolver contentResolver2;
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!LIZJ.get()) {
            if (Build.VERSION.SDK_INT > 28) {
                z = true;
            } else {
                z = false;
            }
            try {
                Context contextLIZLLL = LIZLLL();
                if (contextLIZLLL != null && (contentResolver2 = contextLIZLLL.getContentResolver()) != null) {
                    LIZIZ(contentResolver2, MediaStore.Images.Media.INTERNAL_CONTENT_URI, z, LIZ);
                }
                Context contextLIZLLL2 = LIZLLL();
                if (contextLIZLLL2 != null && (contentResolver = contextLIZLLL2.getContentResolver()) != null) {
                    LIZIZ(contentResolver, MediaStore.Images.Media.EXTERNAL_CONTENT_URI, z, LIZIZ);
                    objCreateFailure = Unit.INSTANCE;
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.scr.AdScreenShotMonitor", "registerContentObserver", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            LIZJ.set(true);
        }
        Iterator<C0HDQ> it = LIZLLL.iterator();
        while (it.hasNext()) {
            C0HDQ next = it.next();
            if (next != null) {
                c0hdu = next.LIZ.get();
            } else {
                c0hdu = null;
            }
            if (Intrinsics.areEqual(c0hdu, listener)) {
                return;
            }
        }
        LIZLLL.add(new C0HDQ(listener));
    }

    public static void LJ(C0HDU listener) {
        Context applicationContext;
        Intrinsics.checkNotNullParameter(listener, "listener");
        CopyOnWriteArrayList<C0HDQ> copyOnWriteArrayList = LIZLLL;
        ALambdaS894S0100000_10 aLambdaS894S0100000_10 = new ALambdaS894S0100000_10(listener, 1);
        Intrinsics.checkNotNullParameter(copyOnWriteArrayList, "<this>");
        Iterator<C0HDQ> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "this.iterator()");
        while (it.hasNext()) {
            C0HDQ next = it.next();
            if (((Boolean) aLambdaS894S0100000_10.invoke(next)).booleanValue()) {
                copyOnWriteArrayList.remove(next);
            }
        }
        if (LIZLLL.size() == 0 && LIZJ.get()) {
            Object objCreateFailure = null;
            IAppContextDepend iAppContextDepend = (IAppContextDepend) BDASdkServiceManager.Companion.getService(IAppContextDepend.class, null);
            if (iAppContextDepend != null) {
                applicationContext = iAppContextDepend.getApplicationContext();
            } else {
                applicationContext = null;
            }
            if (applicationContext != null) {
                try {
                    ContentResolver contentResolver = applicationContext.getContentResolver();
                    if (contentResolver != null) {
                        LIZJ(contentResolver, LIZ);
                    }
                    ContentResolver contentResolver2 = applicationContext.getContentResolver();
                    if (contentResolver2 != null) {
                        LIZJ(contentResolver2, LIZIZ);
                        objCreateFailure = Unit.INSTANCE;
                    }
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.a.ad.sd.scr.AdScreenShotMonitor", "unRegisterContentObserver", "java/lang/Throwable", ProfileManager.VERSION);
                    objCreateFailure = ResultKt.createFailure(th);
                    Result.m1866constructorimpl(objCreateFailure);
                }
            }
            Result.m1866constructorimpl(objCreateFailure);
            Result.m1869exceptionOrNullimpl(objCreateFailure);
            LIZJ.set(false);
        }
    }

    public static void LIZIZ(ContentResolver contentResolver, Uri uri, boolean z, C0HDR c0hdr) {
        if (c0hdr != null) {
            CallbackContextCarrier.captureAndSet(c0hdr);
        }
        if (!HeliosOptimize.shouldSkip(100600, contentResolver)) {
            Object[] objArr = {uri, Boolean.valueOf(z), c0hdr};
            if (!HeliosOptimize.shouldSkip(100600, contentResolver, objArr)) {
                HeliosApiHook heliosApiHook = new HeliosApiHook();
                ExtraInfo extraInfo = new ExtraInfo(false, "(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V");
                extraInfo.setHashTokenValue(150373049);
                extraInfo.psm = 0;
                if (heliosApiHook.preInvoke(100600, "android/content/ContentResolver", "registerContentObserver", contentResolver, objArr, "void", extraInfo).isIntercept()) {
                    return;
                }
            }
        }
        contentResolver.registerContentObserver(uri, z, c0hdr);
    }
}
