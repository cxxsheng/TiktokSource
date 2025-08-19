package X;

import android.view.ViewGroup;
import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FVv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2312201FVv {
    public final ViewGroup LIZ;
    public final boolean LIZIZ;
    public final C1FW2 LIZJ;
    public ViewGroup LIZLLL;
    public final PublishSubject LJ;

    public C2312201FVv(ViewGroup root, boolean z, Function1<? super C1FW2, Unit> function1) {
        Intrinsics.checkNotNullParameter(root, "root");
        this.LIZ = root;
        this.LIZIZ = z;
        C1FW2 c1fw2 = new C1FW2();
        this.LIZJ = c1fw2;
        if (function1 != null) {
            function1.invoke(c1fw2);
        }
        PublishSubject publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LJ = publishSubjectCreate;
    }
}
