package X;

import com.ss.android.ugc.aweme.specact.utils.SpecActUtilImpl;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wZi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public abstract class AbstractC1790110wZi implements InterfaceC1790810waq {
    public List<C1790020wZZ> LIZ;
    public List<C1790020wZZ> LIZIZ;
    public boolean LIZJ;
    public boolean LIZLLL;
    public long LJ;

    public static long LJIIIIZZ() {
        long serverTime = SpecActUtilImpl.LIZIZ().getServerTime();
        if (serverTime <= 0) {
            return System.currentTimeMillis() / 1000;
        }
        return serverTime;
    }

    public final List<String> LJII() {
        ArrayList arrayList = new ArrayList();
        List<C1790020wZZ> list = this.LIZ;
        if (list != null) {
            for (C1790020wZZ c1790020wZZ : list) {
                String strLIZ = c1790020wZZ.LIZ();
                if (strLIZ != null && strLIZ.length() != 0) {
                    String strLIZ2 = c1790020wZZ.LIZ();
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    arrayList.add(strLIZ2);
                } else {
                    return null;
                }
            }
        }
        return arrayList;
    }

    @Override // X.InterfaceC1790810waq
    public void LIZJ(C1790480waJ model) {
        Object obj;
        Double d;
        int iDoubleValue;
        boolean z;
        Object obj2;
        long jDoubleValue;
        Double d2;
        Double d3;
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = model.LIZLLL();
        this.LIZIZ = model.LIZIZ();
        Map<Object, Object> mapLIZ = model.LIZ();
        Object obj3 = null;
        if (mapLIZ != null) {
            obj = mapLIZ.get("scope_share_record");
        } else {
            obj = null;
        }
        if (obj instanceof Double) {
            d = (Double) obj;
        } else {
            d = null;
        }
        boolean z2 = false;
        if (d != null) {
            iDoubleValue = (int) d.doubleValue();
        } else {
            iDoubleValue = 0;
        }
        if (iDoubleValue == 1) {
            z = true;
        } else {
            z = false;
        }
        this.LIZJ = z;
        Map<Object, Object> mapLIZ2 = model.LIZ();
        if (mapLIZ2 != null) {
            obj2 = mapLIZ2.get("record_from_uid");
        } else {
            obj2 = null;
        }
        if ((obj2 instanceof Double) && (d3 = (Double) obj2) != null && ((int) d3.doubleValue()) == 1) {
            z2 = true;
        }
        this.LIZLLL = z2;
        Map<Object, Object> mapLIZ3 = model.LIZ();
        if (mapLIZ3 != null) {
            obj3 = mapLIZ3.get("record_timestamp_limit");
        }
        if ((obj3 instanceof Double) && (d2 = (Double) obj3) != null) {
            jDoubleValue = (long) d2.doubleValue();
        } else {
            jDoubleValue = 0;
        }
        this.LJ = jDoubleValue;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:118:0x00f8 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0168  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0188 A[PHI: r8 r16 r17
      0x0188: PHI (r8v11 java.util.List<X.0wZJ>) = (r8v8 java.util.List<X.0wZJ>), (r8v13 java.util.List<X.0wZJ>) binds: [B:69:0x012e, B:91:0x0186] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r16v9 int) = (r16v5 int), (r16v11 int) binds: [B:69:0x012e, B:91:0x0186] A[DONT_GENERATE, DONT_INLINE]
      0x0188: PHI (r17v12 long) = (r17v20 long), (r17v21 long) binds: [B:69:0x012e, B:91:0x0186] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:97:0x01a5  */
    /* JADX WARN: Type inference failed for: r12v0, types: [long] */
    /* JADX WARN: Type inference failed for: r12v1, types: [long] */
    /* JADX WARN: Type inference failed for: r12v2 */
    /* JADX WARN: Type inference failed for: r12v3 */
    /* JADX WARN: Type inference failed for: r12v4, types: [int] */
    /* JADX WARN: Type inference failed for: r12v5, types: [int] */
    /* JADX WARN: Type inference failed for: r17v0 */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v10 */
    /* JADX WARN: Type inference failed for: r17v11, types: [long] */
    /* JADX WARN: Type inference failed for: r17v15 */
    /* JADX WARN: Type inference failed for: r17v16 */
    /* JADX WARN: Type inference failed for: r17v17 */
    /* JADX WARN: Type inference failed for: r17v18 */
    /* JADX WARN: Type inference failed for: r17v19 */
    /* JADX WARN: Type inference failed for: r17v2, types: [int] */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24 */
    /* JADX WARN: Type inference failed for: r17v25 */
    /* JADX WARN: Type inference failed for: r17v26 */
    /* JADX WARN: Type inference failed for: r17v3 */
    /* JADX WARN: Type inference failed for: r17v5, types: [long] */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v7 */
    /* JADX WARN: Type inference failed for: r2v12 */
    /* JADX WARN: Type inference failed for: r2v14 */
    /* JADX WARN: Type inference failed for: r2v15 */
    /* JADX WARN: Type inference failed for: r2v16 */
    /* JADX WARN: Type inference failed for: r2v17, types: [java.lang.Object] */
    /* JADX WARN: Type inference failed for: r2v18 */
    /* JADX WARN: Type inference failed for: r2v20 */
    /* JADX WARN: Type inference failed for: r2v25 */
    /* JADX WARN: Type inference failed for: r2v26 */
    /* JADX WARN: Type inference failed for: r2v27 */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v29 */
    /* JADX WARN: Type inference failed for: r2v30 */
    /* JADX WARN: Type inference failed for: r2v31 */
    /* JADX WARN: Type inference failed for: r2v32 */
    /* JADX WARN: Type inference failed for: r2v33 */
    /* JADX WARN: Type inference failed for: r2v34 */
    /* JADX WARN: Type inference failed for: r2v35 */
    /* JADX WARN: Type inference failed for: r2v38 */
    /* JADX WARN: Type inference failed for: r2v8 */
    /* JADX WARN: Type inference failed for: r2v9 */
    /* JADX WARN: Type inference failed for: r3v1 */
    /* JADX WARN: Type inference failed for: r3v10 */
    /* JADX WARN: Type inference failed for: r3v2, types: [X.0wYx] */
    /* JADX WARN: Type inference failed for: r3v3, types: [X.0wYx] */
    /* JADX WARN: Type inference failed for: r3v4 */
    /* JADX WARN: Type inference failed for: r3v5, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r5v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v3, types: [java.util.ArrayList, java.util.List] */
    /* JADX WARN: Type inference failed for: r7v0, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r7v1 */
    /* JADX WARN: Type inference failed for: r7v2, types: [long] */
    /* JADX WARN: Type inference failed for: r7v3 */
    /* JADX WARN: Type inference failed for: r7v4 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.List LJIIIZ(long r26, java.lang.String r28, java.lang.Integer r29, java.lang.String r30) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 511
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC1790110wZi.LJIIIZ(long, java.lang.String, java.lang.Integer, java.lang.String):java.util.List");
    }
}
