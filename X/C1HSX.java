package X;

import android.os.SystemClock;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import com.ss.ttvideoengine.VideoEngineInfos;

/* renamed from: X.1HSX, reason: invalid class name */
/* loaded from: classes48.dex */
public class C1HSX extends IVideoPlayListener.Stub {
    public void LIZLLL(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
    }

    public void LJ(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, long j) {
    }

    public void LJFF(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z, long j) {
    }

    public void LJI(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
    }

    public void LJII(long j) {
    }

    public void LJIIIIZZ(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
    }

    public void LJIIIZ(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
    }

    public void LJIIJ(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j) {
    }

    public void LJIIJJI(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j, long j2) {
    }

    public void LJIIL(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos, long j) {
    }

    public void LJIILIIL(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, long j, long j2) {
    }

    public void LJIILJJIL(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2, long j) {
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onEngineInitPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LIZLLL(videoStateInquirer, playEntity, System.currentTimeMillis());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LJI(videoStateInquirer, playEntity, System.currentTimeMillis());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPreRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LJIIIIZZ(videoStateInquirer, playEntity, System.currentTimeMillis());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPrepare(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LJIIIZ(videoStateInquirer, playEntity, System.currentTimeMillis());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onPrepared(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LJIIJ(videoStateInquirer, playEntity, System.currentTimeMillis());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LJIIJJI(videoStateInquirer, playEntity, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoPlay(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
        LJIILIIL(videoStateInquirer, playEntity, System.currentTimeMillis(), SystemClock.elapsedRealtime());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onEnginePlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
        LJ(videoStateInquirer, playEntity, i, System.currentTimeMillis());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onFetchVideoModel(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, boolean z) {
        LJFF(videoStateInquirer, playEntity, z, System.currentTimeMillis());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoEngineInfos(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, VideoEngineInfos videoEngineInfos) {
        LJIIL(videoStateInquirer, playEntity, videoEngineInfos, System.currentTimeMillis());
    }

    @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
    public final void onVideoSizeChanged(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
        LJIILJJIL(videoStateInquirer, playEntity, i, i2, System.currentTimeMillis());
    }
}
