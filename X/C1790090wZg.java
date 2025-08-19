package X;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1790090wZg extends AbstractC1790110wZi implements InterfaceC1790640waZ {
    public long LJFF;

    @Override // X.InterfaceC1790810waq
    public final boolean LJI() {
        return true;
    }

    @Override // X.AbstractC1790110wZi, X.InterfaceC1790810waq
    public final void LIZJ(C1790480waJ model) {
        long jDoubleValue;
        Double d;
        Intrinsics.checkNotNullParameter(model, "model");
        super.LIZJ(model);
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("count_limit");
        }
        if ((obj instanceof Double) && (d = (Double) obj) != null) {
            jDoubleValue = (long) d.doubleValue();
        } else {
            jDoubleValue = 0;
        }
        this.LJFF = jDoubleValue;
    }

    /* JADX WARN: Code restructure failed: missing block: B:109:0x0162, code lost:
    
        r9 = r12;
        r11 = false;
        X.C1789630wYw.LJI(0, r9, 0, "findComponent", true);
     */
    /* JADX WARN: Code restructure failed: missing block: B:38:0x0103, code lost:
    
        if (com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB.LIZ() != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:57:0x015a, code lost:
    
        if (com.ss.android.ugc.aweme.pizza_impl.setting.PzDBMonitorMobAB.LIZ() != false) goto L58;
     */
    /* JADX WARN: Code restructure failed: missing block: B:58:0x015c, code lost:
    
        r10 = 0;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x026f A[LOOP:1: B:99:0x0269->B:101:0x026f, LOOP_END] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0091  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014f A[PHI: r11
      0x014f: PHI (r11v1 boolean) = (r11v9 boolean), (r11v5 boolean) binds: [B:32:0x00b8, B:60:0x0162] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0164  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x0214 A[LOOP:3: B:87:0x020e->B:89:0x0214, LOOP_END] */
    /* JADX WARN: Type inference failed for: r6v11 */
    /* JADX WARN: Type inference failed for: r6v12, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v15, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v16 */
    /* JADX WARN: Type inference failed for: r6v17 */
    /* JADX WARN: Type inference failed for: r6v18 */
    /* JADX WARN: Type inference failed for: r6v19 */
    /* JADX WARN: Type inference failed for: r6v2 */
    /* JADX WARN: Type inference failed for: r6v3, types: [java.lang.Iterable] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0123 -> B:59:0x015d). Please report as a decompilation issue!!! */
    @Override // X.InterfaceC1790640waZ
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LIZIZ(X.InterfaceC1791130wbM r26, X.InterfaceC1790950wb4 r27) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 636
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1790090wZg.LIZIZ(X.0wbM, X.0wb4):boolean");
    }
}
