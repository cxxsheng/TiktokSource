package X;

import android.content.Context;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.impl.pk.ui.PkTagsContainerView;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.livesdk.link.model.IBattleRival;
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
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.177E, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C177E extends RecyclerView.ViewHolder implements InterfaceC21063717Oe {
    public final InterfaceC210192177b a;
    public final VHeadView b;
    public final VHeadView c;
    public final TextView d;
    public final TextView e;
    public final TextView f;
    public final Button g;
    public final TextView h;
    public final View i;
    public final View j;
    public final View k;
    public int l;

    /* renamed from: m, reason: collision with root package name */
    public final PkTagsContainerView f4392m;
    public IBattleRival n;
    public IRoom o;
    public final Context p;
    public final InterfaceC20907116ks q;
    public final InterfaceC210069172i r;
    public final HashMap<String, String> s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f4393t;
    public SearchSourceFlag u;
    public int v;

    @Override // X.InterfaceC21063717Oe
    public final String LJIILLIIL() {
        IRoom iRoom = this.o;
        if (iRoom != null) {
            Intrinsics.checkNotNull(iRoom);
            String idStr = iRoom.getIdStr();
            Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
            return idStr;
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
        if (!C270180Abd.LIZ(iLIZJ, 64) && this.u != SearchSourceFlag.MAIN_LINK) {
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
        if (!C270180Abd.LIZ(iLIZJ, 64) && this.u != SearchSourceFlag.MAIN_LINK) {
            InterfaceC210069172i interfaceC210069172i = this.r;
            if (interfaceC210069172i == null || interfaceC210069172i.B9() == null) {
                return null;
            }
            return this.r.B9();
        }
        InterfaceC20907116ks interfaceC20907116ks = this.q;
        if (interfaceC20907116ks == null || interfaceC20907116ks.B9() == null) {
            return null;
        }
        return this.q.B9();
    }

    public static boolean m2(IRoom iRoom) {
        if (iRoom.getLinkMap() != null && iRoom.getLinkMap().containsKey(ProfileManager.VERSION)) {
            return true;
        }
        return false;
    }

    public final boolean l2(IRoom iRoom) {
        if (iRoom.getLinkMap() != null && iRoom.getLinkMap().containsKey("7")) {
            return true;
        }
        return false;
    }

    public final boolean o2(IRoom iRoom) {
        if (iRoom.getLinkMap() != null && iRoom.getLinkMap().containsKey("8")) {
            return true;
        }
        return false;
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
        String strLJFF;
        String strLIZLLL;
        String strLJIIZILJ;
        InterfaceC20919816mv interfaceC20919816mvLJFF;
        Intrinsics.checkNotNullParameter(panelType, "panelType");
        IBattleRival iBattleRival = this.n;
        if (iBattleRival != null) {
            Intrinsics.checkNotNull(iBattleRival);
            if (iBattleRival.getRoom() != null) {
                IBattleRival iBattleRival2 = this.n;
                Intrinsics.checkNotNull(iBattleRival2);
                IRoom room = iBattleRival2.getRoom();
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                String anchorId = room.getAnchorId();
                anchorId.toString();
                linkedHashMap.put("right_user_id", anchorId);
                linkedHashMap.put("right_room_id", room.getIdStr());
                linkedHashMap.put("connection_type", "manual_pk");
                linkedHashMap.put("list_type", UserListInviteType.LIZ(this.l, null));
                if (!m2(room) && !o2(room) && !l2(room)) {
                    linkedHashMap.put("right_user_status", "2");
                } else {
                    linkedHashMap.put("right_user_status", ProfileManager.VERSION);
                }
                String strLIZIZ = "";
                if (C20901916k2.LJFF() == null || (interfaceC20919816mvLJFF = C20901916k2.LJFF()) == null || (requestId = interfaceC20919816mvLJFF.getRequestId()) == null) {
                    requestId = "";
                }
                linkedHashMap.put("request_id", requestId);
                linkedHashMap.put("enter_from", panelType);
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
                linkedHashMap.put("invitee_list", UserListInviteType.LIZ(this.l, null));
                linkedHashMap.put("list_num", String.valueOf(this.v + 1));
                linkedHashMap.putAll(this.s);
                C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
                if (c20900016jjLJJJJZI3 == null) {
                    strLJIIZILJ = "";
                } else {
                    strLJIIZILJ = c20900016jjLJJJJZI3.LJIIZILJ();
                }
                linkedHashMap.put("room_status", strLJIIZILJ);
                C20900016jj c20900016jjLJJJJZI4 = C20901916k2.LJJJJZI();
                if (c20900016jjLJJJJZI4 != null) {
                    strLIZIZ = c20900016jjLJJJJZI4.LIZIZ();
                }
                linkedHashMap.put("connection_sub_type", strLIZIZ);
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

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C177E(View itemView, InterfaceC210192177b mListener, DataCenter mDataCenter) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        Intrinsics.checkNotNullParameter(mListener, "mListener");
        Intrinsics.checkNotNullParameter(mDataCenter, "mDataCenter");
        this.a = mListener;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.head_view);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.b = (VHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.jw__res_0x7f0a4372);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        this.c = (VHeadView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._2r__res_0x7f0abaea);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        this.d = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._1_g_res_0x7f0ab7f4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, "findViewById(...)");
        this.e = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._083_res_0x7f0ab0fb);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, "findViewById(...)");
        this.f = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.ccq);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, "findViewById(...)");
        this.g = (Button) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._3hr_res_0x7f0abf8f);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, "findViewById(...)");
        this.h = (TextView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id._0___res_0x7f0ab1cc);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, "findViewById(...)");
        this.i = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mk4);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, "findViewById(...)");
        this.j = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.mz3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10, "findViewById(...)");
        this.k = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById10;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(itemView, R.id.zz5);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11, "findViewById(...)");
        this.f4392m = (PkTagsContainerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById11;
        Context context = itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        this.p = context;
        this.q = C20901916k2.LJIJI();
        this.r = C20901916k2.LJJIZ();
        this.s = new HashMap<>();
    }
}
