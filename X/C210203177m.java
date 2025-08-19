package X;

import android.content.Context;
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
import com.bytedance.android.live.revlink.impl.multianchor.ui.AnchorLinkInfoView;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.livesdk.link.model.IRivalsSearchAnchorInfo;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdk.widget.VHeadView;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177m, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C210203177m extends RecyclerView.ViewHolder implements Observer<KVData>, InterfaceC21063717Oe {
    public final AnonymousClass1782 a;
    public final VHeadView b;
    public final VHeadView c;
    public final VHeadView d;
    public final ImageView e;
    public final TextView f;
    public final TextView g;
    public final TextView h;
    public final View i;
    public final HSImageView j;
    public final TextView k;
    public final TextView l;

    /* renamed from: m, reason: collision with root package name */
    public int f4394m;
    public SearchSourceFlag n;
    public final PkTagsContainerView o;
    public final AnchorLinkInfoView p;
    public final Context q;
    public final InterfaceC20907116ks r;
    public final InterfaceC210069172i s;

    /* renamed from: t, reason: collision with root package name */
    public IRivalsSearchAnchorInfo f4395t;
    public int u;
    public int v;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        String secUid;
        IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = this.f4395t;
        if (iRivalsSearchAnchorInfo != null && (secUid = iRivalsSearchAnchorInfo.getSecUid()) != null) {
            return secUid;
        }
        return "";
    }

    public final int i2() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (!C270180Abd.LIZ(iLIZJ, 64) && this.n != SearchSourceFlag.MAIN_LINK) {
            return 1;
        }
        return 7;
    }

    public final InterfaceC20961816th h2() {
        int iLIZJ;
        InterfaceC20887716hk interfaceC20887716hkLJIILIIL = C20901916k2.LJIILIIL();
        if (interfaceC20887716hkLJIILIIL != null) {
            iLIZJ = interfaceC20887716hkLJIILIIL.LIZJ();
        } else {
            iLIZJ = 0;
        }
        if (!C270180Abd.LIZ(iLIZJ, 64) && this.n != SearchSourceFlag.MAIN_LINK) {
            InterfaceC210069172i interfaceC210069172i = this.s;
            if (interfaceC210069172i == null || interfaceC210069172i.B9() == null) {
                return null;
            }
            return this.s.B9();
        }
        InterfaceC20907116ks interfaceC20907116ks = this.r;
        if (interfaceC20907116ks == null || interfaceC20907116ks.B9() == null) {
            return null;
        }
        return this.r.B9();
    }

    @Override // androidx.lifecycle.Observer
    public final /* bridge */ /* synthetic */ void onChanged(Object obj) {
    }

    public final boolean j2(IBaseUser iBaseUser) {
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null && iBaseUser != null) {
            Iterator<IBaseUser> it = interfaceC20941316qOLJ.LJFF().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(C1639270seQ.LIZ(it.next()), C1639270seQ.LIZ(iBaseUser))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    public final boolean k2(IBaseUser iBaseUser) {
        InterfaceC20941316qO interfaceC20941316qOLJ = C20901916k2.LJ();
        if (interfaceC20941316qOLJ != null && iBaseUser != null) {
            Iterator<IBaseUser> it = interfaceC20941316qOLJ.LLILII().iterator();
            while (it.hasNext()) {
                if (TextUtils.equals(C1639270seQ.LIZ(it.next()), C1639270seQ.LIZ(iBaseUser))) {
                    return true;
                }
            }
            return false;
        }
        return false;
    }

    @Override // X.InterfaceC21063717Oe
    public final void LJIJI(String panelType) {
        String requestId;
        String str;
        String strLJFF;
        String strLIZLLL;
        InterfaceC20919816mv interfaceC20919816mvLJFF;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo = this.f4395t;
        if (iRivalsSearchAnchorInfo != null) {
            Intrinsics.checkNotNull(iRivalsSearchAnchorInfo);
            if (iRivalsSearchAnchorInfo.getRoom() != null) {
                IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo2 = this.f4395t;
                Intrinsics.checkNotNull(iRivalsSearchAnchorInfo2);
                if (iRivalsSearchAnchorInfo2.getRoomId() != 0) {
                    IRivalsSearchAnchorInfo iRivalsSearchAnchorInfo3 = this.f4395t;
                    Intrinsics.checkNotNull(iRivalsSearchAnchorInfo3);
                    IRoom room = iRivalsSearchAnchorInfo3.getRoom();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    String strLIZ = C1639270seQ.LIZ(room.getOwner());
                    String strLJIIZILJ = "";
                    if (strLIZ == null) {
                        strLIZ = "";
                    }
                    linkedHashMap.put("right_user_id", strLIZ);
                    linkedHashMap.put("right_room_id", room.getIdStr());
                    linkedHashMap.put("list_type", UserListInviteType.LIZ(this.f4394m, null));
                    linkedHashMap.put("right_user_status", String.valueOf(this.u));
                    linkedHashMap.put("invitee_list", "search");
                    linkedHashMap.put("list_num", String.valueOf(this.v + 1));
                    if (C20901916k2.LJFF() == null || (interfaceC20919816mvLJFF = C20901916k2.LJFF()) == null || (requestId = interfaceC20919816mvLJFF.getRequestId()) == null) {
                        requestId = "";
                    }
                    linkedHashMap.put("request_id", requestId);
                    linkedHashMap.put("enter_from", panelType);
                    SearchSourceFlag searchSourceFlag = this.n;
                    if (searchSourceFlag != null && C177G.LIZ[searchSourceFlag.ordinal()] == 1) {
                        C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
                        if (c20926216nxLJIIJJI == null || (str = c20926216nxLJIIJJI.LIZIZ) == null) {
                            str = "";
                        }
                    } else {
                        str = "link_banner";
                    }
                    linkedHashMap.put("source", str);
                    C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI == null) {
                        strLJFF = "";
                    } else {
                        strLJFF = c20900016jjLJJJJZI.LJFF();
                    }
                    linkedHashMap.put("invite_mode", strLJFF);
                    C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI2 == null) {
                        strLIZLLL = "";
                    } else {
                        strLIZLLL = c20900016jjLJJJJZI2.LIZLLL();
                    }
                    linkedHashMap.put("battle_mode", strLIZLLL);
                    C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI3 != null) {
                        c20900016jjLJJJJZI3.LJIILLIIL(linkedHashMap);
                    }
                    if (!C20982016wx.LIZIZ()) {
                        linkedHashMap.put("connection_type", "manual_link");
                    }
                    C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
                    if (c20900016jjLJJJJZI4 != null) {
                        strLJIIZILJ = c20900016jjLJJJJZI4.LJIIZILJ();
                    }
                    linkedHashMap.put("room_status", strLJIIZILJ);
                    C1148580fsz c1148580fsz = new C1148580fsz();
                    new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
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
    public C210203177m(View itemView, AnonymousClass1782 mListener, DataCenter mDataCenter) {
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
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.m3s);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (VHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.pbm);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (ImageView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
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
        this.o = (PkTagsContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById12;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._4o2_res_0x7f0ac705);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13, "findViewById(...)");
        this.p = (AnchorLinkInfoView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById13;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.q = context;
        this.r = C20901916k2.LJIJI();
        this.s = C20901916k2.LJJIZ();
    }
}
