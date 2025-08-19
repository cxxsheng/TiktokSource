package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0VV0, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VV0 implements InterfaceC802930VUy {
    public final CharSequence a;
    public final Integer b;

    @Override // X.InterfaceC802930VUy
    public final CharSequence getText() {
        return this.a;
    }

    public C0VV0(CharSequence content, Integer num) {
        Intrinsics.checkNotNullParameter(content, "content");
        this.a = content;
        this.b = num;
    }
}
