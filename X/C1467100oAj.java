package X;

import io.reactivex.subjects.PublishSubject;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oAj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1467100oAj {
    public float LIZ;
    public final PublishSubject<Float> LIZIZ;
    public final List<C1467420oBF> LIZJ;

    public C1467100oAj() {
        PublishSubject<Float> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZIZ = publishSubjectCreate;
        this.LIZJ = new ArrayList();
    }
}
