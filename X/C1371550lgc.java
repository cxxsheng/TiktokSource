package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.0lgc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1371550lgc extends AbstractC714320RtL {
    public List<String> LJIIL = new ArrayList();
    public final List<C1371280lgB> LJIILIIL = new ArrayList();
    public String LJIILJJIL;
    public String LJIILL;
    public String LJIILLIIL;

    @Override // X.AbstractC1371610lgi
    public final AbstractC1371620lgj LIZ() {
        return C1371580lgf.LIZIZ;
    }

    @Override // X.AbstractC714320RtL
    public final String LIZLLL() {
        String str = (String) CollectionsKt___CollectionsKt.getOrNull(this.LJIIL, 0);
        if (str == null) {
            return "";
        }
        return str;
    }

    @Override // X.AbstractC714320RtL
    public final C1371280lgB LJ() {
        return (C1371280lgB) CollectionsKt___CollectionsKt.firstOrNull((List) this.LJIILIIL);
    }

    @Override // X.AbstractC1371610lgi
    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NleTextTemplateLayer(textList=");
        sb.append(this.LJIIL);
        sb.append(", textParamList=");
        sb.append(this.LJIILIIL);
        sb.append(", resourceID=");
        sb.append((String) null);
        sb.append(", effectID=");
        sb.append(this.LJIILJJIL);
        sb.append(") ");
        sb.append(super.toString());
        return StringBuilderCache.release(sb);
    }
}
