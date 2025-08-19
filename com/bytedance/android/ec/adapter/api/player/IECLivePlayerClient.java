package com.bytedance.android.ec.adapter.api.player;

import android.content.Context;
import android.graphics.Bitmap;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import java.util.Map;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public interface IECLivePlayerClient {
    void bindRenderView();

    void blur();

    void clipRenderViewVertical(int i, int i2);

    float curPlayerVolume();

    void disableVideoRender(boolean z);

    long getAudioLostFocusTime();

    Bitmap getBitmap();

    void getBitmap(Function1<? super Bitmap, Unit> function1);

    boolean getBufferFull();

    String getCurrentResolution();

    boolean getEnableBackgroundStop();

    IECRoomEventHub getEventHub();

    LifecycleOwner getLifecycleOwner();

    String getPullStreamData();

    boolean getShouldDestroy();

    JSONObject getStatsLog();

    boolean getStopBarrier();

    String getStreamFormat();

    Pair<Integer, Integer> getVideoSize();

    int getVoiceDB();

    String identifier();

    boolean isMute();

    boolean isPlaying();

    boolean isVideoHorizontal();

    void mute();

    void pause();

    boolean preCreateSurface(Context context);

    void release();

    void resume();

    void resumePlay();

    void saveFrame(Function1<? super Bitmap, Unit> function1);

    void saveFrameV2(Function2<? super Map<String, ? extends Object>, ? super Bitmap, Unit> function2);

    void seekBy(int i);

    void setEnableBackgroundStop(boolean z);

    void setImageLayout(int i);

    void setPlayerVolume(float f);

    void setShouldDestroy(boolean z);

    void setStopBarrier(boolean z);

    void setVideoSize(Pair<Integer, Integer> pair);

    void stop();

    void stream(ECLiveRequest eCLiveRequest, Function1<? super LifecycleOwner, Unit> function1);

    void switchResolution(String str);

    void unblur();

    void unmute();

    public static final class DefaultImpls {
        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ void stream$default(IECLivePlayerClient iECLivePlayerClient, ECLiveRequest eCLiveRequest, Function1 function1, int i, Object obj) {
            if (obj == null) {
                if ((i & 2) != 0) {
                    function1 = null;
                }
                iECLivePlayerClient.stream(eCLiveRequest, function1);
                return;
            }
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: stream");
        }
    }
}
