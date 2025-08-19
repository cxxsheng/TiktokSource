package com.bytedance.android.live.liveinteract.linkpanel.fragment;

import X.AbstractC19783912Ly;
import X.C05F3;
import X.C07Y1;
import X.C0B3Y;
import X.C0BP7;
import X.C0BSD;
import X.C0BSI;
import X.C0BSN;
import X.C0BSX;
import X.C0BUS;
import X.C0C58;
import X.C12M5;
import X.C1621630sBy;
import X.C1627510sLS;
import X.C1637570sbg;
import X.C309360Bxj;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702406ep;
import X.InterfaceC312270C5u;
import X.InterfaceC668390Q3m;
import Y.AConsumerS94S0100000_6;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.TextView;
import com.GlobalProxyLancet;
import com.bytedance.android.annie.api.AnnieHelper;
import com.bytedance.android.annie.api.monitor.CommonLifecycle;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.liveinteract.api.IInteractService;
import com.bytedance.android.live.liveinteract.linkpanel.util.LinkPanelUtilKt;
import com.bytedance.android.live.liveinteract.plantform.api.LinkApi;
import com.bytedance.android.live.liveinteract.plantform.api.LinkAudienceApi;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.model.IInteractListResponse;
import com.bytedance.android.livesdk.chatroom.model.ILinkmicInteractItem;
import com.bytedance.android.livesdk.config.LIVE_INTERACT_PLAYMODE_SELECT_PANEL_SCHEMA;
import com.bytedance.android.livesdk.config.LIVE_KTV_SETTING_PLAY_PANEL_ENABLE;
import com.bytedance.android.livesdk.config.link.VideoTalkIntegrationUtils;
import com.bytedance.android.livesdk.ktvapi.IKtvService;
import com.bytedance.android.livesdk.schema.interfaces.IBaseLiveActionHandler;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.compat.nullable.Observer;
import io.reactivex.Single;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS14S0000100_6;
import kotlin.jvm.internal.ALambdaS35S0100100_6;
import kotlin.jvm.internal.ALambdaS77S0110000_6;
import kotlin.jvm.internal.ALambdaS890S0100000_6;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes52.dex */
public class SettingLynxContainerFragment extends C0BSX implements Observer<KVData> {
    public static final C0BSI r = new C0BSI();
    public View f;
    public ViewGroup g;
    public IRoom h;
    public C1627510sLS j;

