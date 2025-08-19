package X;

import android.view.SurfaceView;
import android.view.TextureView;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import java.nio.ByteBuffer;

/* renamed from: X.0CL8, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CL8 extends InterfaceC316450CLw {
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

    void LJJJI(String str, ByteBuffer byteBuffer, int i);

    void LJJJJ();

    void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2);

    void LLILIL(long j, Exception exc);

    void LLJLL(String str);

    void LLLILZJ(String str);

    void LLLJL(String str, int i);

    void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo);

    void onFirstRemoteAudioFrame(String str);

    void onPushStreamQuality(long j, long j2);

    void onUserJoined(String str);
}
