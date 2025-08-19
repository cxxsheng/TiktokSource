package com.bytedance.android.live.broadcast.widget;

import X.C04QU;
import X.C07RN;
import X.C07RX;
import X.C0PM4;
import X.C1441510nVS;
import X.C1441520nVT;
import X.C1443310nYM;
import X.C1443320nYN;
import X.C1454900nr3;
import X.C1566205xx;
import X.C1621630sBy;
import X.C1773706qK;
import X.C1800906ui;
import X.C18495076c;
import X.C1879307Ho;
import X.C1879407Hp;
import X.C1904007Rb;
import X.C1904207Rd;
import X.C2359291HGy;
import X.C2538209qL;
import X.C303170Bnk;
import X.C638160Otn;
import X.C849740XEz;
import X.C910530Zh2;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1440780nUH;
import X.InterfaceC1461790o2A;
import X.InterfaceC1488180oij;
import X.InterfaceC1702406ep;
import X.InterfaceC1950507dk;
import Y.AObjectS167S0100000_30;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import androidx.lifecycle.LifecycleOwner;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.IService;
import com.bytedance.android.live.broadcast.BroadcastService;
import com.bytedance.android.live.broadcast.api.model.IResolutionInfoService;
import com.bytedance.android.live.broadcast.api.model.PermissionResult;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.api.model.ScheduledSettingInfo;
import com.bytedance.android.live.broadcast.model.AudioInteractMode;
import com.bytedance.android.live.broadcast.preview.AnchorVideoResolutionImpl;
import com.bytedance.android.live.broadcast.preview.PreviewWidgetContext;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.setting.PreviewSettingItemProvider;
import com.bytedance.android.live.broadcast.viewmodel.PreviewAudioInteractModeViewModel;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.LiveDialogFragment;
import com.bytedance.android.livesdk.chatroom.ui.setting.ECReplaySettingItem;
import com.bytedance.android.livesdk.config.LIVE_KTV_LIVE_THEME_CONFIG;
import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenStyleHelper;
import com.bytedance.android.livesdk.log.ILiveLogger;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.widget.MaxHeightScrollView;
import com.bytedance.android.livesdkapi.announcement.IAnnouncementService;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.sdk.widgets.Widget;
import com.bytedance.ies.sdk.widgets.WidgetManager;
import com.ss.android.ugc.aweme.R;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes25.dex */
public final class PreLiveSettingDialog extends LiveDialogFragment implements InterfaceC1950507dk {
    public static final C1443320nYN Companion = new Object() { // from class: X.0nYN
    };
    public Map<Integer, View> _$_findViewCache = new LinkedHashMap();
    public final Lazy anchorShowEnterWidget$delegate;
    public final Lazy announcementWidgetCompat$delegate;
    public InterfaceC1440780nUH broadcastStartLiveVisibilityService;
    public final LiveSettingBetterCdnWidget chooseBetterCdnWidget;
    public final LiveSettingChoosePVCountWidget choosePVCountWidget;
    public final LiveSettingChooseVoiceThemeWidget chooseThemeWidget;
    public final PreviewSettingItemProvider itemsProvider;
    public C849740XEz listAdapter;
    public final LiveSettingRoomIntroduceMediaWidget liveInfoMediaWidget;
    public final LiveSettingRoomIntroduceWidget liveInfoWidget;
    public final PickResolutionWidget pickResolutionWidget;
    public MaxHeightScrollView preSettingScroll;
    public final PreviewWidgetContext previewWidgetContext;
    public final Lazy publicScreenSettingWidget$delegate;
    public RecyclerView rvSettingView;
    public final LiveSettingOGCActivityDeclareWidget settingOGCActivityDeclareWidget;
    public final Lazy startLiveViewModel$delegate;

    @Override // X.InterfaceC1950507dk
    public void jumpSubpage(int i) {
    }

    @Override // X.InterfaceC1950507dk
    public void dismissDialog() {
        dismissAllowingStateLoss();
    }

    public final InterfaceC1440780nUH getBroadcastStartLiveVisibilityService() {
        return this.broadcastStartLiveVisibilityService;
    }

    @Override // X.InterfaceC1950507dk
    public C849740XEz listAdapter() {
        return this.listAdapter;
    }

    public void _$_clearFindViewByIdCache() {
        this._$_findViewCache.clear();
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        _$_clearFindViewByIdCache();
    }

