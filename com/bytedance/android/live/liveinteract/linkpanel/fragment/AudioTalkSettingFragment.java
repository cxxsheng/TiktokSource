package com.bytedance.android.live.liveinteract.linkpanel.fragment;

import X.AbstractC19783912Ly;
import X.C05F3;
import X.C0BS0;
import X.C0BSW;
import X.C0BT2;
import X.C0BTH;
import X.C0C07;
import X.C0C3E;
import X.C0C6Q;
import X.C0Q6W;
import X.C12M5;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C183P;
import X.C1DFJ;
import X.C261320A5v;
import X.C292470BRq;
import X.C292510BRu;
import X.C292520BRv;
import X.C292570BSa;
import X.C293090BUa;
import X.C293140BUf;
import X.C295180Bar;
import X.C297850BfA;
import X.C300370BjE;
import X.C309360Bxj;
import X.C849740XEz;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC267380ATd;
import X.InterfaceC308310Bw2;
import X.InterfaceC308780Bwn;
import X.InterfaceC309000Bx9;
import Y.ACListenerS3S1200000_6;
import Y.ACListenerS40S0100000_2;
import Y.ACListenerS43S0100000_6;
import Y.ACListenerS535S0100000_6;
import Y.ACListenerS62S0101000_6;
import Y.AConsumerS5S0010000_6;
import Y.AConsumerS94S0100000_6;
import android.content.DialogInterface;
import android.text.InputFilter;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.TextView;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.bytedance.android.live.api.IImageModel;
import com.bytedance.android.live.api.IUserAttr;
import com.bytedance.android.live.base.model.message.ILinkmicAnnounceMessage;
import com.bytedance.android.live.base.model.user.IBaseUser;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.ImageUtil;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.linkpanel.util.OpenPanelSource;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.liveinteract.plantform.utils.TalkRoomLogUtils;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IMiddlewareUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.chatroom.LiveRoomPermission;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicPlayMode;
import com.bytedance.android.livesdk.chatroom.interact.model.LinkMicUILayout;
import com.bytedance.android.livesdk.chatroom.model.IInteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdk.widget.LiveDialog;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.utility.collection.CollectionUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import com.ss.ugc.live.sdk.message.interfaces.IMessageManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS4S0120000_6;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public final class AudioTalkSettingFragment extends C0BSW implements Observer<KVData> {
    public static final String x = AudioTalkSettingFragment.class.getSimpleName();
    public View g;
    public ViewGroup h;
    public IRoom j;
    public C1627510sLS k;
    public DataCenter l;
    public List<? extends C261320A5v> n;
    public List<? extends ILinkmicInteractItem> p;
    public C849740XEz s;

    /* renamed from: t, reason: collision with root package name */
    public C292470BRq f5889t;
    public Map<Integer, View> f = new LinkedHashMap();

    /* renamed from: m, reason: collision with root package name */
    public final CompositeDisposable f5888m = new CompositeDisposable();
    public List<Integer> o = new ArrayList();
    public List<Long> q = new ArrayList();
    public final Map<String, Boolean> r = new LinkedHashMap();
    public C293140BUf u = new C293140BUf();
    public String v = "link_setting_click";
    public final Function1<C292520BRv, Unit> w = new ALambdaS890S0100000_6(this, 187);

    @Override // X.C0BW2
    public final void BV() {
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/AudioTalkSettingFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "AudioTalkSettingFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    /* JADX WARN: Removed duplicated region for block: B:272:0x0aed  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0b5b  */
    /* JADX WARN: Removed duplicated region for block: B:295:0x0bc5  */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final android.view.View onCreateView(android.view.LayoutInflater r23, android.view.ViewGroup r24, android.os.Bundle r25) throws java.lang.Throwable {
        /*
            Method dump skipped, instructions count: 3390
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment.onCreateView(android.view.LayoutInflater, android.view.ViewGroup, android.os.Bundle):android.view.View");
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        return FV();
    }

    public final View EV() {
        View view = this.g;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoot");
        return null;
    }

    public final ViewGroup FV() {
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
        this.f.clear();
        DataCenter dataCenter = this.l;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_multi_link_setting_dialog_show", Boolean.FALSE);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onResume() {
        super.onResume();
        C293140BUf c293140BUf = this.u;
        if (c293140BUf != null) {
            c293140BUf.LIZIZ = System.currentTimeMillis() - c293140BUf.LIZ;
            c293140BUf.LIZJ("setting_panel_type");
        }
        this.u = null;
    }

    public final boolean JV() {
        boolean z;
        IBaseUser iBaseUser;
        IUserAttr userAttr;
        List<Integer> adminPrivileges;
        if (!Intrinsics.areEqual(C309360Bxj.LJIILIIL(this.k).isAnchor(), Boolean.TRUE)) {
            boolean zIsAdmin = ((IMiddlewareUserService) ServiceManager.LJIIJ(IMiddlewareUserService.class)).user().isAdmin();
            DataCenter dataCenter = this.l;
            if (dataCenter != null && (iBaseUser = (IBaseUser) dataCenter.get("data_user_in_room", (String) null)) != null && (userAttr = iBaseUser.getUserAttr()) != null && (adminPrivileges = userAttr.getAdminPrivileges()) != null && adminPrivileges.contains(Integer.valueOf(LiveRoomPermission.LJIJJ.LIZ))) {
                z = true;
            } else {
                z = false;
            }
            if (!zIsAdmin || !z) {
                return false;
            }
        }
        if (!C0Q6W.LJJIL().LIZ || !C0C07.LLJL.LIZ().booleanValue()) {
            return false;
        }
        return true;
    }

    public final void KV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.kax);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        Switch r2 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.zo7);
        if (r2 != null) {
            Boolean boolLIZ = C0C07.LLF.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            r2.setChecked(boolLIZ.booleanValue());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.zo7), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1D
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z) throws JSONException {
                int i;
                HashMap map = new HashMap();
                map.put(Scene.SCENE_SERVICE, 4);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", 77);
                if (z) {
                    i = 1;
                } else {
                    i = 2;
                }
                jSONObject.put("value", i);
                jSONArray.put(jSONObject);
                map.put("incremental_update", jSONArray);
                Single<AbstractC19783912Ly> singleUpdateSetting = ((LinkApi) LiveClient.get().getService(LinkApi.class)).updateSetting(this.a.getRoom().getId(), map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.a.f5888m.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS5S0010000_6(z, 4)));
            }
        });
    }

    public final void MV() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IInteractListResponse>> singleInteractList = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).interactList(getRoom().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.f5888m.add(singleInteractList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 18), 96), new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 0), 96)));
    }

    @Override // X.C0BW2
    public final void AV() {
        String strLJJIII;
        if (C0Q6W.LJJIJ()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.r_k).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.r_w).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.i0__res_0x7f0a3dcb).setVisibility(0);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._2if_res_0x7f0ab95f);
            if (C0C07.LLJJIJIIJIL.LIZ().booleanValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b87);
            } else if (C0C07.LLJJIJIL.LIZ().booleanValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b84);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b85);
            }
            textView.setText(strLJJIII);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.i0__res_0x7f0a3dcb), new ACListenerS43S0100000_6(this, 134));
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.r_k).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.r_w).setVisibility(0);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.i0__res_0x7f0a3dcb).setVisibility(8);
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        super.onDetach();
        DataCenter dataCenter = this.l;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        this.f5888m.dispose();
        for (Map.Entry entry : ((LinkedHashMap) this.r).entrySet()) {
            Object key = entry.getKey();
            PluginProperty<Boolean> pluginProperty = C0C07.LLF;
            String str = "on";
            if (Intrinsics.areEqual(key, pluginProperty.getName()) && !Intrinsics.areEqual(entry.getValue(), pluginProperty.LIZ())) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cf5);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                if (!pluginProperty.LIZ().booleanValue()) {
                    str = "off";
                }
                C295180Bar.LJIILIIL(strLJJIII, str);
            } else {
                Object key2 = entry.getKey();
                PluginProperty<Boolean> pluginProperty2 = C0C07.LLJJI;
                if (Intrinsics.areEqual(key2, pluginProperty2.getName()) && !Intrinsics.areEqual(entry.getValue(), pluginProperty2.LIZ())) {
                    String strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f11b287);
                    Intrinsics.checkNotNullExpressionValue(strLJJIII2, "getString(...)");
                    if (!pluginProperty2.LIZ().booleanValue()) {
                        str = "off";
                    }
                    C295180Bar.LJIILIIL(strLJJIII2, str);
                } else {
                    ALogger.i(x, "no setting change");
                }
            }
        }
        ((LinkedHashMap) this.r).clear();
    }

    public final void GV() {
        boolean zIsCanShowLinkmicAnnounce;
        boolean zIsCanShowLinkmicAnnounce2;
        String strLJJIII;
        C0BS0 c0bs0;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtIsOpen;
        Observable<Boolean> observableOnValueChanged;
        Disposable disposableSubscribe;
        Boolean boolLIZ;
        IMessageManager iMessageManager;
        ILinkmicAnnounceMessage iLinkmicAnnounceMessage;
        ILinkmicAnnounceMessage.LinkmicAnnounceInfo showingAnnounce;
        String str;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null) {
            zIsCanShowLinkmicAnnounce = iInteractService.isCanShowLinkmicAnnounce(true);
        } else {
            zIsCanShowLinkmicAnnounce = false;
        }
        if (!zIsCanShowLinkmicAnnounce && !JV()) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._2a__res_0x7f0ab83c).setVisibility(8);
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._2a__res_0x7f0ab83c).setVisibility(0);
        }
        IInteractService iInteractService2 = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService2 != null) {
            zIsCanShowLinkmicAnnounce2 = iInteractService2.isCanShowLinkmicAnnounce(true);
        } else {
            zIsCanShowLinkmicAnnounce2 = false;
        }
        if (zIsCanShowLinkmicAnnounce2) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.az3).setVisibility(0);
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.a0a)).setFilters(new InputFilter[]{new C0BT2(8)});
            DataCenter dataCenter = this.l;
            if (dataCenter != null && (iMessageManager = (IMessageManager) dataCenter.get("data_message_manager")) != null && (iLinkmicAnnounceMessage = (ILinkmicAnnounceMessage) C1DFJ.LIZ(iMessageManager, "WebcastLinkmicAnnounceMessage")) != null && (showingAnnounce = iLinkmicAnnounceMessage.getShowingAnnounce()) != null && (str = showingAnnounce.b) != null) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.a0a)).setText(str);
            }
            if (Intrinsics.areEqual(getRoom().getAnchorAbValue("live_chatroom_announce_image_enable"), "true")) {
                boolLIZ = C0C07.LLJI.LIZ();
            } else {
                boolLIZ = C0C07.LLJ.LIZ();
            }
            if (boolLIZ.booleanValue()) {
                UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.az7));
            } else {
                UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.az7));
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.az3), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 181)));
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.az3).setVisibility(8);
        }
        if (JV()) {
            String str2 = x;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("initGuestLinkSwitch: ");
            PluginProperty<Boolean> pluginProperty = C0C07.LLJJLIIIJLLLLLLLZ;
            sb.append(pluginProperty.LIZ());
            ALogger.i(str2, StringBuilderCache.release(sb));
            C293090BUa.LIZLLL();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.ka0).setVisibility(0);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.ka0), new ACListenerS40S0100000_2(this, 389));
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._2ea_res_0x7f0ab8b7);
            String strLJJIII2 = C0Q6W.LJJIL().LJIIIZ;
            if (strLJJIII2 == null) {
                strLJJIII2 = C1621630sBy.LJJIII(R.string.__res_0x7f119b56);
            }
            textView.setText(strLJJIII2);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._2d__res_0x7f0ab8b6);
            if (pluginProperty.LIZ().booleanValue()) {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b54);
            } else {
                strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119b53);
            }
            textView2.setText(strLJJIII);
            if (C0C07.LLJIJIL.LIZ().booleanValue()) {
                UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.kaz));
            } else {
                UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.kaz));
            }
            Object objLJFF = C183P.LJFF(C0BS0.class);
            if ((objLJFF instanceof C0BS0) && (c0bs0 = (C0BS0) objLJFF) != null && (interfaceC1162204ZtIsOpen = c0bs0.isOpen()) != null && (observableOnValueChanged = interfaceC1162204ZtIsOpen.onValueChanged()) != null && (disposableSubscribe = observableOnValueChanged.subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 180), 96))) != null) {
                this.f5888m.add(disposableSubscribe);
            }
        }
        if (LinkPanelUtilKt.LIZLLL() == 29) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.jpf).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_n_res_0x7f0a5f8b).setVisibility(8);
        }
    }

    public static boolean HV(ILinkmicInteractItem iLinkmicInteractItem) {
        if (iLinkmicInteractItem == null || iLinkmicInteractItem.getType() != 5 || !iLinkmicInteractItem.getNewArrival() || LinkPanelUtilKt.LIZLLL() != 29 || !LiveInfraPluginProperties.LJ.LIZ().booleanValue()) {
            return false;
        }
        return true;
    }

    public static void IV(String functionType) {
        Intrinsics.checkNotNullParameter(functionType, "functionType");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
        linkedHashMap.put("function_type", functionType);
        linkedHashMap.put("shoot_way", "interact_panel");
        MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_open", linkedHashMap, IRoom.class);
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

    public final void OV(boolean z) {
        if (z) {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_r_res_0x7f0a5f8f);
            StringBuilder sb = StringBuilderCache.get();
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11903f));
            sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a4b1));
            LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, StringBuilderCache.release(sb));
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_o_res_0x7f0a5f8c);
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119042));
            sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a514));
            LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, StringBuilderCache.release(sb2));
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_r_res_0x7f0a5f8f);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11903f));
        sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a514));
        LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, StringBuilderCache.release(sb3));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_o_res_0x7f0a5f8c);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append(C1621630sBy.LJJIII(R.string.__res_0x7f119042));
        sb4.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a4b1));
        LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, StringBuilderCache.release(sb4));
    }

    public final void RV(int i) {
        int i2;
        C0C6Q c0c6qLLJZIJLIL;
        InterfaceC267380ATd adventureService;
        IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
        if (iInteractService != null && (adventureService = iInteractService.getAdventureService()) != null && ((C300370BjE) adventureService).LIZJ()) {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f118e52));
            return;
        }
        InterfaceC308780Bwn interfaceC308780BwnTeamFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).teamFightService();
        if (interfaceC308780BwnTeamFightService != null && (c0c6qLLJZIJLIL = interfaceC308780BwnTeamFightService.LLJZIJLIL()) != null && c0c6qLLJZIJLIL.LLLLIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f11b0ee);
            return;
        }
        InterfaceC308310Bw2 interfaceC308310Bw2LinkRoomFightService = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).linkRoomFightService();
        if (interfaceC308310Bw2LinkRoomFightService != null && interfaceC308310Bw2LinkRoomFightService.LLLLIL()) {
            ToastUtil.centerToast(R.string.__res_0x7f119faa);
            return;
        }
        InterfaceC309000Bx9 interfaceC309000Bx9GuestBattleContext = ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).guestBattleContext();
        if (interfaceC309000Bx9GuestBattleContext != null && interfaceC309000Bx9GuestBattleContext.k3()) {
            SV(5, 5, i);
            return;
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableMultiEnlarge("AudioTalkSettingFragment")) {
            if (LinkMicUILayout.isVoiceChat1v8(i)) {
                i2 = R.string.__res_0x7f11903d;
            } else if (i == 26) {
                i2 = R.string.__res_0x7f11903e;
            } else {
                i2 = R.string.__res_0x7f119041;
            }
        } else if (LinkMicUILayout.isVoiceChat1v8(i)) {
            i2 = R.string.__res_0x7f119043;
        } else {
            i2 = R.string.__res_0x7f119040;
        }
        LiveDialog.Builder builder = new LiveDialog.Builder(getContext(), 4);
        builder.LJFF(i2);
        builder.LIZIZ(0, R.string.__res_0x7f119046, new ACListenerS62S0101000_6(i, this, 1));
        builder.LIZIZ(1, R.string.__res_0x7f119045, new ACListenerS535S0100000_6(this, 24));
        DialogInterface.OnShowListener onShowListener = new DialogInterface.OnShowListener() { // from class: X.0B4i
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                String str;
                HashMap map = new HashMap();
                AudioTalkSettingFragment audioTalkSettingFragment = this.a;
                if (LinkMicPlayMode.isEqualOnVoice(audioTalkSettingFragment.getRoom())) {
                    str = "party";
                } else {
                    str = "radio";
                }
                audioTalkSettingFragment.CV(str, null, map);
                MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_layout_change_popup_show", map, C274780Aj3.class, IRoom.class);
            }
        };
        C297850BfA c297850BfA = builder.LIZ;
        c297850BfA.LJIIIZ = onShowListener;
        c297850BfA.LJIIIIZZ = new DialogInterface.OnDismissListener() { // from class: X.0BRx
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                C1774606qT.LIZIZ().LIZLLL();
            }
        };
        builder.LJII();
    }

    public final void NV(int i) {
        if (i != 21) {
            if (i != 22) {
                if (i != 26) {
                    if (i != 27) {
                        return;
                    }
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_q_res_0x7f0a5f8e);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11903a));
                    sb.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a4b1));
                    LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, StringBuilderCache.release(sb));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_p_res_0x7f0a5f8d);
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f119039));
                    sb2.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a514));
                    LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, StringBuilderCache.release(sb2));
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_s_res_0x7f0a5f90);
                    StringBuilder sb3 = StringBuilderCache.get();
                    sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11903b));
                    sb3.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a514));
                    LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, StringBuilderCache.release(sb3));
                    return;
                }
            } else {
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_s_res_0x7f0a5f90);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append(C1621630sBy.LJJIII(R.string.__res_0x7f11903b));
                sb4.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a4b1));
                LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4, StringBuilderCache.release(sb4));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_p_res_0x7f0a5f8d);
                StringBuilder sb5 = StringBuilderCache.get();
                sb5.append(C1621630sBy.LJJIII(R.string.__res_0x7f119039));
                sb5.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a514));
                LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5, StringBuilderCache.release(sb5));
                View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_q_res_0x7f0a5f8e);
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(C1621630sBy.LJJIII(R.string.__res_0x7f11903a));
                sb6.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a514));
                LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById6, StringBuilderCache.release(sb6));
                return;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_p_res_0x7f0a5f8d);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append(C1621630sBy.LJJIII(R.string.__res_0x7f119039));
        sb7.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a4b1));
        LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById7, StringBuilderCache.release(sb7));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_s_res_0x7f0a5f90);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append(C1621630sBy.LJJIII(R.string.__res_0x7f11903b));
        sb8.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a514));
        LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById8, StringBuilderCache.release(sb8));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_q_res_0x7f0a5f8e);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append(C1621630sBy.LJJIII(R.string.__res_0x7f11903a));
        sb9.append(C1621630sBy.LJJIII(R.string.__res_0x7f11a514));
        LiveAccessibilityHelper.LIZ(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById9, StringBuilderCache.release(sb9));
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        String key;
        Integer num;
        int iIntValue;
        KVData kVData = (KVData) obj;
        String key2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        int iIntValue2 = 0;
        if (Intrinsics.areEqual(key, "data_room_audio_chat_ui_layout")) {
            if (kVData != null) {
                num = (Integer) kVData.getData();
            } else {
                num = null;
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).enableMultiEnlarge("AudioTalkSettingFragment")) {
                if (num != null) {
                    if (num.intValue() == 24) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_p_res_0x7f0a5f8d).setBackground(null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_s_res_0x7f0a5f90).setBackground(null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_q_res_0x7f0a5f8e).setBackground(null);
                        UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.hpp));
                        return;
                    }
                    if (num.intValue() == 26) {
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_q_res_0x7f0a5f8e).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08614a));
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_p_res_0x7f0a5f8d).setBackground(null);
                        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_s_res_0x7f0a5f90).setBackground(null);
                        UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.hpp));
                        NV(26);
                        return;
                    }
                    iIntValue2 = num.intValue();
                }
                if (LinkMicUILayout.isVoiceChat1v8(iIntValue2)) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_p_res_0x7f0a5f8d).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08614a));
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_s_res_0x7f0a5f90).setBackground(null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_q_res_0x7f0a5f8e).setBackground(null);
                    UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.hpp));
                    NV(21);
                    return;
                }
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_s_res_0x7f0a5f90).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08614a));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_p_res_0x7f0a5f8d).setBackground(null);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_q_res_0x7f0a5f8e).setBackground(null);
                NV(22);
                if (!C0Q6W.LL()) {
                    return;
                }
                UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.hpp));
                return;
            }
            if (num == null) {
                iIntValue = 0;
            } else {
                if (num.intValue() == 24) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_o_res_0x7f0a5f8c).setBackground(null);
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_r_res_0x7f0a5f8f).setBackground(null);
                    UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.hpp));
                    return;
                }
                iIntValue = num.intValue();
            }
            if (LinkMicUILayout.isVoiceChat1v8(iIntValue)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_o_res_0x7f0a5f8c).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08614a));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_r_res_0x7f0a5f8f).setBackground(null);
                UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.hpp));
                OV(false);
                return;
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_o_res_0x7f0a5f8c).setBackground(null);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.n_r_res_0x7f0a5f8f).setBackground(C1621630sBy.LJIIJJI(R.drawable.__res_0x7f08614a));
            OV(true);
            if (!C0Q6W.LL()) {
                return;
            }
            UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.hpp));
            return;
        }
        if (kVData != null) {
            key2 = kVData.getKey();
        }
        if (!Intrinsics.areEqual(key2, "cmd_finish_voice_talk_room_result")) {
            return;
        }
        Boolean bool = (Boolean) kVData.getData();
        if (bool != null && bool.booleanValue()) {
            TV(false, true);
        } else {
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119465));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v2, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r2v3, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r2v7, types: [java.util.LinkedList] */
    /* JADX WARN: Type inference failed for: r6v5, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Iterable, java.util.Collection, java.util.List] */
    /* JADX WARN: Type inference failed for: r6v7, types: [java.util.LinkedList] */
    public final void UV(boolean z) {
        Integer numValueOf;
        int i;
        int size;
        ILinkmicInteractItem iLinkmicInteractItem;
        List listTake;
        List listTake2;
        ILinkmicInteractItem iLinkmicInteractItem2;
        ILinkmicInteractItem iLinkmicInteractItem3;
        ?? arrayList;
        ?? arrayList2;
        boolean z2;
        boolean z3;
        List listTake3;
        List listTake4;
        List listTake5;
        if (CollectionUtils.isEmpty(this.p)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.poa).setVisibility(8);
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._2wq_res_0x7f0abb9f);
        List<? extends ILinkmicInteractItem> list = this.p;
        ILinkmicInteractItem iLinkmicInteractItem4 = null;
        C292470BRq c292470BRq = null;
        if (list != null) {
            numValueOf = Integer.valueOf(list.size());
        } else {
            numValueOf = null;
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
        ((LinkedHashMap) TalkRoomLogUtils.LJI).clear();
        ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getTalkRoomLogUtils().getClass();
        Intrinsics.checkNotNullParameter(source, "source");
        TalkRoomLogUtils.LLIILZL(source);
        if (C309360Bxj.LIZLLL() && !C309360Bxj.LJ()) {
            if (z) {
                List<? extends ILinkmicInteractItem> list2 = this.p;
                if (list2 != null && (listTake5 = CollectionsKt___CollectionsKt.take(list2, 3)) != null) {
                    Iterator it = listTake5.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            break;
                        }
                        Object next = it.next();
                        if (((ILinkmicInteractItem) next).getType() == 7) {
                            if (next != null) {
                                C295180Bar.LJJ(source);
                            }
                        }
                    }
                }
                List<? extends ILinkmicInteractItem> list3 = this.p;
                if (list3 != null && (listTake4 = CollectionsKt___CollectionsKt.take(list3, 3)) != null) {
                    Iterator it2 = listTake4.iterator();
                    while (it2.hasNext()) {
                        C295180Bar.LJIJJ(((ILinkmicInteractItem) it2.next()).getType(), source);
                    }
                }
                List<? extends C261320A5v> list4 = this.n;
                if (list4 != null && (listTake3 = CollectionsKt___CollectionsKt.take(list4, 3)) != null) {
                    Iterator it3 = listTake3.iterator();
                    while (it3.hasNext()) {
                        int i2 = ((C261320A5v) it3.next()).LIZ;
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        C295180Bar.LJJIIZI(C0BTH.LIZ(), linkedHashMap);
                        C295180Bar.LJJIII(Integer.valueOf(C0BTH.LIZ()), null, linkedHashMap);
                        C295180Bar.LJJIJL(linkedHashMap);
                        linkedHashMap.put("request_page", "Link_panel");
                        linkedHashMap.put("source", source);
                        linkedHashMap.put("room_mode", C295180Bar.LIZ(i2));
                        MiddlewareLiveLogger.inst().sendLog("livesdk_live_link_interact_playmode_panel_item_show", linkedHashMap, IRoom.class);
                    }
                }
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.op0);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2);
            }
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.wo7);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 != null) {
                UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3);
            }
            C292470BRq c292470BRq2 = this.f5889t;
            if (c292470BRq2 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("playModeListViewModel");
            } else {
                c292470BRq = c292470BRq2;
            }
            List<? extends C261320A5v> list5 = this.n;
            List<Integer> list6 = this.o;
            List<? extends ILinkmicInteractItem> list7 = this.p;
            List<Long> list8 = this.q;
            c292470BRq.getClass();
            if (list7 != null) {
                arrayList = new LinkedList();
                for (ILinkmicInteractItem iLinkmicInteractItem5 : list7) {
                    String title = iLinkmicInteractItem5.getTitle();
                    Intrinsics.checkNotNullExpressionValue(title, "getTitle(...)");
                    IImageModel icon = iLinkmicInteractItem5.getIcon();
                    Intrinsics.checkNotNullExpressionValue(icon, "getIcon(...)");
                    arrayList.add(new C292510BRu(title, icon, iLinkmicInteractItem5));
                }
            } else {
                arrayList = new ArrayList();
            }
            for (C292510BRu c292510BRu : arrayList) {
                if (list8 != null && list8.contains(Long.valueOf(c292510BRu.LJ.getType()))) {
                    z3 = true;
                } else {
                    z3 = false;
                }
                c292510BRu.LIZJ = z3;
            }
            if (list5 != null) {
                arrayList2 = new LinkedList();
                for (C261320A5v c261320A5v : list5) {
                    final String title2 = c261320A5v.LIZIZ;
                    Intrinsics.checkNotNullExpressionValue(title2, "title");
                    final IImageModel icon2 = c261320A5v.LIZLLL;
                    Intrinsics.checkNotNullExpressionValue(icon2, "icon");
                    final long j = c261320A5v.LIZ;
                    arrayList2.add(new C292520BRv(j, icon2, title2) { // from class: X.0BRz
                        {
                            Intrinsics.checkNotNullParameter(title2, "name");
                            Intrinsics.checkNotNullParameter(icon2, "icon");
                        }
                    });
                }
            } else {
                arrayList2 = new ArrayList();
            }
            for (C292520BRv c292520BRv : arrayList2) {
                if (list6 != null && list6.contains(Integer.valueOf((int) c292520BRv.LIZLLL))) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                c292520BRv.LIZJ = z2;
            }
            ArrayList arrayList3 = new ArrayList();
            arrayList3.addAll(arrayList);
            arrayList3.addAll(arrayList2);
            if (arrayList2.size() <= 3 && arrayList.size() <= 3) {
                c292470BRq.e.setValue(Boolean.FALSE);
            } else {
                c292470BRq.e.setValue(Boolean.TRUE);
            }
            c292470BRq.d.setValue(arrayList3);
            MutableLiveData<List<C292520BRv>> mutableLiveData = c292470BRq.c;
            List listTake6 = CollectionsKt___CollectionsKt.take(arrayList2, 3);
            if (listTake6 == null) {
                listTake6 = CollectionsKt__CollectionsKt.emptyList();
            }
            List listTake7 = CollectionsKt___CollectionsKt.take(arrayList, 3);
            if (listTake7 == null) {
                listTake7 = CollectionsKt__CollectionsKt.emptyList();
            }
            ArrayList arrayList4 = new ArrayList();
            arrayList4.addAll(listTake6);
            arrayList4.addAll(listTake7);
            mutableLiveData.setValue(CollectionsKt___CollectionsKt.toMutableList((Collection) CollectionsKt___CollectionsKt.take(arrayList4, 6)));
            return;
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.wo7);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4 != null) {
            UtilityKotlinExtentionsKt.LJIJI(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById4);
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.op0);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5 != null) {
            UtilityKotlinExtentionsKt.LJIL(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById5);
        }
        List<? extends ILinkmicInteractItem> list9 = this.p;
        if (list9 != null && (iLinkmicInteractItem3 = (ILinkmicInteractItem) CollectionsKt___CollectionsKt.getOrNull(list9, 0)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.pku).setVisibility(0);
            TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._2iv_res_0x7f0ab96f);
            String title3 = iLinkmicInteractItem3.getTitle();
            title3.toString();
            textView.setText(title3);
            IImageModel icon3 = iLinkmicInteractItem3.getIcon();
            if (icon3 != null) {
                ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.m7u), icon3, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.pku), new ACListenerS3S1200000_6(this, iLinkmicInteractItem3, source, 0));
            C295180Bar.LJIJJ(iLinkmicInteractItem3.getType(), source);
            C295180Bar.LJIILL(iLinkmicInteractItem3);
        }
        List<? extends ILinkmicInteractItem> list10 = this.p;
        if (list10 != null && (iLinkmicInteractItem2 = (ILinkmicInteractItem) CollectionsKt___CollectionsKt.getOrNull(list10, 1)) != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.pkv).setVisibility(0);
            TextView textView2 = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id._2iw_res_0x7f0ab970);
            String title4 = iLinkmicInteractItem2.getTitle();
            title4.toString();
            textView2.setText(title4);
            IImageModel icon4 = iLinkmicInteractItem2.getIcon();
            if (icon4 != null) {
                ImageUtil.LJ((ImageView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.m7v), icon4, 0);
            }
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.pkv), new ACListenerS3S1200000_6(this, iLinkmicInteractItem2, source, 1));
            C295180Bar.LJIJJ(iLinkmicInteractItem2.getType(), source);
            C295180Bar.LJIILL(iLinkmicInteractItem2);
        }
        List<? extends ILinkmicInteractItem> list11 = this.p;
        if (list11 != null && (listTake2 = CollectionsKt___CollectionsKt.take(list11, 2)) != null) {
            Iterator it4 = listTake2.iterator();
            while (it4.hasNext() && ((ILinkmicInteractItem) it4.next()).getType() != 2) {
            }
        }
        List<? extends ILinkmicInteractItem> list12 = this.p;
        if (list12 != null && (listTake = CollectionsKt___CollectionsKt.take(list12, 2)) != null) {
            Iterator it5 = listTake.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    break;
                }
                Object next2 = it5.next();
                if (((ILinkmicInteractItem) next2).getType() == 7) {
                    if (next2 != null) {
                        C295180Bar.LJJ(source);
                    }
                }
            }
        }
        List<? extends ILinkmicInteractItem> list13 = this.p;
        if (list13 == null || (size = list13.size()) <= 0) {
            return;
        }
        List<? extends ILinkmicInteractItem> list14 = this.p;
        if (list14 != null) {
            iLinkmicInteractItem = list14.get(0);
        } else {
            iLinkmicInteractItem = null;
        }
        if (HV(iLinkmicInteractItem)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.nbc).setVisibility(0);
        }
        if (size <= 1) {
            return;
        }
        List<? extends ILinkmicInteractItem> list15 = this.p;
        if (list15 != null) {
            iLinkmicInteractItem4 = list15.get(1);
        }
        if (!HV(iLinkmicInteractItem4)) {
            return;
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.nbd).setVisibility(0);
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0034  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0074  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void PV(int r10, int r11) {
        /*
            r9 = this;
            if (r10 != r11) goto L3
            return
        L3:
            java.text.SimpleDateFormat r0 = com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt.LIZ
            boolean r0 = X.C0Q6W.LLD()
            r8 = 9
            r4 = 10
            r6 = 5
            r3 = 1
            r2 = 0
            if (r0 != 0) goto L29
            r0 = 2131857530(0x7f11907a, float:1.9348822E38)
            if (r10 == r6) goto L23
            if (r10 == r8) goto L23
            if (r10 != r4) goto L29
            if (r11 == r6) goto L1f
            if (r11 != r8) goto L70
        L1f:
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return
        L23:
            if (r11 != r4) goto L29
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return
        L29:
            r5 = 2131860769(0x7f119d21, float:1.9355392E38)
            r1 = 2131857950(0x7f11921e, float:1.9349674E38)
            r7 = 2131857552(0x7f119090, float:1.9348867E38)
            if (r10 == r6) goto L74
            if (r10 != r8) goto L70
            if (r11 != r4) goto L69
            r8 = 2131857551(0x7f11908f, float:1.9348865E38)
        L3b:
            com.bytedance.android.livesdk.widget.LiveDialog$Builder r4 = new com.bytedance.android.livesdk.widget.LiveDialog$Builder
            android.content.Context r0 = r9.getContext()
            r4.<init>(r0, r2)
            X.0BfA r0 = r4.LIZ
            r0.LIZ = r6
            r4.LJI(r7)
            r4.LJFF(r8)
            X.0BS1 r0 = new android.content.DialogInterface.OnClickListener() { // from class: X.0BS1
                static {
                    /*
                        X.0BS1 r0 = new X.0BS1
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0BS1) X.0BS1.a X.0BS1
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BS1.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BS1.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        r1.dismiss()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BS1.onClick(android.content.DialogInterface, int):void");
                }
            }
            r4.LIZIZ(r3, r1, r0)
            Y.ACListenerS12S0102000_6 r1 = new Y.ACListenerS12S0102000_6
            r0 = 0
            r1.<init>(r9, r10, r11, r0)
            r4.LIZIZ(r2, r5, r1)
            X.0BfA r0 = r4.LIZ
            r0.LJIIJ = r2
            r4.LJII()
            X.0BUS r0 = r9.c
            r0.dismiss()
            return
        L69:
            r7 = 2131857547(0x7f11908b, float:1.9348857E38)
            r8 = 2131857546(0x7f11908a, float:1.9348855E38)
            goto L3b
        L70:
            r9.SV(r10, r11, r2)
            return
        L74:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            X.0Bx9 r0 = r0.guestBattleContext()
            if (r0 == 0) goto Lb9
            boolean r0 = r0.k3()
            if (r0 != r3) goto Lb9
            if (r11 == r4) goto L8d
            r7 = 2131857562(0x7f11909a, float:1.9348887E38)
        L8d:
            com.bytedance.android.livesdk.widget.LiveDialog$Builder r4 = new com.bytedance.android.livesdk.widget.LiveDialog$Builder
            android.content.Context r0 = r9.getContext()
            r4.<init>(r0, r2)
            X.0BfA r0 = r4.LIZ
            r0.LIZ = r6
            r4.LJI(r7)
            r0 = 2131859918(0x7f1199ce, float:1.9353666E38)
            r4.LJFF(r0)
            X.0BS2 r0 = new android.content.DialogInterface.OnClickListener() { // from class: X.0BS2
                static {
                    /*
                        X.0BS2 r0 = new X.0BS2
                        r0.<init>()
                        
                        // error: 0x0005: SPUT (r0 I:X.0BS2) X.0BS2.a X.0BS2
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BS2.<clinit>():void");
                }

                {
                    /*
                        r0 = this;
                        r0.<init>()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BS2.<init>():void");
                }

                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(android.content.DialogInterface r1, int r2) {
                    /*
                        r0 = this;
                        r1.dismiss()
                        return
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C0BS2.onClick(android.content.DialogInterface, int):void");
                }
            }
            r4.LIZIZ(r2, r1, r0)
            Y.ACListenerS12S0102000_6 r1 = new Y.ACListenerS12S0102000_6
            r0 = 1
            r1.<init>(r9, r10, r11, r0)
            r4.LIZIZ(r3, r5, r1)
            X.0BfA r0 = r4.LIZ
            r0.LJIIJ = r2
            r4.LJII()
            return
        Lb9:
            boolean r0 = com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt.LJJIII()
            if (r0 == 0) goto Lc6
            r0 = 2131865856(0x7f11b100, float:1.936571E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return
        Lc6:
            java.lang.Class<com.bytedance.android.live.liveinteract.api.IInteractService> r0 = com.bytedance.android.live.liveinteract.api.IInteractService.class
            com.bytedance.android.live.base.IService r0 = com.bytedance.android.live.utility.ServiceManager.LJIIJ(r0)
            com.bytedance.android.live.liveinteract.api.IInteractService r0 = (com.bytedance.android.live.liveinteract.api.IInteractService) r0
            X.0Bw2 r0 = r0.linkRoomFightService()
            if (r0 == 0) goto Le1
            boolean r0 = r0.LLLLIL()
            if (r0 != r3) goto Le1
            r0 = 2131861427(0x7f119fb3, float:1.9356727E38)
            com.bytedance.android.live.core.utils.ToastUtil.centerToast(r0)
            return
        Le1:
            r9.SV(r10, r11, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.liveinteract.linkpanel.fragment.AudioTalkSettingFragment.PV(int, int):void");
    }

    public final void TV(boolean z, boolean z2) throws JSONException {
        int i;
        long id;
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(EV(), R.id.zm2)).setEnabled(false);
        HashMap map = new HashMap();
        map.put(Scene.SCENE_SERVICE, 4);
        JSONArray jSONArray = new JSONArray();
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", 62);
        if (z) {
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
        this.f5888m.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS4S0120000_6(z, this, z2, 0), 96), new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(this, z2, 6), 96)));
    }

    public final void CV(String str, String str2, HashMap map) {
        map.put("live_type", "voice_live");
        map.put("anchor_id", getRoom().getOwnerUserIdString());
        map.put("room_id", getRoom().getIdStr());
        map.put("function_type", str);
        if (str2 != null) {
            map.put("selection", str2);
        }
    }

    public final void SV(int i, int i2, int i3) {
        C0C3E c0c3eLIZ;
        DataCenter dataCenter = this.l;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("data_voice_chat_room_close_page", "interact_panel");
        }
        if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getLinkPanelTransitService() != null && (c0c3eLIZ = C292570BSa.LIZ()) != null) {
            c0c3eLIZ.nh(i, i2, i3, "");
        }
        this.c.dismiss();
    }
}
