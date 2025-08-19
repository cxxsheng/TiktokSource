package X;

import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Uf2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public class C781890Uf2 {
    public final Function1<C0UTF, Boolean> LIZ;
    public final InterfaceC781940Uf7 LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C781890Uf2(Function1<? super C0UTF, Boolean> typePredicate, InterfaceC781940Uf7 configGenerator) {
        Intrinsics.checkNotNullParameter(typePredicate, "typePredicate");
        Intrinsics.checkNotNullParameter(configGenerator, "configGenerator");
        this.LIZ = typePredicate;
        this.LIZIZ = configGenerator;
    }
}
