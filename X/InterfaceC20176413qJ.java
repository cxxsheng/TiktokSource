package X;

import com.ss.android.ugc.aweme.player.sdk.api.OnUIPlayListener;
import kotlin.Deprecated;

/* renamed from: X.13qJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public interface InterfaceC20176413qJ extends InterfaceViewOnAttachStateChangeListenerC20176513qK, OnUIPlayListener, InterfaceC20176913qO {
    void LJJLJLI(int i);

    void onPlayCompleted(String str);

    void onPlayCompletedFirstTime(String str);

    @Deprecated(message = "use onPlayPrepare")
    void onPreparePlay(String str);

    void onResumePlay(String str);

    void onSurfaceAvailable(int i, int i2);

    void onSurfaceDestroyed();
}
