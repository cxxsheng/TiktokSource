package X;

import android.content.Context;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import com.bytedance.classroom.hostapi.dependency.video.IVideoPlayer;

/* renamed from: X.0Wwf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public interface InterfaceC843780Wwf extends IVideoPlayer {
    void LIZ(InterfaceC2362161HRz interfaceC2362161HRz);

    void LIZIZ();

    void LIZJ(Lifecycle lifecycle, C1HS4 c1hs4);

    void LJI(Lifecycle lifecycle, C1HS4 c1hs4);

    void LJII(boolean z);

    void LJIILIIL(InterfaceC2362161HRz interfaceC2362161HRz);

    void LJJLIIIJ();

    void clear();

    Context getContainerContext();

    ViewGroup getRenderViewContainer();

    InterfaceC842820Wv7 getVideoStateInquirer();

    void setSensorEnabled(boolean z);
}
