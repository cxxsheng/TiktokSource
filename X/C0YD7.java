package X;

import androidx.lifecycle.ViewModel;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0YD7, reason: invalid class name */
/* loaded from: classes15.dex */
public final class C0YD7 extends ViewModel implements C0YD9 {
    public final Map<String, C0YD8> a = new LinkedHashMap();
    public final Map<String, Integer> b = new LinkedHashMap();
    public int c;
    public String d;

    public C0YD7() {
        new ArrayList();
        this.c = -1;
        this.d = "";
    }

    public final void Zk1(int i) {
        if (i != -1) {
            this.c = i;
        }
    }

    public final int Yk1(String str) {
        Integer numValueOf;
        WeakReference<C0YD4> weakReference;
        C0YD4 c0yd4;
        C0YD4 c0yd42;
        if (this.c < 0 || this.a.size() == 0) {
            return 0;
        }
        C0YD8 c0yd8 = (C0YD8) ((LinkedHashMap) this.a).get(this.d);
        if (c0yd8 != null) {
            numValueOf = Integer.valueOf(c0yd8.LIZIZ);
        } else {
            numValueOf = null;
        }
        int i = this.c;
        if (numValueOf == null || i != numValueOf.intValue()) {
            return 0;
        }
        C0YD8 c0yd82 = (C0YD8) ((LinkedHashMap) this.a).get(str);
        if (c0yd82 != null) {
            WeakReference<C0YD4> weakReference2 = c0yd82.LIZJ;
            if (weakReference2 == null || (c0yd42 = weakReference2.get()) == null) {
                return 0;
            }
            return c0yd42.getItemOffset();
        }
        C0YD8 c0yd83 = (C0YD8) ((LinkedHashMap) this.a).get(this.d);
        if (c0yd83 == null || (weakReference = c0yd83.LIZJ) == null || (c0yd4 = weakReference.get()) == null) {
            return 0;
        }
        return c0yd4.getItemOffset();
    }

    @Override // X.C0YD9
    public final void pj0(int i, C0YD8 enterInfo, String str) {
        Intrinsics.checkNotNullParameter(enterInfo, "enterInfo");
        if (str != null && str.length() > 0) {
            this.a.put(str, enterInfo);
            this.b.put(str, Integer.valueOf(i));
            this.d = str;
        }
    }
}
