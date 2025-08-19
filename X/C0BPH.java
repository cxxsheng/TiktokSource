package X;

import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.GlobalProxyLancet;
import java.util.LinkedList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BPH, reason: invalid class name */
/* loaded from: classes52.dex */
public class C0BPH<T extends View> {
    public final LinkedList<T> LIZ = new LinkedList<>();

    public T LIZIZ() {
        if (!this.LIZ.isEmpty()) {
            return this.LIZ.poll();
        }
        return null;
    }

    public void LIZ(T recycled) {
        Intrinsics.checkNotNullParameter(recycled, "recycled");
        ViewParent parent = recycled.getParent();
        if (parent != null && (parent instanceof ViewGroup)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView((ViewGroup) parent, recycled);
        }
        this.LIZ.offer(recycled);
    }
}
