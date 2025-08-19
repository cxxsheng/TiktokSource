package X;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.ss.android.ugc.aweme.dsp.playlist.detail.MusicPlaylistDetailFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.1Aei, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class RunnableC2188811Aei implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ MusicPlaylistDetailFragment a;

    public RunnableC2188811Aei(MusicPlaylistDetailFragment musicPlaylistDetailFragment) {
        this.a = musicPlaylistDetailFragment;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int height;
        View view;
        int iHV = this.a.HV();
        MusicPlaylistDetailFragment musicPlaylistDetailFragment = this.a;
        if (musicPlaylistDetailFragment.r && (view = musicPlaylistDetailFragment.p) != null) {
            height = view.getHeight();
        } else {
            height = 0;
        }
        RecyclerView recyclerView = this.a.n;
        if (recyclerView != null) {
            recyclerView.setPadding(0, 0, 0, iHV + height);
        }
    }
}
