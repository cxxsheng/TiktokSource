package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jlx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1297980jlx extends AbstractC1298010jm0 {
    public final WeakReference<Activity> LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ActivityState(activity: ");
        sb.append(this.LIZ.get());
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C1297980jlx(WeakReference<Activity> activityRef) {
        Intrinsics.checkNotNullParameter(activityRef, "activityRef");
        this.LIZ = activityRef;
    }
}
