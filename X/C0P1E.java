package X;

import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.IInputVideoStream;
import com.ss.avframework.livestreamv2.core.ILayerControl;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import com.ss.avframework.livestreamv2.filter.IFilterManager;
import com.ss.avframework.livestreamv2.render.IRenderFilter;
import com.ss.avframework.opengl.RenderVideoSink;
import java.util.List;

/* renamed from: X.0P1E, reason: invalid class name */
/* loaded from: classes8.dex */
public interface C0P1E {
    AudioDeviceModule LIZ();

    void LIZIZ(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener);

    boolean LIZJ();

    int LIZLLL();

    void LJ(LiveCore.ILiveCoreVideoFrameAvailableListener iLiveCoreVideoFrameAvailableListener);

    RenderVideoSink LJFF(String str, Object obj);

    int LJI();

    void LJII();

    void LJIIIIZZ(C642340P1h c642340P1h);

    LiveCore.Builder LJIILLIIL();

    IRenderFilter LJIJ();

    ILayerControl LJLJJLL();

    RenderVideoSink LLD(String str);

    void adaptedVideoResolution(int i, int i2);

    void addSeiField(String str, Object obj, int i, boolean z, boolean z2, int i2);

    IInputVideoStream createInputVideoStream();

    boolean d();

    void e(boolean z);

    IAudioFilterManager getAudioFilterMgr();

    IInputVideoStream getOriginInputVideoStream();

    List<String> getUrls();

    IFilterManager getVideoFilterMgr();

    void onInteractEvent(int i, int i2, Object... objArr);

    void setEnableServerMix(boolean z);

    void setOriginVideoTrack(String str);

    void setPublishMixBgColor(int i);

    void setShouldAutoReconnect(boolean z);

    void start(List<String> list);

    void stop();

    void switchAudioMode(int i);
}
