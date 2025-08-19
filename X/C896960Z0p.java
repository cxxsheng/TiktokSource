package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Z0p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C896960Z0p {
    /* JADX WARN: Multi-variable type inference failed */
    public static C1541590q6s LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        if ((context instanceof Activity) && (context instanceof LifecycleOwner)) {
            C1541590q6s c1541590q6s = new C1541590q6s((Activity) context);
            c1541590q6s.LJFF((LifecycleOwner) context);
            return c1541590q6s;
        }
        return null;
    }
}
