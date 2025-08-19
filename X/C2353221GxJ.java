package X;

import Y.ACListenerS19S0200000_6;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ixigua.commonui.uikit.basic.XGTextView;
import com.ixigua.utility.UtilityKotlinExtentionsKt;
import com.ss.android.ugc.aweme.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GxJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2353221GxJ extends RecyclerView.Adapter<C2353261GxN> {
    public C0B7D a;
    public final List<C2353231GxK> b;

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemCount() {
        return this.b.size();
    }

    public C2353221GxJ(List<C2353231GxK> list) {
        this.b = list;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final int getItemViewType(int i) {
        if (getItemCount() - 1 == i) {
            return 1;
        }
        return 0;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final RecyclerView.ViewHolder onCreateViewHolder(ViewGroup viewGroup, int i) throws Throwable {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(viewGroup.getContext()), R.layout.__res_0x7f0d4400, viewGroup, false);
        Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "LayoutInflater.from(pare…nu_option, parent, false)");
        return new C2353261GxN(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.Adapter
    public final void onBindViewHolder(RecyclerView.ViewHolder viewHolder, int i) {
        C2353261GxN c2353261GxN = (C2353261GxN) viewHolder;
        C2353231GxK c2353231GxK = this.b.get(i);
        c2353261GxN.a.setText(c2353231GxK.LIZ);
        c2353261GxN.a.setFontType(3);
        int i2 = C2353281GxP.LIZ[c2353231GxK.LIZJ.ordinal()];
        int i3 = 0;
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    XGTextView xGTextView = c2353261GxN.a;
                    View itemView = c2353261GxN.itemView;
                    Intrinsics.checkExpressionValueIsNotNull(itemView, "itemView");
                    xGTextView.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(itemView.getResources(), R.color.__res_0x7f0605b5));
                }
            } else {
                View itemView2 = c2353261GxN.itemView;
                Intrinsics.checkExpressionValueIsNotNull(itemView2, "itemView");
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView2, R.id.qru);
                Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "itemView.menu_option");
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setAlpha(0.3f);
                c2353261GxN.d = false;
            }
        } else {
            XGTextView xGTextView2 = c2353261GxN.a;
            View itemView3 = c2353261GxN.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView3, "itemView");
            xGTextView2.setTextColor(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor(itemView3.getResources(), R.color.__res_0x7f060950));
        }
        if (c2353261GxN.d) {
            C1CM8.LIZ(c2353261GxN.itemView);
        }
        if (c2353231GxK.LIZLLL != 0) {
            UtilityKotlinExtentionsKt.setVisibilityVisible(c2353261GxN.b);
            c2353261GxN.b.setImageResource(c2353231GxK.LIZLLL);
        }
        View view = c2353261GxN.c;
        if (!c2353231GxK.LJ) {
            i3 = 8;
        }
        view.setVisibility(i3);
        if (1 == c2353261GxN.getItemViewType()) {
            View itemView4 = c2353261GxN.itemView;
            Intrinsics.checkExpressionValueIsNotNull(itemView4, "itemView");
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView4, R.id.divider);
            Intrinsics.checkExpressionValueIsNotNull(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "itemView.divider");
            UtilityKotlinExtentionsKt.setVisibilityGone(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(c2353261GxN.itemView, new ACListenerS19S0200000_6(this, c2353231GxK, i, 164));
    }
}
