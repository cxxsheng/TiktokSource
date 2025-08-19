package com.bytedance.android.ecom.arch.slice.render.util;

import X.RunnableC359420DwH;
import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.content.res.Resources;
import android.os.Looper;
import android.util.DisplayMetrics;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class SlcOsUtils {
    public static final TransmitHandler LIZ;
    public static int LIZIZ;
    public static int LIZJ;
    public static int LIZLLL;
    public static final SlcOsUtils LJ = new SlcOsUtils();

    @JvmStatic
    public static final boolean LIZ() {
        return Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
    }

    static {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "SlcOsUtils_<clinit>_mainThreadHandler");
        LIZ = transmitHandler;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v0, types: [X.0DwH] */
    @JvmStatic
    public static final void postOnUIThread(Function0<Unit> function0) {
        TransmitHandler transmitHandler = LIZ;
        if (function0 != null) {
            function0 = new RunnableC359420DwH(function0);
        }
        transmitHandler.post((Runnable) function0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [X.0DwH] */
    @JvmStatic
    public static final void executeOnUIThread(Function0<Unit> function0) {
        if (LIZ()) {
            function0.invoke();
            return;
        }
        TransmitHandler transmitHandler = LIZ;
        if (function0 != null) {
            function0 = new RunnableC359420DwH(function0);
        }
        transmitHandler.post((Runnable) function0);
    }

    @JvmStatic
    public static final Activity getActivity(Context context) {
        while (context instanceof ContextWrapper) {
            if (context instanceof Activity) {
                return (Activity) context;
            }
            context = ((ContextWrapper) context).getBaseContext();
        }
        return null;
    }

    @JvmStatic
    public static final int getStatusBarHeight(Context context) throws Resources.NotFoundException {
        int i = LIZIZ;
        if (i > 0) {
            return i;
        }
        int dimensionPixelSize = 0;
        if (context == null) {
            return 0;
        }
        Resources resources = context.getResources();
        int iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier(resources, "status_bar_height", "dimen", "android");
        if (iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier > 0) {
            dimensionPixelSize = resources.getDimensionPixelSize(iCom_ss_android_ugc_aweme_lancet_ResourcesLancet_getIdentifier);
        }
        LIZIZ = dimensionPixelSize;
        return dimensionPixelSize;
    }

    @JvmStatic
    public static final int getScreenHeight(Context context) {
        int i = LIZLLL;
        if (i > 0) {
            return i;
        }
        LJ.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.heightPixels;
        int i3 = displayMetrics.widthPixels;
        if (i2 > i3) {
            LIZLLL = i2;
            LIZJ = i3;
        } else {
            LIZLLL = i3;
            LIZJ = i2;
        }
        int i4 = LIZLLL;
        if (i4 <= 0) {
            return 0;
        }
        return i4;
    }

    @JvmStatic
    public static final int getScreenWidth(Context context) {
        int i = LIZJ;
        if (i > 0) {
            return i;
        }
        LJ.getClass();
        DisplayMetrics displayMetrics = context.getResources().getDisplayMetrics();
        int i2 = displayMetrics.heightPixels;
        int i3 = displayMetrics.widthPixels;
        if (i2 > i3) {
            LIZLLL = i2;
            LIZJ = i3;
        } else {
            LIZLLL = i3;
            LIZJ = i2;
        }
        int i4 = LIZJ;
        if (i4 <= 0) {
            return 0;
        }
        return i4;
    }
}
