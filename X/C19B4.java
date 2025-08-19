package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.19B4, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19B4 {
    public final InterfaceC938890aQm LIZ;
    public final Function0<C19B6> LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C19B4(InterfaceC938890aQm config, Function0<? extends C19B6> modelFactory) {
        Intrinsics.checkNotNullParameter(config, "config");
        Intrinsics.checkNotNullParameter(modelFactory, "modelFactory");
        this.LIZ = config;
        this.LIZIZ = modelFactory;
    }
}
