package X;

import java.util.HashMap;

/* renamed from: X.1ARE, reason: invalid class name */
/* loaded from: classes42.dex */
public abstract class C1ARE extends C1ARF {
    public static final String[] LIZ = {"android:visibilityPropagation:visibility", "android:visibilityPropagation:center"};

    public static int LIZIZ(C0IU1 c0iu1, int i) {
        int[] iArr;
        if (c0iu1 == null || (iArr = (int[]) ((HashMap) c0iu1.LIZ).get("android:visibilityPropagation:center")) == null) {
            return -1;
        }
        return iArr[i];
    }
}
