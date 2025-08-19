package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ORl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C623660ORl {
    public static final Disposable LIZ(Disposable disposable, InterfaceC623690ORo disposableContext) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(disposableContext, "disposableContext");
        return disposableContext.add(disposable);
    }
}
