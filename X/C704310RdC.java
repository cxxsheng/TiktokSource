package X;

import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0RdC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C704310RdC {
    public final PublishSubject<Unit> LIZ;
    public final PublishSubject<Unit> LIZIZ;
    public InterfaceC705330Req LIZJ;

    public C704310RdC() {
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZ = publishSubjectCreate;
        PublishSubject<Unit> publishSubjectCreate2 = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate2, "create(...)");
        this.LIZIZ = publishSubjectCreate2;
    }
}
