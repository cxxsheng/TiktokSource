package X;

import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hGS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1201570hGS extends ViewModel {
    public static final /* synthetic */ int g = 0;
    public final MutableLiveData<C1201590hGU> a = new MutableLiveData<>();
    public final List<InterfaceC1201580hGT> b = new ArrayList();
    public String c;
    public boolean d;
    public C1197360h9f e;
    public long f;

    public final void Yk1(C1197360h9f query, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(query, "query");
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (Math.abs(jCurrentTimeMillis - this.f) > 500) {
            this.f = jCurrentTimeMillis;
            C1201590hGU c1201590hGU = new C1201590hGU(query, z, z2, 8);
            Iterator it = ((ArrayList) this.b).iterator();
            while (it.hasNext()) {
                c1201590hGU = ((InterfaceC1201580hGT) it.next()).LIZ(c1201590hGU);
            }
            this.a.setValue(c1201590hGU);
        }
    }
}
