package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;

/* renamed from: X.0CBg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public abstract class AbstractC313690CBg extends C0CAX {
    public final List<Integer> LJII;

    @Override // X.C0CAX
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.LJ);
        sb.append("(scene=");
        sb.append(this.LIZ);
        sb.append(",uiLayout=");
        sb.append(this.LIZIZ);
        sb.append(",seiVer=");
        sb.append(this.LIZJ);
        sb.append(", playModes=");
        sb.append(this.LJII);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public AbstractC313690CBg(int i, int i2, int i3, int i4, int i5, String str, Class cls, List list) {
        super(i, i2, i3, i4, i5, str, cls);
        this.LJII = list;
    }
}
