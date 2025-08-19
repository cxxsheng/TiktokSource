package X;

import com.bytedance.dux.text.DuxTextView;
import com.ss.android.ugc.aweme.kiwi.model.QModel;
import com.ss.android.ugc.aweme.o.collect.iconstyle.IconCollectOrientation;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0l1D, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1345880l1D {
    public final IconCollectOrientation LIZ;
    public final Function1<QModel, DuxTextView.TextSpec> LIZIZ;
    public final Function2<QModel, C1074740dxt, Unit> LIZJ;
    public final boolean LIZLLL;
    public final boolean LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1345880l1D(IconCollectOrientation orientation, Function1<? super QModel, ? extends DuxTextView.TextSpec> function1, Function2<? super QModel, ? super C1074740dxt, Unit> function2, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(orientation, "orientation");
        this.LIZ = orientation;
        this.LIZIZ = function1;
        this.LIZJ = function2;
        this.LIZLLL = z;
        this.LJ = z2;
    }
}
