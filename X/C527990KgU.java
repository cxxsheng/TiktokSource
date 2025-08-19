package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleEventObserver;
import androidx.lifecycle.LifecycleOwner;
import com.ss.android.ugc.aweme.album.MomentAlbumLauncher;
import com.ss.android.ugc.aweme.services.composer.IComposerService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0KgU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C527990KgU implements LifecycleEventObserver {
    public final /* synthetic */ MomentAlbumLauncher a;

    public C527990KgU(MomentAlbumLauncher momentAlbumLauncher) {
        this.a = momentAlbumLauncher;
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner source, Lifecycle.Event event) {
        Intrinsics.checkNotNullParameter(source, "source");
        Intrinsics.checkNotNullParameter(event, "event");
        if (event == Lifecycle.Event.ON_DESTROY) {
            IComposerService iComposerService = this.a.b;
            if (iComposerService != null) {
                iComposerService.unRegisterFlowControlCallback("moment_calendar_callback_tag");
            }
            this.a.d.clear();
        }
    }
}
