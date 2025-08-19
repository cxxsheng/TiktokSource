package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.multianchor.ui.AnchorLinkInfoView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.livesdk.link.model.IBattleRival;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.176a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210165176a extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public final Map<Integer, String> A;
    public int B;
    public final InterfaceC20872216fF C;
    public final C177R a;
    public final View b;
    public final VHeadView c;
    public final VHeadView d;
    public final TextView e;
    public final TextView f;
    public final ImageView g;
    public final TextView h;
    public final HSImageView i;
    public final View j;
    public final View k;
    public final PkTagsContainerView l;

    /* renamed from: m, reason: collision with root package name */
    public final View f4387m;
    public final HSImageView n;
    public final HSImageView o;
    public final AnchorLinkInfoView p;
    public final TextView q;
    public int r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public final HashMap<String, String> f4388t;
    public final Map<String, String> u;
    public IRoom v;
    public IRivalExtraInfo w;
    public String x;
    public IBattleRival y;
    public boolean z;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        IRoom iRoom = this.v;
        if (iRoom != null) {
            Intrinsics.checkNotNull(iRoom);
            String idStr = iRoom.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            return idStr;
        }
        return "";
    }

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        String strLJIIIIZZ;
        String strLJ;
        String str;
        String strLJFF;
        String strLIZLLL;
        String strLJIIZILJ;
        IRoom iRoom;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        if (this.a != null && panelType == "find" && (iRoom = this.v) != null) {
            Intrinsics.checkNotNull(iRoom);
            if (!TextUtils.isEmpty(iRoom.getIdStr())) {
                C177R c177r = this.a;
                IRoom iRoom2 = this.v;
                Intrinsics.checkNotNull(iRoom2);
                c177r.onExpose(iRoom2.getIdStr(), this.r);
            }
        }
        this.u.put("enter_button", panelType);
        this.u.put("enter_from", panelType);
        Map<String, String> map = this.u;
        C20964516u8 c20964516u8LJJIJIIJIL = C20901916k2.LJJIJIIJIL();
        String strLIZIZ = "";
        if (c20964516u8LJJIJIIJIL == null) {
            strLJIIIIZZ = "";
        } else {
            strLJIIIIZZ = c20964516u8LJJIJIIJIL.LJIIIIZZ(this.z);
        }
        map.put("random_npk_status", strLJIIIIZZ);
        Map<String, String> map2 = this.u;
        if (C20901916k2.LJIL() == null) {
            strLJ = "";
        } else {
            strLJ = C20921316nA.LJ(this.y);
        }
        map2.put("invite_status", strLJ);
        Map<String, String> map3 = this.u;
        if (C20903616kJ.LIZ()) {
            str = "pk_participate";
        } else {
            str = "link_participate";
        }
        map3.put("source", str);
        Map<String, String> map4 = this.u;
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI == null) {
            strLJFF = "";
        } else {
            strLJFF = c20900016jjLJJJJZI.LJFF();
        }
        map4.put("invite_mode", strLJFF);
        Map<String, String> map5 = this.u;
        C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI2 == null) {
            strLIZLLL = "";
        } else {
            strLIZLLL = c20900016jjLJJJJZI2.LIZLLL();
        }
        map5.put("battle_mode", strLIZLLL);
        Map<String, String> map6 = this.u;
        C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI3 == null) {
            strLJIIZILJ = "";
        } else {
            strLJIIZILJ = c20900016jjLJJJJZI3.LJIIZILJ();
        }
        map6.put("room_status", strLJIIZILJ);
        Map<String, String> map7 = this.u;
        C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI4 != null) {
            strLIZIZ = c20900016jjLJJJJZI4.LIZIZ();
        }
        map7.put("connection_sub_type", strLIZIZ);
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(this.u);
        C20936016pX c20936016pX = new C20936016pX();
        c20936016pX.LIZIZ(LogCommon.ROOM);
        C20903916kM.LIZIZ(c20936016pX);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_connectioninvite_anchoricon_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210165176a(View itemView, C177R c177r, DataCenter mDataCenter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.a = c177r;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.kk5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        Intrinsics.checkNotNullExpressionValue(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.tif), "findViewById(...)");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.head_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (VHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jw__res_0x7f0a4372);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (VHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2r__res_0x7f0abaea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._083_res_0x7f0ab0fb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._082_res_0x7f0ab0fa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2h9_res_0x7f0ab954);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l68);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.divider);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (PkTagsContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.j75);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.f4387m = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m4c);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.n = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m8h);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14, "findViewById(...)");
        this.o = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById14;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.v_9_res_0x7f0a9227);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15, "findViewById(...)");
        this.p = (AnchorLinkInfoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById15;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3hr_res_0x7f0abf8f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16, "findViewById(...)");
        this.q = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById16;
        this.f4388t = new HashMap<>();
        this.u = new LinkedHashMap();
        this.z = true;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        this.A = linkedHashMap;
        this.C = C20901916k2.LJJII();
        linkedHashMap.put(101, "mutual_follow");
        linkedHashMap.put(102, "recommend");
    }
}
