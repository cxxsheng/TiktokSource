package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.NoWhenBranchMatchedException;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0stM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1648530stM implements InterfaceC1648120ssh {
    public final String LIZIZ() {
        if (this instanceof C1648570stQ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("TAB:");
            C1648570stQ c1648570stQ = (C1648570stQ) this;
            sb.append(MapsKt__MapsKt.mapOf(TuplesKt.to("currentTab", ((C1643770slg) C1486800ogV.LIZ(C1643770slg.class)).A1(c1648570stQ.LIZ)), TuplesKt.to("isDefault", Boolean.valueOf(c1648570stQ.LIZIZ))));
            return StringBuilderCache.release(sb);
        }
        throw new NoWhenBranchMatchedException();
    }

    public final int LIZ(int i) {
        if (this instanceof C1648570stQ) {
            Integer num = ((C1648570stQ) this).LIZJ.get(Integer.valueOf(i));
            if (num != null) {
                return num.intValue();
            }
            return 0;
        }
        throw new NoWhenBranchMatchedException();
    }
}
