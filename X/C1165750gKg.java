package X;

import android.view.MotionEvent;
import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.discover.adapter.SearchHistoryItemViewHolder_ViewBinding;
import com.ss.android.ugc.aweme.discover.model.SearchHistory;

/* renamed from: X.0gKg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1165750gKg extends RecyclerView.ViewHolder {
    public static final /* synthetic */ int e = 0;
    public View a;
    public TextView b;
    public SearchHistory c;
    public final C0BCT d;

    public C1165750gKg(View view, C0BCT c0bct) {
        super(view);
        new SearchHistoryItemViewHolder_ViewBinding(this, view);
        this.d = c0bct;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(this.a, new AbstractC1070060dqL() { // from class: X.0gKh
            @Override // X.AbstractC1070060dqL
            public final void LIZLLL(MotionEvent motionEvent, View view2) {
                C1165750gKg c1165750gKg = this.b;
                C0BCT c0bct2 = c1165750gKg.d;
                if (c0bct2 != null) {
                    c0bct2.ZR(c1165750gKg.c, c1165750gKg.getAdapterPosition());
                }
            }
        });
    }
}