    @Override // com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onStart() {
        super.onStart();
        initSlideProcessor();
    }

    private final LiveSettingAnchorShowWidget getAnchorShowEnterWidget() {
        return (LiveSettingAnchorShowWidget) this.anchorShowEnterWidget$delegate.getValue();
    }

    private final C1443310nYM getAnnouncementWidgetCompat() {
        return (C1443310nYM) this.announcementWidgetCompat$delegate.getValue();
    }

    private final PublicScreenSettingWidget getPublicScreenSettingWidget() {
        return (PublicScreenSettingWidget) this.publicScreenSettingWidget$delegate.getValue();
    }

    private final StartLiveViewModel getStartLiveViewModel() {
        return (StartLiveViewModel) this.startLiveViewModel$delegate.getValue();
    }

    private final void initSlideProcessor() {
        setBottomSheetSlideProcessor(new InterfaceC1461790o2A() { // from class: X.0nYK
            @Override // X.InterfaceC1461790o2A
            public final /* synthetic */ boolean LIZ(int i) {
                return true;
            }

            @Override // X.InterfaceC1461790o2A
            public final boolean LIZIZ() {
                MaxHeightScrollView maxHeightScrollView = this.LIZ.preSettingScroll;
                if (maxHeightScrollView == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("preSettingScroll");
                    maxHeightScrollView = null;
                }
                if (GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getScrollY(maxHeightScrollView) > 0) {
                    return true;
                }
                return false;
            }
        });
    }

    private final boolean isMediaLiveMode() {
        LiveMode value;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        PreviewWidgetContext previewWidgetContext = this.previewWidgetContext;
        if (previewWidgetContext != null && (interfaceC1162204ZtGl1 = previewWidgetContext.gl1()) != null) {
            value = interfaceC1162204ZtGl1.getValue();
        } else {
            value = null;
        }
        if (value == LiveMode.MEDIA) {
            return true;
        }
        return false;
    }

    private final void showInfoTitle() {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ue5);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJIL(view_$_findCachedViewById);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ue5);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setFocusable(true);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.ue5);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setClickable(true);
        }
    }

    private final void setupSettingItemsView() {
        C849740XEz c849740XEz = new C849740XEz();
        c849740XEz.LLLLJI(C1879407Hp.class, new C1879307Ho(false));
        c849740XEz.LLLLJI(C1904207Rd.class, new C1904007Rb(false));
        c849740XEz.LLLLJI(C18495076c.class, new C07RN(false));
        c849740XEz.LLLLJI(ECReplaySettingItem.class, new C07RX(false));
        this.listAdapter = c849740XEz;
        PreviewSettingItemProvider previewSettingItemProvider = this.itemsProvider;
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        c849740XEz.a = previewSettingItemProvider.LIZJ(contextRequireContext);
        RecyclerView recyclerView = this.rvSettingView;
        Intrinsics.checkNotNull(recyclerView);
        recyclerView.setAdapter(c849740XEz);
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() throws NoSuchMethodException, SecurityException {
        Integer numLIZ;
        super.onResume();
        boolean z = true;
        if (!LivePluginProperties.LIVE_RECORD_SHOW.LIZ().booleanValue() && !LivePluginProperties.LIVE_GEN_PLAY_SHOW.LIZ().booleanValue() && !C1773706qK.LIZJ() && ((numLIZ = LivePluginProperties.LIVE_SETTING_GIFT_OPEN.LIZ()) == null || numLIZ.intValue() != 1)) {
            z = false;
        }
        showFunctionArea(z);
        if (!z) {
            return;
        }
        refreshSettingItems();
    }

    @Override // X.InterfaceC1950507dk
    public void refreshSettingItems() {
        RecyclerView recyclerView = this.rvSettingView;
        if (recyclerView != null && recyclerView.getVisibility() == 0) {
            if (this.listAdapter == null) {
                C849740XEz c849740XEz = new C849740XEz();
                c849740XEz.LLLLJI(C1879407Hp.class, new C1879307Ho(false));
                c849740XEz.LLLLJI(C1904207Rd.class, new C1904007Rb(false));
                c849740XEz.LLLLJI(C18495076c.class, new C07RN(false));
                c849740XEz.LLLLJI(ECReplaySettingItem.class, new C07RX(false));
                RecyclerView recyclerView2 = this.rvSettingView;
                Intrinsics.checkNotNull(recyclerView2);
                recyclerView2.setAdapter(c849740XEz);
                this.listAdapter = c849740XEz;
            }
            C849740XEz c849740XEz2 = this.listAdapter;
            if (c849740XEz2 == null) {
                return;
            }
            PreviewSettingItemProvider previewSettingItemProvider = this.itemsProvider;
            Context contextRequireContext = requireContext();
            Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
            c849740XEz2.setItems(previewSettingItemProvider.LIZJ(contextRequireContext));
            c849740XEz2.notifyDataSetChanged();
        }
    }

    public PreLiveSettingDialog() {
        setNoTitleAndCancelOutside(true);
        this.startLiveViewModel$delegate = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(187));
        PreviewWidgetContext.H.getClass();
        this.previewWidgetContext = C303170Bnk.LIZ();
        this.publicScreenSettingWidget$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 277));
        this.announcementWidgetCompat$delegate = LazyKt__LazyJVMKt.lazy(new ALambdaS861S0100000_30(this, 269));
        this.pickResolutionWidget = new PickResolutionWidget(new ALambdaS861S0100000_30(this, 275));
        this.liveInfoWidget = new LiveSettingRoomIntroduceWidget(new ALambdaS861S0100000_30(this, 274));
        this.liveInfoMediaWidget = new LiveSettingRoomIntroduceMediaWidget(new ALambdaS861S0100000_30(this, 273));
        this.choosePVCountWidget = new LiveSettingChoosePVCountWidget(new ALambdaS861S0100000_30(this, 271));
        this.chooseThemeWidget = new LiveSettingChooseVoiceThemeWidget(new ALambdaS861S0100000_30(this, 272));
        this.anchorShowEnterWidget$delegate = InfraKotlinExtsKt.mainThreadLazy(new ALambdaS861S0100000_30(this, 267));
        this.chooseBetterCdnWidget = new LiveSettingBetterCdnWidget(new ALambdaS861S0100000_30(this, 270));
        this.settingOGCActivityDeclareWidget = new LiveSettingOGCActivityDeclareWidget(new ALambdaS861S0100000_30(this, 278));
        this.itemsProvider = new PreviewSettingItemProvider(this, getStartLiveViewModel());
    }

    public final void setBroadcastStartLiveVisibilityService(InterfaceC1440780nUH interfaceC1440780nUH) {
        this.broadcastStartLiveVisibilityService = interfaceC1440780nUH;
    }

    private final void showFunctionArea(boolean z) {
        View view_$_findCachedViewById = _$_findCachedViewById(R.id.ue4);
        if (view_$_findCachedViewById != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(view_$_findCachedViewById, z);
        }
        View view_$_findCachedViewById2 = _$_findCachedViewById(R.id.ue4);
        if (view_$_findCachedViewById2 != null) {
            view_$_findCachedViewById2.setFocusable(true);
        }
        View view_$_findCachedViewById3 = _$_findCachedViewById(R.id.ue4);
        if (view_$_findCachedViewById3 != null) {
            view_$_findCachedViewById3.setClickable(true);
        }
        RecyclerView recyclerView = this.rvSettingView;
        if (recyclerView != null) {
            UtilityKotlinExtentionsKt.LJJIFFI(recyclerView, z);
        }
    }

    public View _$_findCachedViewById(int i) {
        if (this._$_findViewCache == null) {
            this._$_findViewCache = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this._$_findViewCache.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this._$_findViewCache.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        Window window;
        Dialog dialog = getDialog();
        super.onActivityCreated(bundle);
        if (dialog != null && (window = dialog.getWindow()) != null) {
            window.setGravity(80);
            window.setLayout(-1, C1621630sBy.LJIL() - C1621630sBy.LJJII());
            window.setBackgroundDrawable(new ColorDrawable(0));
        }
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setStyle(1, R.style.__res_0x7f120b79);
        BroadcastService.Companion.getClass();
        setBroadcastStartLiveVisibilityService(((C1454900nr3) BroadcastService.diComponent).LIZJ().LIZ.LJIILIIL.get());
        setShouldUseNewPanel(true);
    }

    private final void sendExplainReplaySwitch(boolean z) {
        String str;
        String str2;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("is_open", str);
        map.put("request_page", "live_start");
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().isEnableShowCommerceSale()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_ecom", str2);
        map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        map.put("live_status_type", "live_before");
        map.put("room_id", "");
        map.put("_param_live_platform", "live");
        iLiveLoggerLIZLLL.sendLog("livesdk_click_explain_replay_toggle_button", map, new Object[0]);
    }

    private final void sendReplaySwitch(boolean z) {
        String str;
        String str2;
        String str3;
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        if (z) {
            str = "open";
        } else {
            str = "close";
        }
        map.put("is_open", str);
        map.put("request_page", "live_start");
        if (((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUser().isEnableShowCommerceSale()) {
            str2 = ProfileManager.VERSION;
        } else {
            str2 = "0";
        }
        map.put("is_ecom", str2);
        map.put("anchor_id", ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr());
        map.put("live_status_type", "live_before");
        map.put("room_id", "");
        map.put("_param_live_platform", "live");
        if (z) {
            str3 = "on";
        } else {
            str3 = "off";
        }
        map.put("to_status", str3);
        iLiveLoggerLIZLLL.sendLog("livesdk_live_record_status", map, new Object[0]);
    }

    @Override // com.bytedance.android.livesdk.LiveDialogFragment, androidx.fragment.app.DialogFragment, android.content.DialogInterface.OnDismissListener
    public void onDismiss(DialogInterface dialog) {
        boolean z;
        Object obj;
        Object obj2;
        Object obj3;
        Object obj4;
        Object obj5;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        ILiveLogger iLiveLoggerLIZLLL = C2359291HGy.LIZLLL();
        HashMap map = new HashMap();
        String strLIZ = LivePluginProperties.LIVE_PREVIEW_MEDEA_INTRODUCTION.LIZ();
        if (strLIZ != null && !StringsKt__StringsKt.isBlank(strLIZ)) {
            z = false;
        } else {
            z = true;
        }
        String str = "0";
        if (z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("intro_status", obj);
        if (!LivePluginProperties.LIVE_GEN_PLAY_OPEN.LIZ().booleanValue()) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        map.put("replay_status", obj2);
        if (!LivePluginProperties.LIVE_PLAY_AUTO_PUBLISH.LIZ().booleanValue()) {
            obj3 = "0";
        } else {
            obj3 = ProfileManager.VERSION;
        }
        map.put("replay_publish", obj3);
        if (!LivePluginProperties.LIVE_SETTING_GIFT_OPEN_USE_DEFAULT.LIZ().booleanValue()) {
            obj4 = "0";
        } else {
            obj4 = ProfileManager.VERSION;
        }
        map.put("gift_status", obj4);
        if (!LivePluginProperties.LIVE_SETTING_COMMENT_OPEN.LIZ().booleanValue()) {
            obj5 = "0";
        } else {
            obj5 = ProfileManager.VERSION;
        }
        map.put("comment_status", obj5);
        if (LivePluginProperties.LIVE_SETTING_AUDIENCE_SHARE_OPEN.LIZ().booleanValue()) {
            str = ProfileManager.VERSION;
        }
        map.put("share_status", str);
        map.put("live_type", C1773706qK.LIZ(null));
        iLiveLoggerLIZLLL.sendLog("livesdk_anchor_liveplay_settingpage_leave", map, new Object[0]);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.livesdk.LiveDialogFragment, com.bytedance.android.livesdk.widget.LiveBottomSheetDialogFragment, androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        AnchorVideoResolutionImpl anchorVideoResolutionImpl;
        boolean z;
        boolean z2;
        LiveMode value;
        LiveMode value2;
        LiveMode value3;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl1;
        InterfaceC1162704Zy<Pair<Integer, Integer>> interfaceC1162704ZyRl1;
        Object obj;
        InterfaceC1702406ep<PreviewAudioInteractModeViewModel> interfaceC1702406epAl1;
        PreviewAudioInteractModeViewModel value4;
        PropertyOwner propertyOwner;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl12;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl13;
        InterfaceC1162704Zy<RoomCreateInfo> interfaceC1162704ZyKl1;
        RoomCreateInfo value5;
        C2538209qL c2538209qL;
        InterfaceC1162204Zt<PermissionResult> interfaceC1162204ZtOl1;
        PermissionResult value6;
        ScheduledSettingInfo scheduledSettingInfo;
        String str;
        InterfaceC1162204Zt<LiveMode> interfaceC1162204ZtGl14;
        LiveMode value7;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        WidgetManager widgetManager = WidgetManager.of(this, view);
        PreviewWidgetContext previewWidgetContext = this.previewWidgetContext;
        Pair<Integer, Integer> value8 = null;
        if (previewWidgetContext != null) {
            widgetManager.setWidgetConfigHandler(new C1441510nVS(previewWidgetContext, null));
        }
        this.rvSettingView = (RecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.wo4);
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.ue9);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.preSettingScroll = (MaxHeightScrollView) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        C1441520nVT.LIZIZ();
        if (!isMediaLiveMode()) {
            final C1443310nYM announcementWidgetCompat = getAnnouncementWidgetCompat();
            Intrinsics.checkNotNull(widgetManager);
            Context context = getContext();
            announcementWidgetCompat.getClass();
            Intrinsics.checkNotNullParameter(widgetManager, "widgetManager");
            IService iServiceLJIIJ = ServiceManager.LJIIJ(IAnnouncementService.class);
            Intrinsics.checkNotNullExpressionValue(iServiceLJIIJ, "requireService(...)");
            IAnnouncementService iAnnouncementService = (IAnnouncementService) iServiceLJIIJ;
            if (iAnnouncementService.enable()) {
                ALogger.d("announcement", "load announce entry form broadcast preview setting dialog");
                PreviewWidgetContext.H.getClass();
                PreviewWidgetContext previewWidgetContextLIZ = C303170Bnk.LIZ();
                String str2 = "";
                if (previewWidgetContextLIZ != null && (interfaceC1162204ZtGl14 = previewWidgetContextLIZ.gl1()) != null && (value7 = interfaceC1162204ZtGl14.getValue()) != null) {
                    int i = C04QU.LIZ[value7.ordinal()];
                    if (i != 1) {
                        if (i != 2) {
                            if (i != 3) {
                                if (i != 4) {
                                    str = "";
                                } else {
                                    str = "game";
                                }
                            } else {
                                str = "third_party";
                            }
                        } else {
                            str = "voice_live";
                        }
                    } else {
                        str = "video_live";
                    }
                } else {
                    str = null;
                }
                if (context != 0) {
                    InterfaceC1488180oij interfaceC1488180oij = new InterfaceC1488180oij() { // from class: X.0nYL
                        @Override // X.InterfaceC1488180oij
                        public final void close() {
                            announcementWidgetCompat.LIZ.invoke();
                        }
                    };
                    if (str != null) {
                        str2 = str;
                    }
                    Object objCreateAnnouncementEntryWidget = iAnnouncementService.createAnnouncementEntryWidget(context, false, "live_start", interfaceC1488180oij, str2, true, true);
                    if (objCreateAnnouncementEntryWidget instanceof Widget) {
                        widgetManager.load(R.id.jgq, (Widget) objCreateAnnouncementEntryWidget);
                    }
                }
            } else {
                PreviewWidgetContext.H.getClass();
                PreviewWidgetContext previewWidgetContextLIZ2 = C303170Bnk.LIZ();
                if (previewWidgetContextLIZ2 != null && (interfaceC1162204ZtOl1 = previewWidgetContextLIZ2.ol1()) != null && (value6 = interfaceC1162204ZtOl1.getValue()) != null && (scheduledSettingInfo = value6.broadcastConfig) != null) {
                    widgetManager.load(R.id.jgq, (Widget) announcementWidgetCompat.LIZJ.getValue());
                    announcementWidgetCompat.LIZ().i = scheduledSettingInfo;
                    announcementWidgetCompat.LIZ().j = "live_take";
                    if (context instanceof LifecycleOwner) {
                        LifecycleOwner lifecycleOwner = (LifecycleOwner) context;
                        announcementWidgetCompat.LIZ().d.observe(lifecycleOwner, new AObjectS167S0100000_30(announcementWidgetCompat, 33));
                        announcementWidgetCompat.LIZ().h.observe(lifecycleOwner, new AObjectS167S0100000_30(announcementWidgetCompat, 34));
                    }
                }
            }
        }
        boolean live_anchor_support_media = C0PM4.LIZ.getValue().getLive_anchor_support_media();
        Object objLIZIZ = C1566205xx.LIZ.LIZIZ(IResolutionInfoService.class);
        if (objLIZIZ instanceof AnchorVideoResolutionImpl) {
            anchorVideoResolutionImpl = (AnchorVideoResolutionImpl) objLIZIZ;
        } else {
            anchorVideoResolutionImpl = null;
        }
        if (anchorVideoResolutionImpl != null && anchorVideoResolutionImpl.enable() && (!isMediaLiveMode() || live_anchor_support_media)) {
            widgetManager.load(R.id.v5d, this.pickResolutionWidget);
            showInfoTitle();
        }
        int i2 = PublicScreenStyleHelper.LIZ;
        PreviewWidgetContext previewWidgetContext2 = this.previewWidgetContext;
        if (previewWidgetContext2 != null && (interfaceC1162704ZyKl1 = previewWidgetContext2.kl1()) != null && (value5 = interfaceC1162704ZyKl1.getValue()) != null && (c2538209qL = value5.S) != null && c2538209qL.a == 1) {
            z = true;
        } else {
            z = false;
        }
        boolean z3 = !z;
        PublicScreenStyleHelper.LJIILIIL = z3;
        if (PublicScreenStyleHelper.LJIILJJIL && !z3) {
            z2 = true;
        } else {
            z2 = false;
        }
        PublicScreenStyleHelper.LJIILJJIL = z2;
        PreviewWidgetContext previewWidgetContext3 = this.previewWidgetContext;
        if (previewWidgetContext3 != null && (interfaceC1162204ZtGl13 = previewWidgetContext3.gl1()) != null) {
            value = interfaceC1162204ZtGl13.getValue();
        } else {
            value = null;
        }
        if (PublicScreenStyleHelper.LIZ(true, value)) {
            widgetManager.load(R.id.u5d, getPublicScreenSettingWidget());
        }
        Integer numLIZ = LivePluginProperties.AUDIENCE_DISPLAY_TYPE.LIZ();
        if (numLIZ != null && (numLIZ.intValue() == 1 || numLIZ.intValue() == 2)) {
            ALogger.d("PreLiveSettingDialog", "enable to choose the way user count showing.");
            widgetManager.load(R.id.dj5, this.choosePVCountWidget);
        }
        if (isMediaLiveMode()) {
            widgetManager.load(R.id.wf__res_0x7f0a931b, this.liveInfoMediaWidget);
            showInfoTitle();
        } else {
            C1441520nVT.LIZIZ();
            widgetManager.load(R.id.wf__res_0x7f0a931b, this.liveInfoWidget);
            showInfoTitle();
            if (C1800906ui.LIZ.getValue().booleanValue()) {
                widgetManager.load(R.id.ang, getAnchorShowEnterWidget());
            }
        }
        PreviewWidgetContext previewWidgetContext4 = this.previewWidgetContext;
        if (previewWidgetContext4 != null && (interfaceC1162204ZtGl12 = previewWidgetContext4.gl1()) != null) {
            value2 = interfaceC1162204ZtGl12.getValue();
        } else {
            value2 = null;
        }
        if (value2 == LiveMode.AUDIO) {
            StartLiveViewModel startLiveViewModel = getStartLiveViewModel();
            if (startLiveViewModel != null && (interfaceC1702406epAl1 = startLiveViewModel.al1()) != null && (value4 = interfaceC1702406epAl1.getValue()) != null && (propertyOwner = value4.b) != null) {
                obj = propertyOwner.c;
            } else {
                obj = null;
            }
            if (obj == AudioInteractMode.KTV && !LIVE_KTV_LIVE_THEME_CONFIG.INSTANCE.getValue().LIZ()) {
                return;
            }
            widgetManager.load(R.id.wgz, this.chooseThemeWidget);
            showInfoTitle();
        }
        C1441520nVT.LIZIZ();
        StartLiveViewModel startLiveViewModel2 = getStartLiveViewModel();
        if (startLiveViewModel2 != null && (interfaceC1162704ZyRl1 = startLiveViewModel2.rl1()) != null) {
            value8 = interfaceC1162704ZyRl1.getValue();
        }
        if (!C638160Otn.LIZLLL(value8)) {
            PreviewWidgetContext previewWidgetContext5 = this.previewWidgetContext;
            if (previewWidgetContext5 == null || (interfaceC1162204ZtGl1 = previewWidgetContext5.gl1()) == null || (value3 = interfaceC1162204ZtGl1.getValue()) == null) {
                value3 = LiveMode.VIDEO;
            }
            if (C910530Zh2.LIZJ(value3)) {
                widgetManager.load(R.id.bwr, this.chooseBetterCdnWidget);
                showInfoTitle();
                C2359291HGy.LIZLLL().sendLog("live_take_nettest_button_show", C910530Zh2.LIZIZ(), new Object[0]);
            }
        }
        widgetManager.load(R.id.sh6, this.settingOGCActivityDeclareWidget);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d3a6a, viewGroup, false);
    }
}
