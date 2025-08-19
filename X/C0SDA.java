package X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceView;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.vesdk.bean.VEInfoStickerParams;
import kotlin.Deprecated;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.CharsKt;

/* renamed from: X.0SDA, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SDA implements C0SD9 {
    public final C0SD9 LIZ;
    public final Function0<Unit> LIZIZ;

    @Override // X.C0SD9
    public final int LIZJ(String id, float[] bounds) {
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(bounds, "bounds");
        return this.LIZ.LIZJ(id, bounds);
    }

    @Override // X.C0SD9
    public final void LJI(SurfaceView surfaceView, InterfaceC1777640wFb interfaceC1777640wFb, int i, int i2, Handler handler) {
        this.LIZ.LJI(surfaceView, interfaceC1777640wFb, i, i2, handler);
    }

    @Override // X.C0SD9
    public final boolean LJIIIIZZ() {
        return this.LIZ.LJIIIIZZ();
    }

    @Override // X.C0SD9
    public final int LJIIJ(boolean z) {
        return this.LIZ.LJIIJ(z);
    }

    @Override // X.C0SD9
    public final int LJIILJJIL(String id) {
        Intrinsics.checkNotNullParameter(id, "id");
        return this.LIZ.LJIILJJIL(id);
    }

    @Override // X.C0SD9
    public final Bitmap LJIILL() {
        return this.LIZ.LJIILL();
    }

    @Override // X.C0SD9
    public final float[] LJIJJ(int i, boolean z) {
        return this.LIZ.LJIJJ(i, z);
    }

    @Override // X.C0SD9
    @Deprecated(message = "使用 hittestPro 代替")
    public final Layer LJJ(float f, float f2) {
        return this.LIZ.LJJ(f, f2);
    }

    @Override // X.C0SD9
    public final Integer LJJI(int i, int i2, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        return this.LIZ.LJJI(i, i2, bitmap);
    }

    @Override // X.C0SD9
    public final void LJJII(int i, int i2) {
        this.LIZ.LJJII(i, i2);
    }

    @Override // X.C0SD9
    public final void LJJIIZ(C772520UBz callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        this.LIZ.LJJIIZ(callback);
    }

    @Override // X.C0SD9
    public final int[] LJJIIZI(String srcPath, String localPath) {
        Intrinsics.checkNotNullParameter(srcPath, "srcPath");
        Intrinsics.checkNotNullParameter(localPath, "localPath");
        return this.LIZ.LJJIIZI(srcPath, localPath);
    }

    @Override // X.C0SD9
    public final int[] LJJIJ() {
        return this.LIZ.LJJIJ();
    }

    @Override // X.C0SD9
    public final void LJJIJIIJI(InterfaceC1777650wFc interfaceC1777650wFc, boolean z) {
        this.LIZ.LJJIJIIJI(interfaceC1777650wFc, z);
    }

    @Override // X.C0SD9
    public final int LJJIL(float[] fArr) {
        return this.LIZ.LJJIL(fArr);
    }

    @Override // X.C0SD9
    public final void LJJIZ() {
        this.LIZ.LJJIZ();
    }

    @Override // X.C0SD9
    public final void LJJJ() {
        this.LIZ.LJJJ();
    }

    @Override // X.C0SD9
    public final void LJJJI(InterfaceC1777650wFc interfaceC1777650wFc, boolean z) {
        this.LIZ.LJJJI(interfaceC1777650wFc, z);
    }

    @Override // X.C0SD9
    public final int LJJJIL(String path) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.LIZ.LJJJIL(path);
    }

    @Override // X.C0SD9
    public final void LJJJJ(String[] pathArray, int[] infoArray) {
        Intrinsics.checkNotNullParameter(pathArray, "pathArray");
        Intrinsics.checkNotNullParameter(infoArray, "infoArray");
        this.LIZ.LJJJJ(pathArray, infoArray);
    }

    @Override // X.C0SD9
    public final boolean LJJJJI() {
        return this.LIZ.LJJJJI();
    }

    @Override // X.C0SD9
    public final void LJJJJJ(Surface surface) {
        Intrinsics.checkNotNullParameter(surface, "surface");
        this.LIZ.LJJJJJ(surface);
    }

    @Override // X.C0SD9
    public final C721660SCj LJJJJJL(boolean z, boolean z2) {
        return this.LIZ.LJJJJJL(z, z2);
    }

    @Override // X.C0SD9
    public final void LJJJJL() {
        this.LIZ.LJJJJL();
    }

    @Override // X.C0SD9
    public final LayerVector LJJJJLI() {
        return this.LIZ.LJJJJLI();
    }

    @Override // X.C0SD9
    public final boolean LJJJJZI() {
        return this.LIZ.LJJJJZI();
    }

    @Override // X.C0SD9
    public final int LJJJLIIL(String path, boolean z, boolean z2) {
        Intrinsics.checkNotNullParameter(path, "path");
        return this.LIZ.LJJJLIIL(path, z, z2);
    }

    @Override // X.C0SD9
    public final int LJJJZ(float[] fArr) {
        return this.LIZ.LJJJZ(fArr);
    }

    @Override // X.C0SD9
    public final void destory() {
        this.LIZ.destory();
    }

    @Override // X.C0SD9
    public final void releaseSurface() {
        this.LIZ.releaseSurface();
    }

    @Override // X.C0SD9
    public final String save() {
        return this.LIZ.save();
    }

    @Override // X.C0SD9
    public final void LJJJJIZL() {
        this.LIZIZ.invoke();
        this.LIZ.LJJJJIZL();
    }

    @Override // X.C0SD9
    public final void LJJJJZ() {
        this.LIZIZ.invoke();
        this.LIZ.LJJJJZ();
    }

    @Override // X.C0SD9
    public final void LJJJLZIJ() {
        this.LIZIZ.invoke();
        this.LIZ.LJJJLZIJ();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("EditorWrapper#");
        int iHashCode = hashCode();
        CharsKt.checkRadix(16);
        String string = Integer.toString(iHashCode, 16);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        sb.append(string);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C0SD9
    public final void LIZ(int i) {
        this.LIZIZ.invoke();
        this.LIZ.LIZ(i);
    }

    @Override // X.C0SD9
    public final boolean LJIILIIL(NLEImage nLEImage) {
        this.LIZIZ.invoke();
        return this.LIZ.LJIILIIL(nLEImage);
    }

    @Override // X.C0SD9
    public final void LJJIJIL(String removePath) {
        Intrinsics.checkNotNullParameter(removePath, "removePath");
        this.LIZIZ.invoke();
        this.LIZ.LJJIJIL(removePath);
    }

    @Override // X.C0SD9
    public final void LJJL(boolean z) {
        this.LIZIZ.invoke();
        this.LIZ.LJJL(z);
    }

    @Override // X.C0SD9
    public final boolean LJIIJJI(String templateData) {
        Intrinsics.checkNotNullParameter(templateData, "templateData");
        this.LIZIZ.invoke();
        return this.LIZ.LJIIJJI(templateData);
    }

    @Override // X.C0SD9
    public final int LJJIJIIJIL(Layer layer) {
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.LIZIZ.invoke();
        return this.LIZ.LJJIJIIJIL(layer);
    }

    @Override // X.C0SD9
    public final int LIZIZ(int i, int i2) {
        this.LIZIZ.invoke();
        return this.LIZ.LIZIZ(i, i2);
    }

    @Override // X.C0SD9
    public final int LJ(int i, float f) {
        this.LIZIZ.invoke();
        return this.LIZ.LJ(i, f);
    }

    @Override // X.C0SD9
    public final void LJII(float f, float f2) {
        this.LIZIZ.invoke();
        this.LIZ.LJII(f, f2);
    }

    @Override // X.C0SD9
    public final int LJIIL(int i, float f) {
        this.LIZIZ.invoke();
        return this.LIZ.LJIIL(i, f);
    }

    @Override // X.C0SD9
    public final void LJIJI(String leftpath, float f) {
        Intrinsics.checkNotNullParameter(leftpath, "leftpath");
        this.LIZIZ.invoke();
        this.LIZ.LJIJI(leftpath, f);
    }

    @Override // X.C0SD9
    public final int LJJIIJ(int i, float f) {
        this.LIZIZ.invoke();
        return this.LIZ.LJJIIJ(i, f);
    }

    public C0SDA(C0SD9 proxy, Function0<Unit> invalidatePreview) {
        Intrinsics.checkNotNullParameter(proxy, "proxy");
        Intrinsics.checkNotNullParameter(invalidatePreview, "invalidatePreview");
        this.LIZ = proxy;
        this.LIZIZ = invalidatePreview;
    }

    @Override // X.C0SD9
    public final int LJIIZILJ(int i, String json) {
        Intrinsics.checkNotNullParameter(json, "json");
        this.LIZIZ.invoke();
        return this.LIZ.LJIIZILJ(i, json);
    }

    @Override // X.C0SD9
    public final int LJIJ(String path, String param) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(param, "param");
        this.LIZIZ.invoke();
        return this.LIZ.LJIJ(path, param);
    }

    @Override // X.C0SD9
    public final void LJFF(float f, float f2, float f3) {
        this.LIZIZ.invoke();
        this.LIZ.LJFF(f, f2, f3);
    }

    @Override // X.C0SD9
    public final int LJIL(int i, float f, float f2) {
        this.LIZIZ.invoke();
        return this.LIZ.LJIL(i, f, f2);
    }

    @Override // X.C0SD9
    public final void LJIIIZ(String path, int i, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        this.LIZIZ.invoke();
        this.LIZ.LJIIIZ(path, i, addNewLayer);
    }

    @Override // X.C0SD9
    public final boolean LJIILLIIL(int i, int i2, String imageFile) {
        Intrinsics.checkNotNullParameter(imageFile, "imageFile");
        this.LIZIZ.invoke();
        return this.LIZ.LJIILLIIL(i, i2, imageFile);
    }

    @Override // X.C0SD9
    public final void LJJIFFI(String path, int i, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        this.LIZIZ.invoke();
        this.LIZ.LJJIFFI(path, i, addNewLayer);
    }

    @Override // X.C0SD9
    public final int LJJIII(String path, String[] strArr, VEInfoStickerParams vEInfoStickerParams) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZIZ.invoke();
        return this.LIZ.LJJIII(path, strArr, vEInfoStickerParams);
    }

    @Override // X.C0SD9
    public final void LJJIJL(String path, int i, InterfaceC1777670wFe replaceLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        this.LIZIZ.invoke();
        this.LIZ.LJJIJL(path, i, replaceLayer);
    }

    @Override // X.C0SD9
    public final void LJJJLL(String path, int i, InterfaceC1777670wFe replaceLayer) {
        Intrinsics.checkNotNullParameter(path, "path");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        this.LIZIZ.invoke();
        this.LIZ.LJJJLL(path, i, replaceLayer);
    }

    @Override // X.C0SD9
    public final void LJIJJLI(float f, float f2, float f3, float f4) {
        this.LIZIZ.invoke();
        this.LIZ.LJIJJLI(f, f2, f3, f4);
    }

    @Override // X.C0SD9
    public final Integer addImageSticker(String path, float f, float f2, float f3, float f4) {
        Intrinsics.checkNotNullParameter(path, "path");
        this.LIZIZ.invoke();
        return this.LIZ.addImageSticker(path, f, f2, f3, f4);
    }

    @Override // X.C0SD9
    public final void LJJIIJZLJL(String bufferPath, String filePath, int i, int i2, int i3, C721630SCg addNewLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        this.LIZIZ.invoke();
        this.LIZ.LJJIIJZLJL(bufferPath, filePath, i, i2, i3, addNewLayer);
    }

    @Override // X.C0SD9
    public final void LJJIJLIJ(String bufferPath, String filePath, int i, int i2, int i3, InterfaceC1777660wFd addNewLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(addNewLayer, "addNewLayer");
        this.LIZIZ.invoke();
        this.LIZ.LJJIJLIJ(bufferPath, filePath, i, i2, i3, addNewLayer);
    }

    @Override // X.C0SD9
    public final void LJJJJLL(String bufferPath, String filePath, int i, int i2, int i3, InterfaceC1777670wFe replaceLayer) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        this.LIZIZ.invoke();
        this.LIZ.LJJJJLL(bufferPath, filePath, i, i2, i3, replaceLayer);
    }

    @Override // X.C0SD9
    public final void LIZLLL(String bufferPath, String filePath, int i, int i2, int i3, C721650SCi replaceLayer, boolean z) {
        Intrinsics.checkNotNullParameter(bufferPath, "bufferPath");
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        Intrinsics.checkNotNullParameter(replaceLayer, "replaceLayer");
        this.LIZIZ.invoke();
        this.LIZ.LIZLLL(bufferPath, filePath, i, i2, i3, replaceLayer, z);
    }
}
