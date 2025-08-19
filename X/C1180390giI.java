package X;

import android.app.Activity;
import androidx.lifecycle.Lifecycle;
import com.ss.android.ugc.aweme.ainflate.StrongGcAsyncInflater;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0giI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1180390giI {
    public static C1180380giH LIZ(long j, Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (C1180380giH.d) {
            return new StrongGcAsyncInflater(activity);
        }
        return new C1180380giH(activity, j);
    }

    public static C1180380giH LIZIZ(long j, Activity activity, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        if (C1180380giH.d) {
            StrongGcAsyncInflater strongGcAsyncInflater = new StrongGcAsyncInflater(activity);
            lifecycle.addObserver(strongGcAsyncInflater);
            return strongGcAsyncInflater;
        }
        return new C1180380giH(activity, j);
    }
}
