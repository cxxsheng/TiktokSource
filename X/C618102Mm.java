package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Mm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C618102Mm extends AbstractC617902Mk<String> implements InterfaceC617502Mg {
    public final String LIZIZ;

    @Override // X.InterfaceC617502Mg
    public final String getDataType() {
        return this.LIZIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C618102Mm(String value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
        this.LIZIZ = "string";
    }
}
