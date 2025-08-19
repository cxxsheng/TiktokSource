package X;

import android.graphics.Bitmap;
import android.os.Handler;
import android.view.Surface;
import android.view.SurfaceView;
import com.bytedance.ies.nleimage.jni.Layer;
import com.bytedance.ies.nleimage.jni.LayerVector;
import com.bytedance.ies.nleimage.jni.NLEImage;
import com.ss.android.vesdk.bean.VEInfoStickerParams;
import kotlin.Deprecated;

/* renamed from: X.0SD9, reason: invalid class name */
/* loaded from: classes10.dex */
public interface C0SD9 {
    void LIZ(int i);

    int LIZIZ(int i, int i2);

    int LIZJ(String str, float[] fArr);

    void LIZLLL(String str, String str2, int i, int i2, int i3, C721650SCi c721650SCi, boolean z);

    int LJ(int i, float f);

    void LJFF(float f, float f2, float f3);

    void LJI(SurfaceView surfaceView, InterfaceC1777640wFb interfaceC1777640wFb, int i, int i2, Handler handler);

    void LJII(float f, float f2);

    boolean LJIIIIZZ();

    void LJIIIZ(String str, int i, InterfaceC1777660wFd interfaceC1777660wFd);

    int LJIIJ(boolean z);

    boolean LJIIJJI(String str);

    int LJIIL(int i, float f);

    boolean LJIILIIL(NLEImage nLEImage);

    int LJIILJJIL(String str);

    Bitmap LJIILL();

    boolean LJIILLIIL(int i, int i2, String str);

    int LJIIZILJ(int i, String str);

    int LJIJ(String str, String str2);

    void LJIJI(String str, float f);

    float[] LJIJJ(int i, boolean z);

    void LJIJJLI(float f, float f2, float f3, float f4);

    int LJIL(int i, float f, float f2);

    @Deprecated(message = "使用 hittestPro 代替")
    Layer LJJ(float f, float f2);

    Integer LJJI(int i, int i2, Bitmap bitmap);

    void LJJIFFI(String str, int i, InterfaceC1777660wFd interfaceC1777660wFd);

    void LJJII(int i, int i2);

    int LJJIII(String str, String[] strArr, VEInfoStickerParams vEInfoStickerParams);

    int LJJIIJ(int i, float f);

    void LJJIIJZLJL(String str, String str2, int i, int i2, int i3, C721630SCg c721630SCg);

    void LJJIIZ(C772520UBz c772520UBz);

    int[] LJJIIZI(String str, String str2);

    int[] LJJIJ();

    void LJJIJIIJI(InterfaceC1777650wFc interfaceC1777650wFc, boolean z);

    int LJJIJIIJIL(Layer layer);

    void LJJIJIL(String str);

    void LJJIJL(String str, int i, InterfaceC1777670wFe interfaceC1777670wFe);

    void LJJIJLIJ(String str, String str2, int i, int i2, int i3, InterfaceC1777660wFd interfaceC1777660wFd);

    int LJJIL(float[] fArr);

    void LJJIZ();

    void LJJJ();

    void LJJJI(InterfaceC1777650wFc interfaceC1777650wFc, boolean z);

    int LJJJIL(String str);

    void LJJJJ(String[] strArr, int[] iArr);

    boolean LJJJJI();

    void LJJJJIZL();

    void LJJJJJ(Surface surface);

    C721660SCj LJJJJJL(boolean z, boolean z2);

    void LJJJJL();

    LayerVector LJJJJLI();

    void LJJJJLL(String str, String str2, int i, int i2, int i3, InterfaceC1777670wFe interfaceC1777670wFe);

    void LJJJJZ();

    boolean LJJJJZI();

    int LJJJLIIL(String str, boolean z, boolean z2);

    void LJJJLL(String str, int i, InterfaceC1777670wFe interfaceC1777670wFe);

    void LJJJLZIJ();

    int LJJJZ(float[] fArr);

    void LJJL(boolean z);

    Integer addImageSticker(String str, float f, float f2, float f3, float f4);

    void destory();

    void releaseSurface();

    String save();
}
