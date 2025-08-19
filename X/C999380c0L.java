package X;

import android.graphics.drawable.Animatable;
import android.net.Uri;
import android.view.View;
import com.bytedance.lighten.core.ImageInfo;
import com.bytedance.lighten.core.listener.ImageDisplayListener;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager;
import com.ss.android.ugc.aweme.container.full.NearbyFullThemeManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0c0L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C999380c0L implements ImageDisplayListener {
    public String LIZIZ;
    public final /* synthetic */ NearbyFullScreenSkyLightManager LIZJ;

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

    public C999380c0L(NearbyFullScreenSkyLightManager nearbyFullScreenSkyLightManager) {
        this.LIZJ = nearbyFullScreenSkyLightManager;
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onFailed(Uri uri, View view, Throwable th) {
        this.LIZJ.LJIIJJI = null;
        NearbyFullThemeManager.LIZIZ.postValue("");
    }

    @Override // com.bytedance.lighten.core.listener.ImageDisplayListener
    public final void onComplete(Uri uri, View view, ImageInfo imageInfo, Animatable animatable) {
        if (!Intrinsics.areEqual(this.LIZJ.LJIIJJI, this.LIZIZ)) {
            NearbyFullThemeManager.ThemeMode themeMode = NearbyFullThemeManager.LIZ;
            NearbyFullThemeManager.LIZIZ.postValue(this.LIZIZ);
        }
        this.LIZJ.LJIIJJI = this.LIZIZ;
    }
}
