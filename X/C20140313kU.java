package X;

import androidx.fragment.app.FragmentActivity;
import com.ss.android.ugc.aweme.listen.v2.player.ListenAwemeNewPlayer;
import com.ss.android.ugc.aweme.listen.v2.view.ListenAwemeFragment;
import com.ss.android.ugc.aweme.listen.v2.viewmodel.ListenAwemeFragmentVM;

/* renamed from: X.13kU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20140313kU implements InterfaceC20192913sy {
    public final /* synthetic */ ListenAwemeFragment LIZ;

    @Override // X.InterfaceC20192913sy
    public final ListenAwemeFragment getFragment() {
        return this.LIZ;
    }

    @Override // X.InterfaceC20192913sy
    public final ListenAwemeFragmentVM LIZ() {
        return this.LIZ.zV();
    }

    @Override // X.InterfaceC20192913sy
    public final FragmentActivity getActivity() {
        return this.LIZ.getActivity();
    }

    @Override // X.InterfaceC20192913sy
    public final ListenAwemeNewPlayer getPlayer() {
        return this.LIZ.xV();
    }

    @Override // X.InterfaceC20192913sy
    public final String getEventType() {
        return this.LIZ.zV().a.a;
    }

    public C20140313kU(ListenAwemeFragment listenAwemeFragment) {
        this.LIZ = listenAwemeFragment;
    }
}
