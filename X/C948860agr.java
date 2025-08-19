package X;

import com.relax.relaxframework.RxElementImpl;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0agr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948860agr<T> {
    public final InterfaceC949780aiL LIZ;
    public T LIZIZ;
    public int LIZJ;
    public C948300afx LIZLLL;
    public final Function1<? super Function1<? super T, ? extends T>, Unit> LJ;
    public final Function1<? super Function1<? super Integer, Integer>, Unit> LJFF;
    public final RxElementImpl LJI;
    public int LJII;

    /* JADX WARN: Multi-variable type inference failed */
    public C948860agr(InterfaceC949780aiL root, Object obj, int i, C948300afx currentItemProps, Function1 itemSetter, Function1 indexSetter, RxElementImpl element) {
        Intrinsics.checkNotNullParameter(root, "root");
        Intrinsics.checkNotNullParameter(currentItemProps, "currentItemProps");
        Intrinsics.checkNotNullParameter(itemSetter, "itemSetter");
        Intrinsics.checkNotNullParameter(indexSetter, "indexSetter");
        Intrinsics.checkNotNullParameter(element, "element");
        this.LIZ = root;
        this.LIZIZ = obj;
        this.LIZJ = i;
        this.LIZLLL = currentItemProps;
        this.LJ = itemSetter;
        this.LJFF = indexSetter;
        this.LJI = element;
        this.LJII = 0;
    }
}
