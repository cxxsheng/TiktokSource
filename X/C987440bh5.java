package X;

import android.graphics.drawable.Animatable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.bytedance.locallife.aweme.groupon.container.impl.components.NearbyC2BackgroundComponent;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bh5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C987440bh5 implements ImageDisplayListener {
    public String LIZIZ;
    public final /* synthetic */ NearbyC2BackgroundComponent LIZJ;
    public final /* synthetic */ InterfaceC973680bKt LIZLLL;

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageFailed(Uri uri, Throwable th) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onIntermediateImageSet(Uri uri, ImageInfo imageInfo) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onRelease(Uri uri) {
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onStart(Uri uri, View view) {
    }

    public C987440bh5(NearbyC2BackgroundComponent nearbyC2BackgroundComponent, InterfaceC973680bKt interfaceC973680bKt) {
        this.LIZJ = nearbyC2BackgroundComponent;
        this.LIZLLL = interfaceC973680bKt;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        InterfaceC981130bWu interfaceC981130bWuLJ;
        ViewGroup viewGroupLIZ;
        Drawable background;
        this.LIZJ.LJIJ("");
        this.LIZJ.j = null;
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.LIZLLL.LIZ();
        if (interfaceC981650bXkLIZ != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null && (viewGroupLIZ = interfaceC981130bWuLJ.LIZ()) != null && (background = viewGroupLIZ.getBackground()) != null) {
            background.setAlpha(255);
        }
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        InterfaceC981130bWu interfaceC981130bWuLJ;
        ViewGroup viewGroupLIZ;
        Drawable background;
        if (!Intrinsics.areEqual(this.LIZJ.j, this.LIZIZ)) {
            NearbyC2BackgroundComponent nearbyC2BackgroundComponent = this.LIZJ;
            String str = this.LIZIZ;
            if (str == null) {
                str = "";
            }
            nearbyC2BackgroundComponent.LJIJ(str);
            this.LIZJ.j = this.LIZIZ;
        }
        InterfaceC981650bXk interfaceC981650bXkLIZ = this.LIZLLL.LIZ();
        if (interfaceC981650bXkLIZ != null && (interfaceC981130bWuLJ = interfaceC981650bXkLIZ.LJ()) != null && (viewGroupLIZ = interfaceC981130bWuLJ.LIZ()) != null && (background = viewGroupLIZ.getBackground()) != null) {
            background.setAlpha(0);
        }
    }
}
