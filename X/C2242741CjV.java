package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.ies.dmt.ui.widget.DmtTextView;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.socialnotice.expriment.NoticeListHideOnlineStatus;
import kotlin.Pair;

/* renamed from: X.1CjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final /* synthetic */ class C2242741CjV implements InterfaceC781030Ude {
    public final /* synthetic */ C2242951Cjq LIZ;

    public /* synthetic */ C2242741CjV(C2242951Cjq c2242951Cjq) {
        this.LIZ = c2242951Cjq;
    }

    @Override // X.InterfaceC781030Ude
    public final void LIZ(Pair pair) {
        C2242951Cjq c2242951Cjq = this.LIZ;
        c2242951Cjq.getClass();
        if (((Boolean) pair.getFirst()).booleanValue()) {
            if (((Boolean) NoticeListHideOnlineStatus.LIZ.getValue()).booleanValue()) {
                c2242951Cjq.LIZLLL(c2242951Cjq.LJIIJ);
            } else {
                DmtTextView dmtTextView = c2242951Cjq.LJ;
                dmtTextView.setText("在线");
                dmtTextView.setVisibility(0);
                dmtTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ColorLancet_parseColor("#29AD03"));
                dmtTextView.setBackgroundResource(R.drawable.__res_0x7f0808d1);
            }
            Context context = c2242951Cjq.LJ.getContext();
            c2242951Cjq.LIZIZ.setBackgroundResource(R.drawable.__res_0x7f0808eb);
            c2242951Cjq.LIZJ.setBackgroundResource(R.drawable.__res_0x7f0808eb);
            if (c2242951Cjq.LJIIL == null) {
                c2242951Cjq.LJIIL = C831790WdK.LIZ(context, R.drawable.__res_0x7f082aac, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(context, R.color.__res_0x7f0602a6));
            }
            Drawable drawable = c2242951Cjq.LJIIL;
            if (drawable != null) {
                c2242951Cjq.LIZJ.setImageDrawable(drawable);
                return;
            } else {
                c2242951Cjq.LIZJ.setImageResource(R.drawable.__res_0x7f082aac);
                return;
            }
        }
        c2242951Cjq.LJIILJJIL();
        c2242951Cjq.LIZLLL(c2242951Cjq.LJIIJ);
    }
}
