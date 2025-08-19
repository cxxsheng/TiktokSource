package X;

import java.util.List;

/* renamed from: X.0R95, reason: invalid class name */
/* loaded from: classes9.dex */
public final class C0R95 {
    public List<String> LIZ;
    public List<String> LIZIZ;
    public List<Integer> LIZJ;

    public final boolean LIZ() {
        boolean z;
        boolean z2;
        List<String> list = this.LIZ;
        if (list != null && list.size() != 0) {
            z = false;
        } else {
            z = true;
        }
        List<String> list2 = this.LIZIZ;
        if (list2 != null && list2.size() != 0) {
            z2 = false;
        } else {
            z2 = true;
        }
        List<Integer> list3 = this.LIZJ;
        if (list3 != null && list3.size() != 0 && !z && !z2 && this.LIZJ.size() == this.LIZ.size() && this.LIZJ.size() == this.LIZIZ.size()) {
            return true;
        }
        return false;
    }
}
