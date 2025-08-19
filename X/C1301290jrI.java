package X;

import io.reactivex.subjects.PublishSubject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jrI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1301290jrI {
    public static final PublishSubject<Boolean> LIZ;

    static {
        PublishSubject<Boolean> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        LIZ = publishSubjectCreate;
    }
}
