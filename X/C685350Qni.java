package X;

import java.util.LinkedList;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Qni, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C685350Qni {
    public final LinkedList<C685330Qng> LIZ = new LinkedList<>();

    public final void LIZ(C685330Qng item, Function0 predict) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(predict, "predict");
        if (!((Boolean) predict.invoke()).booleanValue()) {
            return;
        }
        this.LIZ.addLast(item);
    }
}
