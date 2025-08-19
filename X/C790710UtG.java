package X;

import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0UtG, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C790710UtG {
    public String LIZ;
    public WeakReference<Activity> LIZIZ;

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final String toString() {
        Activity activity;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LuckyPageScene(pageName='");
        sb.append(this.LIZ);
        sb.append("', hostActivity=");
        WeakReference<Activity> weakReference = this.LIZIZ;
        if (weakReference != null) {
            activity = weakReference.get();
        } else {
            activity = null;
        }
        sb.append(activity);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof C790710UtG) && Intrinsics.areEqual(this.LIZ, ((C790710UtG) obj).LIZ)) {
            return true;
        }
        return false;
    }

    public C790710UtG(String pageName, WeakReference<Activity> weakReference) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        this.LIZ = pageName;
        this.LIZIZ = weakReference;
    }
}
