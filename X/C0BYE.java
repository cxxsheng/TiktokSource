package X;

import Y.ACListenerS43S0100000_6;
import android.graphics.drawable.Drawable;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BYE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BYE extends C0XF0<C0BYA, C0BYF> {
    @Override // X.C0XF0
    public final RecyclerView.ViewHolder LIZLLL(LayoutInflater inflater, ViewGroup parent) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Intrinsics.checkNotNullParameter(parent, "parent");
        return new C0BYF(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3c99, parent, false));
    }

    @Override // X.C0XF0
    public final void LIZIZ(RecyclerView.ViewHolder viewHolder, C0BYA c0bya) {
        C0BYF holder = (C0BYF) viewHolder;
        C0BYA item = c0bya;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Intrinsics.checkNotNullParameter(item, "item");
        int i = item.LIZ;
        if (i == 0) {
            holder.a.setText(R.string.__res_0x7f119cb4);
            return;
        }
        holder.getClass();
        if (i != 1) {
            return;
        }
        if (C309360Bxj.LJIIJ() != null && C309360Bxj.LJIIJ().isAnchor().booleanValue()) {
            holder.a.setText(R.string.__res_0x7f119cb6);
            Drawable drawableLJIIJJI = C1621630sBy.LJIIJJI(R.drawable.__res_0x7f086d69);
            drawableLJIIJJI.setBounds(0, 0, C1621630sBy.LIZJ(15.0f), C1621630sBy.LIZJ(18.0f));
            holder.a.setCompoundDrawables(null, null, drawableLJIIJJI, null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(holder.a, new ACListenerS43S0100000_6(holder, 149));
            return;
        }
        holder.a.setText(R.string.__res_0x7f119cb5);
    }
}
