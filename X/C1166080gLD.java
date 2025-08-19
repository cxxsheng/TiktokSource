package X;

import android.view.MotionEvent;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.discover.adapter.SearchHistoryLastItemHolder_ViewBinding;
import com.ss.android.ugc.aweme.discover.delegate.intermedaite.SearchHistoryLastDelegate;

/* renamed from: X.0gLD, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1166080gLD extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int g = 0;
    public long a;
    public boolean b;
    public DmtTextView c;
    public View d;
    public final C0BCT e;
    public SearchHistoryLastDelegate.HistoryLast f;

    public C1166080gLD(View view, C0BCT c0bct) {
        super(view);
        new SearchHistoryLastItemHolder_ViewBinding(this, view);
        this.e = c0bct;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(view, new AbstractC1070060dqL() { // from class: X.0gLE
            @Override // X.AbstractC1070060dqL
            public final void LIZLLL(MotionEvent motionEvent, View view2) {
                long jCurrentTimeMillis = System.currentTimeMillis();
                C1166080gLD c1166080gLD = this.b;
                if (jCurrentTimeMillis - c1166080gLD.a < 500) {
                    return;
                }
                c1166080gLD.a = System.currentTimeMillis();
                C1166080gLD c1166080gLD2 = this.b;
                C0BCT c0bct2 = c1166080gLD2.e;
                if (c0bct2 == null) {
                    return;
                }
                SearchHistoryLastDelegate.HistoryLast historyLast = c1166080gLD2.f;
                if (historyLast == SearchHistoryLastDelegate.HistoryLast.TYPE_SHOW_MORE) {
                    c0bct2.iT();
                } else {
                    if (historyLast != SearchHistoryLastDelegate.HistoryLast.TYPE_CLEAR_ALL) {
                        return;
                    }
                    c0bct2.TR();
                }
            }
        });
    }
}
