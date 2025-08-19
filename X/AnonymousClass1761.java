package X;

import Y.AConsumerS130S0100000_43;
import Y.AObjectS332S0100000_43;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.link.constants.UserListInviteType;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revlink.api.ILinkService;
import com.bytedance.android.live.revlink.impl.pk.service.IPKLinkBizDataService;
import com.bytedance.android.live.revlink.impl.pk.utils.SearchSourceFlag;
import com.bytedance.android.livesdk.link.model.ILinkInviteResult;
import com.bytedance.android.livesdk.link.model.ILinkedUserInfo;
import com.bytedance.android.livesdk.link.model.ILinkerInfo;
import com.bytedance.android.livesdk.link.model.IListRivalsSearchData;
import com.bytedance.android.livesdk.link.model.IRivalExtraInfo;
import com.bytedance.android.livesdk.link.model.IRivalRankRecommendResponse;
import com.bytedance.android.livesdk.revenue.log.LogCommon;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1761, reason: invalid class name */
/* loaded from: classes39.dex */
public final class AnonymousClass1761 extends C175H {
    public static final /* synthetic */ int n = 0;
    public DataCenter f;
    public ViewGroup g;
    public String h;
    public boolean j;
    public String k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public AnonymousClass1786 f4362m = new AnonymousClass1786(SearchSourceFlag.UNDEFINE, "");

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/revlink/impl/pk/dialog/fragment/InteractPKSearchFragment";
    }

    @Override // X.AnonymousClass1754, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractPKSearchFragment";
    }

    @Override // X.AnonymousClass1754
    public final String getTitle() {
        return "";
    }

    @Override // X.AnonymousClass1754
    public final ViewGroup BV() {
        ViewGroup viewGroup = this.g;
        Intrinsics.checkNotNull(viewGroup);
        return viewGroup;
    }

    @Override // X.C175H
    public final void EV() {
        ((AnonymousClass1765) this.e).LJII.postValue(null);
    }

    @Override // X.C175H
    public final void finish() {
        if (!this.mStatusViewValid) {
            return;
        }
        this.c.dismiss();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        super.onDestroy();
        this.e.LIZIZ();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        AnonymousClass1765 anonymousClass1765 = (AnonymousClass1765) this.e;
        ((ArrayList) anonymousClass1765.LJIIJJI).clear();
        anonymousClass1765.LJIILJJIL = true;
        anonymousClass1765.LJIJI = 0;
        anonymousClass1765.LJIJ = "";
        super.onDestroyView();
    }

    @Override // X.AnonymousClass1754
    public final float wV() {
        AnonymousClass1793 anonymousClass1793LJIIIIZZ = AnonymousClass1701.LIZ.LJIIIIZZ();
        if (anonymousClass1793LJIIIIZZ != null && anonymousClass1793LJIIIIZZ.getEnable()) {
            return C1752906my.LIZLLL(C1621630sBy.LJI(), C1752906my.LIZIZ(C1621630sBy.LJI()) * C176F.LIZ(anonymousClass1793LJIIIIZZ)) - 48;
        }
        return 432.0f;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        InterfaceC918970Zue interfaceC918970Zue;
        super.onResume();
        AnonymousClass1765 anonymousClass1765 = (AnonymousClass1765) this.e;
        String str = this.k;
        if (str == null) {
            str = "";
        }
        anonymousClass1765.getClass();
        Observable observableLJJJJJ = C20954316sU.LIZ(InterfaceC20981816wv.LIZ).LJJJJJ(0, 0, false, 0, str, IRivalRankRecommendResponse.LoadType.All.ordinal());
        if (observableLJJJJJ != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableLJJJJJ.as(anonymousClass1765.LIZJ())) != null) {
            interfaceC918970Zue.LIZJ(new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(anonymousClass1765, 221), 451), new AConsumerS130S0100000_43((Object) new AObjectS332S0100000_43(anonymousClass1765, 222), 453));
        }
    }

    @Override // X.C175H
    public final void FV(IRivalRankRecommendResponse rivalRankRecommendResponse) {
        Intrinsics.checkNotNullParameter(rivalRankRecommendResponse, "rivalRankRecommendResponse");
        ((AnonymousClass1765) this.e).LJII.postValue(rivalRankRecommendResponse);
    }

    @Override // X.C175H
    public final void IV(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        ((AnonymousClass1765) this.e).LJIILLIIL.postValue(Boolean.FALSE);
    }

    @Override // X.C175H
    public final void JV(IListRivalsSearchData rivalsSearchData) {
        Intrinsics.checkNotNullParameter(rivalsSearchData, "rivalsSearchData");
        ((AnonymousClass1765) this.e).LJIILLIIL.postValue(Boolean.FALSE);
    }

    @Override // X.C175H
    public final void GV(Throwable exception) {
        Intrinsics.checkNotNullParameter(exception, "exception");
        if (!this.mStatusViewValid) {
            return;
        }
        int iLIZJ = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getRevLinkControlService().LIZJ();
        if (!C270180Abd.LIZ(iLIZJ, 4) && !C270180Abd.LIZ(iLIZJ, 64) && (exception instanceof ApiServerException) && ((ApiException) exception).getErrorCode() == 31012) {
            this.c.dismiss();
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        String str;
        TextView textView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a63, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup = (ViewGroup) viewInflate;
        this.g = viewGroup;
        if (viewGroup != null && (textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup, R.id.w8e)) != null) {
            textView.setHint(this.h);
        }
        T mPresenter = this.e;
        Intrinsics.checkNotNullExpressionValue(mPresenter, "mPresenter");
        InterfaceC210136174x mDialog = this.c;
        Intrinsics.checkNotNullExpressionValue(mDialog, "mDialog");
        ViewGroup viewGroup2 = this.g;
        Intrinsics.checkNotNull(viewGroup2);
        boolean z = this.j;
        String str2 = this.k;
        Intrinsics.checkNotNull(str2);
        AnonymousClass1786 anonymousClass1786 = this.f4362m;
        Intrinsics.checkNotNull(anonymousClass1786);
        C179C c179c = new C179C((AnonymousClass1765) mPresenter, mDialog, viewGroup2, z, str2, anonymousClass1786);
        WidgetManager widgetManagerOf = WidgetManager.of(this, getView());
        widgetManagerOf.setDataCenter(this.f);
        widgetManagerOf.load(R.id.s3n, c179c);
        C20920816n5 c20920816n5LJJJJJL = C20901916k2.LJJJJJL();
        if (c20920816n5LJJJJJL != null) {
            if (this.l) {
                str = "npk_invite_page";
            } else {
                str = "pk_tab";
            }
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("source", str);
            C1148580fsz c1148580fsz = new C1148580fsz();
            new C1148680ft9(c1148580fsz.LIZ).LIZIZ(linkedHashMap);
            C20936016pX c20936016pX = new C20936016pX();
            c20936016pX.LIZIZ(LogCommon.PAGE_SOURCE_LOG);
            c20936016pX.LIZIZ(LogCommon.ROOM);
            C20903816kL c20903816kLLJ = c20920816n5LJJJJJL.LJ();
            if (c20903816kLLJ != null) {
                c20903816kLLJ.LJIIL(c20936016pX);
            }
            ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
            RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
            ScopeManager.LIZ.getClass();
            Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
            if (objLJFF != null) {
                ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_pk_search_panel_show", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
                return;
            }
            throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bc8, viewGroup, false);
    }

    @Override // X.C175H
    public final void HV(IRoom targetRoom, C20986916xk params, ILinkInviteResult inviteResult) {
        SearchSourceFlag searchSourceFlag;
        String str;
        String inviteMode;
        String theme;
        String strLIZ;
        String strLIZJ;
        Map<String, String> mapLIZ;
        String strLIZ2;
        String strLIZJ2;
        IRivalExtraInfo iRivalExtraInfo;
        ILinkerInfo linkerInfo;
        List<ILinkedUserInfo> linkedUserInfos;
        String str2;
        Intrinsics.checkNotNullParameter(targetRoom, "targetRoom");
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(inviteResult, "inviteResult");
        if (!this.mStatusViewValid) {
            return;
        }
        AnonymousClass1786 anonymousClass1786 = this.f4362m;
        if (anonymousClass1786 == null || (searchSourceFlag = anonymousClass1786.LIZ) == null) {
            searchSourceFlag = SearchSourceFlag.UNDEFINE;
        }
        SearchSourceFlag searchSourceFlag2 = SearchSourceFlag.MAIN_LINK;
        if (searchSourceFlag != searchSourceFlag2 && searchSourceFlag != SearchSourceFlag.INVITE_LINKING && (params.LIZ != 1 || !inviteResult.getSupportMultiInvite())) {
            this.c.dismiss();
        }
        HashMap map = new HashMap();
        map.put("is_oncemore", "0");
        map.put("is_recommend_list", "0");
        String str3 = this.k;
        Intrinsics.checkNotNull(str3);
        if (str3.length() == 0) {
            str = "routine";
        } else {
            str = "activity";
        }
        map.put("pk_description", str);
        if (!TextUtils.isEmpty(this.k)) {
            String str4 = this.k;
            Intrinsics.checkNotNull(str4);
            map.put("pk_activity_type", str4);
        }
        String str5 = "routine_pk";
        map.put("invite_mode", "routine_pk");
        String strLIZ3 = C1639270seQ.LIZ(targetRoom.getOwner());
        map.put("invitee_id", String.valueOf(strLIZ3));
        map.put("is_random_match", "0");
        String str6 = "";
        if (searchSourceFlag == SearchSourceFlag.INVITE_LINKING) {
            map.put("anchor_connection_type", "invite");
            map.put("connection_type", "manual_link");
            C20926216nx c20926216nxLJIIJJI = C20901916k2.LJIIJJI();
            if (c20926216nxLJIIJJI == null || (str2 = c20926216nxLJIIJJI.LIZIZ) == null) {
                str2 = "";
            }
            map.put("source", str2);
            map.put("invite_mode", "connection");
            InterfaceC20872216fF interfaceC20872216fFLJJII = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII != null) {
                int iLLILZ = interfaceC20872216fFLJJII.getLinkUserCenter().LLILZ();
                map.put("anchor_connect_status", Integer.toString(iLLILZ));
                map.put("connection_anchor_cnt", Integer.toString(iLLILZ));
            }
        } else if (searchSourceFlag == searchSourceFlag2) {
            map.put("anchor_connection_type", "invite");
            map.put("connection_type", "manual_link");
            map.put("source", "link_banner");
            map.put("invite_mode", "connection");
            InterfaceC20872216fF interfaceC20872216fFLJJII2 = C20901916k2.LJJII();
            if (interfaceC20872216fFLJJII2 != null) {
                int iLLILZ2 = interfaceC20872216fFLJJII2.getLinkUserCenter().LLILZ();
                map.put("anchor_connect_status", Integer.toString(iLLILZ2));
                map.put("connection_anchor_cnt", Integer.toString(iLLILZ2));
            }
        } else {
            map.put("source", "pk_banner");
            map.put("invite_mode", "routine_pk");
            map.put("pk_time", Integer.toString(AnonymousClass1768.LJII()));
            InterfaceC1647280srL pkService = ((ILinkService) C1486800ogV.LIZ(ILinkService.class)).getPkService();
            if (pkService != null) {
                inviteMode = pkService.getInviteMode();
            } else {
                inviteMode = null;
            }
            if (!TextUtils.isEmpty(inviteMode)) {
                Intrinsics.checkNotNull(inviteMode);
                str5 = inviteMode;
            }
            map.put("invite_mode", str5);
            if (pkService != null) {
                theme = pkService.getTheme();
            } else {
                theme = null;
            }
            if (!TextUtils.isEmpty(theme)) {
                Intrinsics.checkNotNull(theme);
                map.put("theme", theme);
            }
            String strLIZ4 = C1639270seQ.LIZ(((C17PT) C1486680ogJ.LIZ(C17PT.class)).getCurrentUser());
            IPKLinkBizDataService iPKLinkBizDataServiceLJJJI = C20901916k2.LJJJI();
            if (iPKLinkBizDataServiceLJJJI != null) {
                String strA30 = iPKLinkBizDataServiceLJJJI.A30(strLIZ3, strLIZ4);
                if (!TextUtils.isEmpty(strA30)) {
                    map.put("transform_reason", strA30);
                }
            }
        }
        map.put("room_status", "live");
        C20926216nx c20926216nxLJIIJJI2 = C20901916k2.LJIIJJI();
        if (c20926216nxLJIIJJI2 == null) {
            strLIZ = "";
        } else {
            strLIZ = c20926216nxLJIIJJI2.LIZ();
        }
        map.put("from_room_status", strLIZ);
        if (C270180Abd.LIZ(((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).getMultiInteractMode(), 32) && ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).nj() != null) {
            C210137174y c210137174yNj = ((InterfaceC20938116ps) C1486680ogJ.LIZ(InterfaceC20938116ps.class)).nj();
            Intrinsics.checkNotNull(c210137174yNj);
            map.put("audience_connect_cnt", String.valueOf(c210137174yNj.LJIILLIIL()));
        } else {
            map.put("audience_connect_cnt", "0");
        }
        map.put("invite_type", "anchor");
        map.put("anchor_connection_type", "invite");
        map.put("anchor_connect_status", "0");
        map.put("invitee_room_status", "live");
        map.put("invitee_connect_cnt", "0");
        T t2 = this.e;
        if (t2 != 0 && (iRivalExtraInfo = ((AnonymousClass1765) t2).LJIIL) != null && (linkerInfo = iRivalExtraInfo.getLinkerInfo()) != null && (linkedUserInfos = linkerInfo.getLinkedUserInfos()) != null && linkedUserInfos.size() > 0) {
            map.put("invitee_room_status", "connection");
            map.put("invitee_connect_cnt", String.valueOf(linkedUserInfos.size()));
        }
        C20900016jj c20900016jjLJJJJZI = C20901916k2.LJJJJZI();
        if (c20900016jjLJJJJZI != null) {
            strLIZJ = c20900016jjLJJJJZI.LIZJ();
        } else {
            strLIZJ = null;
        }
        if (!TextUtils.isEmpty(strLIZJ)) {
            C20900016jj c20900016jjLJJJJZI2 = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI2 == null) {
                strLIZJ2 = "";
            } else {
                strLIZJ2 = c20900016jjLJJJJZI2.LIZJ();
            }
            map.put("connection_type", strLIZJ2);
        }
        map.put("invitee_list", UserListInviteType.LIZ(params.LIZLLL, null));
        if (C20982016wx.LIZIZ()) {
            map.put("connection_sub_type", "manual_nlink");
            C20900016jj c20900016jjLJJJJZI3 = C20901916k2.LJJJJZI();
            if (c20900016jjLJJJJZI3 != null && (strLIZ2 = c20900016jjLJJJJZI3.LIZ()) != null) {
                str6 = strLIZ2;
            }
            map.put("anchor_connect_status", str6);
            if (C20903616kJ.LIZ()) {
                map.put("room_status", "pk");
            } else {
                map.put("room_status", "connection");
            }
        } else {
            map.put("connection_sub_type", "");
        }
        map.put("invitee_room_id", String.valueOf(targetRoom.getRoomId()));
        String eventTrackingInfo = inviteResult.getEventTrackingInfo();
        if (eventTrackingInfo != null && (mapLIZ = C0Q6H.LIZ(eventTrackingInfo)) != null) {
            map.putAll(mapLIZ);
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        C20936016pX c20936016pX = new C20936016pX();
        C20903916kM.LIZIZ(c20936016pX);
        c20936016pX.LIZIZ(LogCommon.ROOM);
        ((ArrayList) c1148580fsz.LIZIZ).addAll(c20936016pX.LIZ);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("connection_invite", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
