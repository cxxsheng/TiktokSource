package X;

import Y.AConsumerS5S0010000_6;
import Y.AConsumerS94S0100000_6;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CompoundButton;
import android.widget.Switch;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.setting.LiveInfraPluginProperties;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.uikit.base.LiveFlavorUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.config.VideoTalkRoomLinkTypeUtils;
import com.bytedance.android.livesdk.config.link.VideoCameraABUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0B1Q, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B1Q extends C0BSY {
    public static final /* synthetic */ int l = 0;
    public View f;
    public ViewGroup g;
    public IRoom h;
    public final Map<String, Boolean> j = new LinkedHashMap();
    public final CompositeDisposable k = new CompositeDisposable();

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/VideoTalkAVPermissionFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "VideoTalkAVPermissionFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    public final View CV() {
        View view = this.f;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoot");
        return null;
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        ViewGroup viewGroup = this.g;
        if (viewGroup == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            return null;
        }
        return viewGroup;
    }

    public final void EV() {
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.kax);
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
            viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(0);
        }
        Switch r2 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zo7);
        if (r2 != null) {
            Boolean boolLIZ = C0C07.LLF.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            r2.setChecked(boolLIZ.booleanValue());
        }
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zo7), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1M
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
                LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                IRoom iRoom = this.a.h;
                if (iRoom == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                    iRoom = null;
                }
                Single<AbstractC19783912Ly> singleUpdateSetting = linkApi.updateSetting(iRoom.getId(), map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.a.k.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS5S0010000_6(z, 7), new AConsumerS94S0100000_6(this.a, 101)));
            }
        });
    }

    @Override // androidx.fragment.app.Fragment
    public final void onDetach() {
        String str;
        super.onDetach();
        for (Map.Entry entry : ((LinkedHashMap) this.j).entrySet()) {
            Object key = entry.getKey();
            PluginProperty<Boolean> pluginProperty = C0C07.LLF;
            if (Intrinsics.areEqual(key, pluginProperty.getName()) && !Intrinsics.areEqual(entry.getValue(), pluginProperty.LIZ())) {
                String strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119cf5);
                Intrinsics.checkNotNullExpressionValue(strLJJIII, "getString(...)");
                if (pluginProperty.LIZ().booleanValue()) {
                    str = "on";
                } else {
                    str = "off";
                }
                C295180Bar.LJIILIIL(strLJJIII, str);
            } else {
                ALogger.i("VideoAudioPermissionSwitchDialog", "no setting change");
            }
        }
        ((LinkedHashMap) this.j).clear();
        this.k.dispose();
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        boolean z;
        IKtvService iKtvService;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3ac3, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        IRoom iRoom = null;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a35, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.g = viewGroup2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup2, R.id.aor), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 198)));
        ViewGroup viewGroup3 = this.g;
        if (viewGroup3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mTopView");
            viewGroup3 = null;
        }
        ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewGroup3, R.id.vz6)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119cf0));
        if (((Boolean) C0Q6W.LJLILLLLZI.getValue(null, C0Q6W.LIZ[78])).booleanValue()) {
            IKtvService iKtvService2 = (IKtvService) ServiceManager.getService(IKtvService.class);
            if ((iKtvService2 != null && iKtvService2.currentIsMultipleKtvMode()) || ((iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class)) != null && iKtvService.currentIsAudienceSingEnable())) {
                IRoom iRoom2 = this.h;
                if (iRoom2 != null) {
                    iRoom = iRoom2;
                } else {
                    Intrinsics.throwUninitializedPropertyAccessException("room");
                }
                if (C0BTO.LIZIZ(iRoom)) {
                    EV();
                } else {
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.kax);
                    if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById != null) {
                        viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById.setVisibility(8);
                    }
                }
            } else {
                EV();
            }
        } else {
            View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.kax);
            if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 != null) {
                viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2.setVisibility(8);
            }
        }
        if (VideoCameraABUtils.isSupportCamera(true, C0C58.LJIIL().LJJIIZ)) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.c00).setVisibility(0);
            Switch r6 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn4);
            Boolean boolLIZ = LiveInfraPluginProperties.LINK_MIC_SUPPORT_CAMERA.LIZ();
            Intrinsics.checkNotNullExpressionValue(boolLIZ, "getValue(...)");
            r6.setChecked(boolLIZ.booleanValue());
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn4), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1T
                @Override // android.widget.CompoundButton.OnCheckedChangeListener
                public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) throws JSONException {
                    String str;
                    C0CCE value;
                    C0C5M c0c5mLJJIII;
                    List<Integer> list;
                    C0CCE value2;
                    C0C5M c0c5mLJJIII2;
                    HashMap map = new HashMap();
                    map.put("live_type", "video_live");
                    InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ = C309360Bxj.LJFF().LLIIZ();
                    if (interfaceC1702406epLLIIZ != null && (value2 = interfaceC1702406epLLIIZ.getValue()) != null && (c0c5mLJJIII2 = value2.LJJIII()) != null) {
                        C290450BJw.LIZIZ(map, c0c5mLJJIII2.LIZ);
                    }
                    InterfaceC1702406ep<C0CCE> interfaceC1702406epLLIIZ2 = C309360Bxj.LJFF().LLIIZ();
                    IRoom iRoom3 = null;
                    int i = 1;
                    if (interfaceC1702406epLLIIZ2 != null && (value = interfaceC1702406epLLIIZ2.getValue()) != null && (c0c5mLJJIII = value.LJJIII()) != null && (list = c0c5mLJJIII.LIZIZ) != null && list.contains(1)) {
                        map.put("play_type", "video_friend");
                    }
                    if (z2) {
                        str = "on";
                    } else {
                        str = "off";
                    }
                    map.put("button_type", str);
                    MiddlewareLiveLogger.inst().sendLog("livesdk_anchor_audience_connection_camera_permit_click", map, IRoom.class);
                    if (!z2) {
                        ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.CV(), R.id.zn6)).setChecked(false);
                    }
                    HashMap map2 = new HashMap();
                    map2.put(Scene.SCENE_SERVICE, 4);
                    JSONArray jSONArray = new JSONArray();
                    JSONObject jSONObject = new JSONObject();
                    jSONObject.put("key", 33);
                    if (!z2) {
                        i = 2;
                    }
                    jSONObject.put("value", i);
                    jSONArray.put(jSONObject);
                    map2.put("incremental_update", jSONArray);
                    LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                    IRoom iRoom4 = this.a.h;
                    if (iRoom4 != null) {
                        iRoom3 = iRoom4;
                    } else {
                        Intrinsics.throwUninitializedPropertyAccessException("room");
                    }
                    Single<AbstractC19783912Ly> singleUpdateSetting = linkApi.updateSetting(iRoom3.getId(), map2);
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    this.a.k.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS5S0010000_6(z2, 8), new AConsumerS94S0100000_6(this.a, 102)));
                }
            });
            final int iLIZJ = LinkPanelUtilKt.LIZJ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.ftu).setVisibility(8);
            if (!LiveFlavorUtils.isDouyin && !LiveFlavorUtils.isDylite) {
                z = false;
            } else {
                z = true;
            }
            if (VideoTalkRoomLinkTypeUtils.checkAll(iLIZJ, z)) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.ftu).setVisibility(0);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn6).setClickable(false);
                Switch r3 = (Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn6);
                Boolean boolLIZ2 = LiveInfraPluginProperties.LIVE_BIG_PARTY_AUDIENCE_DEFAULT_OPEN_VIDEO.LIZ();
                Intrinsics.checkNotNullExpressionValue(boolLIZ2, "getValue(...)");
                r3.setChecked(boolLIZ2.booleanValue());
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn7), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 197)));
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnCheckedChangeListener((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn6), new CompoundButton.OnCheckedChangeListener() { // from class: X.0B1N
                    @Override // android.widget.CompoundButton.OnCheckedChangeListener
                    public final void onCheckedChanged(CompoundButton compoundButton, boolean z2) throws JSONException {
                        int i;
                        HashMap map = new HashMap();
                        map.put(Scene.SCENE_SERVICE, 4);
                        JSONArray jSONArray = new JSONArray();
                        JSONObject jSONObject = new JSONObject();
                        jSONObject.put("key", 52);
                        if (z2) {
                            i = 1;
                        } else {
                            i = 2;
                        }
                        jSONObject.put("value", i);
                        jSONArray.put(jSONObject);
                        map.put("incremental_update", jSONArray);
                        LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                        IRoom iRoom3 = this.a.h;
                        if (iRoom3 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("room");
                            iRoom3 = null;
                        }
                        Single<AbstractC19783912Ly> singleUpdateSetting = linkApi.updateSetting(iRoom3.getId(), map);
                        C1637570sbg c1637570sbg = RxUtil.LIZ;
                        this.a.k.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS5S0010000_6(z2, 9), new AConsumerS94S0100000_6(this.a, 103)));
                        HashMap map2 = new HashMap();
                        map2.put("button_type", String.valueOf(((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(this.a.CV(), R.id.zn6)).isChecked()));
                        C295180Bar.LJJIIZI(iLIZJ, map2);
                        C290450BJw.LIZIZ(map2, iLIZJ);
                        MiddlewareLiveLogger.inst().sendLog("livesdk_guest_auto_video_button_click", map2, IRoom.class);
                    }
                });
                if (!((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn4)).isChecked()) {
                    ((Switch) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn6)).setChecked(false);
                }
                HashMap map = new HashMap();
                map.put("button_type", String.valueOf(((CompoundButton) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.zn6)).isChecked()));
                C295180Bar.LJJIIZI(iLIZJ, map);
                C290450BJw.LIZIZ(map, iLIZJ);
                MiddlewareLiveLogger.inst().sendLog("livesdk_guest_auto_video_button_show", map, IRoom.class);
            }
        } else {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.c00).setVisibility(8);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.ftu).setVisibility(8);
        }
        Map<String, Boolean> map2 = this.j;
        PluginProperty<Boolean> pluginProperty = C0C07.LLF;
        map2.put(pluginProperty.getName(), pluginProperty.LIZ());
        return CV();
    }
}
