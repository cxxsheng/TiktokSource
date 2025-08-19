package X;

import io.reactivex.subjects.PublishSubject;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03zT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1066003zT {
    public static final PublishSubject<Unit> LIZ;

    static {
        PublishSubject<Unit> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
    }
}
