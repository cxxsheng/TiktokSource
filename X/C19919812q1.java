package X;

import com.bytedance.imc.resource.model.AdjustType;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.12q1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C19919812q1 extends C1113420eyH {
    public int LIZLLL;
    public int LJII;
    public long LJIIIIZZ;
    public AdjustType LIZJ = AdjustType.ShowAdjust;
    public List<Integer> LJ = new ArrayList();
    public List<String> LJFF = new ArrayList();
    public List<String> LJI = new ArrayList();

    public final int hashCode() {
        return this.LIZ.hashCode();
    }

    public final void LIZJ() {
        ArrayList arrayList = new ArrayList();
        Iterator<C1113400eyF> it = this.LIZIZ.iterator();
        while (it.hasNext()) {
            String str = it.next().LIZIZ;
            if (str != null) {
                arrayList.add(str);
            }
        }
        this.LJFF = arrayList;
    }

    public final boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        Class<?> cls2 = getClass();
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.areEqual(cls2, cls)) {
            return false;
        }
        if (obj != null) {
            if (!(!Intrinsics.areEqual(this.LIZ, ((C1113420eyH) obj).LIZ))) {
                return true;
            }
            return false;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.imc.resource.model.DynamicResource");
    }

    public final boolean LIZLLL(C19919812q1 c19919812q1) {
        if (c19919812q1 == null || this.LIZJ != c19919812q1.LIZJ || this.LIZLLL != c19919812q1.LIZLLL || this.LJFF.size() != c19919812q1.LJFF.size()) {
            return true;
        }
        int size = this.LJFF.size();
        for (int i = 0; i < size; i++) {
            if (!Intrinsics.areEqual(this.LJFF.get(i), c19919812q1.LJFF.get(i))) {
                return true;
            }
        }
        return false;
    }

    public final void LIZIZ(C19919812q1 oldDynamicResource) {
        Intrinsics.checkNotNullParameter(oldDynamicResource, "oldDynamicResource");
        this.LJI = new ArrayList();
        this.LJ = new ArrayList();
        for (String str : oldDynamicResource.LJI) {
            if (this.LJFF.contains(str)) {
                this.LJI.add(str);
            }
        }
        ArrayList arrayList = new ArrayList();
        Iterator<String> it = this.LJFF.iterator();
        while (it.hasNext()) {
            arrayList.add(it.next());
        }
        for (String str2 : this.LJI) {
            arrayList.remove(str2);
            AdjustType isAdjust = this.LIZJ;
            Intrinsics.checkNotNullParameter(isAdjust, "$this$isAdjust");
            if (isAdjust == AdjustType.ShowAdjust || isAdjust == AdjustType.ClickAdjust || isAdjust == AdjustType.CloseAdjust) {
                arrayList.add(str2);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            this.LJ.add(Integer.valueOf(this.LJFF.indexOf(it2.next())));
        }
    }
}
