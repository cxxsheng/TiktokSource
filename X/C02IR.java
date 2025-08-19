package X;

import java.util.Collection;
import java.util.List;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.02IR, reason: invalid class name */
/* loaded from: classes.dex */
public final class C02IR implements Function3<Integer, List<C1878440ysB>, List<C1878440ysB>, Unit> {
    public final /* synthetic */ Ref.IntRef a;
    public final /* synthetic */ Ref.ObjectRef<List<C1878440ysB>> b;
    public final /* synthetic */ Ref.ObjectRef<List<C1878440ysB>> c;

    public C02IR(Ref.IntRef intRef, Ref.ObjectRef<List<C1878440ysB>> objectRef, Ref.ObjectRef<List<C1878440ysB>> objectRef2) {
        this.a = intRef;
        this.b = objectRef;
        this.c = objectRef2;
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [T, java.util.List] */
    /* JADX WARN: Type inference failed for: r0v5, types: [T, java.util.List] */
    @Override // kotlin.jvm.functions.Function3
    public final Unit invoke(Integer num, List<C1878440ysB> list, List<C1878440ysB> list2) {
        int iIntValue = num.intValue();
        List<C1878440ysB> oneExtra = list;
        List<C1878440ysB> twoExtra = list2;
        Intrinsics.checkNotNullParameter(oneExtra, "oneExtra");
        Intrinsics.checkNotNullParameter(twoExtra, "twoExtra");
        Ref.IntRef intRef = this.a;
        if (iIntValue < intRef.element) {
            intRef.element = iIntValue;
            this.b.element = CollectionsKt___CollectionsKt.toMutableList((Collection) oneExtra);
            this.c.element = CollectionsKt___CollectionsKt.toMutableList((Collection) twoExtra);
        }
        return Unit.INSTANCE;
    }
}
