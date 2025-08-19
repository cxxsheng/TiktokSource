package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;

/* renamed from: X.1Fx9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2327641Fx9 extends AbstractC2327671FxC implements InterfaceC2327791FxO {
    @Override // X.InterfaceC2327701FxF
    public final boolean LIZ() {
        return false;
    }

    @Override // X.InterfaceC2327701FxF
    public final InterfaceC2327751FxK LIZJ() {
        throw new ClassCastException("Cannot cast Inline instance to Block");
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("InlineImpl{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", start=");
        sb.append(this.LIZIZ);
        sb.append(", end=");
        sb.append(this.LIZLLL);
        sb.append(", attributes=");
        sb.append(this.LIZJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2327641Fx9(String str, int i, Map<String, String> map) {
        super(str, i, map);
    }
}
