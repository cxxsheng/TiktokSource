package X;

import android.os.SystemClock;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.ViewModel;
import com.ss.android.ugc.aweme.ml.video.brand.JXBrandExposeService;
import com.ss.android.ugc.aweme.ml.video.channel.brand.JXBrandExposeServiceImpl;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.05n7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes23.dex */
public final class C1499005n7 extends ViewModel implements LifecycleEventObserver {
    public final JXBrandExposeService a = JXBrandExposeServiceImpl.LJ();
    public long b = -1;
    public boolean c;

    public final void Yk1(boolean z) {
        if (z) {
            if (this.b == -1) {
                this.b = SystemClock.elapsedRealtime();
            }
        } else {
            if (this.b == -1) {
                return;
            }
            this.a.LIZIZ(SystemClock.elapsedRealtime() - this.b, "douyin_select", "page_banner", "watch_later", "watch_later", null, null);
            this.b = -1L;
        }
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        Yk1(source.getLifecycle().getCurrentState().isAtLeast(Lifecycle.State.RESUMED));
    }
}
