package X;

import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.shopping.inflow.compat.ToggleBottomSheetFragment;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0D6X, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0D6X implements InterfaceC337590D5e, ByteXGenericLifecycleObserver {
    public boolean a;
    public boolean b;
    public final FragmentActivity c;

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_CREATE) {
            onCreate();
            return;
        }
        if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        } else if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_CREATE)
    public final void onCreate() {
        this.a = C340300DFp.LIZIZ.isPlaying();
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        if (this.a) {
            C340300DFp c340300DFp = C340300DFp.LIZIZ;
            c340300DFp.recoverVideo();
            c340300DFp.recoverAudio();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public final void onPause() {
        C340300DFp.LIZIZ.interruptResumePlayerOnResume(true, this.c);
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public final void onResume() {
        if (!this.b && this.a) {
            C340300DFp c340300DFp = C340300DFp.LIZIZ;
            c340300DFp.recoverVideo();
            c340300DFp.recoverAudio();
        }
    }

    public C0D6X(ToggleBottomSheetFragment fragment) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        this.a = true;
        this.c = fragment.getActivity();
        fragment.addExpendStateChangedListener(this);
    }

    @Override // X.InterfaceC337590D5e
    public final void LJJJZ(boolean z) {
        this.b = z;
        if (z) {
            C340300DFp.LIZIZ.pauseVideoPlaying();
        } else {
            if (!this.a) {
                return;
            }
            C340300DFp c340300DFp = C340300DFp.LIZIZ;
            c340300DFp.recoverVideo();
            c340300DFp.recoverAudio();
        }
    }
}
