package X;

import X.InterfaceC2354601GzX;
import android.view.Surface;
import com.ss.android.ugc.aweme.live.alphaplayer.model.VideoInfo;

/* renamed from: X.1GzX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public interface InterfaceC2354601GzX<T extends InterfaceC2354601GzX> {
    void LIZ(InterfaceC657970Pke<T> interfaceC657970Pke);

    void LIZIZ();

    void LIZJ(InterfaceC657980Pkf<T> interfaceC657980Pkf);

    void LIZLLL();

    void LJ(InterfaceC657990Pkg<T> interfaceC657990Pkg);

    void LJFF(InterfaceC657960Pkd<T> interfaceC657960Pkd);

    String LJI();

    int getCurrentPosition();

    VideoInfo getVideoInfo();

    boolean isPlaying();

    void pause();

    void prepareAsync();

    void release();

    void reset();

    void seekTo(int i);

    void setDataSource(String str);

    void setLooping(boolean z);

    void setSurface(Surface surface);

    void start();

    void stop();
}
