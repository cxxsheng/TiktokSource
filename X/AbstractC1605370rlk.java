package X;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rlk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public abstract class AbstractC1605370rlk implements InterfaceC1605430rlq {
    public final List<InterfaceC1605490rlw> LIZ = new ArrayList();

    @Override // X.InterfaceC1605430rlq
    public final int LIZ() {
        return ((ArrayList) this.LIZ).size();
    }

    @Override // X.InterfaceC1605430rlq
    public final boolean LIZIZ(InterfaceC1605490rlw callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        Iterator it = ((ArrayList) this.LIZ).iterator();
        if (it.hasNext() && Intrinsics.areEqual(it.next(), callback)) {
            return true;
        }
        return false;
    }

    @Override // X.InterfaceC1605430rlq
    public final boolean LIZJ(InterfaceC1605490rlw callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<InterfaceC1605490rlw> list = this.LIZ;
        if (list != null && !((ArrayList) list).isEmpty()) {
            Iterator it = ((ArrayList) this.LIZ).iterator();
            while (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), callback)) {
                    it.remove();
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean LIZLLL(C1605360rlj callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        List<InterfaceC1605490rlw> list = this.LIZ;
        boolean z = false;
        if (list == null) {
            return false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (true) {
            if (it.hasNext()) {
                if (Intrinsics.areEqual(it.next(), callback)) {
                    z = true;
                    break;
                }
            } else {
                ((ArrayList) this.LIZ).add(callback);
                break;
            }
        }
        return !z;
    }
}
