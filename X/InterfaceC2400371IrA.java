package X;

import android.view.SurfaceView;
import android.view.TextureView;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import java.nio.ByteBuffer;

/* renamed from: X.1IrA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes50.dex */
public interface InterfaceC2400371IrA {
    void LJFF();

    void LJII(long j, Exception exc);

    void LJIIIIZZ(String str, Boolean bool);

    void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr);

    void LJIILLIIL(long j);

    void LJIJI(String str, TextureView textureView, int i, int i2);

    void LJIJJ(String str, SurfaceView surfaceView, int i, int i2);

    void LJJ(String str, Boolean bool);

    void LJJI(long j, Exception exc);

    void LJJIFFI(String str, TextureView textureView, int i, int i2);

    void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2);

    void LJJIL(String str, long j);

    void LJJIZ(String str, int i, int i2);

    void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2);

    void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2);

    void LLI(int i, int i2);

    void LLIIIILZ(String str, String str2);

    void LLLZL(int i, int i2, String str, Object obj);

    void onFirstRemoteAudioFrame(String str);

    void onPushStreamQuality(long j, long j2);

    void onUserBinaryMessageReceived(String str, ByteBuffer byteBuffer);

    void onUserJoined(String str);
}
