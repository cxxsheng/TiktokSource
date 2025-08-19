package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.1Fx6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public class C2327611Fx6 extends AbstractC2327671FxC implements InterfaceC2327751FxK {
    public final C2327611Fx6 LJFF;
    public List<C2327611Fx6> LJI;

    @Override // X.InterfaceC2327701FxF
    public final boolean LIZ() {
        return true;
    }

    @Override // X.InterfaceC2327701FxF
    public final InterfaceC2327751FxK LIZJ() {
        return this;
    }

    @Override // X.AbstractC2327671FxC, X.InterfaceC2327701FxF
    public final Map<String, String> LIZLLL() {
        return this.LIZJ;
    }

    @Override // X.InterfaceC2327751FxK
    public final C2327611Fx6 parent() {
        return this.LJFF;
    }

    @Override // X.InterfaceC2327751FxK
    public final List<InterfaceC2327751FxK> children() {
        List<C2327611Fx6> list = this.LJI;
        if (list == null) {
            return Collections.emptyList();
        }
        return Collections.unmodifiableList(list);
    }

    public final String toString() {
        String str;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("BlockImpl{name='");
        sb.append(this.LIZ);
        sb.append('\'');
        sb.append(", start=");
        sb.append(this.LIZIZ);
        sb.append(", end=");
        sb.append(this.LIZLLL);
        sb.append(", attributes=");
        sb.append(this.LIZJ);
        sb.append(", parent=");
        C2327611Fx6 c2327611Fx6 = this.LJFF;
        if (c2327611Fx6 != null) {
            str = c2327611Fx6.LIZ;
        } else {
            str = null;
        }
        sb.append(str);
        sb.append(", children=");
        sb.append(this.LJI);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public final void LJ(int i) {
        if (!isClosed()) {
            this.LIZLLL = i;
            List<C2327611Fx6> list = this.LJI;
            if (list != null) {
                Iterator it = ((ArrayList) list).iterator();
                while (it.hasNext()) {
                    ((C2327611Fx6) it.next()).LJ(i);
                }
            }
        }
    }

    public C2327611Fx6(String str, int i, Map<String, String> map, C2327611Fx6 c2327611Fx6) {
        super(str, i, map);
        this.LJFF = c2327611Fx6;
    }
}
