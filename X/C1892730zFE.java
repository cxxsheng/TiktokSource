package X;

import android.graphics.drawable.Animatable;
import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.bdp.appbase.debug.DebugUtil;
import com.bytedance.bdp.serviceapi.defaults.ui.listener.BdpBitmapLoadCallback;
import com.bytedance.memoryx.StringBuilderCache;
import com.facebook.drawee.controller.BaseControllerListener;
import com.facebook.imagepipeline.image.ImageInfo;

/* renamed from: X.0zFE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public class C1892730zFE extends BaseControllerListener<ImageInfo> {
    public final BdpBitmapLoadCallback LIZ;
    public final C1892720zFD LIZIZ;
    public boolean LIZJ;
    public C1892750zFG LIZLLL;

    public C1892730zFE(BdpBitmapLoadCallback bdpBitmapLoadCallback, C1892720zFD c1892720zFD) {
        this.LIZ = bdpBitmapLoadCallback;
        this.LIZIZ = c1892720zFD;
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onIntermediateImageSet(String str, Object obj) {
        ImageInfo imageInfo = (ImageInfo) obj;
        super.onIntermediateImageSet(str, imageInfo);
        C1892750zFG c1892750zFG = this.LIZLLL;
        if (c1892750zFG != null) {
            c1892750zFG.a = imageInfo;
            c1892750zFG.invalidateSelf();
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFailure(String str, Throwable th) {
        if (this.LIZJ) {
            return;
        }
        this.LIZJ = true;
        BdpBitmapLoadCallback bdpBitmapLoadCallback = this.LIZ;
        if (bdpBitmapLoadCallback != null) {
            bdpBitmapLoadCallback.onFail(new Exception(th));
        }
        if (DebugUtil.DEBUGLOG) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("Image failed to load: ");
            sb.append(th.getMessage());
            BdpLogger.d("frescoImageLoader", StringBuilderCache.release(sb));
        }
    }

    @Override // com.facebook.drawee.controller.BaseControllerListener, com.facebook.drawee.controller.ControllerListener
    public final void onFinalImageSet(String str, Object obj, Animatable animatable) {
        ImageInfo imageInfo = (ImageInfo) obj;
        C1892750zFG c1892750zFG = this.LIZLLL;
        if (c1892750zFG != null) {
            c1892750zFG.a = imageInfo;
            c1892750zFG.invalidateSelf();
        }
        C1892720zFD c1892720zFD = this.LIZIZ;
        c1892720zFD.LIZJ.onAttach();
        c1892720zFD.LIZJ.onVisibilityChange(true);
        if (!this.LIZJ) {
            this.LIZJ = true;
            BdpBitmapLoadCallback bdpBitmapLoadCallback = this.LIZ;
            if (bdpBitmapLoadCallback != null) {
                bdpBitmapLoadCallback.onSuccess();
            }
            if (DebugUtil.DEBUGLOG) {
                BdpLogger.d("frescoImageLoader", "Image is fully loaded!");
            }
        }
    }
}
