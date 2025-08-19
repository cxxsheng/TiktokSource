package X;

import java.util.LinkedHashMap;
import java.util.Map;

/* renamed from: X.1IJ0, reason: invalid class name */
/* loaded from: classes49.dex */
public abstract class C1IJ0 {
    public static final Map<String, C1IJ0> LJFF;
    public final float LIZ;
    public final float LIZIZ;
    public final float LIZJ;
    public final float LIZLLL;
    public final float LJ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("huawei", new C1IJ0() { // from class: X.1IJ2
        });
        linkedHashMap.put("honor", new C1IJ0() { // from class: X.1IJ1
        });
        linkedHashMap.put("vivo", new C1IJ0() { // from class: X.1IJ7
        });
        linkedHashMap.put("oppo", new C1IJ0() { // from class: X.1IJ4
        });
        linkedHashMap.put("xiaomi", new C1IJ0() { // from class: X.1IJ8
        });
        linkedHashMap.put("redmi", new C1IJ0() { // from class: X.1IJ5
        });
        linkedHashMap.put("meizu", new C1IJ0() { // from class: X.1IJ3
        });
        linkedHashMap.put("samsung", new C1IJ0() { // from class: X.1IJ6
        });
        LJFF = linkedHashMap;
    }

    public /* synthetic */ C1IJ0(float f, float f2, float f3) {
        this(f, f2, f3, 999.0f);
    }

    public C1IJ0(float f, float f2, float f3, float f4) {
        this.LIZ = f;
        this.LIZIZ = 1.0f;
        this.LIZJ = f2;
        this.LIZLLL = f3;
        this.LJ = f4;
    }
}
