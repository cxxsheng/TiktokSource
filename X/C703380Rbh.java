package X;

import android.app.Activity;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.services.composer.editor.InfiniComposer;
import com.ss.android.ugc.aweme.shortvideo.performance.AVPerformance;
import io.reactivex.disposables.CompositeDisposable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Rbh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes9.dex */
public final class C703380Rbh {
    public final Activity LIZ;
    public final InfiniComposer LIZIZ;
    public final CompositeDisposable LIZJ;

    public C703380Rbh(long j, FragmentActivity activity, Lifecycle lifecycle) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifecycle, "lifecycle");
        this.LIZ = activity;
        InfiniComposer infiniComposer = new InfiniComposer();
        this.LIZIZ = infiniComposer;
        this.LIZJ = new CompositeDisposable();
        infiniComposer.setFirstFrameStartTime(j);
        AVPerformance.a.step("av_video_infini_edit_first_frame", "Entrance_build_data");
        lifecycle.addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Rbi
            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_DESTROY) {
                    onDestroy();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
            public final void onDestroy() {
                this.a.LIZJ.dispose();
            }
        });
    }
}
