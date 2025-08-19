package X;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1Efc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2291291Efc {
    public final String LIZ = LJII();

    public abstract void LIZIZ(C2288401Eax c2288401Eax);

    public abstract void LJI(Map<String, ? extends Object> map, C2291341Efh c2291341Efh);

    public abstract String LJII();

    public static float[] LIZLLL(Map map) {
        Object obj = map.get("ps");
        if (obj != null) {
            List list = (List) obj;
            ArrayList arrayList = new ArrayList();
            int size = list.size();
            for (int i = 0; i < size; i++) {
                Object obj2 = list.get(i);
                if (obj2 != null) {
                    arrayList.add(Float.valueOf((float) ((Double) obj2).doubleValue()));
                } else {
                    throw new TypeCastException("null cannot be cast to non-null type kotlin.Double");
                }
            }
            return CollectionsKt___CollectionsKt.toFloatArray(arrayList);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<*>");
    }

    public static int[] LJFF(Map map) {
        ArrayList arrayList = new ArrayList();
        Object obj = map.get("cs");
        if (obj != null) {
            List list = (List) obj;
            int size = list.size();
            for (int i = 0; i < size; i++) {
                C1A39 c1a39 = C2404911IyU.LIZIZ;
                Object obj2 = list.get(i);
                if (!(obj2 instanceof String)) {
                    obj2 = null;
                }
                String str = (String) obj2;
                if (str == null) {
                    str = "";
                }
                c1a39.getClass();
                arrayList.add(Integer.valueOf(C1A39.LIZLLL(str)));
            }
            return CollectionsKt___CollectionsKt.toIntArray(arrayList);
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.List<*>");
    }

    public static float LIZJ(String str, Map map) {
        Double d = (Double) map.get(str);
        if (d != null) {
            return (float) d.doubleValue();
        }
        return 0.0f;
    }

    public static int LJ(Map map, String str) {
        Double d = (Double) map.get(str);
        if (d != null) {
            return (int) d.doubleValue();
        }
        return 0;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:12:0x0028, code lost:
    
        if (r6.equals("top") != false) goto L13;
     */
    /* JADX WARN: Code restructure failed: missing block: B:9:0x001f, code lost:
    
        if (r6.equals("hanging") != false) goto L13;
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException: Cannot invoke "java.util.List.iterator()" because the return value of "jadx.core.dex.visitors.regions.SwitchOverStringVisitor$SwitchData.getNewCases()" is null
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.restoreSwitchOverString(SwitchOverStringVisitor.java:109)
    	at jadx.core.dex.visitors.regions.SwitchOverStringVisitor.visitRegion(SwitchOverStringVisitor.java:66)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:77)
    	at jadx.core.dex.visitors.regions.DepthRegionTraversal.traverseIterativeStepInternal(DepthRegionTraversal.java:82)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static float LIZ(float r4, android.graphics.Paint r5, java.lang.String r6) {
        /*
            java.lang.String r0 = "alphabetic"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r6, r0)
            if (r0 == 0) goto L9
            return r4
        L9:
            android.graphics.Paint$FontMetrics r3 = r5.getFontMetrics()
            float r2 = r3.top
            float r1 = r3.bottom
            int r0 = r6.hashCode()
            switch(r0) {
                case -1383228885: goto L3e;
                case -1074341483: goto L2c;
                case 115029: goto L22;
                case 692890160: goto L19;
                default: goto L18;
            }
        L18:
            return r4
        L19:
            java.lang.String r0 = "hanging"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L18
            goto L2a
        L22:
            java.lang.String r0 = "top"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L18
        L2a:
            float r4 = r4 - r2
            return r4
        L2c:
            java.lang.String r0 = "middle"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L18
            float r1 = r3.ascent
            r0 = 2
            float r0 = (float) r0
            float r1 = r1 / r0
            float r4 = r4 - r1
            float r0 = r3.descent
            float r4 = r4 - r0
            return r4
        L3e:
            java.lang.String r0 = "bottom"
            boolean r0 = r6.equals(r0)
            if (r0 == 0) goto L18
            float r4 = r4 - r1
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AbstractC2291291Efc.LIZ(float, android.graphics.Paint, java.lang.String):float");
    }
}
