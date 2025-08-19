package X;

import android.view.View;
import com.bytedance.android.shopping.api.video.ECVideoPlayerView;
import com.bytedance.android.shopping.widget.ecvideoplayer.ECVideoView;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;

/* renamed from: X.15Te, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public interface InterfaceC20567115Te {
    void LIZIZ();

    void LJJJJ(boolean z);

    void LJJJJI(AbstractC20568415Tr abstractC20568415Tr, int i, int i2, InterfaceC549920Lal interfaceC549920Lal, Function2<? super Integer, ? super Integer, Unit> function2);

    ECVideoPlayerView getECSimVideoView();

    ECVideoView getECVideoView();

    View getView();

    boolean isPlaying();

    void pause();

    void release();

    void stop();
}
