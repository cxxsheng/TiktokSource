package X;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GVF, reason: invalid class name */
/* loaded from: classes48.dex */
public final class C1GVF {
    public final int LIZ = 0;
    public ArrayList<Object> LIZIZ;

    public final C1GVF LIZIZ() {
        Object obj;
        C1GVF c1gvf;
        C1GVF c1gvfLIZIZ;
        ArrayList<Object> arrayList = this.LIZIZ;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                obj = arrayList.get(size);
                if (obj instanceof C1GVF) {
                    obj.getClass();
                    break;
                }
            }
            obj = null;
        } else {
            obj = null;
        }
        if ((obj instanceof C1GVF) && (c1gvf = (C1GVF) obj) != null && (c1gvfLIZIZ = c1gvf.LIZIZ()) != null) {
            return c1gvfLIZIZ;
        }
        return this;
    }

    public final boolean LIZ(C1GOJ c1goj) {
        ArrayList<Object> arrayList = this.LIZIZ;
        if (arrayList == null) {
            return false;
        }
        int size = arrayList.size();
        for (int i = 0; i < size; i++) {
            Object obj = arrayList.get(i);
            if (Intrinsics.areEqual(obj, c1goj) || ((obj instanceof C1GVF) && ((C1GVF) obj).LIZ(c1goj))) {
                return true;
            }
        }
        return false;
    }

    public final boolean LIZJ(C1GOJ c1goj) {
        ArrayList<Object> arrayList = this.LIZIZ;
        if (arrayList != null) {
            for (int size = arrayList.size() - 1; size >= 0; size--) {
                Object obj = arrayList.get(size);
                if (obj instanceof C1GOJ) {
                    if (Intrinsics.areEqual(obj, c1goj)) {
                        arrayList.remove(size);
                    }
                } else if ((obj instanceof C1GVF) && !((C1GVF) obj).LIZJ(c1goj)) {
                    arrayList.remove(size);
                }
            }
            if (arrayList.isEmpty()) {
                this.LIZIZ = null;
                return false;
            }
        }
        return true;
    }
}
