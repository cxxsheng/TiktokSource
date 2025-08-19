package X;

import io.reactivex.subjects.PublishSubject;
import java.io.File;
import kotlin.Result;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1DWA, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DWA {
    public File LIZ;
    public boolean LIZIZ;
    public final PublishSubject<Result<File>> LIZJ;

    public C1DWA() {
        PublishSubject<Result<File>> publishSubjectCreate = PublishSubject.create();
        Intrinsics.checkNotNullExpressionValue(publishSubjectCreate, "create(...)");
        this.LIZJ = publishSubjectCreate;
    }
}
