package X;

import android.view.Surface;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import com.bytedance.ies.ugc.classroom_host_impl.video.EPSimVideoPlayer;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13r7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20181413r7 implements InterfaceC20091213cZ {
    public final /* synthetic */ ViewGroup a;
    public final /* synthetic */ EPSimVideoPlayer b;

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ Surface getSurface() {
        return null;
    }

    @Override // X.InterfaceC20091213cZ
    public final /* synthetic */ boolean useForSharePlayer() {
        return false;
    }

    @Override // X.InterfaceC20091213cZ
    public final boolean isUseTextureViewDirectly() {
        this.b.getClass();
        return true;
    }

    @Override // X.InterfaceC20091213cZ
    public final FrameLayout getPlayViewContainer() {
        ViewGroup viewGroup = this.a;
        Intrinsics.checkNotNull(viewGroup, "null cannot be cast to non-null type android.widget.FrameLayout");
        return (FrameLayout) viewGroup;
    }

    public C20181413r7(ViewGroup viewGroup, EPSimVideoPlayer ePSimVideoPlayer) {
        this.a = viewGroup;
        this.b = ePSimVideoPlayer;
    }
}
