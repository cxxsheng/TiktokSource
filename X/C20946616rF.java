package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS521S0100000_43;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.16rF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20946616rF<T> {
    public final List<InterfaceC20946516rE<T>> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C20946616rF(List<? extends InterfaceC20946516rE<T>> processorList) {
        Intrinsics.checkNotNullParameter(processorList, "processorList");
        this.LIZ = processorList;
    }

    public final void LIZ(T t2) {
        Ref.ObjectRef objectRef = new Ref.ObjectRef();
        objectRef.element = t2;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        Iterator<T> it = this.LIZ.iterator();
        while (it.hasNext()) {
            ((InterfaceC20946516rE) it.next()).LIZ(objectRef.element, new AObjectS521S0100000_43(booleanRef, 230), new AObjectS332S0100000_43(objectRef, 508));
            if (booleanRef.element) {
                return;
            }
        }
    }
}
