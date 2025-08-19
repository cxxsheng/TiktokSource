package X;

import android.view.SurfaceView;
import android.view.TextureView;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.bytertc.engine.data.RemoteStreamKey;
import com.ss.bytertc.engine.data.StreamSycnInfoConfig;
import com.ss.bytertc.engine.data.VideoFrameInfo;
import com.ss.bytertc.engine.type.NetworkDetectionLinkType;
import com.ss.bytertc.engine.type.NetworkQualityStats;
import java.nio.ByteBuffer;

/* renamed from: X.0CL2, reason: invalid class name */
/* loaded from: classes52.dex */
public interface C0CL2 extends C0CL8 {
    /* bridge */ /* synthetic */ void C7();

    /* bridge */ /* synthetic */ void E7(int i);

    /* bridge */ /* synthetic */ void Ed(int i, int i2);

    @Override // X.C0CL8
    /* bridge */ /* synthetic */ void LJFF();

    @Override // X.C0CL8
    /* bridge */ /* synthetic */ void LJII(long j, Exception exc);

    @Override // X.C0CL8
    /* synthetic */ void LJIIIIZZ(String str, Boolean bool);

    @Override // X.C0CL8
    /* synthetic */ void LJIIJJI(String[] strArr, boolean[] zArr, int[] iArr);

    @Override // X.C0CL8
    /* synthetic */ void LJIILLIIL(long j);

    @Override // X.C0CL8
    /* synthetic */ void LJIJI(String str, TextureView textureView, int i, int i2);

    @Override // X.C0CL8
    /* synthetic */ void LJIJJ(String str, SurfaceView surfaceView, int i, int i2);

    @Override // X.C0CL8
    /* synthetic */ void LJJ(String str, Boolean bool);

    @Override // X.C0CL8
    /* synthetic */ void LJJI(long j, Exception exc);

    @Override // X.C0CL8
    /* synthetic */ void LJJIFFI(String str, TextureView textureView, int i, int i2);

    @Override // X.C0CL8
    /* synthetic */ void LJJIIZ(String str, SurfaceView surfaceView, int i, int i2);

    @Override // X.C0CL8
    /* synthetic */ void LJJIL(String str, long j);

    @Override // X.C0CL8
    /* synthetic */ void LJJIZ(String str, int i, int i2);

    @Override // X.C0CL8
    /* synthetic */ void LJJJ(String str, ILayerControl.ILayer iLayer, int i, int i2);

    @Override // X.C0CL8
    /* bridge */ /* synthetic */ void LJJJI(String str, ByteBuffer byteBuffer, int i);

    @Override // X.C0CL8
    /* bridge */ /* synthetic */ void LJJJJ();

    @Override // X.InterfaceC316450CLw
    /* synthetic */ void LJL(C641020OyP c641020OyP);

    @Override // X.C0CL8
    /* synthetic */ void LJZ(String str, ILayerControl.ILayer iLayer, int i, int i2);

    @Override // X.C0CL8
    /* synthetic */ void LLILIL(long j, Exception exc);

    /* bridge */ /* synthetic */ void LLIZLLLIL(String str, String str2);

    @Override // X.C0CL8
    /* bridge */ /* synthetic */ void LLJLL(String str);

    /* bridge */ /* synthetic */ void LLLI(String str, String str2);

    @Override // X.C0CL8
    /* synthetic */ void LLLILZJ(String str);

    @Override // X.C0CL8
    /* bridge */ /* synthetic */ void LLLJL(String str, int i);

    @Override // X.C0CL8
    /* bridge */ /* synthetic */ void LLLLLLZ(String str, VideoFrameInfo videoFrameInfo);

    /* bridge */ /* synthetic */ void LLLLLZ(String str, String str2);

    /* bridge */ /* synthetic */ void Nb(int i, String str, int i2);

    void R1();

    /* bridge */ /* synthetic */ void U5(RemoteStreamKey remoteStreamKey, StreamSycnInfoConfig.SyncInfoStreamType syncInfoStreamType, ByteBuffer byteBuffer);

    /* bridge */ /* synthetic */ void Yd(int i, int i2, String str);

    /* bridge */ /* synthetic */ void eg(NetworkDetectionLinkType networkDetectionLinkType, int i, int i2, double d, int i3, int i4);

    void i4();

    void i8();

    /* renamed from: if */
    /* bridge */ /* synthetic */ void mo7if(NetworkQualityStats networkQualityStats, NetworkQualityStats[] networkQualityStatsArr);

    /* bridge */ /* synthetic */ void n6(String str, int i);

    @Override // X.C0CL8
    /* synthetic */ void onFirstRemoteAudioFrame(String str);

    @Override // X.C0CL8
    /* synthetic */ void onPushStreamQuality(long j, long j2);

    @Override // X.C0CL8
    /* synthetic */ void onUserJoined(String str);
}
