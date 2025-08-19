package X;

import android.app.Activity;
import com.bytedance.ies.ugc.appcontext.AppMonitor;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ihB, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256580ihB {
    public StringBuilder LIZ = new StringBuilder();

    public final void LIZIZ(String event) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.areEqual(event, "BB");
        StringBuilder sb = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(event);
        sb2.append('|');
        sb.append(StringBuilderCache.release(sb2));
    }

    public final void LIZ(Activity activity, String event) {
        String simpleName;
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(event, "event");
        if (activity instanceof AppMonitor.IHomeActivity) {
            simpleName = "Main";
        } else {
            simpleName = activity.getClass().getSimpleName();
        }
        StringBuilder sb = this.LIZ;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(simpleName);
        sb2.append(':');
        sb2.append(event);
        sb2.append('|');
        sb.append(StringBuilderCache.release(sb2));
    }
}
