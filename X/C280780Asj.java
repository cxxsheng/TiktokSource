package X;

import com.bytedance.android.livelite.LiveLiteFragment;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Asj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C280780Asj implements InterfaceC280790Ask {
    public final /* synthetic */ LiveLiteFragment LIZ;

    public C280780Asj(LiveLiteFragment liveLiteFragment) {
        this.LIZ = liveLiteFragment;
    }

    @Override // X.InterfaceC280790Ask
    public final void LIZ(LivePlayerView playerView, boolean z) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Iterator<InterfaceC280790Ask> it = this.LIZ.u.iterator();
        while (it.hasNext()) {
            it.next().LIZ(playerView, z);
        }
    }

    @Override // X.InterfaceC280790Ask
    public final void LIZIZ(LivePlayerView playerView, boolean z) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Iterator<InterfaceC280790Ask> it = this.LIZ.u.iterator();
        while (it.hasNext()) {
            it.next().LIZIZ(playerView, z);
        }
    }

    @Override // X.InterfaceC280790Ask
    public final void LIZLLL(LivePlayerView playerView, boolean z) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Iterator<InterfaceC280790Ask> it = this.LIZ.u.iterator();
        while (it.hasNext()) {
            it.next().LIZLLL(playerView, z);
        }
    }

    @Override // X.InterfaceC280790Ask
    public final void LIZJ(LivePlayerView playerView, String error) {
        Intrinsics.checkNotNullParameter(playerView, "playerView");
        Intrinsics.checkNotNullParameter(error, "error");
        Iterator<InterfaceC280790Ask> it = this.LIZ.u.iterator();
        while (it.hasNext()) {
            it.next().LIZJ(playerView, error);
        }
    }
}
