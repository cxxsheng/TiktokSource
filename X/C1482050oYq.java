package X;

import com.bytedance.android.live.browser.webview.IFullScreenWebPageBuilder;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0oYq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1482050oYq implements InterfaceC21094517a0 {
    public final IFullScreenWebPageBuilder LIZ;

    @Override // X.InterfaceC21094517a0
    public final C1482050oYq LIZ() {
        this.LIZ.setHideNavBar(true);
        return this;
    }

    public final void LIZIZ() {
        this.LIZ.jump();
    }

    @Override // X.InterfaceC21094517a0
    public final C1482050oYq setTitle(String str) {
        this.LIZ.setTitle(str);
        return this;
    }

    public C1482050oYq(IFullScreenWebPageBuilder builder) {
        Intrinsics.checkNotNullParameter(builder, "builder");
        this.LIZ = builder;
    }
}
