package X;

import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0rnY, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1606490rnY {
    public static final PublishSubject<Throwable> LIZ;

    static {
        PublishSubject<Throwable> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create()");
        LIZ = publishSubjectCreate;
    }
}
