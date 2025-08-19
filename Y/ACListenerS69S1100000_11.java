package Y;

import android.content.DialogInterface;
import android.webkit.GeolocationPermissions;
import com.bytedance.helios.statichook.api.ExtraInfo;
import com.bytedance.helios.statichook.api.HeliosApiHook;
import com.bytedance.helios.statichook.api.HeliosOptimize;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes4.dex */
public class ACListenerS69S1100000_11 implements DialogInterface.OnClickListener {
    public final int $t;
    public Object l1;
    public String s0;

    public static void LIZ$0(GeolocationPermissions.Callback callback, String str, boolean z, boolean z2) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, z, z2);
            return;
        }
        Object[] objArr = {str, Boolean.valueOf(z), Boolean.valueOf(z2)};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, z, z2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(559409821);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, z, z2);
    }

    public static void LIZ$1(GeolocationPermissions.Callback callback, String str, boolean z, boolean z2) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, z, z2);
            return;
        }
        Object[] objArr = {str, Boolean.valueOf(z), Boolean.valueOf(z2)};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, z, z2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(46885775);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, z, z2);
    }

    public static void LIZ$2(GeolocationPermissions.Callback callback, String str, boolean z, boolean z2) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, z, z2);
            return;
        }
        Object[] objArr = {str, Boolean.valueOf(z), Boolean.valueOf(z2)};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, z, z2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(1441991089);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, z, z2);
    }

    public static void LIZ$3(GeolocationPermissions.Callback callback, String str, boolean z, boolean z2) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, z, z2);
            return;
        }
        Object[] objArr = {str, Boolean.valueOf(z), Boolean.valueOf(z2)};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, z, z2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(-455287638);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, z, z2);
    }

    public static void LIZ$4(GeolocationPermissions.Callback callback, String str, boolean z, boolean z2) {
        if (HeliosOptimize.shouldSkip(100012, callback)) {
            callback.invoke(str, z, z2);
            return;
        }
        Object[] objArr = {str, Boolean.valueOf(z), Boolean.valueOf(z2)};
        if (HeliosOptimize.shouldSkip(100012, callback, objArr)) {
            callback.invoke(str, z, z2);
            return;
        }
        HeliosApiHook heliosApiHook = new HeliosApiHook();
        ExtraInfo extraInfo = new ExtraInfo(false, "(Ljava/lang/String;ZZ)V");
        extraInfo.setHashTokenValue(-975695389);
        extraInfo.psm = 0;
        if (heliosApiHook.preInvoke(100012, "android/webkit/GeolocationPermissions$Callback", "invoke", callback, objArr, "void", extraInfo).isIntercept()) {
            return;
        }
        callback.invoke(str, z, z2);
    }

    @Override // android.content.DialogInterface.OnClickListener
    public final void onClick(DialogInterface dialogInterface, int i) {
        switch (this.$t) {
            case 0:
                onClick$0(this, dialogInterface, i);
                break;
            case 1:
                onClick$1(this, dialogInterface, i);
                break;
            case 2:
                onClick$2(this, dialogInterface, i);
                break;
            case 3:
                onClick$3(this, dialogInterface, i);
                break;
            case 4:
                onClick$4(this, dialogInterface, i);
                break;
        }
    }

    public ACListenerS69S1100000_11(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }

    public static final void onClick$0(ACListenerS69S1100000_11 aCListenerS69S1100000_11, DialogInterface dialog, int i) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        if (i != -2) {
            if (i == -1) {
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1;
                if (callback != null) {
                    LIZ$0(callback, aCListenerS69S1100000_11.s0, true, true);
                }
                dialog.dismiss();
                return;
            }
            return;
        }
        GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1;
        if (callback2 != null) {
            LIZ$0(callback2, aCListenerS69S1100000_11.s0, false, false);
        }
        dialog.dismiss();
    }

    public static final void onClick$1(ACListenerS69S1100000_11 aCListenerS69S1100000_11, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            if (i == -1) {
                GeolocationPermissions.Callback callback = (GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1;
                if (callback != null) {
                    LIZ$1(callback, aCListenerS69S1100000_11.s0, true, true);
                }
                dialogInterface.dismiss();
                return;
            }
            return;
        }
        GeolocationPermissions.Callback callback2 = (GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1;
        if (callback2 != null) {
            LIZ$1(callback2, aCListenerS69S1100000_11.s0, false, false);
        }
        dialogInterface.dismiss();
    }

    public static final void onClick$2(ACListenerS69S1100000_11 aCListenerS69S1100000_11, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            LIZ$2((GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1, aCListenerS69S1100000_11.s0, false, false);
            dialogInterface.dismiss();
        } else {
            if (i != -1) {
                return;
            }
            LIZ$2((GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1, aCListenerS69S1100000_11.s0, true, true);
            dialogInterface.dismiss();
        }
    }

    public static final void onClick$3(ACListenerS69S1100000_11 aCListenerS69S1100000_11, DialogInterface dialogInterface, int i) {
        if (i != -2) {
            if (i == -1) {
                LIZ$3((GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1, aCListenerS69S1100000_11.s0, true, true);
                dialogInterface.dismiss();
                return;
            }
            return;
        }
        LIZ$3((GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1, aCListenerS69S1100000_11.s0, false, false);
        dialogInterface.dismiss();
    }

    public static final void onClick$4(ACListenerS69S1100000_11 aCListenerS69S1100000_11, DialogInterface dialogInterface, int i) {
        if (i == -2) {
            LIZ$4((GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1, aCListenerS69S1100000_11.s0, false, false);
            dialogInterface.dismiss();
        } else {
            if (i != -1) {
                return;
            }
            LIZ$4((GeolocationPermissions.Callback) aCListenerS69S1100000_11.l1, aCListenerS69S1100000_11.s0, true, true);
            dialogInterface.dismiss();
        }
    }
}
