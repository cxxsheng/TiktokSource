package X;

import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PHG, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0PHG {
    public static final PublishSubject<Throwable> LIZ;

    static {
        PublishSubject<Throwable> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        LIZ = publishSubjectCreate;
    }
}
