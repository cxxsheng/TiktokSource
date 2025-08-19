package X;

import com.bytedance.android.bst.impl.ext.ExtKt;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.util.ArrayList;
import java.util.NoSuchElementException;

/* renamed from: X.1F2r, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2304621F2r<T> {
    public static final /* synthetic */ int LIZLLL = 0;
    public final Object LIZ = new Object();
    public final ArrayList<T> LIZIZ = new ArrayList<>();
    public final InterfaceC2304631F2s<T> LIZJ;

    public final T LIZ() {
        T tCreate;
        synchronized (this.LIZ) {
            if (this.LIZIZ.size() > 0) {
                ArrayList<T> arrayList = this.LIZIZ;
                TransmitHandler transmitHandler = ExtKt.LIZ;
                if (!arrayList.isEmpty()) {
                    tCreate = arrayList.remove(0);
                } else {
                    throw new NoSuchElementException("List is empty.");
                }
            } else {
                tCreate = this.LIZJ.create();
            }
            this.LIZJ.LIZIZ(tCreate);
        }
        return tCreate;
    }

    public C2304621F2r(InterfaceC2304631F2s<T> interfaceC2304631F2s) {
        this.LIZJ = interfaceC2304631F2s;
    }

    public final void LIZIZ(T t2) {
        synchronized (this.LIZ) {
            this.LIZJ.LIZ(t2);
            this.LIZIZ.add(t2);
        }
    }
}
