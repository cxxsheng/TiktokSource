package X;

import io.reactivex.disposables.Disposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0E2p, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C362400E2p {
    public static final Disposable LIZ(Disposable disposable, InterfaceC362410E2q disposableContext) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        Intrinsics.checkNotNullParameter(disposableContext, "disposableContext");
        return disposableContext.add(disposable);
    }
}
