package X;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1F4Q, reason: invalid class name */
/* loaded from: classes47.dex */
public final class C1F4Q<T> extends C1F4M<T> {
    public final C11IG<T> LIZIZ;
    public final C1F42<T> LIZJ;

    @Override // X.C1F4M, X.C1F4H
    public final C11IG<T> LIZ() {
        return this.LIZIZ;
    }

    @Override // X.C1F4M, X.C1F4H
    public final C1F42<T> parser() {
        return this.LIZJ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1F4Q(List<? extends C1F4J<? super T>> formats) {
        super(formats);
        Intrinsics.checkNotNullParameter(formats, "formats");
        this.LIZIZ = super.LIZ();
        this.LIZJ = super.parser();
    }
}
