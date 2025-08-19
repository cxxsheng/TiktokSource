package X;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.link.IMultiLinkServiceExternal;
import com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter;
import com.bytedance.android.live.liveinteract.plantform.core.AdminLinkManager;
import com.bytedance.android.live.liveinteract.plantform.model.ILinkPlayerInfoBridge;
import com.bytedance.android.live.liveinteract.plantform.model.IWaitingListUser;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomOperate;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BZE, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0BZE extends C0BZC implements InterfaceC295530BbQ {

    /* renamed from: m, reason: collision with root package name */
    public static final /* synthetic */ int f1410m = 0;
    public IRoom g;
    public boolean h;
    public C849740XEz k;
    public C0BZK l;
    public Map<Integer, View> f = new LinkedHashMap();
    public final C0BZL j = new C310000Byl() { // from class: X.0BZL
        @Override // X.C310000Byl, X.C0CAI
        public final void LJIIZILJ(List<ILinkPlayerInfoBridge> list, long j, IWaitingListUser iWaitingListUser) {
            Intrinsics.checkNotNullParameter(list, "list");
            this.a.EV(list);
        }
    };

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/interact/audience/fragment/InteractAudienceApplyFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "InteractAudienceApplyFragment";
    }

    @Override // X.InterfaceC295530BbQ
    public final void sc(ILinkPlayerInfoBridge linkPlayerInfo) {
        Intrinsics.checkNotNullParameter(linkPlayerInfo, "linkPlayerInfo");
    }

    @Override // X.C0BW2
    public final String getTitle() {
        String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119acf);
        Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
        return strLJJIII;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        this.f.clear();
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        IRoom iRoom = this.g;
        if (iRoom != null) {
            ((C0BZD) this.e).LIZLLL(iRoom.getId(), iRoom.getOwnerUserIdString());
        }
    }

    @Override // X.C0BW2
    public final float vV() {
        return UtilityKotlinExtentionsKt.LJIIJJI(C1752906my.LIZJ(C1621630sBy.LJI()) * 1.2f) - 48;
    }

    @Override // X.C0BZC
    public final void CV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View view = getView();
        if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_u_res_0x7f0a4597)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(0);
        }
        View view2 = getView();
        if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j_e)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x0051  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void logShow() throws org.json.JSONException {
        /*
            r3 = this;
            org.json.JSONObject r2 = new org.json.JSONObject
            r2.<init>()
            boolean r0 = r3.h
            if (r0 == 0) goto L35
            X.0Bdo r0 = X.InterfaceC295540BbR.S3
            r0.getClass()
            X.0BbR r0 = X.C297010Bdo.LIZ()
            if (r0 == 0) goto L51
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L51
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L51
            int r0 = r0.size()
        L24:
            java.lang.String r1 = java.lang.String.valueOf(r0)
            java.lang.String r0 = "applicant"
            r2.put(r0, r1)
            java.lang.String r1 = "apply"
            boolean r0 = r3.h
            X.C295190Bas.LJIIIIZZ(r1, r2, r0)
            return
        L35:
            X.0BZa r0 = X.C0BZN.R3
            r0.getClass()
            X.0BZN r0 = X.C294390BZa.LIZ()
            if (r0 == 0) goto L51
            com.bytedance.android.live.liveinteract.plantform.base.ILinkUserInfoCenter r0 = r0.getLinkUserCenter()
            if (r0 == 0) goto L51
            java.util.List r0 = r0.LIZ()
            if (r0 == 0) goto L51
            int r0 = r0.size()
            goto L24
        L51:
            r0 = 0
            goto L24
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C0BZE.logShow():void");
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroy() {
        C0BZN c0bznLIZ;
        AdminLinkManager adminLinkManagerR1;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter;
        InterfaceC295540BbR interfaceC295540BbRLIZ;
        C0C85 c0c85LLLLIIIILLL;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter2;
        super.onDestroy();
        if (this.h) {
            InterfaceC295540BbR.S3.getClass();
            InterfaceC295540BbR interfaceC295540BbRLIZ2 = C297010Bdo.LIZ();
            if (interfaceC295540BbRLIZ2 != null && (linkUserCenter2 = interfaceC295540BbRLIZ2.getLinkUserCenter()) != null) {
                linkUserCenter2.B(this.j);
            }
            C0BZK c0bzk = this.l;
            if (c0bzk != null && (interfaceC295540BbRLIZ = C297010Bdo.LIZ()) != null && (c0c85LLLLIIIILLL = interfaceC295540BbRLIZ.LLLLIIIILLL()) != null) {
                c0c85LLLLIIIILLL.LJII(c0bzk);
                return;
            }
            return;
        }
        C0BZN.R3.getClass();
        C0BZN c0bznLIZ2 = C294390BZa.LIZ();
        if (c0bznLIZ2 != null && (linkUserCenter = c0bznLIZ2.getLinkUserCenter()) != null) {
            linkUserCenter.B(this.j);
        }
        C0BZK c0bzk2 = this.l;
        if (c0bzk2 == null || (c0bznLIZ = C294390BZa.LIZ()) == null || (adminLinkManagerR1 = c0bznLIZ.r1()) == null) {
            return;
        }
        adminLinkManagerR1.LJII(c0bzk2);
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter;
        ILinkUserInfoCenter<ILinkPlayerInfoBridge> linkUserCenter2;
        super.onCreate(bundle);
        if (this.h) {
            InterfaceC295540BbR.S3.getClass();
            InterfaceC295540BbR interfaceC295540BbRLIZ = C297010Bdo.LIZ();
            if (interfaceC295540BbRLIZ != null && (linkUserCenter2 = interfaceC295540BbRLIZ.getLinkUserCenter()) != null) {
                linkUserCenter2.K(this.j);
                return;
            }
            return;
        }
        C0BZN.R3.getClass();
        C0BZN c0bznLIZ = C294390BZa.LIZ();
        if (c0bznLIZ == null || (linkUserCenter = c0bznLIZ.getLinkUserCenter()) == null) {
            return;
        }
        linkUserCenter.K(this.j);
    }

    public final void FV(String uid) {
        String idString;
        Intrinsics.checkNotNullParameter(uid, "uid");
        C849740XEz c849740XEz = this.k;
        if (c849740XEz != null) {
            List<?> list = c849740XEz.a;
            if (list != null && !list.isEmpty()) {
                int size = list.size();
                for (int i = 0; i < size; i++) {
                    Object obj = list.get(i);
                    if (obj instanceof ILinkPlayerInfoBridge) {
                        IBaseUser user = ((ILinkPlayerInfoBridge) obj).getUser();
                        if (user != null) {
                            idString = user.getIdString();
                        } else {
                            idString = null;
                        }
                        if (Intrinsics.areEqual(idString, uid)) {
                            if (i >= 0 && i < list.size()) {
                                Object obj2 = list.get(i);
                                if (obj2 instanceof ILinkPlayerInfoBridge) {
                                    ((ILinkPlayerInfoBridge) obj2).setHasApplied(true);
                                }
                                C849740XEz c849740XEz2 = this.k;
                                if (c849740XEz2 != null) {
                                    c849740XEz2.notifyItemChanged(i);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                    }
                }
            }
        }
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.f).get(Integer.valueOf(R.id.weg));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.weg)) != null) {
                this.f.put(Integer.valueOf(R.id.weg), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = null;
            }
        }
        RecyclerView recyclerView = (RecyclerView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        if (recyclerView != null) {
            recyclerView.setNestedScrollingEnabled(z);
        }
        View view2 = getView();
        if (view2 != null) {
            view2.requestLayout();
        }
    }

    @Override // X.C0BZC
    public final void EV(List<? extends ILinkPlayerInfoBridge> playerInfoList) {
        String strValueOf;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4;
        Intrinsics.checkNotNullParameter(playerInfoList, "playerInfoList");
        HashMap map = new HashMap();
        map.put("panel_show", "apply");
        if (CollectionUtils.isEmpty(playerInfoList)) {
            strValueOf = "0";
        } else {
            strValueOf = String.valueOf(playerInfoList.size());
        }
        map.put("audience_cnt", strValueOf);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_double_show", map, C274780Aj3.class, IRoom.class);
        if (Lists.isEmpty(playerInfoList)) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.j_u_res_0x7f0a4597)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4.setVisibility(0);
            }
            View view2 = getView();
            if (view2 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view2, R.id.j_e)) != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3.setVisibility(8);
                return;
            }
            return;
        }
        View view3 = getView();
        if (view3 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view3, R.id.j_u_res_0x7f0a4597)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
        }
        View view4 = getView();
        if (view4 != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view4, R.id.j_e)) != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        C849740XEz c849740XEz = this.k;
        if (c849740XEz == null) {
            return;
        }
        c849740XEz.a = playerInfoList;
        c849740XEz.notifyDataSetChanged();
    }

    @Override // X.InterfaceC295530BbQ
    public final void kF(int i, final ILinkPlayerInfoBridge info) {
        String str;
        AdminLinkManager adminLinkManagerR1;
        InterfaceC295540BbR interfaceC295540BbRLIZ;
        C0C85 c0c85LLLLIIIILLL;
        Intrinsics.checkNotNullParameter(info, "info");
        if (((IMultiLinkServiceExternal) ServiceManager.LJIIJ(IMultiLinkServiceExternal.class)).getPkServiceExternal().isMatching()) {
            ToastUtil.centerToast(R.string.__res_0x7f119ae5);
            return;
        }
        C0C6Z.LIZIZ("accept", GsonProtectorUtils.toJson(GsonHelper.get(), info));
        HashMap map = new HashMap();
        if (info.getLinkType() == 2) {
            map.put("guest_connection_type", "voice");
        } else {
            map.put("guest_connection_type", UGCMonitor.TYPE_VIDEO);
        }
        map.put("type", "apply");
        if (this.h) {
            str = "anchor";
        } else {
            str = "administrator";
        }
        map.put("invite_type", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_connection_success_anchor", map, IRoom.class, C1465640o8N.class);
        if (this.h) {
            this.l = new C0BZK() { // from class: X.0BZH
                @Override // X.C0BZK, X.C0C9I
                public final void onPermitSuccess(String str2) {
                    info.setHasApplied(true);
                    C0BZE c0bze = this;
                    IBaseUser user = info.getUser();
                    Intrinsics.checkNotNull(user);
                    c0bze.FV(user.getIdString());
                }

                @Override // X.C0BZK, X.C0C9I
                public final void LJIILIIL(String str2, Throwable th) {
                    info.setHasApplied(false);
                }
            };
            InterfaceC295540BbR.S3.getClass();
            InterfaceC295540BbR interfaceC295540BbRLIZ2 = C297010Bdo.LIZ();
            if (interfaceC295540BbRLIZ2 != null && (c0c85LLLLIIIILLL = interfaceC295540BbRLIZ2.LLLLIIIILLL()) != null) {
                C0BZK c0bzk = this.l;
                Intrinsics.checkNotNull(c0bzk, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener");
                c0c85LLLLIIIILLL.LIZ(c0bzk);
            }
            IBaseUser user = info.getUser();
            if (user != null && (interfaceC295540BbRLIZ = C297010Bdo.LIZ()) != null) {
                interfaceC295540BbRLIZ.LJJIJLIJ(user);
                return;
            }
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isTalkRoomAdmin()) {
            this.l = new C0BZK() { // from class: X.0BZI
                @Override // X.C0BZK, X.C0C9I
                public final void onPermitSuccess(String str2) {
                    info.setHasApplied(true);
                    C0BZE c0bze = this;
                    IBaseUser user2 = info.getUser();
                    Intrinsics.checkNotNull(user2);
                    c0bze.FV(user2.getIdString());
                }

                @Override // X.C0BZK, X.C0C9I
                public final void LJIILIIL(String str2, Throwable th) {
                    info.setHasApplied(false);
                }
            };
            C0BZN.R3.getClass();
            C0BZN c0bznLIZ = C294390BZa.LIZ();
            if (c0bznLIZ != null && (adminLinkManagerR1 = c0bznLIZ.r1()) != null) {
                C0BZK c0bzk2 = this.l;
                Intrinsics.checkNotNull(c0bzk2, "null cannot be cast to non-null type com.bytedance.android.live.liveinteract.plantform.core.SimpleAnchorLinkListener");
                adminLinkManagerR1.LIZ(c0bzk2);
            }
            C0BZN c0bznLIZ2 = C294390BZa.LIZ();
            if (c0bznLIZ2 == null) {
                return;
            }
            c0bznLIZ2.permit(info);
            return;
        }
        if (((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin()) {
            ToastUtil.centerToast(R.string.__res_0x7f118dff);
        } else {
            ToastUtil.centerToast(R.string.__res_0x7f1199f6);
        }
        C0CB7.LJLLLL(TalkRoomOperate.PERMIT);
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3bbc, viewGroup, false);
        C849740XEz c849740XEz = new C849740XEz();
        this.k = c849740XEz;
        c849740XEz.LLLLJI(ILinkPlayerInfoBridge.class, new C295780Bbp(this, 0));
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.weg)).setLayoutManager(new LinearLayoutManager(getContext()));
        ((RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.weg)).setAdapter(this.k);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.j_u_res_0x7f0a4597).setVisibility(8);
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
    }
}
