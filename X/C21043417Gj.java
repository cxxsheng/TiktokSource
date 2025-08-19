package X;

import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;

/* renamed from: X.17Gj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21043417Gj {
    public final InterfaceC792240Uvj LIZ;

    public C21043417Gj(C21043517Gk build) {
        Intrinsics.checkNotNullParameter(build, "build");
        InterfaceC792240Uvj interfaceC792240Uvj = build.LIZ;
        this.LIZ = interfaceC792240Uvj == null ? new InterfaceC792240Uvj() { // from class: X.0XTo
            @Override // X.InterfaceC792240Uvj
            public final <T> void LIZ(String fileName, KClass<T> clazz, Function1<? super T, Unit> onSuccess, Function1<? super Throwable, Unit> onFail) {
                Intrinsics.checkNotNullParameter(fileName, "fileName");
                Intrinsics.checkNotNullParameter(clazz, "clazz");
                Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
                Intrinsics.checkNotNullParameter(onFail, "onFail");
                onFail.invoke(new Error("empty"));
            }
        } : interfaceC792240Uvj;
    }
}
