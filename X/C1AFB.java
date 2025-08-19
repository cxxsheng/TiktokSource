package X;

import androidx.recyclerview.widget.RecyclerView;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1AFB, reason: invalid class name */
/* loaded from: classes42.dex */
public class C1AFB {
    public final Function1<C1AGW, Boolean> LIZ;
    public final Function1<C1AF7, RecyclerView.ViewHolder> LIZIZ;

    public C1AFB(Function1 typeChecker, Function1 vhCreator) {
        Intrinsics.checkNotNullParameter(typeChecker, "typeChecker");
        Intrinsics.checkNotNullParameter(vhCreator, "vhCreator");
        this.LIZ = typeChecker;
        this.LIZIZ = vhCreator;
    }
}
