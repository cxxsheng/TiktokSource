package X;

import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.103T, reason: invalid class name */
/* loaded from: classes33.dex */
public final class C103T {
    public static final PublishSubject<C103U> LIZ;

    static {
        PublishSubject<C103U> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
    }
}
