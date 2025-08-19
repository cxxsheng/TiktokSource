package X;

import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cqr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1031940cqr implements InterfaceC1031930cqq {
    public final HashSet<InterfaceC1031930cqq> LIZ = new HashSet<>();

    @Override // X.InterfaceC1031930cqq
    public final void LIZ(C1031950cqs param, String dislikeReason, List<Integer> list) {
        Intrinsics.checkNotNullParameter(param, "param");
        Intrinsics.checkNotNullParameter(dislikeReason, "dislikeReason");
        Iterator<InterfaceC1031930cqq> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().LIZ(param, dislikeReason, list);
        }
    }
}
