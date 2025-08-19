package X;

import androidx.lifecycle.MutableLiveData;
import com.ss.android.ugc.aweme.infini.music.InfiniMusicPlayInfo;
import com.ss.android.ugc.aweme.services.video.VEVolumeChangeOp;

/* renamed from: X.0SH7, reason: invalid class name */
/* loaded from: classes10.dex */
public interface C0SH7 extends InterfaceC383470Ety {
    void LJJLIIIJJI(InfiniMusicPlayInfo infiniMusicPlayInfo);

    MutableLiveData LLIILZL();

    long LLJILLL();

    boolean Rq0(C723090SHw c723090SHw, boolean z);

    void X3();

    MutableLiveData Xg();

    MutableLiveData Zu0();

    boolean b00();

    MutableLiveData dg0();

    void eV0(VEVolumeChangeOp vEVolumeChangeOp);

    long getPlayDuration();

    boolean isPlaying();

    MutableLiveData nZ0();

    void pauseMusic();

    void resumeMusic();

    void seek(long j);
}
