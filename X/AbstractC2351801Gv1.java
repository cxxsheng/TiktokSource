package X;

import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.1Gv1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public abstract class AbstractC2351801Gv1 {
    public abstract int LIZ(int i, int i2, View view);

    public abstract String LIZJ();

    public abstract int LIZLLL(int i, View view);

    public int LJ(int i, int i2) {
        return i;
    }

    public C2351761Gux LIZIZ() {
        return new C2351761Gux();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("Alignment:");
        sb.append(LIZJ());
        return StringBuilderCache.release(sb);
    }
}
