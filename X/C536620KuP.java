package X;

import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KuP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C536620KuP {
    public static final /* synthetic */ int LIZ = 0;

    public static String[] LIZ() {
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES", "android.permission.READ_MEDIA_VISUAL_USER_SELECTED"};
        }
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            return new String[]{"android.permission.READ_MEDIA_IMAGES"};
        }
        return new String[]{"android.permission.READ_EXTERNAL_STORAGE"};
    }

    public static boolean LIZIZ(List grantedList) {
        Intrinsics.checkNotNullParameter(grantedList, "grantedList");
        if (TargetSdkAdaptKt.needAdaptToTarget34()) {
            return grantedList.contains("android.permission.READ_MEDIA_VISUAL_USER_SELECTED");
        }
        if (TargetSdkAdaptKt.needAdaptToTarget33()) {
            return grantedList.contains("android.permission.READ_MEDIA_IMAGES");
        }
        return grantedList.contains("android.permission.READ_EXTERNAL_STORAGE");
    }
}
