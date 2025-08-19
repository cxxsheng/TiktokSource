package X;

import android.content.Context;
import android.os.Build;
import androidx.core.content.ContextCompat;
import com.ss.android.ugc.aweme.target.adapt.TargetSdkAdaptKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qks, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C683590Qks {
    public static final boolean LIZIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if (!TargetSdkAdaptKt.needAdaptToTarget34()) {
            return false;
        }
        if ((LIZ(context, "android.permission.READ_MEDIA_IMAGES") && LIZ(context, "android.permission.READ_MEDIA_VIDEO")) || Build.VERSION.SDK_INT < 34 || !LIZ(context, "android.permission.READ_MEDIA_VISUAL_USER_SELECTED")) {
            return false;
        }
        return true;
    }

    public static final boolean LIZ(Context context, String permission) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(permission, "permission");
        if (ContextCompat.checkSelfPermission(context, permission) == 0) {
            return true;
        }
        return false;
    }
}
