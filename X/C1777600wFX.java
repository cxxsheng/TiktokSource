package X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.text.TextUtils;
import android.view.Surface;
import android.view.SurfaceHolder;
import android.view.SurfaceView;
import com.GlobalProxyLancet;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.ss.android.ttve.nativePort.TEImageInterface;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackContextCarrier;
import com.ss.android.vesdk.VEImage;
import com.ss.android.vesdk.VESurfaceCallback;
import com.ss.android.vesdk.bean.VEInfoStickerParams;
import java.util.ArrayList;
import kotlin.NotImplementedError;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0wFX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1777600wFX implements C0SD9 {
    public final VEImage LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;

    @Override // X.C0SD9
    public final boolean LJIIIIZZ() {
        return true;
    }

    @Override // X.C0SD9
    public final void LJJJ() {
        this.LIZJ = false;
    }

    @Override // X.C0SD9
    public final void LJJJJL() {
        this.LIZIZ = false;
    }

    @Override // X.C0SD9
    public final boolean LJJJJI() {
        return this.LIZJ;
    }

    @Override // X.C0SD9
    public final void LJJJJZ() {
        LJJLI();
    }

    @Override // X.C0SD9
    public final boolean LJJJJZI() {
        return this.LIZIZ;
    }

    @Override // X.C0SD9
    public final void LJJJLZIJ() {
        LJJLI();
    }

    @Override // X.C0SD9
    public final LayerVector LJJJJLI() {
        LJJLI();
        return null;
    }

    @Override // X.C0SD9
    public final void destory() {
        this.LIZ.LIZLLL();
    }

    @Override // X.C0SD9
    public final String save() {
        LJJLI();
        return "";
    }

    public static void LJJLI() {
        C719870S5m.LIZJ.LJII(new NotImplementedError("An operation is not implemented: Not yet implemented"));
    }

    @Override // X.C0SD9
    public final int[] LJJIJ() {
        TEImageInterface tEImageInterface = this.LIZ.LJIIIZ;
        if (tEImageInterface == null) {
            return null;
        }
        return tEImageInterface.getOutputSize();
    }

    @Override // X.C0SD9
    public final void LJJIZ() {
        TEImageInterface tEImageInterface = this.LIZ.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.doRenderEffect(false);
        }
    }

    @Override // X.C0SD9
    public final void LJJJJIZL() {
        TEImageInterface tEImageInterface = this.LIZ.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.setAdaptStickerAmazingForAndroid(true);
        }
    }

    @Override // X.C0SD9
    public final Bitmap LJIILL() {
        TEImageInterface tEImageInterface = this.LIZ.LJIIIZ;
        if (tEImageInterface != null) {
            int[] outputSize = tEImageInterface.getOutputSize();
            Bitmap bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap(outputSize[0], outputSize[1], Bitmap.Config.ARGB_8888);
            if (tEImageInterface.saveCurrentImage(bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap, -1, -1) >= 0) {
                return bitmapCom_ss_android_ugc_aweme_lancet_BitmapLancet_createBitmap;
            }
        }
        return null;
    }

    @Override // X.C0SD9
    public final void releaseSurface() {
        SurfaceHolder holder;
        VEImage vEImage = this.LIZ;
        vEImage.LIZIZ = null;
        SurfaceView surfaceView = vEImage.LIZ;
        if (surfaceView != null && (holder = surfaceView.getHolder()) != null) {
            holder.removeCallback(vEImage.LIZJ);
        }
        vEImage.LIZ = null;
    }

    @Override // X.C0SD9
    public final int LJIIJ(boolean z) {
        LJJLI();
        return -1;
    }

    @Override // X.C0SD9
    public final boolean LJIILIIL(NLEImage nLEImage) {
        LJJLI();
        return false;
    }

    @Override // X.C0SD9
    public final int LJJIL(float[] fArr) {
        LJJLI();
        return -1;
    }

    @Override // X.C0SD9
    public final int LJJJZ(float[] fArr) {
        LJJLI();
        return -1;
    }

    @Override // X.C0SD9
    public final void LIZ(int i) {
        TEImageInterface tEImageInterface = this.LIZ.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.removeInfoSticker(i);
        }
    }

    @Override // X.C0SD9
    public final boolean LJIIJJI(String templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        LJJLI();
        return false;
    }

    @Override // X.C0SD9
    public final int LJIILJJIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        LJJLI();
        return -1;
    }

    @Override // X.C0SD9
    public final void LJJIIZ(C772520UBz callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        LJJLI();
    }

    @Override // X.C0SD9
    public final int LJJIJIIJIL(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        LJJLI();
        return -1;
    }

    @Override // X.C0SD9
    public final int LJJJIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        LJJLI();
        return -1;
    }

    @Override // X.C0SD9
    public final void LJJL(boolean z) {
        TEImageInterface tEImageInterface = this.LIZ.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.enableLensHdr(z);
        }
    }

    @Override // X.C0SD9
    public final void LJJIJIL(String removePath) {
        Intrinsics.checkNotNullParameter(removePath, "removePath");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.removeComposerWithoutUndo("Composer_Slide_Filter", removePath);
        }
    }

    @Override // X.C0SD9
    public final void LJJJJJ(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.destorySurface(surface);
        }
    }

    @Override // X.C0SD9
    public final Layer LJJ(float f, float f2) {
        LJJLI();
        return null;
    }

    @Override // X.C0SD9
    public final void LJJIJIIJI(InterfaceC1777650wFc interfaceC1777650wFc, boolean z) {
        this.LIZ.LJ(interfaceC1777650wFc, z);
    }

    @Override // X.C0SD9
    public final void LJJJI(InterfaceC1777650wFc interfaceC1777650wFc, boolean z) {
        LJJIZ();
        LJJIJIIJI(interfaceC1777650wFc, z);
    }

    @Override // X.C0SD9
    public final C721660SCj LJJJJJL(boolean z, boolean z2) {
        return this.LIZ.LJIIIIZZ(z, z2);
    }

    @Override // X.C0SD9
    public final int LIZJ(String id, float[] bounds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        LJJLI();
        return -1;
    }

    @Override // X.C0SD9
    public final void LJII(float f, float f2) {
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.translate("translate", f, f2);
        }
    }

    @Override // X.C0SD9
    public final void LJJII(int i, int i2) {
        TEImageInterface tEImageInterface = this.LIZ.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.initOffScreenSurface(i, i2);
        }
    }

    @Override // X.C0SD9
    public final int LIZIZ(int i, int i2) {
        VEImage vEImage = this.LIZ;
        if (i < 0) {
            vEImage.getClass();
            return -100;
        }
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return -1;
        }
        return tEImageInterface.setInfoStickerLayer(i, i2);
    }

    @Override // X.C0SD9
    public final int LJ(int i, float f) {
        VEImage vEImage = this.LIZ;
        if (i < 0) {
            vEImage.getClass();
            return -100;
        }
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return -1;
        }
        return tEImageInterface.setInfoStickerRotation(i, f);
    }

    @Override // X.C0SD9
    public final int LJIIL(int i, float f) {
        VEImage vEImage = this.LIZ;
        if (i < 0) {
            vEImage.getClass();
            return -100;
        }
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return -1;
        }
        return tEImageInterface.setInfoStickerAlpha(i, f);
    }

    @Override // X.C0SD9
    public final int LJIIZILJ(int i, String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        if (TextUtils.isEmpty(json)) {
            return -100;
        }
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return -1;
        }
        return tEImageInterface.updateInfoStickerTemplateParam(i, json);
    }

    @Override // X.C0SD9
    public final void LJIJI(String leftpath, float f) {
        Intrinsics.checkNotNullParameter(leftpath, "leftpath");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.setComposerSlideFilter("Composer_Slide_Filter", leftpath, "", 0.0f, f);
        }
    }

    @Override // X.C0SD9
    public final float[] LJIJJ(int i, boolean z) {
        VEImage vEImage = this.LIZ;
        if (i < 0) {
            vEImage.getClass();
            return null;
        }
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return null;
        }
        return tEImageInterface.getInfoStickerBoundingBox(i, z);
    }

    @Override // X.C0SD9
    public final int LJJIIJ(int i, float f) {
        int infoStickerScale;
        VEImage vEImage = this.LIZ;
        synchronized (vEImage) {
            if (i < 0) {
                return -100;
            }
            TEImageInterface tEImageInterface = vEImage.LJIIIZ;
            if (tEImageInterface != null) {
                infoStickerScale = tEImageInterface.setInfoStickerScale(i, f, f);
            } else {
                infoStickerScale = -1;
            }
            return infoStickerScale;
        }
    }

    @Override // X.C0SD9
    public final int[] LJJIIZI(String srcPath, String localPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return null;
        }
        return tEImageInterface.decodeBufferToLocalPath(srcPath, localPath);
    }

    @Override // X.C0SD9
    public final void LJJJJ(String[] pathArray, int[] infoArray) {
        Intrinsics.checkNotNullParameter(pathArray, "pathArray");
        Intrinsics.checkNotNullParameter(infoArray, "infoArray");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.initLensHdrEngine(pathArray, 0, infoArray);
        }
    }

    @Override // X.C0SD9
    public final int LJIJ(String path, String param) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(param, "param");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        if (TextUtils.isEmpty(path)) {
            return -100;
        }
        String[] strArr = {"lv_info_sticker_template", param};
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return -1;
        }
        return tEImageInterface.addInfoSticker(path, strArr, null);
    }

    public C1777600wFX(VEImage vEImage, boolean z, boolean z2) {
        this.LIZ = vEImage;
        this.LIZIZ = z;
        this.LIZJ = z2;
    }

    @Override // X.C0SD9
    public final void LJFF(float f, float f2, float f3) {
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.rotate("rotation", f, f2, f3);
        }
    }

    @Override // X.C0SD9
    public final void LJIIIZ(String path, int i, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        this.LIZ.LIZ(path, i, addNewLayer);
    }

    @Override // X.C0SD9
    public final boolean LJIILLIIL(int i, int i2, String imageFile) {
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        LJJLI();
        return false;
    }

    @Override // X.C0SD9
    public final void LJJIFFI(String path, int i, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        this.LIZ.LIZIZ(path, i, addNewLayer);
    }

    @Override // X.C0SD9
    public final int LJJJLIIL(String path, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "path");
        return VEImage.LJI(this.LIZ, path, z, z2, 8);
    }

    @Override // X.C0SD9
    public final int LJIL(int i, float f, float f2) {
        VEImage vEImage = this.LIZ;
        if (i < 0) {
            vEImage.getClass();
            return -100;
        }
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return -1;
        }
        return tEImageInterface.setInfoStickerPosition(i, f, f2);
    }

    @Override // X.C0SD9
    public final int LJJIII(String path, String[] strArr, VEInfoStickerParams vEInfoStickerParams) {
        Intrinsics.checkNotNullParameter(path, "path");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return -1;
        }
        return tEImageInterface.addInfoSticker(path, strArr, vEInfoStickerParams);
    }

    @Override // X.C0SD9
    public final void LJJIJL(String path, int i, InterfaceC1777670wFe replaceLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.replaceLayer(path, i, true);
        }
        replaceLayer.LJLJLLL();
        vEImage.LIZJ();
        TEImageInterface tEImageInterface2 = vEImage.LJIIIZ;
        if (tEImageInterface2 != null) {
            tEImageInterface2.renderLayerQueue(true);
        }
    }

    @Override // X.C0SD9
    public final void LJJJLL(final String path, final int i, final InterfaceC1777670wFe replaceLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        final VEImage vEImage = this.LIZ;
        vEImage.getClass();
        if (vEImage.LIZJ.d != VESurfaceCallback.SurfaceState.Changed) {
            ((ArrayList) vEImage.LJIIIIZZ).add(new Runnable() { // from class: X.0wFa
                public final /* synthetic */ boolean e = true;

                @Override // java.lang.Runnable
                public final void run() {
                    VEImage this$0 = vEImage;
                    String path2 = path;
                    int i2 = i;
                    InterfaceC1777670wFe replaceLayer2 = replaceLayer;
                    boolean z = this.e;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(path2, "$path");
                    Intrinsics.checkNotNullParameter(replaceLayer2, "$replaceLayer");
                    TEImageInterface tEImageInterface = this$0.LJIIIZ;
                    if (tEImageInterface != null) {
                        tEImageInterface.replaceLayer(path2, i2, false);
                    }
                    replaceLayer2.LJLJLLL();
                    this$0.LIZJ();
                    if (z) {
                        this$0.LJ(null, false);
                    }
                }
            });
        } else {
            TEImageInterface tEImageInterface = vEImage.LJIIIZ;
            if (tEImageInterface != null) {
                tEImageInterface.replaceLayer(path, i, false);
            }
            replaceLayer.LJLJLLL();
            vEImage.LIZJ();
            vEImage.LJ(null, false);
        }
    }

    @Override // X.C0SD9
    public final Integer LJJI(int i, int i2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            return null;
        }
        if (i > 0 && i2 > 0) {
            if (i != bitmap.getWidth() || i2 != bitmap.getHeight() || bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                return -1;
            }
        } else {
            int[] outputSize = tEImageInterface.getOutputSize();
            if (outputSize[0] != bitmap.getWidth() || outputSize[1] != bitmap.getHeight() || bitmap.getConfig() != Bitmap.Config.ARGB_8888) {
                return -1;
            }
        }
        return Integer.valueOf(tEImageInterface.saveCurrentImage(bitmap, i, i2));
    }

    @Override // X.C0SD9
    public final void LJIJJLI(float f, float f2, float f3, float f4) {
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.scale("scale", f, f2, f3, f4);
        }
    }

    @Override // X.C0SD9
    public final Integer addImageSticker(String path, float f, float f2, float f3, float f4) {
        int iAddInfoSticker;
        Intrinsics.checkNotNullParameter(path, "path");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        String[] strArr = {String.valueOf(f), String.valueOf(f2), String.valueOf(f3), String.valueOf(f4), "0"};
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface == null) {
            iAddInfoSticker = -1;
        } else {
            iAddInfoSticker = tEImageInterface.addInfoSticker(path, strArr, null);
        }
        return Integer.valueOf(iAddInfoSticker);
    }

    @Override // X.C0SD9
    public final void LJI(SurfaceView surfaceView, InterfaceC1777640wFb interfaceC1777640wFb, int i, int i2, Handler handler) {
        SurfaceHolder holder;
        VEImage vEImage = this.LIZ;
        vEImage.LIZ = surfaceView;
        vEImage.LIZIZ = interfaceC1777640wFb;
        vEImage.LIZJ = new VESurfaceCallback(vEImage, interfaceC1777640wFb, handler);
        SurfaceView surfaceView2 = vEImage.LIZ;
        if (surfaceView2 != null && (holder = surfaceView2.getHolder()) != null) {
            VESurfaceCallback vESurfaceCallback = vEImage.LIZJ;
            if (vESurfaceCallback != null) {
                CallbackContextCarrier.captureAndSet(vESurfaceCallback);
            }
            holder.addCallback(vESurfaceCallback);
        }
        if (surfaceView != null && i > 0 && i2 > 0) {
            VEImage vEImage2 = this.LIZ;
            Surface surface = surfaceView.getHolder().getSurface();
            Intrinsics.checkNotNullExpressionValue(surface, "getSurface(...)");
            vEImage2.getClass();
            TEImageInterface tEImageInterface = vEImage2.LJIIIZ;
            if (tEImageInterface != null) {
                tEImageInterface.initPreviewSurface(surface);
            }
            VEImage vEImage3 = this.LIZ;
            VESurfaceCallback.SurfaceState state = VESurfaceCallback.SurfaceState.Changed;
            vEImage3.getClass();
            Intrinsics.checkNotNullParameter(state, "state");
            VESurfaceCallback vESurfaceCallback2 = vEImage3.LIZJ;
            if (vESurfaceCallback2 != null) {
                vESurfaceCallback2.d = state;
            }
        }
    }

    @Override // X.C0SD9
    public final void LJJIJLIJ(String bufferPath, String filePath, int i, int i2, int i3, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.addNewLayerWithBuffer(new String[]{bufferPath, filePath}, i, i2, i3, true);
        }
        addNewLayer.LJFF();
        vEImage.LIZJ();
        TEImageInterface tEImageInterface2 = vEImage.LJIIIZ;
        if (tEImageInterface2 != null) {
            tEImageInterface2.renderLayerQueue(true);
        }
    }

    @Override // X.C0SD9
    public final void LJJJJLL(String bufferPath, String filePath, int i, int i2, int i3, InterfaceC1777670wFe replaceLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        VEImage vEImage = this.LIZ;
        vEImage.getClass();
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.replaceLayerWithBuffer(new String[]{bufferPath, filePath}, i, i2, i3, true);
        }
        replaceLayer.LJLJLLL();
        vEImage.LIZJ();
        TEImageInterface tEImageInterface2 = vEImage.LJIIIZ;
        if (tEImageInterface2 != null) {
            tEImageInterface2.renderLayerQueue(true);
        }
    }

    @Override // X.C0SD9
    public final void LJJIIJZLJL(String bufferPath, String filePath, final int i, final int i2, final int i3, final C721630SCg addNewLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        final VEImage vEImage = this.LIZ;
        vEImage.getClass();
        final String[] strArr = {bufferPath, filePath};
        if (vEImage.LIZJ.d != VESurfaceCallback.SurfaceState.Changed) {
            ((ArrayList) vEImage.LJIIIIZZ).add(new Runnable() { // from class: X.0wFZ
                @Override // java.lang.Runnable
                public final void run() {
                    VEImage this$0 = vEImage;
                    String[] pathArray = strArr;
                    int i4 = i;
                    int i5 = i2;
                    int i6 = i3;
                    InterfaceC1777660wFd addNewLayer2 = addNewLayer;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(pathArray, "$pathArray");
                    Intrinsics.checkNotNullParameter(addNewLayer2, "$addNewLayer");
                    TEImageInterface tEImageInterface = this$0.LJIIIZ;
                    if (tEImageInterface != null) {
                        tEImageInterface.addNewLayerWithBuffer(pathArray, i4, i5, i6, false);
                    }
                    addNewLayer2.LJFF();
                    this$0.LIZJ();
                    this$0.LJ(null, false);
                }
            });
            return;
        }
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.addNewLayerWithBuffer(strArr, i, i2, i3, false);
        }
        addNewLayer.LJFF();
        vEImage.LIZJ();
        vEImage.LJ(null, false);
    }

    @Override // X.C0SD9
    public final void LIZLLL(String bufferPath, String filePath, final int i, final int i2, final int i3, final C721650SCi replaceLayer, final boolean z) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        final VEImage vEImage = this.LIZ;
        vEImage.getClass();
        final String[] strArr = {bufferPath, filePath};
        if (vEImage.LIZJ.d != VESurfaceCallback.SurfaceState.Changed) {
            ((ArrayList) vEImage.LJIIIIZZ).add(new Runnable() { // from class: X.0wFY
                @Override // java.lang.Runnable
                public final void run() {
                    VEImage this$0 = vEImage;
                    String[] pathArray = strArr;
                    int i4 = i;
                    int i5 = i2;
                    int i6 = i3;
                    InterfaceC1777670wFe replaceLayer2 = replaceLayer;
                    boolean z2 = z;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Intrinsics.checkNotNullParameter(pathArray, "$pathArray");
                    Intrinsics.checkNotNullParameter(replaceLayer2, "$replaceLayer");
                    TEImageInterface tEImageInterface = this$0.LJIIIZ;
                    if (tEImageInterface != null) {
                        tEImageInterface.replaceLayerWithBuffer(pathArray, i4, i5, i6, false);
                    }
                    replaceLayer2.LJLJLLL();
                    this$0.LIZJ();
                    if (z2) {
                        this$0.LJ(null, false);
                    }
                }
            });
            return;
        }
        TEImageInterface tEImageInterface = vEImage.LJIIIZ;
        if (tEImageInterface != null) {
            tEImageInterface.replaceLayerWithBuffer(strArr, i, i2, i3, false);
        }
        replaceLayer.LJLJLLL();
        vEImage.LIZJ();
        if (!z) {
            return;
        }
        vEImage.LJ(null, false);
    }
}
