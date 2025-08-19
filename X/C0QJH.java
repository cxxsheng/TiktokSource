package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.live.broadcast.live.streampage.BroadcastRoomMediaCorePath;
import com.bytedance.android.live.broadcast.utils.LiveBroadcastSilentHelper;
import com.bytedance.android.live.pushstream.LiveStreamCallback$CC;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0QJH, reason: invalid class name */
/* loaded from: classes8.dex */
public final class C0QJH extends C0QJM {
    public final LiveBroadcastSilentHelper c = new LiveBroadcastSilentHelper();

    @Override // X.C0QJM, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onDestroy() {
        super.onDestroy();
        this.c.LIZJ();
    }

    @Override // X.C0QJM
    public final void Ig() {
        BroadcastRoomMediaCorePath broadcastRoomMediaCorePath;
        C0PM3 c0pm3 = new C0PM3() { // from class: X.0QJI
            @Override // X.C0PM3, X.InterfaceC631080OiN
            public final void onStreamStart() {
                LiveMode liveMode;
                C0QJO c0qjo;
                C0QK6 c0qk6 = this.a.a;
                if (c0qk6 == null || (c0qjo = (C0QJO) c0qk6.LIZJ()) == null || (liveMode = c0qjo.LJ) == null) {
                    liveMode = LiveMode.VIDEO;
                }
                LiveBroadcastSilentHelper liveBroadcastSilentHelper = this.a.c;
                liveBroadcastSilentHelper.getClass();
                Intrinsics.checkNotNullParameter(liveMode, "liveMode");
                liveBroadcastSilentHelper.LIZIZ = System.currentTimeMillis();
                liveBroadcastSilentHelper.LIZJ = liveMode;
            }

            @Override // X.C0PM3, X.InterfaceC631080OiN
            public final void reportBroadcastSilent(boolean z) {
                LiveStreamCallback$CC.$default$reportBroadcastSilent(this, z);
                this.a.c.LIZLLL(z);
            }
        };
        C0QK6 c0qk6 = this.a;
        if (c0qk6 != null && (broadcastRoomMediaCorePath = c0qk6.j) != null) {
            broadcastRoomMediaCorePath.LJIIIZ(c0pm3);
        }
    }
}
