package X;

import androidx.lifecycle.MutableLiveData;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07TQ, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C07TQ implements C07TY {
    public final MutableLiveData<Integer> LIZ;
    public C07TU LIZIZ;
    public final Map<Integer, List<C07TZ>> LIZJ;

    public C07TQ() {
        MutableLiveData<Integer> mutableLiveData = new MutableLiveData<>();
        mutableLiveData.setValue(-1);
        this.LIZ = mutableLiveData;
        this.LIZJ = new LinkedHashMap();
    }

    @Override // X.C07TY
    public final List<C07TZ> LIZ(int i) {
        return LIZIZ(i, this.LIZJ);
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.07TU] */
    public final void LIZJ(final int i) {
        Integer value = this.LIZ.getValue();
        if (value != null && i == value.intValue()) {
            return;
        }
        C07TU c07tu = this.LIZIZ;
        if (c07tu != null) {
            c07tu.LIZIZ();
        }
        InterfaceC1909107Ta.LIZ.getClass();
        ?? r0 = new InterfaceC1909107Ta(i, this) { // from class: X.07TU
            public final C07TY LIZIZ;
            public final int LIZJ;

            public final void LIZ() {
                Iterator<T> it = this.LIZIZ.LIZ(this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((C07TZ) it.next()).LIZ();
                }
            }

            public final void LIZIZ() {
                Iterator<T> it = this.LIZIZ.LIZ(this.LIZJ).iterator();
                while (it.hasNext()) {
                    ((C07TZ) it.next()).LIZIZ();
                }
            }

            {
                Intrinsics.checkNotNullParameter(this, "replayPaidStateHolder");
                this.LIZIZ = this;
                this.LIZJ = i;
            }
        };
        this.LIZIZ = r0;
        r0.LIZ();
        this.LIZ.setValue(Integer.valueOf(i));
    }

    public static List LIZIZ(int i, Map map) {
        LinkedHashMap linkedHashMap = (LinkedHashMap) map;
        List list = (List) linkedHashMap.get(Integer.valueOf(i));
        if (list == null) {
            linkedHashMap.put(Integer.valueOf(i), new ArrayList());
            return LIZIZ(i, linkedHashMap);
        }
        return list;
    }
}
