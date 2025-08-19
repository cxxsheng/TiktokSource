package X;

import android.view.Surface;
import android.view.View;
import android.view.ViewGroup;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.live.alphaplayer.model.DataSource;
import com.ss.android.ugc.aweme.live.alphaplayer.model.MaskSrc;
import com.ss.android.ugc.aweme.live.alphaplayer.player.PlayerState;

/* renamed from: X.18jy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21411118jy implements InterfaceC21407218jL, ByteXGenericLifecycleObserver {
    public long a;
    public boolean b;
    public PlayerState c;
    public InterfaceC21406918jI d;
    public InterfaceC21407118jK e;
    public boolean f;

    @Override // X.InterfaceC21407218jL
    public final void LIZLLL() {
    }

    @Override // X.InterfaceC21407218jL
    public final int LJ() {
        return 0;
    }

    @Override // X.InterfaceC21407218jL
    public final void LJFF(InterfaceC2335641GNz interfaceC2335641GNz, long j) {
    }

    @Override // X.InterfaceC21407218jL
    public final void LJIIIZ(MaskSrc maskSrc) {
    }

    public final void LJIIL() {
    }

    @Override // X.InterfaceC21407218jL
    public final void cancel() {
    }

    @Override // X.InterfaceC21407218jL
    public final int getDuration() {
        return -1;
    }

    @Override // X.InterfaceC21407218jL
    public final String getPlayerType() {
        return "unknown";
    }

    @Override // X.InterfaceC21407218jL
    public final View getView() {
        return null;
    }

    @Override // X.InterfaceC21407218jL
    public final boolean isPlaying() {
        return false;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_STOP) {
            onStop();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void pause() {
    }

    @Override // X.InterfaceC21407218jL
    public final void reset() {
    }

    @Override // X.InterfaceC21407218jL
    public final void seekTo(int i) {
    }

    @Override // X.InterfaceC21407218jL
    public final void stop() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        release();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
        pause();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
        resume();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_STOP)
    public void onStop() {
        stop();
    }

    @Override // X.InterfaceC21407218jL
    public final void release() {
        throw null;
    }

    public final void LJIIJ() {
        this.b = false;
        this.a = 0L;
        InterfaceC21407118jK interfaceC21407118jK = this.e;
        if (interfaceC21407118jK != null) {
            interfaceC21407118jK.LIZ();
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void resume() {
        if (this.b) {
            LIZLLL();
        } else {
            if (!this.f) {
                return;
            }
            this.f = false;
            LJIIL();
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZIZ(InterfaceC21406918jI interfaceC21406918jI) {
        this.d = interfaceC21406918jI;
    }

    @Override // X.InterfaceC21407218jL
    public final InterfaceC21407218jL LJIIIIZZ(InterfaceC21407118jK interfaceC21407118jK) {
        this.e = interfaceC21407118jK;
        return this;
    }

    public final void LJIILIIL(DataSource dataSource) {
        throw null;
    }

    @Override // X.InterfaceC21407218jL
    public final void setSurface(Surface surface) {
        throw null;
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZ(ViewGroup viewGroup) {
        if (viewGroup == null) {
        } else {
            throw null;
        }
    }

    @Override // X.InterfaceC21407218jL
    public final void LIZJ(ViewGroup viewGroup) {
        if (viewGroup == null) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroup, null);
    }

    @Override // X.InterfaceC21407218jL
    public final void LJI(DataSource dataSource) {
        LJII(dataSource, false);
    }

    @Override // X.InterfaceC21407218jL
    public final void LJII(DataSource dataSource, boolean z) {
        throw null;
    }

    public final void LJIIJJI(int i, int i2, String str, boolean z) {
        InterfaceC21406918jI interfaceC21406918jI = this.d;
        if (interfaceC21406918jI == null) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(str);
        sb.append(", messageId: ");
        sb.append(this.a);
        interfaceC21406918jI.LIZ(i, i2, "unknown", StringBuilderCache.release(sb), z);
    }
}
