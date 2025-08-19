package X;

import android.view.View;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.06VK, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C06VK {
    public final WeakReference<View> LIZ;
    public final boolean LIZIZ;

    public /* synthetic */ C06VK() {
        throw null;
    }

    public final int hashCode() {
        int i;
        int iHashCode = this.LIZ.hashCode() * 31;
        if (this.LIZIZ) {
            i = 1231;
        } else {
            i = 1237;
        }
        return iHashCode + i;
    }

    public final boolean equals(Object obj) {
        C06VK c06vk;
        WeakReference<View> weakReference;
        View view = null;
        if ((obj instanceof C06VK) && (c06vk = (C06VK) obj) != null && (weakReference = c06vk.LIZ) != null) {
            view = weakReference.get();
        }
        return Intrinsics.areEqual(view, this.LIZ.get());
    }

    public C06VK(WeakReference<View> viewRef, boolean z) {
        Intrinsics.checkNotNullParameter(viewRef, "viewRef");
        this.LIZ = viewRef;
        this.LIZIZ = z;
    }
}
