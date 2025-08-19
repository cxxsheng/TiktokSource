package X;

import com.bytedance.android.ecom.arch.expr.ISlcExprEnv;
import com.bytedance.android.ecom.arch.expr.ISlcExprFunc;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.Map;
import kotlin.TypeCastException;
import kotlin.collections.ArraysKt___ArraysJvmKt;

/* renamed from: X.1GIQ, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1GIQ {
    public int LIZ;
    public final C21287018Cb<Object> LIZIZ = new C21287018Cb<>();
    public final C1GIR LIZJ;
    public final Map<String, Object> LIZLLL;
    public final ISlcExprEnv LJ;

    public final Object LJ() {
        return this.LIZJ.LIZIZ.get(LIZLLL());
    }

    public final int LIZLLL() {
        C1GIX c1gix = this.LIZJ.LIZ;
        int i = this.LIZ;
        this.LIZ = i + 1;
        byte bLIZIZ = c1gix.LIZIZ(i);
        C1GIX c1gix2 = this.LIZJ.LIZ;
        int i2 = this.LIZ;
        this.LIZ = i2 + 1;
        return (bLIZIZ << 8) | (c1gix2.LIZIZ(i2) & 255);
    }

    public final void LIZIZ() {
        C1GIX c1gix = this.LIZJ.LIZ;
        int i = this.LIZ;
        this.LIZ = i + 1;
        byte bLIZIZ = c1gix.LIZIZ(i);
        C21287018Cb<Object> c21287018Cb = this.LIZIZ;
        int size = c21287018Cb.LIZ.size();
        List<Object> listSubList = c21287018Cb.LIZ.subList(size - bLIZIZ, size);
        ArrayList arrayList = null;
        if (!listSubList.isEmpty()) {
            ArrayList arrayList2 = new ArrayList();
            int size2 = listSubList.size();
            boolean z = false;
            for (int i2 = 0; i2 < size2; i2++) {
                Object obj = listSubList.get(i2);
                if (obj instanceof List) {
                    arrayList2.addAll((Collection) obj);
                } else if (obj instanceof Object[]) {
                    arrayList2.addAll(ArraysKt___ArraysJvmKt.asList((Object[]) obj));
                } else if (obj != null) {
                    arrayList2.add(obj);
                }
                z = true;
            }
            if (z) {
                arrayList = arrayList2;
            }
        }
        listSubList.clear();
        this.LIZIZ.LIZ.add(arrayList);
    }

    public final void LIZ(boolean z) {
        Object objLJ;
        if (z) {
            objLJ = LJ();
        } else {
            C1GIR c1gir = this.LIZJ;
            List<Object> list = c1gir.LIZIZ;
            C1GIX c1gix = c1gir.LIZ;
            int i = this.LIZ;
            this.LIZ = i + 1;
            objLJ = list.get(c1gix.LIZIZ(i));
        }
        if (objLJ != null) {
            C1GIX c1gix2 = this.LIZJ.LIZ;
            int i2 = this.LIZ;
            this.LIZ = i2 + 1;
            byte bLIZIZ = c1gix2.LIZIZ(i2);
            C21287018Cb<Object> c21287018Cb = this.LIZIZ;
            int size = c21287018Cb.LIZ.size();
            List<Object> listSubList = c21287018Cb.LIZ.subList(size - bLIZIZ, size);
            Object objExecute = ((ISlcExprFunc) objLJ).execute(this.LJ, listSubList);
            listSubList.clear();
            this.LIZIZ.LIZ.add(objExecute);
            return;
        }
        throw new TypeCastException("null cannot be cast to non-null type com.bytedance.android.ecom.arch.expr.ISlcExprFunc");
    }

    public final void LIZJ(boolean z) {
        int i;
        Object objLJ;
        if (z) {
            i = 2;
        } else {
            i = 1;
        }
        ArrayList<Object> arrayList = this.LIZIZ.LIZ;
        Object obj = arrayList.get(arrayList.size() - 1);
        if (obj != null) {
            if (!(obj instanceof Map)) {
                obj = null;
            }
            Map map = (Map) obj;
            if (map != null) {
                if (z) {
                    objLJ = LJ();
                } else {
                    C1GIR c1gir = this.LIZJ;
                    List<Object> list = c1gir.LIZIZ;
                    C1GIX c1gix = c1gir.LIZ;
                    int i2 = this.LIZ;
                    this.LIZ = i2 + 1;
                    objLJ = list.get(c1gix.LIZIZ(i2));
                }
                Object obj2 = map.get(objLJ);
                ArrayList<Object> arrayList2 = this.LIZIZ.LIZ;
                arrayList2.set(arrayList2.size() - 1, obj2);
                return;
            }
            this.LIZ += i;
            ArrayList<Object> arrayList3 = this.LIZIZ.LIZ;
            arrayList3.set(arrayList3.size() - 1, null);
            return;
        }
        this.LIZ += i;
    }

    public C1GIQ(C1GIR c1gir, Map map, C1895960zKR c1895960zKR) {
        this.LIZJ = c1gir;
        this.LIZLLL = map;
        this.LJ = c1895960zKR;
    }
}
