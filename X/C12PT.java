package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadDelegate;
import com.ss.android.ugc.aweme.dsp.download.LunaDownloadUtils;

/* renamed from: X.12PT, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C12PT implements ByteXGenericLifecycleObserver {
    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public final void onDestroy() {
        LunaDownloadUtils lunaDownloadUtils = LunaDownloadUtils.LIZ;
        LunaDownloadDelegate lunaDownloadDelegate = LunaDownloadUtils.LJI;
        if (lunaDownloadDelegate == null || lunaDownloadDelegate.LIZIZ() == null) {
            LunaDownloadUtils.LJIIIZ = null;
        }
    }
}
