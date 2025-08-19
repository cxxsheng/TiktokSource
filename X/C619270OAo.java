package X;

import android.content.Context;
import android.content.res.TypedArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OAo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C619270OAo {
    public static final int[] LIZ = {R.attr.colorPrimary};

    public static boolean LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        try {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(LIZ);
            Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            boolean zHasValue = typedArrayObtainStyledAttributes.hasValue(0);
            typedArrayObtainStyledAttributes.recycle();
            return zHasValue;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.i.zo.con90", "chappcom29the", "java/lang/Throwable", ProfileManager.VERSION);
            return false;
        }
    }
}
