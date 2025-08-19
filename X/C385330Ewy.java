package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function0;

/* renamed from: X.0Ewy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C385330Ewy {
    public final Function0<Float> LIZ;
    public final Function0<Float> LIZIZ;
    public final boolean LIZJ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollAxisRange(value=");
        sb.append(this.LIZ.invoke().floatValue());
        sb.append(", maxValue=");
        sb.append(this.LIZIZ.invoke().floatValue());
        sb.append(", reverseScrolling=");
        sb.append(this.LIZJ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public C385330Ewy(Function0<Float> function0, Function0<Float> function02, boolean z) {
        this.LIZ = function0;
        this.LIZIZ = function02;
        this.LIZJ = z;
    }
}
