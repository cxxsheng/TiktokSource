package androidx.core.app;

import X.C0WB0;
import X.C0WFQ;
import X.C0WFR;
import X.C1E8P;
import X.C1E8Q;
import X.C1E8R;
import X.C1E8S;
import X.C1E8T;
import X.C2232991CLe;
import X.C443310HJu;
import X.C449930Hds;
import X.C452090HhM;
import X.C453500Hjd;
import X.InterfaceC20307714Rk;
import X.SharedElementCallbackC1804730wxI;
import Y.ARunnableS385S0100000_49;
import android.app.Activity;
import android.app.Application;
import android.content.Intent;
import android.content.IntentSender;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.DragEvent;
import android.view.View;
import androidx.core.content.ContextCompat;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.reflect.Method;
import java.util.Arrays;
import java.util.HashSet;

/* loaded from: classes46.dex */
public class ActivityCompat extends ContextCompat {
    public static InterfaceC20307714Rk sDelegate;

    /* loaded from: classes30.dex */
    public interface OnRequestPermissionsResultCallback {
        void onRequestPermissionsResult(int i, String[] strArr, int[] iArr);
    }

    public interface RequestPermissionsRequestCodeValidator {
        void validateRequestPermissionsRequestCode(int i);
    }

    public static InterfaceC20307714Rk getPermissionCompatDelegate() {
        return null;
    }

    public static void setPermissionCompatDelegate(InterfaceC20307714Rk interfaceC20307714Rk) {
    }

    public static void finishAffinity(Activity activity) {
        C1E8P.LIZ(activity);
    }

    public static void finishAfterTransition(Activity activity) {
        C1E8Q.LIZ(activity);
    }

    public static void postponeEnterTransition(Activity activity) {
        C1E8Q.LIZIZ(activity);
    }

    public static void startPostponedEnterTransition(Activity activity) {
        C1E8Q.LJ(activity);
    }

    public static Uri getReferrer(Activity activity) {
        return C1E8S.LIZ(activity);
    }

    public static boolean invalidateOptionsMenu(Activity activity) {
        activity.invalidateOptionsMenu();
        return true;
    }

    public static void recreate(Activity activity) {
        if (Build.VERSION.SDK_INT >= 28) {
            activity.recreate();
            return;
        }
        TransmitHandler transmitHandler = new TransmitHandler(activity.getMainLooper());
        QmiHandler.setName2(transmitHandler, "ActivityCompat_recreate_handler");
        transmitHandler.post(new ARunnableS385S0100000_49(activity, 1));
    }

    public static boolean isLaunchedFromBubble(Activity activity) {
        int i = Build.VERSION.SDK_INT;
        if (i >= 31) {
            return C452090HhM.LIZ(activity);
        }
        if (i == 30) {
            if (C2232991CLe.LIZ(activity) != null && C2232991CLe.LIZ(activity).getDisplayId() != 0) {
                return true;
            }
            return false;
        }
        if (i == 29 && activity.getWindowManager().getDefaultDisplay() != null && activity.getWindowManager().getDefaultDisplay().getDisplayId() != 0) {
            return true;
        }
        return false;
    }

