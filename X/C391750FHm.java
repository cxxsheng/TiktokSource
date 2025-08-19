package X;

import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0FHm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C391750FHm {
    public static final int LIZ(int i, List list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            C391720FHj c391720FHj = (C391720FHj) arrayList.get(i3);
            if (c391720FHj.LIZIZ > i) {
                size = i3 - 1;
            } else if (c391720FHj.LIZJ <= i) {
                i2 = i3 + 1;
            } else {
                return i3;
            }
        }
        return -(i2 + 1);
    }

    public static final int LIZIZ(int i, List list) {
        ArrayList arrayList = (ArrayList) list;
        int size = arrayList.size() - 1;
        int i2 = 0;
        while (i2 <= size) {
            int i3 = (i2 + size) >>> 1;
            C391720FHj c391720FHj = (C391720FHj) arrayList.get(i3);
            if (c391720FHj.LIZLLL > i) {
                size = i3 - 1;
            } else if (c391720FHj.LJ <= i) {
                i2 = i3 + 1;
            } else {
                return i3;
            }
        }
        return -(i2 + 1);
    }
}
