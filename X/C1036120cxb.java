package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cxb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public class C1036120cxb {
    public C19409410pt a;

    public void LIZJ() {
    }

    public final C19409410pt LIZ() {
        C19409410pt c19409410pt = this.a;
        if (c19409410pt != null) {
            return c19409410pt;
        }
        Intrinsics.throwUninitializedPropertyAccessException("context");
        return null;
    }

    public void LIZIZ(C19409410pt context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = context;
    }
}
