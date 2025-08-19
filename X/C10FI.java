package X;

import com.bytedance.ies.fluent.net.RequestType;
import io.reactivex.functions.Predicate;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.10FI, reason: invalid class name */
/* loaded from: classes33.dex */
public final /* synthetic */ class C10FI implements Predicate {
    @Override // io.reactivex.functions.Predicate
    public final boolean test(Object obj) {
        C1ADL it = (C1ADL) obj;
        Intrinsics.checkNotNullParameter(it, "it");
        if (it.LIZ.LIZ() != RequestType.INIT && it.LIZ.LIZ() != RequestType.REFRESH) {
            return false;
        }
        return true;
    }
}