    public static void lambda$recreate$0(Activity activity) {
        Object obj;
        if (!activity.isFinishing()) {
            int i = Build.VERSION.SDK_INT;
            if (i >= 28) {
                Class<?> cls = C0WFQ.LIZ;
                activity.recreate();
                return;
            }
            Class<?> cls2 = C0WFQ.LIZ;
            if (((i != 26 && i != 27) || C0WFQ.LJFF != null) && (C0WFQ.LJ != null || C0WFQ.LIZLLL != null)) {
                try {
                    final Object obj2 = C0WFQ.LIZJ.get(activity);
                    if (obj2 != null && (obj = C0WFQ.LIZIZ.get(activity)) != null) {
                        final Application application = activity.getApplication();
                        final C0WFR c0wfr = new C0WFR(activity);
                        application.registerActivityLifecycleCallbacks(c0wfr);
                        TransmitHandler transmitHandler = C0WFQ.LJI;
                        transmitHandler.post(new Runnable() { // from class: X.0WFS
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                c0wfr.a = obj2;
                            }
                        });
                        try {
                            if (i != 26 && i != 27) {
                                activity.recreate();
                            } else {
                                Method method = C0WFQ.LJFF;
                                Boolean bool = Boolean.FALSE;
                                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MethodLancet_invoke(method, obj, new Object[]{obj2, null, null, 0, bool, null, null, bool, bool});
                            }
                            transmitHandler.post(new Runnable() { // from class: X.0WJT
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    application.unregisterActivityLifecycleCallbacks(c0wfr);
                                }
                            });
                            return;
                        } catch (Throwable th) {
                            C0WFQ.LJI.post(new Runnable() { // from class: X.0WJT
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    application.unregisterActivityLifecycleCallbacks(c0wfr);
                                }
                            });
                            throw th;
                        }
                    }
                } catch (Throwable unused) {
                }
            }
            activity.recreate();
        }
    }

    public static void setEnterSharedElementCallback(Activity activity, SharedElementCallback sharedElementCallback) {
        SharedElementCallbackC1804730wxI sharedElementCallbackC1804730wxI;
        if (sharedElementCallback != null) {
            sharedElementCallbackC1804730wxI = new SharedElementCallbackC1804730wxI(sharedElementCallback);
        } else {
            sharedElementCallbackC1804730wxI = null;
        }
        C1E8Q.LIZJ(activity, sharedElementCallbackC1804730wxI);
    }

    public static void setExitSharedElementCallback(Activity activity, SharedElementCallback sharedElementCallback) {
        SharedElementCallbackC1804730wxI sharedElementCallbackC1804730wxI;
        if (sharedElementCallback != null) {
            sharedElementCallbackC1804730wxI = new SharedElementCallbackC1804730wxI(sharedElementCallback);
        } else {
            sharedElementCallbackC1804730wxI = null;
        }
        C1E8Q.LIZLLL(activity, sharedElementCallbackC1804730wxI);
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1E8T] */
    public static C1E8T requestDragAndDropPermissions(Activity activity, DragEvent dragEvent) {
        if (Build.VERSION.SDK_INT >= 24 && C1E8R.LIZIZ(activity, dragEvent) != null) {
            return new Object() { // from class: X.1E8T
            };
        }
        return null;
    }

    public static <T extends View> T requireViewById(Activity activity, int i) {
        if (Build.VERSION.SDK_INT >= 28) {
            return (T) C0WB0.LIZ(activity, i);
        }
        T t2 = (T) activity.findViewById(i);
        if (t2 != null) {
            return t2;
        }
        throw new IllegalArgumentException("ID does not reference a View inside this Activity");
    }

    public static boolean shouldShowRequestPermissionRationale(Activity activity, String str) {
        int i = Build.VERSION.SDK_INT;
        if (i < 33) {
            if (TextUtils.equals("android.permission.POST_NOTIFICATIONS", str)) {
                return false;
            }
            if (i < 32) {
                if (i == 31) {
                    return C452090HhM.LIZIZ(activity, str);
                }
                return C453500Hjd.LIZJ(activity, str);
            }
        }
        return C449930Hds.LIZ(activity, str);
    }

    public static void setLocusContext(Activity activity, C443310HJu c443310HJu, Bundle bundle) {
        if (Build.VERSION.SDK_INT >= 30) {
            C2232991CLe.LIZIZ(activity, c443310HJu, bundle);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static void requestPermissions(Activity activity, String[] strArr, int i) {
        HashSet hashSet = new HashSet();
        for (int i2 = 0; i2 < strArr.length; i2++) {
            if (!TextUtils.isEmpty(strArr[i2])) {
                if (Build.VERSION.SDK_INT < 33 && TextUtils.equals(strArr[i2], "android.permission.POST_NOTIFICATIONS")) {
                    hashSet.add(Integer.valueOf(i2));
                }
            } else {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("Permission request for permissions ");
                sb.append(Arrays.toString(strArr));
                sb.append(" must not contain null or empty values");
                throw new IllegalArgumentException(StringBuilderCache.release(sb));
            }
        }
        int size = hashSet.size();
        if (size > 0) {
            if (size == strArr.length) {
                return;
            }
            for (int i3 = 0; i3 < strArr.length; i3++) {
                hashSet.contains(Integer.valueOf(i3));
            }
        }
        if (activity instanceof RequestPermissionsRequestCodeValidator) {
            ((RequestPermissionsRequestCodeValidator) activity).validateRequestPermissionsRequestCode(i);
        }
        C453500Hjd.LIZIZ(activity, strArr, i);
    }

    public static void startActivityForResult(Activity activity, Intent intent, int i, Bundle bundle) {
        C1E8P.LIZIZ(activity, intent, i, bundle);
    }

    public static void startIntentSenderForResult(Activity activity, IntentSender intentSender, int i, Intent intent, int i2, int i3, int i4, Bundle bundle) {
        C1E8P.LIZJ(activity, intentSender, i, intent, i2, i3, i4, bundle);
    }
}
