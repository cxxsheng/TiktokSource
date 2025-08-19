package X;

import Y.AConsumerS102S0100000_15;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.live.base.model.user.IUser;
import com.bytedance.android.live.broadcast.api.model.PreviewSourceParam;
import com.bytedance.android.live.broadcast.monitor.LiveBroadcastBaseMonitor;
import com.bytedance.android.live.broadcast.preview.StartLiveViewModel;
import com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget;
import com.bytedance.android.live.broadcast.preview.base.IPreviewWidget;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livehostapi.business.depend.hashtag.LiveCircleHashTag;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.android.livesdkapi.util.InfraKotlinExtsKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.experiment.LiveAudienceAvatarConfig;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import kotlin.Lazy;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nap, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1444840nap extends AbsPreviewWidget {
    public C1444870nas r;

    /* renamed from: t, reason: collision with root package name */
    public AConsumerS102S0100000_15 f3335t;
    public final String p = "PreviewCoreTeaEventTrackWidget";
    public boolean q = true;
    public final Lazy s = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS328S0000000_30.get$arr$(155));
    public final Lazy u = InfraKotlinExtsKt.mainThreadLazy(AFLambdaS312S0000000_15.get$arr$(20));

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.livesdk.preview.merge.AbsMergeWidget, X.AbstractC925760a5b, com.bytedance.ies.sdk.widgets.Widget, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final String LLIZ() {
        return this.p;
    }

    public final StartLiveViewModel zh() {
        return (StartLiveViewModel) this.s.getValue();
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void LLJ() {
        if (this.q) {
            this.q = false;
        } else {
            Bh(Jg().gl1().getValue());
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onCreate() {
        C0QJJ initData;
        super.onCreate();
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        C1444870nas c1444870nas = null;
        if (interfaceC1445080nbD != null) {
            initData = interfaceC1445080nbD.getInitData();
        } else {
            initData = null;
        }
        if (initData instanceof C1444870nas) {
            c1444870nas = (C1444870nas) initData;
        }
        this.r = c1444870nas;
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onResume() {
        super.onResume();
        LivePluginProperties.CURRENT_PREVIEW_START_TIME.LIZJ(Long.valueOf(SystemClock.elapsedRealtime()));
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget, com.bytedance.android.live.broadcast.preview.base.IPreviewWidget
    public final void LLJI() {
        String str;
        PluginProperty<Long> pluginProperty = LivePluginProperties.CURRENT_PREVIEW_START_TIME;
        pluginProperty.getClass();
        if (((Number) C289870BHq.LIZIZ(pluginProperty)).longValue() > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            pluginProperty.getClass();
            Object objLIZIZ = C289870BHq.LIZIZ(pluginProperty);
            Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getCommonValue(...)");
            long jLongValue = (jElapsedRealtime - ((Number) objLIZIZ).longValue()) / 1000;
            if (jLongValue > 0) {
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(jLongValue));
                C1444870nas c1444870nas = this.r;
                if (c1444870nas == null || (str = c1444870nas.LIZ) == null) {
                    str = "";
                }
                map.put("shoot_way", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_takepage_stay_duration", map, new Object[0]);
            }
        }
    }

    @Override // com.bytedance.android.live.core.tetris.widgets.LiveWidget, com.bytedance.ies.sdk.widgets.Widget
    public final void onStop() {
        String str;
        super.onStop();
        PluginProperty<Long> pluginProperty = LivePluginProperties.CURRENT_PREVIEW_START_TIME;
        pluginProperty.getClass();
        if (((Number) C289870BHq.LIZIZ(pluginProperty)).longValue() > 0) {
            long jElapsedRealtime = SystemClock.elapsedRealtime();
            pluginProperty.getClass();
            Object objLIZIZ = C289870BHq.LIZIZ(pluginProperty);
            Intrinsics.checkNotNullExpressionValue(objLIZIZ, "getCommonValue(...)");
            long jLongValue = (jElapsedRealtime - ((Number) objLIZIZ).longValue()) / 1000;
            if (jLongValue > 0) {
                HashMap map = new HashMap();
                map.put("duration", String.valueOf(jLongValue));
                C1444870nas c1444870nas = this.r;
                if (c1444870nas == null || (str = c1444870nas.LIZ) == null) {
                    str = "";
                }
                map.put("shoot_way", str);
                C2359291HGy.LIZLLL().sendLog("livesdk_live_takepage_stay_duration", map, new Object[0]);
            }
        }
    }

    public final void Ah(LiveMode liveMode) {
        Bh(liveMode);
        HashMap map = new HashMap();
        map.put("enter_from", C1445270nbW.LIZ());
        C2359291HGy.LIZLLL().sendLog("livesdk_setpage_show", map, new Object[0]);
        ILiveLogFilter filter = C2359291HGy.LIZLLL().getFilter(C16005068i.class);
        if (filter != null) {
            filter.setData(new C16005068i(liveMode, null));
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.base.AbsPreviewWidget
    public final void th(LiveMode liveMode) {
        InterfaceC1444510naI interfaceC1444510naI;
        C280670AsY c280670AsYLIZIZ;
        C1444370na4 c1444370na4;
        Observable<AbstractC1444290nZw> observableLIZ;
        Disposable disposableSubscribe;
        InterfaceC1445080nbD interfaceC1445080nbD = this.f;
        if (interfaceC1445080nbD != null && (interfaceC1444510naI = (InterfaceC1444510naI) interfaceC1445080nbD.getAbility(InterfaceC1444510naI.class)) != null && interfaceC1444510naI.Kx() != null) {
            if (((Boolean) this.u.getValue()).booleanValue()) {
                if (this.f3335t == null) {
                    this.f3335t = new AConsumerS102S0100000_15(this, 20);
                    InterfaceC1445080nbD interfaceC1445080nbD2 = this.f;
                    if (interfaceC1445080nbD2 != null && (c280670AsYLIZIZ = interfaceC1445080nbD2.LIZIZ()) != null && (c1444370na4 = (C1444370na4) c280670AsYLIZIZ.getAbility(C1444370na4.class)) != null && (observableLIZ = c1444370na4.LIZ()) != null && (disposableSubscribe = observableLIZ.subscribe(this.f3335t)) != null) {
                        IPreviewWidget.DefaultImpls.LIZ(this, disposableSubscribe);
                        return;
                    }
                    return;
                }
                return;
            }
            Ah(liveMode);
        }
    }

    public final void Bh(LiveMode liveMode) {
        String str;
        boolean z;
        Object obj;
        String str2;
        String str3;
        StartLiveViewModel startLiveViewModelZh;
        Object obj2;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtRl1;
        boolean z2;
        Object obj3;
        IUser currentUser;
        String str4;
        String userId;
        String str5;
        String str6;
        String str7;
        InterfaceC1485280oe3 interfaceC1485280oe3User;
        String currentUserIdStr;
        MutableLiveData<HashMap<String, String>> mutableLiveDataUl1;
        HashMap<String, String> value;
        String str8;
        MutableLiveData<HashMap<String, String>> mutableLiveDataUl12;
        HashMap<String, String> value2;
        String str9;
        InterfaceC1162304Zu interfaceC1162304Zu;
        LiveCircleHashTag liveCircleHashTag;
        String circleName;
        String str10;
        InterfaceC1162704Zy<String> interfaceC1162704ZyEm1;
        String value3;
        PreviewSourceParam previewSourceParam;
        InterfaceC1485280oe3 interfaceC1485280oe3User2;
        Object obj4;
        PreviewSourceParam previewSourceParam2;
        Integer numIsVisibilityTryLive;
        InterfaceC1162204Zt<String> interfaceC1162204ZtUl1;
        String value4;
        InterfaceC1702406ep<PreviewSourceParam> interfaceC1702406epVl1;
        PreviewSourceParam value5;
        String originalRawString;
        if (liveMode == null) {
            return;
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        StartLiveViewModel startLiveViewModelZh2 = zh();
        if (startLiveViewModelZh2 != null && (interfaceC1702406epVl1 = startLiveViewModelZh2.Vl1()) != null && (value5 = interfaceC1702406epVl1.getValue()) != null && (originalRawString = value5.getOriginalRawString()) != null) {
            PreviewSourceParam.Companion.getClass();
            linkedHashMap.putAll(C1419230mvW.LIZ(originalRawString));
        }
        StartLiveViewModel startLiveViewModelZh3 = zh();
        if (startLiveViewModelZh3 != null && (interfaceC1162204ZtUl1 = startLiveViewModelZh3.Ul1()) != null && (value4 = interfaceC1162204ZtUl1.getValue()) != null) {
            PreviewSourceParam.Companion.getClass();
            linkedHashMap.put("widget_guide_text_tag", ((HashMap) C1419230mvW.LIZ(value4)).get("widget_guide_text_tag"));
        }
        C1444870nas c1444870nas = this.r;
        if (c1444870nas == null || (str = c1444870nas.LJIIJ) == null) {
            str = "default";
        }
        linkedHashMap.put("live_from_source_type", str);
        C1444870nas c1444870nas2 = this.r;
        if (c1444870nas2 != null && c1444870nas2.LJIIJJI) {
            z = true;
        } else {
            z = false;
        }
        String str11 = ProfileManager.VERSION;
        if (!z) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        linkedHashMap.put("only_live_type", obj);
        linkedHashMap.put("live_type", C1444670naY.LIZJ(liveMode));
        C1444870nas c1444870nas3 = this.r;
        if (c1444870nas3 != null) {
            str2 = c1444870nas3.LIZ;
        } else {
            str2 = null;
        }
        String str12 = "";
        if (TextUtils.isEmpty(str2)) {
            str3 = "default";
        } else {
            C1444870nas c1444870nas4 = this.r;
            if (c1444870nas4 == null || (str3 = c1444870nas4.LIZ) == null) {
                str3 = "";
            }
        }
        linkedHashMap.put("shoot_way", str3);
        linkedHashMap.put("event_page", "live_take_page");
        linkedHashMap.put("event_type", "show");
        C1444870nas c1444870nas5 = this.r;
        if ((c1444870nas5 == null || (previewSourceParam2 = c1444870nas5.LJIIL) == null || (numIsVisibilityTryLive = previewSourceParam2.isVisibilityTryLive()) == null || numIsVisibilityTryLive.intValue() != 1) && ((startLiveViewModelZh = zh()) == null || (interfaceC1162204ZtRl1 = startLiveViewModelZh.Rl1()) == null || interfaceC1162204ZtRl1.getValue().intValue() != 11)) {
            obj2 = "0";
        } else {
            obj2 = ProfileManager.VERSION;
        }
        linkedHashMap.put("is_livetest", obj2);
        if (C1409070mf8.LIZ().booleanValue()) {
            C1444870nas c1444870nas6 = this.r;
            if (c1444870nas6 == null || !c1444870nas6.LJIIIIZZ) {
                obj4 = "0";
            } else {
                obj4 = ProfileManager.VERSION;
            }
            linkedHashMap.put("is_quick_start", obj4);
        }
        C1444870nas c1444870nas7 = this.r;
        if (c1444870nas7 != null && c1444870nas7.LJI) {
            z2 = true;
        } else {
            z2 = false;
        }
        String str13 = "single_page";
        if (z2) {
            obj3 = "single_page";
        } else {
            obj3 = "take_page";
        }
        linkedHashMap.put("start_live_type", obj3);
        linkedHashMap.put("enter_from", C1445270nbW.LIZ());
        IUserService iUserService = (IUserService) ServiceManager.getService(IUserService.class);
        if (iUserService != null && (interfaceC1485280oe3User2 = iUserService.user()) != null) {
            currentUser = interfaceC1485280oe3User2.getCurrentUser();
        } else {
            currentUser = null;
        }
        C1444870nas c1444870nas8 = this.r;
        if (c1444870nas8 != null && (previewSourceParam = c1444870nas8.LJIIL) != null && Intrinsics.areEqual(previewSourceParam.isDailyMode(), Boolean.TRUE)) {
            str4 = "daily";
        } else {
            str4 = LiveAudienceAvatarConfig.DEFAULT;
        }
        linkedHashMap.put("live_take_page_type", str4);
        if (currentUser != null) {
            userId = currentUser.getUserId();
        } else {
            userId = null;
        }
        linkedHashMap.put("anchor_id", userId);
        StartLiveViewModel startLiveViewModelZh4 = zh();
        if (startLiveViewModelZh4 != null && (interfaceC1162704ZyEm1 = startLiveViewModelZh4.em1()) != null && (value3 = interfaceC1162704ZyEm1.getValue()) != null) {
            linkedHashMap.put("user_type", value3);
        }
        C1444870nas c1444870nas9 = this.r;
        if (c1444870nas9 != null && (str10 = c1444870nas9.LJIIIZ) != null) {
            C1444670naY.LJ(str10, linkedHashMap);
        }
        StartLiveViewModel startLiveViewModelZh5 = zh();
        if (startLiveViewModelZh5 != null && (interfaceC1162304Zu = (InterfaceC1162304Zu) startLiveViewModelZh5.F.LIZ(startLiveViewModelZh5, StartLiveViewModel.B4[27])) != null && (liveCircleHashTag = (LiveCircleHashTag) interfaceC1162304Zu.getValue()) != null && (circleName = liveCircleHashTag.getCircleName()) != null) {
            linkedHashMap.put("circle_name", circleName);
        }
        StartLiveViewModel startLiveViewModelZh6 = zh();
        if (startLiveViewModelZh6 != null && (mutableLiveDataUl12 = startLiveViewModelZh6.ul1()) != null && (value2 = mutableLiveDataUl12.getValue()) != null && (str9 = value2.get("video_id")) != null) {
            linkedHashMap.put("group_item_id", str9);
        }
        StartLiveViewModel startLiveViewModelZh7 = zh();
        if (startLiveViewModelZh7 != null && (mutableLiveDataUl1 = startLiveViewModelZh7.ul1()) != null && (value = mutableLiveDataUl1.getValue()) != null && (str8 = value.get("request_id")) != null) {
            linkedHashMap.put("group_item_request_id", str8);
        }
        String strLIZLLL = C1444670naY.LIZLLL(this.f);
        if (!TextUtils.isEmpty(strLIZLLL)) {
            linkedHashMap.put("live_sub_type", strLIZLLL);
        }
        C2359291HGy.LIZLLL().sendLog("livesdk_pm_live_takepage_show", linkedHashMap, new Object[0]);
        String authTypeExcludeDefault = Jg().ol1().getValue().getAuthTypeExcludeDefault();
        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
        linkedHashMap2.put("live_type", C1444670naY.LIZJ(liveMode));
        C1444870nas c1444870nas10 = this.r;
        if (c1444870nas10 != null) {
            str5 = c1444870nas10.LIZ;
        } else {
            str5 = null;
        }
        if (TextUtils.isEmpty(str5)) {
            str6 = "default";
        } else {
            C1444870nas c1444870nas11 = this.r;
            if (c1444870nas11 == null || (str6 = c1444870nas11.LIZ) == null) {
                str6 = "";
            }
        }
        linkedHashMap2.put("shoot_way", str6);
        linkedHashMap2.put("enter_from", C1445270nbW.LIZ());
        C1444870nas c1444870nas12 = this.r;
        if (c1444870nas12 == null || (str7 = c1444870nas12.LJIIJ) == null) {
            str7 = "default";
        }
        linkedHashMap2.put("live_from_source_type", str7);
        C1444870nas c1444870nas13 = this.r;
        if (c1444870nas13 == null || !c1444870nas13.LJIIJJI) {
            str11 = "0";
        }
        linkedHashMap2.put("only_live_type", str11);
        linkedHashMap2.put("account_type", authTypeExcludeDefault);
        C1444870nas c1444870nas14 = this.r;
        if (c1444870nas14 == null || !c1444870nas14.LJI) {
            str13 = "take_page";
        }
        linkedHashMap2.put("start_live_type", str13);
        C2359291HGy.LIZLLL().sendLog("livesdk_live_takepage_show", linkedHashMap2, new Object[0]);
        if (liveMode == LiveMode.AUDIO) {
            LinkedHashMap linkedHashMap3 = new LinkedHashMap();
            IUserService iUserService2 = (IUserService) ServiceManager.getService(IUserService.class);
            if (iUserService2 != null && (interfaceC1485280oe3User = iUserService2.user()) != null && (currentUserIdStr = interfaceC1485280oe3User.getCurrentUserIdStr()) != null) {
                str12 = currentUserIdStr;
            }
            linkedHashMap3.put("user_id", str12);
            C2359291HGy.LIZLLL().sendLog("livesdk_anchor_chorus_icon_show", linkedHashMap3, Room.class);
        }
        LiveBroadcastBaseMonitor.LJII("start_live_fragment_show");
    }
}
