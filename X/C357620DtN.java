package X;

import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DtN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C357620DtN {
    public final Function0<WeakReference<C358220DuL>> LIZ;
    public final Function1<WeakReference<C358220DuL>, Unit> LIZIZ;
    public final Function1<String, Unit> LIZJ;
    public final Function1<Boolean, Unit> LIZLLL;
    public final Function1<Integer, Unit> LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C357620DtN(Function0<? extends WeakReference<C358220DuL>> getExpandProductCard, Function1<? super WeakReference<C358220DuL>, Unit> setExpandProductCard, Function1<? super String, Unit> setSelectedTabType, Function1<? super Boolean, Unit> setHasCounterExpand, Function1<? super Integer, Unit> updateBackToTopButtonBottom) {
        Intrinsics.checkNotNullParameter(getExpandProductCard, "getExpandProductCard");
        Intrinsics.checkNotNullParameter(setExpandProductCard, "setExpandProductCard");
        Intrinsics.checkNotNullParameter(setSelectedTabType, "setSelectedTabType");
        Intrinsics.checkNotNullParameter(setHasCounterExpand, "setHasCounterExpand");
        Intrinsics.checkNotNullParameter(updateBackToTopButtonBottom, "updateBackToTopButtonBottom");
        this.LIZ = getExpandProductCard;
        this.LIZIZ = setExpandProductCard;
        this.LIZJ = setSelectedTabType;
        this.LIZLLL = setHasCounterExpand;
        this.LJ = updateBackToTopButtonBottom;
    }
}
