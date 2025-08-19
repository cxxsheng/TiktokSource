package X;

import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.base.utils.UnitUtils;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.challenge.ui.lynx.LynxBaseAdapter;
import com.ss.android.ugc.aweme.challenge.ui.viewholder.AbsChallengeViewHolder;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import t.TimonTransmit;

/* renamed from: X.0kbV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1329940kbV extends AbsChallengeViewHolder {
    public final LynxBaseAdapter c;
    public final C1219130him d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1329940kbV(ViewGroup itemView, boolean z) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        RecyclerView recyclerView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qa4);
        LynxBaseAdapter lynxBaseAdapter = new LynxBaseAdapter(recyclerView);
        this.c = lynxBaseAdapter;
        recyclerView.setAdapter(lynxBaseAdapter);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(itemView.getContext());
        linearLayoutManager.setOrientation(1);
        recyclerView.setLayoutManager(linearLayoutManager);
        ViewUtils.LJIILJJIL(z, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.qa_));
        C1219130him c1219130him = new C1219130him(itemView, recyclerView, UnitUtils.dp2px(76.0d));
        this.d = c1219130him;
        c1219130him.LJFF = new InterfaceC1219150hio() { // from class: X.0kbY
            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1219150hio
            public final void LIZ(RecyclerView.ViewHolder viewHolder) {
                InterfaceC1329980kbZ interfaceC1329980kbZ;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if ((viewHolder instanceof InterfaceC1329980kbZ) && (interfaceC1329980kbZ = (InterfaceC1329980kbZ) viewHolder) != null) {
                    View itemView2 = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    interfaceC1329980kbZ.onViewDetachedFromWindow(itemView2);
                }
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // X.InterfaceC1219150hio
            public final void LIZIZ(RecyclerView.ViewHolder viewHolder) {
                InterfaceC1329980kbZ interfaceC1329980kbZ;
                Intrinsics.checkNotNullParameter(viewHolder, "viewHolder");
                if ((viewHolder instanceof InterfaceC1329980kbZ) && (interfaceC1329980kbZ = (InterfaceC1329980kbZ) viewHolder) != null) {
                    View itemView2 = viewHolder.itemView;
                    Intrinsics.checkNotNullExpressionValue(itemView2, "itemView");
                    interfaceC1329980kbZ.onViewAttachedToWindow(itemView2);
                }
            }
        };
        TimonTransmit.android_view_View_post(recyclerView, new Runnable() { // from class: X.0kbW
            public CallbackRunnable _d_p;

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r1v0, types: [X.0kbX] */
            @Override // java.lang.Runnable
            public final void run() {
                InterfaceC926470a6k interfaceC926470a6kH2 = this.a.h2();
                final C1329940kbV c1329940kbV = this.a;
                interfaceC926470a6kH2.P4(new InterfaceC1323930kRo() { // from class: X.0kbX
                    @Override // X.InterfaceC1323930kRo
                    public final void onScroll(int i, int i2) {
                    }

                    @Override // X.InterfaceC1323930kRo
                    public final boolean onScrollEnd() {
                        return false;
                    }

                    @Override // X.InterfaceC1323930kRo
                    public final void onScrolled(float f, float f2) {
                        C1219130him.LIZ(c1329940kbV.d);
                    }
                });
                C1219130him.LIZ(this.a.d);
            }
        });
    }
}
