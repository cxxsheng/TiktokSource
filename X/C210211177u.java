package X;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210211177u extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public final AnonymousClass1782 a;
    public final VHeadView b;
    public final VHeadView c;
    public final ImageView d;
    public final HSImageView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final View i;
    public final HSImageView j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public int f4396m;
    public final PkTagsContainerView n;
    public IRivalsSearchAnchorInfo o;
    public boolean p;
    public int q;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        String secUid;
        IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = this.o;
        if (iRivalsSearchAnchorInfo != null && (secUid = iRivalsSearchAnchorInfo.getSecUid()) != null) {
            return secUid;
        }
        return "";
    }

    public final boolean h2(String str) {
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null) {
            Iterator<IBaseUser> it = interfaceC20941316qOLJ.LLILII().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(C1639270seQ.LIZ(it.next()), str)) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        String str;
        String requestId;
        String strLJFF;
        String strLIZLLL;
        String strLJIIZILJ;
        InterfaceC20919816mv interfaceC20919816mvLJFF;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = this.o;
        if (iRivalsSearchAnchorInfo != null) {
            Intrinsics.checkNotNull(iRivalsSearchAnchorInfo);
            if (iRivalsSearchAnchorInfo.getRoom() != null) {
                IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo2 = this.o;
                Intrinsics.checkNotNull(iRivalsSearchAnchorInfo2);
                if (iRivalsSearchAnchorInfo2.getRoomId() != 0) {
                    IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo3 = this.o;
                    Intrinsics.checkNotNull(iRivalsSearchAnchorInfo3);
                    IRoom room = iRivalsSearchAnchorInfo3.getRoom();
                    HashMap map = new HashMap();
                    String anchorId = room.getAnchorId();
                    anchorId.toString();
                    map.put("right_user_id", anchorId);
                    map.put("right_room_id", room.getIdStr());
                    map.put("connection_type", "manual_pk");
                    map.put("list_type", UserListInviteType.LIZ(this.f4396m, null));
                    if (this.p) {
                        str = "2";
                    } else {
                        str = ProfileManager.VERSION;
                    }
                    map.put("right_user_status", str);
                    String strLIZIZ = "";
                    if (C20901916k2.LJFF() == null || (interfaceC20919816mvLJFF = C20901916k2.LJFF()) == null || (requestId = interfaceC20919816mvLJFF.getRequestId()) == null) {
                        requestId = "";
                    }
                    map.put("request_id", requestId);
                    map.put("invitee_list", "search");
                    map.put("list_num", String.valueOf(this.q + 1));
                    map.put("enter_from", panelType);
                    map.put("source", "pk_banner");
                    C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI == null) {
                        strLJFF = "";
                    } else {
                        strLJFF = c20900016jjLJJJJZI.LJFF();
                    }
                    map.put("invite_mode", strLJFF);
                    C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI2 == null) {
                        strLIZLLL = "";
                    } else {
                        strLIZLLL = c20900016jjLJJJJZI2.LIZLLL();
                    }
                    map.put("battle_mode", strLIZLLL);
                    C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI3 == null) {
                        strLJIIZILJ = "";
                    } else {
                        strLJIIZILJ = c20900016jjLJJJJZI3.LJIIZILJ();
                    }
                    map.put("room_status", strLJIIZILJ);
                    C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI4 != null) {
                        strLIZIZ = c20900016jjLJJJJZI4.LIZIZ();
                    }
                    map.put("connection_sub_type", strLIZIZ);
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
                    C20936016pX c20936016pX = new C20936016pX();
                    c20936016pX.LIZIZ(LogCommon.ROOM);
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
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C210211177u(View itemView, AnonymousClass1782 mListener, DataCenter mDataCenter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.a = mListener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.head_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (VHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3_d_res_0x7f0ac491);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (VHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pbm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m34);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2r__res_0x7f0abaea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2_0_res_0x7f0abe08);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_r_res_0x7f0ab7af);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.l68);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m7m);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = (HSImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2h9_res_0x7f0ab954);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3hr_res_0x7f0abf8f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.l = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12, "findViewById(...)");
        this.n = (PkTagsContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
    }
}
