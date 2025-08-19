package X;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.dux.titlebar.DuxTextTitleBar;
import com.bytedance.dux.titlebar.listener.OnTitleBarClickListener;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.dsp.playlist.batchmanagement.MusicPlaylistBatchManagementFragment;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.1Ai1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public class C2190861Ai1 implements OnTitleBarClickListener {
    public final long a = 300;
    public boolean b = true;
    public boolean c = true;
    public final RunnableC2190911Ai6 d = new Runnable() { // from class: X.1Ai6
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.b = true;
        }
    };
    public final RunnableC2190921Ai7 e = new Runnable() { // from class: X.1Ai7
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.c = true;
        }
    };

    @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
    public final void onBackClick(View view) {
        Object second;
        C2190621Ahd c2190621Ahd;
        C2190621Ahd c2190621Ahd2;
        if (this.b) {
            this.b = false;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, this.d, this.a);
            }
            C2190931Ai8 c2190931Ai8 = (C2190931Ai8) this;
            DuxTextTitleBar duxTextTitleBar = c2190931Ai8.f.p;
            TextView startText = null;
            if (duxTextTitleBar != null) {
                startText = duxTextTitleBar.getStartText();
            }
            Pair pair = new Pair(startText, c2190931Ai8.f.getContext());
            MusicPlaylistBatchManagementFragment musicPlaylistBatchManagementFragment = c2190931Ai8.f;
            Object first = pair.getFirst();
            if (first != null && (second = pair.getSecond()) != null) {
                if (Intrinsics.areEqual(((TextView) first).getText(), ((Context) second).getString(R.string.__res_0x7f115764))) {
                    C1363370lTQ c1363370lTQ = musicPlaylistBatchManagementFragment.f;
                    if ((c1363370lTQ instanceof C2190621Ahd) && (c2190621Ahd2 = (C2190621Ahd) c1363370lTQ) != null) {
                        c2190621Ahd2.gl1(true);
                        return;
                    }
                    return;
                }
                C1363370lTQ c1363370lTQ2 = musicPlaylistBatchManagementFragment.f;
                if (!(c1363370lTQ2 instanceof C2190621Ahd) || (c2190621Ahd = (C2190621Ahd) c1363370lTQ2) == null) {
                    return;
                }
                c2190621Ahd.gl1(false);
            }
        }
    }

    @Override // com.bytedance.dux.titlebar.listener.OnTitleBarClickListener
    public final void onEndBtnClick(View view) {
        FragmentActivity activity;
        if (this.c) {
            this.c = false;
            if (view != null) {
                TimonTransmit.android_view_View_postDelayed(view, this.e, this.a);
            }
            C2190931Ai8 c2190931Ai8 = (C2190931Ai8) this;
            MusicPlaylistBatchManagementFragment musicPlaylistBatchManagementFragment = c2190931Ai8.f;
            C2190831Ahy c2190831Ahy = musicPlaylistBatchManagementFragment.o;
            if (c2190831Ahy != null && c2190831Ahy.B) {
                if (Intrinsics.areEqual(musicPlaylistBatchManagementFragment.GV(null, false), Boolean.FALSE) && (activity = c2190931Ai8.f.getActivity()) != null) {
                    activity.finish();
                    return;
                }
                return;
            }
            FragmentActivity activity2 = musicPlaylistBatchManagementFragment.getActivity();
            if (activity2 == null) {
                return;
            }
            activity2.finish();
        }
    }
}
