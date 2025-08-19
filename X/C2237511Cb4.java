package X;

import java.util.ArrayList;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* renamed from: X.1Cb4, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237511Cb4 {
    public final List<Integer> LIZ = new ArrayList();

    /* JADX WARN: Multi-variable type inference failed */
    public final int LIZIZ() {
        int iIntValue;
        if (this.LIZ.size() > 0) {
            int iIntValue2 = this.LIZ.get(0).intValue();
            while ((!this.LIZ.isEmpty()) && this.LIZ.get(0).intValue() == iIntValue2) {
                List<Integer> list = this.LIZ;
                list.set(0, CollectionsKt___CollectionsKt.last((List) list));
                List<Integer> list2 = this.LIZ;
                list2.remove(list2.size() - 1);
                int size = this.LIZ.size();
                int size2 = this.LIZ.size() >>> 1;
                int i = 0;
                while (i < size2) {
                    int iIntValue3 = this.LIZ.get(i).intValue();
                    int i2 = (i + 1) * 2;
                    int i3 = i2 - 1;
                    int iIntValue4 = this.LIZ.get(i3).intValue();
                    if (i2 < size && (iIntValue = this.LIZ.get(i2).intValue()) > iIntValue4) {
                        if (iIntValue > iIntValue3) {
                            this.LIZ.set(i, Integer.valueOf(iIntValue));
                            this.LIZ.set(i2, Integer.valueOf(iIntValue3));
                            i = i2;
                        }
                    } else if (iIntValue4 > iIntValue3) {
                        this.LIZ.set(i, Integer.valueOf(iIntValue4));
                        this.LIZ.set(i3, Integer.valueOf(iIntValue3));
                        i = i3;
                    }
                }
            }
            return iIntValue2;
        }
        "Set is empty".toString();
        C2386691IOi.LIZIZ("Set is empty");
        throw null;
    }

    public C2237511Cb4(int i) {
    }

    public final void LIZ(int i) {
        if (!this.LIZ.isEmpty()) {
            if (this.LIZ.get(0).intValue() != i) {
                if (this.LIZ.get(r1.size() - 1).intValue() == i) {
                    return;
                }
            } else {
                return;
            }
        }
        int size = this.LIZ.size();
        this.LIZ.add(Integer.valueOf(i));
        while (size > 0) {
            int i2 = ((size + 1) >>> 1) - 1;
            int iIntValue = this.LIZ.get(i2).intValue();
            if (i <= iIntValue) {
                break;
            }
            this.LIZ.set(size, Integer.valueOf(iIntValue));
            size = i2;
        }
        this.LIZ.set(size, Integer.valueOf(i));
    }
}
