package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1E1q, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public abstract class AbstractC2278871E1q implements C1E23 {
    public final Function0<InterfaceC2278951E1y> LIZ;

    @Override // X.C1E23
    public final C1E26 LIZ() {
        C1E23 openingChatView;
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZ.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            return openingChatView.LIZ();
        }
        return null;
    }

    @Override // X.C1E23
    public final C1E26 LIZIZ() {
        C1E23 openingChatView;
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZ.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            return openingChatView.LIZIZ();
        }
        return null;
    }

    @Override // X.C1E23
    public final void LIZJ() {
        C1E23 openingChatView;
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZ.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            openingChatView.LIZJ();
        }
    }

    @Override // X.C1E23
    public final C1E26 LJ() {
        C1E23 openingChatView;
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZ.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            return openingChatView.LJ();
        }
        return null;
    }

    @Override // X.C1E23
    public final void LJFF() {
        C1E23 openingChatView;
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZ.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            openingChatView.LJFF();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AbstractC2278871E1q(Function0<? extends InterfaceC2278951E1y> playerViewProvider) {
        Intrinsics.checkNotNullParameter(playerViewProvider, "playerViewProvider");
        this.LIZ = playerViewProvider;
    }

    @Override // X.C1E23
    public void LIZLLL(float f) {
        C1E23 openingChatView;
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZ.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            openingChatView.LIZLLL(f);
        }
    }

    @Override // X.C1E23
    public final void LJI(String content) {
        C1E23 openingChatView;
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZ.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            openingChatView.LJI(content);
        }
    }

    @Override // X.C1E23
    public final void setVisible(boolean z) {
        C1E23 openingChatView;
        InterfaceC2278951E1y interfaceC2278951E1yInvoke = this.LIZ.invoke();
        if (interfaceC2278951E1yInvoke != null && (openingChatView = interfaceC2278951E1yInvoke.getOpeningChatView()) != null) {
            openingChatView.setVisible(z);
        }
    }
}
