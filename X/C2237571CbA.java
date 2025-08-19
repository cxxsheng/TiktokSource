package X;

import android.view.View;
import com.bytedance.ies.xelement.picker.view.WheelView;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.1CbA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237571CbA {
    public final View LIZ;
    public List<List<String>> LIZJ;
    public InterfaceC2237581CbB LJ;
    public C2296171EnU LJFF;
    public final List<WheelView> LIZIZ = new ArrayList();
    public final List<Integer> LIZLLL = new ArrayList();

    public C2237571CbA(View view) {
        this.LIZ = view;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v0, types: [java.util.List<java.lang.Integer>] */
    /* JADX WARN: Type inference failed for: r6v1, types: [java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v2, types: [java.util.ArrayList] */
    public final void LIZ(List<Integer> list) {
        if (this.LIZJ == null) {
            ((ArrayList) this.LIZLLL).clear();
            return;
        }
        if (list == 0) {
            list = new ArrayList<>();
            for (int i = 0; i < this.LIZJ.size(); i++) {
                list.add(0);
            }
        }
        Iterator it = list.iterator();
        while (it.hasNext()) {
            if (it.next() == null) {
                throw new IllegalArgumentException("index can not be null");
            }
        }
        for (int i2 = 0; i2 < ((ArrayList) this.LIZIZ).size(); i2++) {
            WheelView wheelView = (WheelView) ((ArrayList) this.LIZIZ).get(i2);
            if (i2 < list.size()) {
                int iIntValue = ((Integer) list.get(i2)).intValue();
                List<List<String>> list2 = this.LIZJ;
                if (list2 != null && i2 < list2.size() && iIntValue < this.LIZJ.get(i2).size()) {
                    wheelView.setCurrentIndex(iIntValue);
                } else {
                    list.set(i2, 0);
                    wheelView.setCurrentIndex(0);
                }
            } else {
                wheelView.setCurrentIndex(0);
            }
        }
        ((ArrayList) this.LIZLLL).clear();
        ((ArrayList) this.LIZLLL).addAll(list);
    }
}
