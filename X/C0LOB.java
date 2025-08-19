package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LOB, reason: invalid class name */
/* loaded from: classes6.dex */
public abstract class C0LOB {
    public InterfaceC549570LaC a;

    public boolean LJIILJJIL() {
        return this instanceof C0LO1;
    }

    public void LJIILLIIL(Aweme aweme) {
        Intrinsics.checkNotNullParameter(aweme, "aweme");
    }

    public void LJIIZILJ() {
    }

    public void LJIJ(C1681590tkg event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    public void LJIJI(String pageName) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
    }

    public final InterfaceC549570LaC LJIILL() {
        InterfaceC549570LaC interfaceC549570LaC = this.a;
        if (interfaceC549570LaC == null) {
            Intrinsics.throwUninitializedPropertyAccessException("_context");
            return null;
        }
        return interfaceC549570LaC;
    }
}
