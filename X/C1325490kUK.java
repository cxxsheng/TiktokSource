package X;

import Y.ACListenerS40S0100000_2;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.message.model.Gift;
import com.ss.android.ugc.aweme.message.model.GiftStatisticsStruct;
import com.ss.android.ugc.aweme.notification.model.UrgeModelV2;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0kUK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1325490kUK {
    public final View LIZ;
    public final TextView LIZIZ;
    public final RecyclerView LIZJ;
    public final View LIZLLL;
    public final TextView LJ;
    public final TextView LJFF;
    public final View LJI;
    public final ViewGroup LJII;
    public final ViewGroup LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public int LJIIJJI;
    public final int LJIIL;

    public final void LIZIZ() {
        if (!this.LJIIIZ) {
            this.LIZ.setVisibility(8);
            return;
        }
        if (this.LJIIJJI == this.LJIIL && this.LJIIJ) {
            this.LIZ.setVisibility(8);
            return;
        }
        this.LIZ.setVisibility(0);
        int i = this.LJIIJJI;
        if (i == this.LJIIL) {
            this.LJII.setVisibility(8);
            this.LJI.setVisibility(8);
        } else if (i == 0) {
            this.LJII.setVisibility(0);
            this.LJI.setVisibility(0);
        }
        if (!this.LJIIJ) {
            if (this.LJIIIIZZ.getVisibility() != 0) {
                this.LJIIIIZZ.setVisibility(0);
            }
        } else {
            this.LJIIIIZZ.setVisibility(8);
            this.LJI.setVisibility(8);
        }
    }

    public C1325490kUK(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        this.LIZ = view;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.d20);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.LIZIZ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j0t);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.LIZJ = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.crb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.LIZLLL = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3yu_res_0x7f0ac246);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.LJ = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xsf);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.LJFF = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3yp_res_0x7f0ac241);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.LJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id._3yt_res_0x7f0ac245);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.LJII = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.skt);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.LJIIIIZZ = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        this.LJIIIZ = true;
        this.LJIIJ = true;
        this.LJIIL = 1;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_BstHook_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, new ACListenerS40S0100000_2(this, 4640));
    }

    public final void LIZ(UrgeModelV2.Data data) {
        List<Gift> listLIZIZ;
        GiftStatisticsStruct giftStatisticsStructLIZJ = data.LIZJ();
        boolean z = true;
        if (giftStatisticsStructLIZJ == null) {
            this.LJIIJ = true;
            return;
        }
        this.LIZIZ.setText(C1HGI.LIZIZ(giftStatisticsStructLIZJ.LIZ()));
        this.LJ.setText(this.LIZ.getContext().getResources().getString(R.string.__res_0x7f116b99, C1HGI.LIZIZ(data.LJI())));
        this.LJFF.setText(this.LIZ.getContext().getResources().getString(R.string.__res_0x7f116b99, C1HGI.LIZIZ(data.LJ())));
        RecyclerView recyclerView = this.LIZJ;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(this.LIZ.getContext(), 0, false);
        linearLayoutManager.setStackFromEnd(true);
        recyclerView.setLayoutManager(linearLayoutManager);
        RecyclerView recyclerView2 = this.LIZJ;
        List<Gift> listLIZIZ2 = giftStatisticsStructLIZJ.LIZIZ();
        if (listLIZIZ2 == null) {
            listLIZIZ2 = CollectionsKt__CollectionsKt.emptyList();
        }
        recyclerView2.setAdapter(new C1079750e5y(R.layout.__res_0x7f0d0529, listLIZIZ2));
        if (data.LIZJ().LIZ() > 0 && (listLIZIZ = data.LIZJ().LIZIZ()) != null && listLIZIZ.size() > 0) {
            z = false;
        }
        this.LJIIJ = z;
        int iLJI = data.LJI();
        int iLJ = data.LJ();
        if (iLJI == 0 && iLJ == 0) {
            this.LJIIJJI = this.LJIIL;
        } else {
            this.LJIIJJI = 0;
        }
        LIZIZ();
    }
}
