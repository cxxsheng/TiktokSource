package Y;

import android.app.Activity;
import androidx.core.content.ContextCompat;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.sdk.chat.input.photo.PhotoPermissionChecker;
import com.ss.android.ugc.aweme.im.service.callbacks.Callback;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import kotlin.jvm.functions.Function3;

/* loaded from: classes38.dex */
public class AObjectS223S0300000_42 implements Function3 {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // kotlin.jvm.functions.Function3
    public final Object invoke(Object obj, Object obj2, Object obj3) {
        switch (this.$t) {
            case 0:
                return invoke$0(this, obj, obj2, obj3);
            case 1:
                return invoke$1(this, obj, obj2, obj3);
            default:
                return null;
        }
    }

    public AObjectS223S0300000_42(PhotoPermissionChecker photoPermissionChecker, Activity activity, Callback callback, int i) {
        this.$t = i;
        this.l0 = photoPermissionChecker;
        this.l1 = activity;
        this.l2 = callback;
    }

    public static final Object invoke$1(AObjectS223S0300000_42 aObjectS223S0300000_42, Object obj, Object obj2, Object obj3) {
        boolean z;
        PhotoPermissionChecker photoPermissionChecker = (PhotoPermissionChecker) aObjectS223S0300000_42.l0;
        Activity activity = (Activity) aObjectS223S0300000_42.l1;
        Callback callback = (Callback) aObjectS223S0300000_42.l2;
        Boolean boolValueOf = (Boolean) obj;
        photoPermissionChecker.getClass();
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
                z = true;
            } else {
                z = false;
            }
            boolValueOf = Boolean.valueOf(z);
        }
        if (boolValueOf.booleanValue()) {
            if (callback != null) {
                callback.run(Boolean.TRUE);
            }
        } else {
            if (callback != null) {
                callback.run(Boolean.FALSE);
            }
            PhotoPermissionChecker.LIZ(activity);
        }
        PhotoPermissionChecker.LJFF(activity);
        return null;
    }

    public static final Object invoke$0(AObjectS223S0300000_42 aObjectS223S0300000_42, Object obj, Object obj2, Object obj3) {
        boolean z;
        PhotoPermissionChecker photoPermissionChecker = (PhotoPermissionChecker) aObjectS223S0300000_42.l0;
        Activity activity = (Activity) aObjectS223S0300000_42.l1;
        Callback callback = (Callback) aObjectS223S0300000_42.l2;
        Boolean boolValueOf = (Boolean) obj;
        photoPermissionChecker.getClass();
        IMModuleTag iMModuleTag = IMModuleTag.IM_MEDIA_PERMISSION;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("checkPermission allGranted ");
        sb.append(boolValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("checkPermission grantedList ");
        sb2.append(obj2);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("checkPermission deniedList ");
        sb3.append(obj3);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb3), null);
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            if (ContextCompat.checkSelfPermission(activity, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED") == 0) {
                z = true;
            } else {
                z = false;
            }
            StringBuilder sb4 = StringBuilderCache.get();
            sb4.append("checkPermission needAdaptToTarget34 is34AllGranted");
            sb4.append(z);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb4), null);
            boolValueOf = Boolean.valueOf(z);
        }
        if (boolValueOf.booleanValue()) {
            if (callback != null) {
                callback.run(Boolean.TRUE);
            }
        } else {
            if (callback != null) {
                callback.run(Boolean.FALSE);
            }
            PhotoPermissionChecker.LIZ(activity);
        }
        PhotoPermissionChecker.LJFF(activity);
        return null;
    }
}
