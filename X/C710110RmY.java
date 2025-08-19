package X;

import com.bytedance.objectcontainer.ObjectContainer;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.Objects;

/* renamed from: X.0RmY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C710110RmY<T> {
    public final ObjectContainer LIZ;
    public final AbstractC716790RxK<T> LIZIZ;
    public final InterfaceC709390RlO LIZJ;

    public final Object[] LIZ() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C710110RmY) {
            return CheckNpe.checkEqual(((C710110RmY) obj).LIZ(), LIZ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("ProviderHolder:%s,%s,%s", LIZ());
    }

    public C710110RmY(ObjectContainer objectContainer, AbstractC716790RxK<T> abstractC716790RxK, InterfaceC709390RlO interfaceC709390RlO) {
        this.LIZ = objectContainer;
        this.LIZIZ = abstractC716790RxK;
        this.LIZJ = interfaceC709390RlO;
    }
}
