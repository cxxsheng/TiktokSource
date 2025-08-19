package X;

import android.view.View;
import com.bytedance.ies.lynx.lynx_adapter.wrapper.LynxUIWrapper;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0qZM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public abstract class AbstractC1559250qZM {
    public final String LIZ;
    public final boolean LIZIZ;

    public abstract LynxUIWrapper<? extends View> LIZ(C1572290quO c1572290quO);

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append('[');
        sb.append(getClass().getName());
        sb.append(" - ");
        sb.append(this.LIZ);
        sb.append(']');
        return StringBuilderCache.release(sb);
    }

    public AbstractC1559250qZM(String str, boolean z) {
        this.LIZ = str;
        this.LIZIZ = z;
    }
}
