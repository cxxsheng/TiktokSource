package X;

import android.app.Application;
import java.util.Iterator;
import java.util.List;

/* renamed from: X.0IHM, reason: invalid class name */
/* loaded from: classes3.dex */
public abstract class C0IHM extends C0IHK {
    public List<C0IHK> LIZ;
    public C0IHN LIZIZ;

    public abstract List<C0IHK> LJFF();

    @Override // X.C0IHK
    public final void LIZLLL() {
        Iterator<C0IHK> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL();
        }
    }

    @Override // X.C0IHK
    public final void LIZJ(Application application) {
        List<C0IHK> listLJFF = LJFF();
        this.LIZ = listLJFF;
        Iterator<C0IHK> it = listLJFF.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(application);
        }
    }
}