    /* renamed from: m, reason: collision with root package name */
    public boolean f5893m;
    public DataCenter n;
    public List<? extends ILinkmicInteractItem> q;
    public String k = "";
    public String l = "";
    public int o = -1;
    public final CompositeDisposable p = new CompositeDisposable();

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/SettingLynxContainerFragment";
    }

    @Override // X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "SettingLynxContainerFragment";
    }

    @Override // X.C0BW2
    public final String getTitle() {
        return "";
    }

    @Override // X.C0BW2
    public final float vV() {
        return 432.0f;
    }

    @Override // X.C0BW2
    public final ViewGroup zV() {
        return CV();
    }

    public final ViewGroup CV() {
        ViewGroup viewGroup = this.g;
        if (viewGroup != null) {
            return viewGroup;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mTopView");
        return null;
    }

    public final IRoom getRoom() {
        IRoom iRoom = this.h;
        if (iRoom != null) {
            return iRoom;
        }
        Intrinsics.throwUninitializedPropertyAccessException("room");
        return null;
    }

    public void FV() {
        ALogger.i("MultiLinkSettingPanelReuseManager", "releaseSettingPanelContainerCard call");
        InterfaceC668390Q3m interfaceC668390Q3m = C0BSN.LIZ;
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.FN();
        }
        InterfaceC668390Q3m interfaceC668390Q3m2 = C0BSN.LIZ;
        if (interfaceC668390Q3m2 != null) {
            interfaceC668390Q3m2.release();
        }
        C0BSN.LIZ = null;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onDestroy ");
        sb.append(hashCode());
        ALogger.i("SettingLynxContainerFragment", StringBuilderCache.release(sb));
        FV();
        this.p.dispose();
        DataCenter dataCenter = this.n;
        if (dataCenter != null) {
            dataCenter.removeObserver(this);
        }
        DataCenter dataCenter2 = this.n;
        if (dataCenter2 != null) {
            dataCenter2.lambda$put$1("data_multi_link_setting_dialog_show", Boolean.FALSE);
        }
        super.onDestroyView();
    }

    public final void GV() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Single<C12M5<IInteractListResponse>> singleInteractList = ((LinkAudienceApi) LiveClient.get().getService(LinkAudienceApi.class)).interactList(getRoom().getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.p.add(singleInteractList.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS35S0100100_6(jCurrentTimeMillis, this, 19), 97), new AConsumerS94S0100000_6((Function1) new ALambdaS14S0000100_6(jCurrentTimeMillis, 1), 97)));
    }

    public void EV() {
        boolean z;
        List<ILinkmicInteractItem> value;
        Boolean boolValueOf;
        List<ILinkmicInteractItem> value2;
        if (!LinkPanelUtilKt.LJIIJJI()) {
            if (!LinkPanelUtilKt.LJIILL(this.n) && VideoTalkIntegrationUtils.INSTANCE.isAnchorIntegrationBoth(getRoom())) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHb = C309360Bxj.LJIIJ().Hb();
                if (interfaceC1162204ZtHb != null && interfaceC1162204ZtHb.getValue().booleanValue()) {
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHb2 = C309360Bxj.LJIIJ().Hb();
                    if (interfaceC1162204ZtHb2 != null) {
                        interfaceC1162204ZtHb2.setValue(Boolean.FALSE);
                    }
                    GV();
                } else {
                    InterfaceC1162704Zy<List<ILinkmicInteractItem>> interfaceC1162704ZyLIZLLL = C309360Bxj.LJIIIIZZ(Long.valueOf(getRoom().getRoomId()), this.n).LIZLLL();
                    if (interfaceC1162704ZyLIZLLL != null && (value2 = interfaceC1162704ZyLIZLLL.getValue()) != null) {
                        this.q = value2;
                    }
                    GV();
                }
            }
        } else {
            if (LIVE_KTV_SETTING_PLAY_PANEL_ENABLE.INSTANCE.getValue().booleanValue() && ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 9) {
                z = true;
            } else {
                z = false;
            }
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 5 || ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 16 || z) {
                InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHb3 = C309360Bxj.LJIIJ().Hb();
                if (interfaceC1162204ZtHb3 != null && interfaceC1162204ZtHb3.getValue().booleanValue()) {
                    InterfaceC1162204Zt<Boolean> interfaceC1162204ZtHb4 = C309360Bxj.LJIIJ().Hb();
                    if (interfaceC1162204ZtHb4 != null) {
                        interfaceC1162204ZtHb4.setValue(Boolean.FALSE);
                    }
                    GV();
                } else {
                    InterfaceC1162704Zy<List<ILinkmicInteractItem>> interfaceC1162704ZyLJII = C309360Bxj.LJIIIIZZ(Long.valueOf(getRoom().getRoomId()), this.n).LJII();
                    if (interfaceC1162704ZyLJII != null && (value = interfaceC1162704ZyLJII.getValue()) != null) {
                        this.q = value;
                    }
                    GV();
                }
            }
        }
        System.currentTimeMillis();
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        C0BSN.LIZ(this.o, contextRequireContext);
        View view = this.f;
        if (view == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mRoot");
            view = null;
        }
        ViewGroup parentView = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xyi);
        Intrinsics.checkNotNullParameter(parentView, "parentView");
        ALogger.i("MultiLinkSettingPanelReuseManager", "addCardToParent call");
        InterfaceC668390Q3m interfaceC668390Q3m = C0BSN.LIZ;
        if (interfaceC668390Q3m != null) {
            interfaceC668390Q3m.YN(System.currentTimeMillis());
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
            linkedHashMap2.put("support_camera", Boolean.valueOf(C0C58.LJIIL().LJJIIZ));
            IKtvService iKtvService = (IKtvService) ServiceManager.getService(IKtvService.class);
            if (iKtvService != null) {
                boolValueOf = Boolean.valueOf(iKtvService.isAudienceSingEnableSwitchOn());
            } else {
                boolValueOf = null;
            }
            linkedHashMap2.put("is_audience_enable_sing", boolValueOf);
            linkedHashMap2.put("function_type", ((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentFunctionType());
            linkedHashMap2.put("is_dynamic_from_audience", Boolean.valueOf(((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()));
            linkedHashMap2.put("request_page", C0BSN.LIZIZ);
            linkedHashMap.put("panel_config", linkedHashMap2);
            interfaceC668390Q3m.yp0(linkedHashMap, null);
            View hybridView = interfaceC668390Q3m.getHybridView();
            if (hybridView != null) {
                interfaceC668390Q3m.FN();
                FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                layoutParams.gravity = 17;
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(hybridView, layoutParams);
                parentView.addView(hybridView);
            }
        }
    }

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        Boolean bool;
        long id;
        Pair pair;
        String str;
        int i;
        String str2;
        KVData kVData = (KVData) obj;
        if (kVData != null) {
            if (TextUtils.equals(kVData.getKey(), "linkmic_panel_dismiss")) {
                C0BUS c0bus = this.c;
                if (c0bus != null) {
                    c0bus.dismiss();
                    return;
                }
                return;
            }
            if (TextUtils.equals(kVData.getKey(), "linkmic_panel_open_play_mode_panel")) {
                if ((LinkPanelUtilKt.LJIIJJI() && C309360Bxj.LIZLLL() && !C309360Bxj.LJ()) || (!LinkPanelUtilKt.LJIIJJI() && (C309360Bxj.LIZLLL() || LinkPanelUtilKt.LJIILJJIL(this.n)))) {
                    LIVE_INTERACT_PLAYMODE_SELECT_PANEL_SCHEMA live_interact_playmode_select_panel_schema = LIVE_INTERACT_PLAYMODE_SELECT_PANEL_SCHEMA.INSTANCE;
                    C07Y1 c07y1 = new C07Y1(live_interact_playmode_select_panel_schema.getValue().getLynxUrl());
                    c07y1.LIZIZ("request_page", "link_setting_panel");
                    if (getRoom().isLiveTypeAudio()) {
                        str2 = ProfileManager.VERSION;
                    } else {
                        str2 = "0";
                    }
                    c07y1.LIZIZ("show_room_item", str2);
                    String string = Uri.parse(live_interact_playmode_select_panel_schema.getValue().getLynxScheme()).buildUpon().appendQueryParameter("url", c07y1.toString()).build().toString();
                    Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                    ((IBaseLiveActionHandler) ServiceManager.LJIIJ(IBaseLiveActionHandler.class)).handle(getContext(), string);
                    return;
                }
                DataCenter dataCenter = this.n;
                if (dataCenter == null) {
                    return;
                }
                C0BUS mDialog = this.c;
                Intrinsics.checkNotNullExpressionValue(mDialog, "mDialog");
                IRoom room = getRoom();
                List<? extends ILinkmicInteractItem> list = this.q;
                if (!LinkPanelUtilKt.LJIIJJI()) {
                    i = 1;
                } else {
                    i = 2;
                }
                mDialog.goToFragment(C0B3Y.LIZ(mDialog, room, dataCenter, list, null, i, true));
                return;
            }
            final int i2 = 0;
            if (TextUtils.equals(kVData.getKey(), "linkmic_panel_sub_panel_push")) {
                DataCenter dataCenter2 = this.n;
                String str3 = "";
                String str4 = null;
                if (dataCenter2 != null) {
                    pair = (Pair) dataCenter2.get("linkmic_panel_sub_panel_push", (String) new Pair("", ""));
                } else {
                    pair = null;
                }
                C0BUS c0bus2 = this.c;
                if (c0bus2 == null) {
                    return;
                }
                DataCenter dataCenter3 = this.n;
                IRoom room2 = getRoom();
                C1627510sLS c1627510sLS = this.j;
                if (pair != null) {
                    str = (String) pair.getFirst();
                    str4 = (String) pair.getSecond();
                } else {
                    str = null;
                }
                int i3 = this.o;
                Intrinsics.checkNotNullParameter(room2, "room");
                SettingLynxContainerFragment settingLynxContainerFragment = new SettingLynxContainerFragment(i2) { // from class: X.0BSK

                    /* renamed from: t, reason: collision with root package name */
                    public static final /* synthetic */ int f1393t = 0;
                    public InterfaceC668390Q3m s;

                    @Override // com.bytedance.android.live.liveinteract.linkpanel.fragment.SettingLynxContainerFragment, X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneFullName() {
                        return "com/bytedance/android/live/liveinteract/linkpanel/fragment/SettingLynxContainerSubFragment";
                    }

                    @Override // com.bytedance.android.live.liveinteract.linkpanel.fragment.SettingLynxContainerFragment, X.C0BW2, X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
                    public final String getSceneSimpleName() {
                        return "SettingLynxContainerSubFragment";
                    }

                    @Override // com.bytedance.android.live.liveinteract.linkpanel.fragment.SettingLynxContainerFragment
                    public final void FV() {
                        ALogger.e("SettingLynxContainerSubFragment", "onReleaseFragmentRes call");
                        InterfaceC668390Q3m interfaceC668390Q3m = this.s;
                        if (interfaceC668390Q3m != null) {
                            interfaceC668390Q3m.FN();
                        }
                        InterfaceC668390Q3m interfaceC668390Q3m2 = this.s;
                        if (interfaceC668390Q3m2 != null) {
                            interfaceC668390Q3m2.release();
                        }
                        this.s = null;
                    }

                    @Override // com.bytedance.android.live.liveinteract.linkpanel.fragment.SettingLynxContainerFragment
                    public final void EV() {
                        C1486630ogE c1486630ogEV6;
                        InterfaceC314510CEk interfaceC314510CEkDynamicService;
                        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(this.l)) {
                            Uri uriCreateLynxSchemeByUrl = AnnieHelper.createLynxSchemeByUrl(this.l);
                            IInteractService iInteractService = (IInteractService) ServiceManager.getService(IInteractService.class);
                            View view = null;
                            if (iInteractService != null && (interfaceC314510CEkDynamicService = iInteractService.dynamicService()) != null) {
                                Context contextRequireContext = requireContext();
                                Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
                                c1486630ogEV6 = interfaceC314510CEkDynamicService.v6(contextRequireContext, uriCreateLynxSchemeByUrl, new CommonLifecycle() { // from class: X.0BSL
                                    @Override // com.bytedance.android.annie.api.monitor.CommonLifecycle, X.InterfaceC1538840q2R
                                    public final void onLoadSuccess(View view2) {
                                        super.onLoadSuccess(view2);
                                    }
                                }, System.currentTimeMillis(), null);
                            } else {
                                c1486630ogEV6 = null;
                            }
                            this.s = c1486630ogEV6;
                            if (c1486630ogEV6 != null) {
                                c1486630ogEV6.yp0(null, null);
                                AnnieXLynxView annieXLynxView = c1486630ogEV6.a;
                                if (annieXLynxView != null) {
                                    FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
                                    layoutParams.gravity = 17;
                                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(annieXLynxView, layoutParams);
                                    View view2 = this.f;
                                    if (view2 != null) {
                                        view = view2;
                                    } else {
                                        Intrinsics.throwUninitializedPropertyAccessException("mRoot");
                                    }
                                    ((ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.xyi)).addView(annieXLynxView);
                                    return;
                                }
                                return;
                            }
                            return;
                        }
                        ALogger.e("SettingLynxContainerSubFragment", "sub handleFragmentLynx urlFromInit is empty");
                    }
                };
                settingLynxContainerFragment.n = dataCenter3;
                settingLynxContainerFragment.c = c0bus2;
                settingLynxContainerFragment.h = room2;
                settingLynxContainerFragment.j = c1627510sLS;
                settingLynxContainerFragment.o = i3;
                settingLynxContainerFragment.f5893m = true;
                if (str4 == null) {
                    str4 = "";
                }
                settingLynxContainerFragment.k = str4;
                if (str != null) {
                    str3 = str;
                }
                settingLynxContainerFragment.l = str3;
                c0bus2.goToFragment(settingLynxContainerFragment);
                return;
            }
            if (TextUtils.equals(kVData.getKey(), "linkmic_panel_sub_panel_pop")) {
                C0BUS c0bus3 = this.c;
                if (c0bus3 == null) {
                    return;
                }
                c0bus3.popTopFragment();
                return;
            }
            if (!TextUtils.equals(kVData.getKey(), "cmd_finish_video_talk_room_result")) {
                return;
            }
            DataCenter dataCenter4 = this.n;
            if (dataCenter4 != null && (bool = (Boolean) dataCenter4.get("cmd_finish_video_talk_room_result", (String) Boolean.FALSE)) != null && bool.booleanValue()) {
                HashMap map = new HashMap();
                map.put(Scene.SCENE_SERVICE, 4);
                JSONArray jSONArray = new JSONArray();
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("key", 62);
                jSONObject.put("value", 2);
                jSONArray.put(jSONObject);
                map.put("incremental_update", jSONArray);
                LinkApi linkApi = (LinkApi) LiveClient.get().getService(LinkApi.class);
                IRoom room3 = getRoom();
                if (room3 != null) {
                    id = room3.getId();
                } else {
                    id = 0;
                }
                Single<AbstractC19783912Ly> singleUpdateSetting = linkApi.updateSetting(id, map);
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                this.p.add(singleUpdateSetting.compose(new C945080aal()).subscribe(new AConsumerS94S0100000_6((Function1) new ALambdaS77S0110000_6(false, this, 7), 97), new AConsumerS94S0100000_6((Function1) new ALambdaS890S0100000_6(this, 191), 97)));
                return;
            }
            ToastUtil.centerToast(C1621630sBy.LJJIII(R.string.__res_0x7f119465));
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        DataCenter dataCenter;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        DataCenter dataCenter2 = this.n;
        if (dataCenter2 != null) {
            dataCenter2.observe("linkmic_panel_dismiss", this);
        }
        DataCenter dataCenter3 = this.n;
        if (dataCenter3 != null) {
            dataCenter3.observe("linkmic_panel_open_play_mode_panel", this);
        }
        DataCenter dataCenter4 = this.n;
        if (dataCenter4 != null) {
            dataCenter4.observe("linkmic_panel_sub_panel_push", this);
        }
        DataCenter dataCenter5 = this.n;
        if (dataCenter5 != null) {
            dataCenter5.observe("linkmic_panel_sub_panel_pop", this);
        }
        if (StringsKt__StringsKt.isBlank(this.l) && (dataCenter = this.n) != null) {
            dataCenter.observe("cmd_finish_video_talk_room_result", this);
        }
        DataCenter dataCenter6 = this.n;
        if (dataCenter6 != null) {
            dataCenter6.lambda$put$1("data_multi_link_setting_dialog_show", Boolean.TRUE);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) throws Throwable {
        String strLJJIII;
        InterfaceC312270C5u value;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onCreateView ");
        sb.append(hashCode());
        ALogger.i("SettingLynxContainerFragment", StringBuilderCache.release(sb));
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a23, viewGroup, false);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
        this.f = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.__res_0x7f0d3a35, (ViewGroup) null);
        Intrinsics.checkNotNull(viewInflate, "null cannot be cast to non-null type android.view.ViewGroup");
        ViewGroup viewGroup2 = (ViewGroup) viewInflate;
        Intrinsics.checkNotNullParameter(viewGroup2, "<set-?>");
        this.g = viewGroup2;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.aor), C05F3.LIZ(500L, new ALambdaS890S0100000_6(this, 192)));
        if (this.f5893m) {
            UtilityKotlinExtentionsKt.LJIL(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.aor));
        } else {
            UtilityKotlinExtentionsKt.LJIJI(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.aor));
        }
        if (IsNotNullOrEmptyKt.isNotNullOrEmpty(this.k)) {
            ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.vz6)).setText(this.k);
        } else if (!LinkPanelUtilKt.LJIIJJI()) {
            if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience() || C0BP7.LIZ.getValue().getEnable()) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.vz6)).setText(R.string.__res_0x7f11a502);
            } else {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.vz6)).setText(R.string.__res_0x7f119cfe);
            }
        } else {
            InterfaceC1702406ep<InterfaceC312270C5u> interfaceC1702406epLJJ = C309360Bxj.LJII(this.j).LJJ();
            if (interfaceC1702406epLJJ != null && (value = interfaceC1702406epLJJ.getValue()) != null && C0BSD.LIZ(value)) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.vz6)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119af1));
            } else if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).getCurrentScene() == 10) {
                ((TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.vz6)).setText(C1621630sBy.LJJIII(R.string.__res_0x7f119cbd));
            } else {
                TextView textView = (TextView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(CV(), R.id.vz6);
                if (((IInteractService) ServiceManager.LJIIJ(IInteractService.class)).dynamicFromAudience()) {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f11a502);
                } else {
                    strLJJIII = C1621630sBy.LJJIII(R.string.__res_0x7f119af6);
                }
                textView.setText(strLJJIII);
            }
        }
        EV();
        View view = this.f;
        if (view != null) {
            return view;
        }
        Intrinsics.throwUninitializedPropertyAccessException("mRoot");
        return null;
    }
}
