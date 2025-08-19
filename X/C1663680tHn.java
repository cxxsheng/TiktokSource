package X;

import android.view.Surface;
import android.widget.FrameLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0tHn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1663680tHn implements InterfaceC20091213cZ {
    public final FrameLayout a;

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final boolean isUseTextureViewDirectly() {
        return true;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        return this.a;
    }

    public C1663680tHn(FrameLayout playContainer) {
        Intrinsics.checkNotNullParameter(playContainer, "playContainer");
        this.a = playContainer;
    }
}
