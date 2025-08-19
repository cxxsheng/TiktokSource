package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.1IOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes49.dex */
public abstract class AbstractC2386741IOn {
    public final int LIZ;
    public final int LIZIZ;

    public abstract void LIZ(C1IP2 c1ip2, C1IP8 c1ip8, C2386701IOj c2386701IOj, C2386301IMv c2386301IMv);

    public final String toString() {
        String simpleName = Reflection.getOrCreateKotlinClass(getClass()).getSimpleName();
        if (simpleName == null) {
            return "";
        }
        return simpleName;
    }

    public String LIZIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("IntParameter(");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public String LIZJ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ObjectParameter(");
        sb.append(i);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AbstractC2386741IOn(int i, int i2) {
        this.LIZ = i;
        this.LIZIZ = i2;
    }

    public /* synthetic */ AbstractC2386741IOn(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
