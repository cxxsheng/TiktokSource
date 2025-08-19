package X;

import com.bytedance.ies.xelement.defaultimpl.player.engine.api.player.PlaybackState;
import com.ss.ttvideoengine.Resolution;
import com.ss.ttvideoengine.model.VideoModel;
import java.io.FileDescriptor;

/* renamed from: X.1Gs3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2349961Gs3 {
    void LIZ(long j);

    void LIZIZ(Resolution resolution, VideoModel videoModel);

    long LIZJ();

    boolean LIZLLL();

    void LJ(long j, C2349981Gs5 c2349981Gs5);

    int LJFF();

    long getCurrentPlaybackTime();

    long getDuration();

    PlaybackState getPlaybackState();

    void pause();

    void release();

    void resume();

    void setDataSource(FileDescriptor fileDescriptor, long j, long j2);

    void setDirectURL(String str);

    void setDirectUrlUseDataLoader(String str, String str2);

    void setLocalURL(String str);

    void stop();
}
