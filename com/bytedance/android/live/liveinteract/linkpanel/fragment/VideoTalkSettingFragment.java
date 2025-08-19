package com.bytedance.android.live.liveinteract.linkpanel.fragment;

import X.AbstractC19783912Ly;
import X.C0B3X;
import X.C0BP7;
import X.C0BSY;
import X.C0BUS;
import X.C0BVB;
import X.C0C07;
import X.C0C5M;
import X.C0C5O;
import X.C0C8B;
import X.C0CCE;
import X.C0Q6W;
import X.C12M5;
import X.C1472005il;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C270180Abd;
import X.C289910BHu;
import X.C293140BUf;
import X.C294900BaP;
import X.C294920BaR;
import X.C295180Bar;
import X.C297850BfA;
import X.C306470Bt4;
import X.C306480Bt5;
import X.C306570BtE;
import X.C306580BtF;
import X.C306630BtK;
import X.C308710Bwg;
import X.C309360Bxj;
import X.C309430Bxq;
import X.C313420CAf;
import X.C668970Q5s;
import X.C945080aal;
import X.InterfaceC1702406ep;
import X.InterfaceC292650BSi;
import X.InterfaceC294690Ba4;
import X.InterfaceC309000Bx9;
import X.InterfaceC309910Byc;
import Y.ACListenerS3S1200000_6;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS45S0110000_6;
import Y.ACListenerS535S0100000_6;
import Y.ACListenerS62S0101000_6;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.content.DialogInterface;
import android.text.TextUtils;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.util.OpenPanelSource;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.liveinteract.revenue.fight.TeamFightContext;
import com.bytedance.android.live.liveinteract.revenue.linkroomfight.core.LinkRoomFightContext;
import com.bytedance.android.live.liveinteract.service.LinkPanelTransitService;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.chatroom.model.IInteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.config.LinkPaymentConfig;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS4S0120000_6;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class VideoTalkSettingFragment extends C0BSY implements Observer<KVData> {
    public static final /* synthetic */ int z = 0;
    public View g;
    public ViewGroup h;
    public IRoom j;
    public boolean k;
    public boolean l;

    /* renamed from: m, reason: collision with root package name */
    public int f5896m;
    public DataCenter n;
    public boolean o;
    public boolean p;
    public C1627510sLS r;
    public List<? extends ILinkmicInteractItem> s;
    public boolean v;
    public Map<Integer, View> f = new LinkedHashMap();
    public final CompositeDisposable q = new CompositeDisposable();

    /* renamed from: t, reason: collision with root package name */
    public List<Integer> f5897t = new ArrayList();
    public final Map<String, Boolean> u = new LinkedHashMap();
    public C293140BUf w = new C293140BUf();
    public final Function1<C294900BaP, Unit> x = new ALambdaS890S0100000_6(this, 210);
    public final Function1<C294900BaP, Unit> y = new ALambdaS890S0100000_6(this, 211);

    @Override // X.C0BW2
    public final void BV() {
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/VideoTalkSettingFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoTalkSettingFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:299:0x0bd3  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r18, android.view.ViewGroup r19, android.os.Bundle r20) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3138
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        return KV();
    }

    public static boolean OV() {
        return C668970Q5s.LJJJJLI().getEnable();
    }

    public final View JV() {
        View view = this.g;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoot");
        return null;
    }

    public final ViewGroup KV() {
        ViewGroup viewGroup = this.h;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        return null;
    }

    public final IRoom getRoom() {
        IRoom iRoom = this.j;
        if (iRoom != null) {
            return iRoom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("room");
        return null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        DataCenter dataCenter = this.n;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.f.clear();
    }

    public static boolean CV() {
        C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
        if (linkPanelTransitService != null && ((LinkPanelTransitService) linkPanelTransitService).LIZJ()) {
            return true;
        }
        return false;
    }

    public final boolean EV() {
        Integer num;
        DataCenter dataCenter = this.n;
        int iIntValue = 0;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            iIntValue = num.intValue();
        }
        return C270180Abd.LIZ(iIntValue, 32);
    }

    public final void FV() {
        DataCenter dataCenter;
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getVideoTalkService().finishVideoTalk("pre_apply") && (dataCenter = this.n) != null) {
            dataCenter.lambda$put$1("data_room_video_talk_log_over_for_over_path", "audience_link_setting");
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C293140BUf c293140BUf = this.w;
        if (c293140BUf != null) {
            c293140BUf.LIZIZ = System.currentTimeMillis() - c293140BUf.LIZ;
            c293140BUf.LIZJ("setting_panel_type");
        }
        this.w = null;
    }

    public final void GV() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._2j__res_0x7f0ab9a9).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.dpy).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._3lj_res_0x7f0ac02e).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.i1h).setVisibility(8);
    }

    public final void HV() {
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._2j__res_0x7f0ab9a9).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.dpy).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.dp1).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._3lj_res_0x7f0ac02e).setVisibility(8);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.i1h).setVisibility(8);
    }

    public final boolean RV() {
        boolean z2;
        IBaseUser iBaseUser;
        IUserAttr userAttr;
        List<Integer> adminPrivileges;
        if (!Intrinsics.areEqual(C309360Bxj.LJIILIIL(this.r).isAnchor(), Boolean.TRUE)) {
            boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
            DataCenter dataCenter = this.n;
            if (dataCenter != null && (iBaseUser = (IBaseUser) dataCenter.get("data_user_in_room", (String) null)) != null && (userAttr = iBaseUser.getUserAttr()) != null && (adminPrivileges = userAttr.getAdminPrivileges()) != null && adminPrivileges.contains(Integer.valueOf(LiveRoomPermission.LJIJJ.LIZ))) {
                z2 = true;
            } else {
                z2 = false;
            }
            if (!zIsAdmin || !z2) {
                return false;
            }
        }
        if (!C0Q6W.LJJIL().LIZ || !C0C07.LLJL.LIZ().booleanValue()) {
            return false;
        }
        return true;
    }

    public final void SV() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IInteractListResponse>> singleInteractList = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).interactList(getRoom().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.q.add(singleInteractList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 20), 98), new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 2), 98)));
    }

    @Override // X.C0BW2
    public final void AV() {
        String strLJJIII;
        if (C0Q6W.LJJIJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.r_k).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.r_w).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.i0__res_0x7f0a3dcb).setVisibility(0);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._2if_res_0x7f0ab95f);
            if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b87);
            } else if (C0C07.LLJJIJIL.LIZ().booleanValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b84);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b85);
            }
            textView.setText(strLJJIII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.i0__res_0x7f0a3dcb), new ACListenerS43S0100000_6(this, 135));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.r_k).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.r_w).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.i0__res_0x7f0a3dcb).setVisibility(8);
    }

    public final void VV() {
        LinkPaymentConfig linkPaymentConfigLJIILIIL = C0Q6W.LJIILIIL();
        InterfaceC294690Ba4 interfaceC294690Ba4PaidLinkMicService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).paidLinkMicService();
        if (interfaceC294690Ba4PaidLinkMicService != null && !interfaceC294690Ba4PaidLinkMicService.f3()) {
            String paymentConfigSchema = linkPaymentConfigLJIILIIL.paymentConfigSchema;
            Intrinsics.checkNotNullExpressionValue(paymentConfigSchema, "paymentConfigSchema");
            if (!TextUtils.isEmpty(paymentConfigSchema)) {
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                linkedHashMap.put("paid_count", String.valueOf(C294920BaR.LJI()));
                linkedHashMap.put("limit_time", String.valueOf(C294920BaR.LJFF()));
                linkedHashMap.put("height", "483");
                String strLIZIZ = C1472005il.LIZIZ(paymentConfigSchema, linkedHashMap);
                boolean zHandle = ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(getContext(), strLIZIZ);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("setting panel handle=");
                sb.append(zHandle);
                sb.append(' ');
                sb.append(strLIZIZ);
                ALogger.i("ttlive_link_paid", StringBuilderCache.release(sb));
            }
            PluginProperty<Boolean> pluginProperty = C0C07.LLJILLL;
            Boolean bool = Boolean.TRUE;
            pluginProperty.getClass();
            C289910BHu.LJ(pluginProperty, bool);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.s6z).setVisibility(8);
        }
    }

    public final void aW() {
        boolean zNV;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJII(this.r).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            zNV = NV(c0c5mLJJIII.LIZIZ);
        } else {
            zNV = false;
        }
        if (zNV) {
            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.i1h));
            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._3lj_res_0x7f0ac02e));
            return;
        }
        UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._3lj_res_0x7f0ac02e));
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.i1h).setVisibility(0);
        if (this.f5896m != -1) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._2m1_res_0x7f0aba18)).setText(C1621630sBy.LJJIIJ(R.string.__res_0x7f119bc4, Integer.valueOf(this.f5896m + 1)));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._3lj_res_0x7f0ac02e).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.i1h).setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        String str;
        super.onDetach();
        for (Map.Entry entry : ((LinkedHashMap) this.u).entrySet()) {
            Object key = entry.getKey();
            PluginProperty<Boolean> pluginProperty = C0C07.LLJJI;
            if (Intrinsics.areEqual(key, pluginProperty.getName()) && !Intrinsics.areEqual(entry.getValue(), pluginProperty.LIZ())) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b21e);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                if (pluginProperty.LIZ().booleanValue()) {
                    str = "on";
                } else {
                    str = "off";
                }
                C295180Bar.LJIILIIL(strLJJIII, str);
            } else {
                ALogger.i("VideoTalkSettingFragment", "no setting change");
            }
        }
        ((LinkedHashMap) this.u).clear();
        this.q.clear();
        InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ != null) {
            interfaceC292650BSiLIZ.ly(this.x);
        }
        InterfaceC292650BSi interfaceC292650BSiLIZ2 = C0C8B.LIZ();
        if (interfaceC292650BSiLIZ2 != null) {
            interfaceC292650BSiLIZ2.ly(this.y);
        }
        this.c = null;
    }

    public final void YV() {
        int i;
        List listTake;
        List listTake2;
        ILinkmicInteractItem iLinkmicInteractItem;
        ILinkmicInteractItem iLinkmicInteractItem2;
        if (CollectionUtils.isEmpty(this.s)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.poa).setVisibility(8);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._2wq_res_0x7f0abb9f);
        List<? extends ILinkmicInteractItem> list = this.s;
        Integer numValueOf = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        }
        Intrinsics.checkNotNull(numValueOf);
        if (numValueOf.intValue() > 2) {
            i = 0;
        } else {
            i = 4;
        }
        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(i);
        String source = OpenPanelSource.LINK_SETTING_PANEL.getValue();
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils().getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        TalkRoomLogUtils.LLIILZL(source);
        List<? extends ILinkmicInteractItem> list2 = this.s;
        if (list2 != null && (iLinkmicInteractItem2 = (ILinkmicInteractItem) CollectionsKt___CollectionsKt.getOrNull(list2, 0)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.pku).setVisibility(0);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._2iv_res_0x7f0ab96f);
            String title = iLinkmicInteractItem2.getTitle();
            title.toString();
            textView.setText(title);
            IImageModel icon = iLinkmicInteractItem2.getIcon();
            if (icon != null) {
                ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m7u), icon, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.pku), new ACListenerS3S1200000_6(this, iLinkmicInteractItem2, source, 2));
            if (iLinkmicInteractItem2.getType() == 1) {
                C295180Bar.LJIJJLI("link_setting_panel");
            }
            C295180Bar.LJIJJ(iLinkmicInteractItem2.getType(), source);
            C295180Bar.LJIILL(iLinkmicInteractItem2);
        }
        List<? extends ILinkmicInteractItem> list3 = this.s;
        if (list3 != null && (iLinkmicInteractItem = (ILinkmicInteractItem) CollectionsKt___CollectionsKt.getOrNull(list3, 1)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.pkv).setVisibility(0);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._2iw_res_0x7f0ab970);
            String title2 = iLinkmicInteractItem.getTitle();
            title2.toString();
            textView2.setText(title2);
            IImageModel icon2 = iLinkmicInteractItem.getIcon();
            if (icon2 != null) {
                ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m7v), icon2, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.pkv), new ACListenerS3S1200000_6(this, iLinkmicInteractItem, source, 3));
            if (iLinkmicInteractItem.getType() == 1) {
                C295180Bar.LJIJJLI("link_setting_panel");
            }
            C295180Bar.LJIJJ(iLinkmicInteractItem.getType(), source);
            C295180Bar.LJIILL(iLinkmicInteractItem);
        }
        List<? extends ILinkmicInteractItem> list4 = this.s;
        if (list4 != null && (listTake2 = CollectionsKt___CollectionsKt.take(list4, 2)) != null) {
            Iterator it = listTake2.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next = it.next();
                if (((ILinkmicInteractItem) next).getType() == 2) {
                    if (next != null) {
                        C295180Bar.LJJI(source);
                    }
                }
            }
        }
        List<? extends ILinkmicInteractItem> list5 = this.s;
        if (list5 == null || (listTake = CollectionsKt___CollectionsKt.take(list5, 2)) == null) {
            return;
        }
        for (Object obj : listTake) {
            if (((ILinkmicInteractItem) obj).getType() == 7) {
                if (obj == null) {
                    return;
                }
                C295180Bar.LJJ(source);
                return;
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:99:0x037f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void ZV() {
        /*
            Method dump skipped, instructions count: 1379
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.fragment.VideoTalkSettingFragment.ZV():void");
    }

    public static boolean NV(List list) {
        if (!LinkMicPlayMode.haveDynamicLayoutPlayMode(list) && !LinkMicUILayout.isDynamicWindow(LinkPanelUtilKt.LIZLLL())) {
            return false;
        }
        return true;
    }

    public final View _$_findCachedViewById(int i) {
        if (this.f == null) {
            this.f = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = (View) ((LinkedHashMap) this.f).get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.f.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        KVData kVData = (KVData) obj;
        if (kVData != null && TextUtils.equals("cmd_finish_video_talk_room_result", kVData.getKey())) {
            Boolean bool = (Boolean) kVData.getData();
            if (bool != null && bool.booleanValue()) {
                XV(false, true);
            } else {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119465));
            }
        }
    }

    public final void MV(List<Integer> list) {
        if (C0Q6W.LJJLJ().isTest1("link_dynamic_window_open_ab")) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._178_res_0x7f0ab71f)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b24));
            ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.zos)).setChecked(!NV(list));
        } else {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id._178_res_0x7f0ab71f)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119b23));
            ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.zos)).setChecked(NV(list));
        }
    }

    public final void IV(boolean z2) {
        boolean z3;
        String str;
        String str2;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        if (!OV() && C0Q6W.LJJLJ().isTest1("link_dynamic_window_open_ab")) {
            if (!z2) {
                z3 = true;
            } else {
                z3 = false;
            }
        } else {
            z3 = z2;
        }
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJII(this.r).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            C295180Bar.LJJIII(Integer.valueOf(c0c5mLJJIII.LIZ), null, map);
        }
        if (z2) {
            str = "on";
        } else {
            str = "off";
        }
        map.put("button_type", str);
        if (C0Q6W.LJJLJ().isTest1("link_dynamic_window_open_ab")) {
            str2 = "show_empty";
        } else {
            str2 = "seat_feat";
        }
        map.put("button_name", str2);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_seat_num_fit_click", map, IRoom.class);
        if (this.k) {
            InterfaceC309910Byc.n2.getClass();
            InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
            if (interfaceC309910BycLIZ != null) {
                interfaceC309910BycLIZ.d0(z3, null);
            }
        }
        C0BUS c0bus = this.c;
        if (c0bus != null) {
            c0bus.dismiss();
        }
    }

    public final void PV(Boolean bool) {
        Object obj;
        Object obj2;
        int iIntValue;
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        Integer num;
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
            map.put("function_type", "new_audience");
            map.put("function_type2", "new_audience");
        }
        if (bool == null) {
            bool = LiveInfraPluginProperties.VIDEO_TALK_ROOM_PRE_LINKMIC.LIZ();
        }
        boolean zBooleanValue = bool.booleanValue();
        String str = ProfileManager.VERSION;
        if (!zBooleanValue) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_guest_apply_allowed", obj);
        if (!C0C07.LLJJ.LIZ().booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("is_fans_only", obj2);
        if (!C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
            str = "0";
        }
        map.put("is_invite_only", str);
        DataCenter dataCenter = this.n;
        if (dataCenter != null && (num = (Integer) dataCenter.get("data_link_state", (String) 0)) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        if (C270180Abd.LIZ(iIntValue, 32) && (interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ()) != null && (value = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
            if (NV(c0c5mLJJIII.LIZIZ)) {
                map.put("seat_fit_status", "on");
            } else {
                map.put("seat_fit_status", "off");
            }
        }
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_link_setting_change_success", map, IRoom.class);
    }

    public final void UV(boolean z2) {
        if (z2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m7__res_0x7f0a5894).setBackgroundResource(R.drawable.__res_0x7f08728b);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m7__res_0x7f0a5894)).setImageResource(R.drawable.__res_0x7f087288);
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m8a);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setBackground(null);
            }
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m8a)).setImageResource(R.drawable.__res_0x7f087286);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m7__res_0x7f0a5894).setBackground(null);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m7__res_0x7f0a5894)).setImageResource(R.drawable.__res_0x7f087286);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m8a).setBackgroundResource(R.drawable.__res_0x7f08728b);
            ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m8a)).setImageResource(R.drawable.__res_0x7f087288);
        }
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m7__res_0x7f0a5894)).setSelected(z2);
        ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.m8a)).setSelected(!z2);
    }

    public final void WV(int i) {
        String str;
        String strLJJIII;
        C0CCE value;
        C0C5M c0c5mLJJIII;
        C0CCE value2;
        C0C5M c0c5mLJJIII2;
        C0CCE value3;
        C0C5M c0c5mLJJIII3;
        HashMap map = new HashMap();
        map.put("live_type", "video_live");
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJII(this.r).LLIIZ();
        if (interfaceC1702406epLLIIZ != null && (value3 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII3 = value3.LJJIII()) != null) {
            C295180Bar.LJJIII(Integer.valueOf(c0c5mLJJIII3.LIZ), null, map);
        }
        C295180Bar.LJJIJIL(map);
        if (i == 12) {
            str = "party";
        } else {
            str = "radio";
        }
        map.put("selection", str);
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change", map, IRoom.class);
        InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJII(this.r).LLIIZ();
        if (interfaceC1702406epLLIIZ2 != null && (value2 = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
            Integer numValueOf = Integer.valueOf(c0c5mLJJIII2.LIZ);
            if (numValueOf.intValue() == i) {
                int iIntValue = numValueOf.intValue();
                StringBuilder sb = StringBuilderCache.get();
                sb.append("switchScene refuse. current scene equal toScene : ");
                sb.append(iIntValue);
                ALogger.d("video_talk", StringBuilderCache.release(sb));
                return;
            }
        }
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && iInteractService.getLinkPanelTransitService() != null) {
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            C306480Bt5.h.getClass();
            C0C5O c0c5oLJ = C306470Bt4.LJ();
            if (c0c5oLJ != null && !c0c5oLJ.LIZ(i)) {
                return;
            }
            if (C0BVB.LIZ()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118e52));
                return;
            }
            TeamFightContext.j.getClass();
            if (C306630BtK.LJIIIIZZ()) {
                ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f11b0ee));
                return;
            }
            LinkRoomFightContext.i.getClass();
            if (C308710Bwg.LIZLLL()) {
                ToastUtil.centerToast(R.string.__res_0x7f119faa);
                return;
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b25a);
            } else if (i == 12) {
                C306580BtF.k.getClass();
                if (C306570BtE.LJ()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199c0);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b25b);
                }
            } else {
                C306580BtF.k.getClass();
                if (C306570BtE.LJ()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f1199b9);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11b259);
                }
            }
            Ref.IntRef intRef = new Ref.IntRef();
            Integer numLJI = C309430Bxq.LJI();
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() && i == 12 && numLJI != null && numLJI.intValue() == 7) {
                intRef.element = 2;
            }
            if (C0BP7.LIZ.getValue().getEnable()) {
                C306580BtF.k.getClass();
                if (!C306570BtE.LJ()) {
                    if (LinkPanelUtilKt.LIZIZ.LIZ()) {
                        InterfaceC309910Byc.n2.getClass();
                        InterfaceC309910Byc interfaceC309910BycLIZ = C313420CAf.LIZ();
                        if (interfaceC309910BycLIZ != null) {
                            interfaceC309910BycLIZ.LLIIZ(i, Integer.valueOf(intRef.element), null);
                        }
                    } else {
                        ToastUtil.centerToast(R.string.__res_0x7f119b0e);
                    }
                    InterfaceC292650BSi interfaceC292650BSiLIZ = C0C8B.LIZ();
                    if (interfaceC292650BSiLIZ == null) {
                        return;
                    }
                    interfaceC292650BSiLIZ.close();
                    return;
                }
            }
            LiveDialog.Builder builder = new LiveDialog.Builder(contextRequireContext, 0);
            C297850BfA c297850BfA = builder.LIZ;
            c297850BfA.LIZ = 4;
            c297850BfA.LIZLLL = strLJJIII;
            builder.LJ(2.0f);
            builder.LIZIZ(0, R.string.__res_0x7f11b258, new ACListenerS62S0101000_6(i, intRef, 0));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new DialogInterface.OnClickListener() { // from class: X.0BS7
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i2) {
                    dialogInterface.dismiss();
                    LinkPanelUtilKt.LJJIIZ(null, "cancel");
                }
            });
            builder.LIZ.LJIIJ = false;
            builder.LJII();
            HashMap map2 = new HashMap();
            map2.put("live_type", "video_live");
            InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ3 = C309360Bxj.LJFF().LLIIZ();
            if (interfaceC1702406epLLIIZ3 != null && (value = interfaceC1702406epLLIIZ3.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null) {
                TalkRoomLogUtils.LJLIIL(Integer.valueOf(c0c5mLJJIII.LIZ), null, map2);
            }
            TalkRoomLogUtils.LJLZ(map2);
            MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change_popup_show", map2, IRoom.class);
        }
    }

    public final void XV(boolean z2, boolean z3) throws JSONException {
        int i;
        long id;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(JV(), R.id.zm2)).setEnabled(false);
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, 4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", 62);
        if (z2) {
            i = 1;
        } else {
            i = 2;
        }
        jSONObject.put("value", i);
        jSONArray.put(jSONObject);
        map.put("incremental_update", jSONArray);
        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
        IRoom room = getRoom();
        if (room != null) {
            id = room.getId();
        } else {
            id = 0;
        }
        Single<AbstractC19783912Ly> singleUpdateSetting = linkApi.updateSetting(id, map);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.q.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S0120000_6(z2, this, z3, 1), 98), new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(this, z3, 11), 98)));
    }

    public final boolean TV(boolean z2, View view, MotionEvent motionEvent) {
        int i;
        int i2;
        C0B3X linkPanelTransitService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService();
        if (linkPanelTransitService != null && ((LinkPanelTransitService) linkPanelTransitService).LJ(motionEvent)) {
            return true;
        }
        if (motionEvent.getAction() != 0) {
            return false;
        }
        InterfaceC309000Bx9 interfaceC309000Bx9GuestBattleContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).guestBattleContext();
        if (interfaceC309000Bx9GuestBattleContext != null && interfaceC309000Bx9GuestBattleContext.k3()) {
            LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 0);
            builder.LIZ.LIZ = 4;
            if (z2) {
                i = R.string.__res_0x7f1199b5;
            } else {
                i = R.string.__res_0x7f1199b4;
            }
            builder.LIZ.LIZLLL = C1621630sBy.LJJIII(i);
            builder.LJ(2.0f);
            if (z2) {
                i2 = R.string.__res_0x7f11b234;
            } else {
                i2 = R.string.__res_0x7f11b233;
            }
            builder.LIZIZ(0, i2, new ACListenerS45S0110000_6(this, z2, 0));
            builder.LIZIZ(1, R.string.__res_0x7f11921e, new ACListenerS535S0100000_6(this, 27));
            builder.LIZ.LJIIJ = false;
            builder.LJII();
            return true;
        }
        if (this.v) {
            this.v = false;
            return true;
        }
        UV(z2);
        IV(z2);
        return true;
    }
}
