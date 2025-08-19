package com.bytedance.android.livesdk.chatroom.end;

import X.C04YA;
import X.C071K;
import X.C071L;
import X.C0B27;
import X.C0B29;
import X.C1404805Vb;
import X.C1503405np;
import X.C1621630sBy;
import X.C1631380sRh;
import X.C1634230sWI;
import X.C1637570sbg;
import X.C1807506vm;
import X.C274780Aj3;
import X.C277170Amu;
import X.C278480Ap1;
import X.C919980ZwH;
import X.C941030aUE;
import X.C945080aal;
import X.C947000adr;
import X.InterfaceC1129004Mz;
import X.InterfaceC1766906pE;
import X.InterfaceC918970Zue;
import X.InterfaceC919620Zvh;
import X.InterfaceC947030adu;
import Y.AConsumerS109S0100000_22;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.core.view.ViewCompat;
import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.bytedance.android.live.base.model.user.FollowInfo;
import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.live.core.tetris.widgets.RecyclableWidgetManager;
import com.bytedance.android.live.core.utils.ScreenUtils;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.room.IMiddlewareRoomService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.end.api.LiveEndApi;
import com.bytedance.android.livesdk.chatroom.end.tabliveguide.api.EndPageTabliveApi;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.config.LIVE_END_PAGE_DISABLE_SCREEN_ON;
import com.bytedance.android.livesdk.end.LiveEndPageData;
import com.bytedance.android.livesdk.event.FollowStatusDataErrorEvent;
import com.bytedance.android.livesdk.log.MiddlewareLiveLogger;
import com.bytedance.android.livesdk.log.filter.ILiveLogFilter;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdk.utils.OrientationUtils;
import com.bytedance.android.livesdkapi.business.ILiveDouPlusService;
import com.bytedance.android.livesdkapi.depend.live.ILiveRecordService;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.ss.android.ugc.aweme.R;
import io.reactivex.Observable;
import io.reactivex.functions.BiFunction;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.TimeZone;
import kotlin.Unit;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.AFLambdaS435S0000000_22;
import kotlin.jvm.internal.ALambdaS495S0200000_22;
import kotlin.jvm.internal.ALambdaS906S0100000_22;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes16.dex */
public final class LiveAudienceEndFragment extends C04YA implements InterfaceC1129004Mz, InterfaceC1766906pE, ILiveAudienceEndFragment {
    public final C947000adr c;
    public Map<Integer, View> d;
    public Room e;
    public String f;
    public int g;
    public Long h;
    public DataCenter j;
    public Function0<Boolean> k;
    public Bundle l;

    /* renamed from: m, reason: collision with root package name */
    public RecyclableWidgetManager f6264m;
    public LiveEndTitleWidget n;
    public boolean o;
    public View p;
    public ViewGroup q;

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneFullName() {
        return "com/bytedance/android/livesdk/chatroom/end/LiveAudienceEndFragment";
    }

    @Override // X.C04YA, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public final String getSceneSimpleName() {
        return "LiveAudienceEndFragment";
    }

    @Override // X.C04YA, com.bytedance.android.logsdk.collect.data.ITrackData
    public final String getSpm() {
        return "a100.a206";
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final Room getCurRoom() {
        return this.e;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final boolean fragmentIsVisible() {
        return isVisible();
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final View backToMainView() {
        LiveEndTitleWidget liveEndTitleWidget = this.n;
        if (liveEndTitleWidget != null) {
            return liveEndTitleWidget.n;
        }
        return null;
    }

    @Override // X.InterfaceC1129004Mz
    public final boolean onBackPressed() {
        Function0<Boolean> function0 = this.k;
        if (function0 == null || !function0.invoke().booleanValue()) {
            return false;
        }
        return true;
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onDestroyView() {
        super.onDestroyView();
        ((LinkedHashMap) this.d).clear();
        Long l = this.h;
        if (l != null) {
            TypeIntrinsics.asMutableMap(C0B29.LIZ).remove(l);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onHideFragment() {
        LiveEndPageData liveEndPageData;
        Function0<Unit> onHideFragmentCallback;
        LiveEndTitleWidget liveEndTitleWidget = this.n;
        if (liveEndTitleWidget != null && (liveEndPageData = liveEndTitleWidget.T1) != null && (onHideFragmentCallback = liveEndPageData.getOnHideFragmentCallback()) != null) {
            onHideFragmentCallback.invoke();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onShowFragment() {
        LiveEndPageData liveEndPageData;
        Function0<Unit> onShowFragmentCallback;
        LiveEndTitleWidget liveEndTitleWidget = this.n;
        if (liveEndTitleWidget != null && (liveEndPageData = liveEndTitleWidget.T1) != null && (onShowFragmentCallback = liveEndPageData.getOnShowFragmentCallback()) != null) {
            onShowFragmentCallback.invoke();
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void onHideInteractionFragment() {
        Map<String, String> mutableMap;
        LiveEndTitleWidget liveEndTitleWidget = this.n;
        if (liveEndTitleWidget != null && liveEndTitleWidget.L1 != -1) {
            long jUptimeMillis = SystemClock.uptimeMillis() - liveEndTitleWidget.L1;
            liveEndTitleWidget.L1 = -1L;
            Map<String, String> map = liveEndTitleWidget.P1;
            if (map != null) {
                mutableMap = MapsKt__MapsKt.toMutableMap(map);
                if (mutableMap != null) {
                    mutableMap.put("duration", String.valueOf(jUptimeMillis));
                }
            } else {
                mutableMap = null;
            }
            MiddlewareLiveLogger.inst().sendLog("livesdk_live_end_punish_perception_video_duration", mutableMap, new Object[0]);
        }
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void hT(int i) {
        this.g = i;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setDataCenter(DataCenter dataCenter) {
        this.j = dataCenter;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setMicRoomNotLoyalUser(boolean z) {
        this.o = z;
    }

    public LiveAudienceEndFragment(C947000adr performanceLogger) {
        Intrinsics.checkNotNullParameter(performanceLogger, "performanceLogger");
        this.c = performanceLogger;
        this.d = new LinkedHashMap();
    }

    @Override // androidx.fragment.app.Fragment, X.InterfaceC275220Ajl
    public final void setUserVisibleHint(boolean z) {
        super.setUserVisibleHint(z);
        DataCenter dataCenter = this.j;
        if (dataCenter != null) {
            dataCenter.lambda$put$1("cmd_live_end_fragment_visible", Boolean.valueOf(z));
        }
    }

    public final View _$_findCachedViewById(int i) {
        if (this.d == null) {
            this.d = new LinkedHashMap();
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = this.d.get(Integer.valueOf(i));
        if (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById == null) {
            View view = getView();
            if (view != null && (viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, i)) != null) {
                this.d.put(Integer.valueOf(i), viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById);
            } else {
                return null;
            }
        }
        return viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
    }

    public static Observable vV(Room room) {
        String str;
        String secUid;
        Map<String, String> map;
        ILiveLogFilter filter = MiddlewareLiveLogger.inst().getFilter(C274780Aj3.class);
        if (filter == null || (map = filter.getMap()) == null || (str = map.get("enter_from_merge")) == null) {
            str = "";
        }
        User owner = room.getOwner();
        if (owner != null) {
            secUid = owner.getSecUid();
        } else {
            secUid = null;
        }
        LiveEndApi liveEndApi = (LiveEndApi) C919980ZwH.LIZ().getService(LiveEndApi.class);
        if (liveEndApi == null) {
            return null;
        }
        return liveEndApi.getLiveEndInfo(Long.valueOf(room.getId()), secUid, Long.valueOf(TimeZone.getDefault().getRawOffset() / 1000), str);
    }

    @Override // androidx.fragment.app.Fragment, android.content.ComponentCallbacks
    public final void onConfigurationChanged(Configuration newConfig) {
        float f;
        Intrinsics.checkNotNullParameter(newConfig, "newConfig");
        super.onConfigurationChanged(newConfig);
        if (PadConfigUtils.LIZJ()) {
            if (OrientationUtils.LJIIL()) {
                f = 55.0f;
            } else {
                f = 45.0f;
            }
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-1, -1, f);
            ViewGroup viewGroup = this.q;
            if (viewGroup != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup, layoutParams);
            }
            ViewGroup viewGroup2 = this.q;
            if (viewGroup2 != null) {
                viewGroup2.setMinimumHeight(ScreenUtils.getScreenHeight() - C1621630sBy.LIZJ(330.0f));
                return;
            }
            return;
        }
        ViewGroup viewGroup3 = this.q;
        if (viewGroup3 == null) {
            return;
        }
        viewGroup3.setMinimumHeight(C1621630sBy.LIZJ(200.0f));
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onCreate(Bundle bundle) {
        Observable observableVV;
        InterfaceC918970Zue interfaceC918970Zue;
        Observable<C941030aUE<C0B27>> endPageTabliveData;
        InterfaceC918970Zue interfaceC918970Zue2;
        Window window;
        super.onCreate(bundle);
        if (this.e == null) {
            return;
        }
        Boolean value = LIVE_END_PAGE_DISABLE_SCREEN_ON.INSTANCE.getValue();
        if (value != null) {
            value.booleanValue();
            FragmentActivity activity = getActivity();
            if (activity != null && (window = activity.getWindow()) != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_clearFlags(window, 128);
            }
        }
        new C1807506vm();
        Observable observableLIZIZ = RxBus.LIZJ().LIZIZ(LiveEvent.class);
        C1631380sRh c1631380sRhLIZLLL = C1634230sWI.LIZLLL(this);
        Intrinsics.checkNotNullExpressionValue(c1631380sRhLIZLLL, "bind(...)");
        ((InterfaceC918970Zue) observableLIZIZ.as(c1631380sRhLIZLLL)).LIZ(new AConsumerS109S0100000_22((Function1) new ALambdaS906S0100000_22(this, 145), 49));
        this.c.LJIIIIZZ();
        if (C277170Amu.LIZ.getValue().LIZ()) {
            Room room = this.e;
            if (room != null) {
                Observable observableVV2 = vV(room);
                EndPageTabliveApi endPageTabliveApi = (EndPageTabliveApi) C919980ZwH.LIZ().getService(EndPageTabliveApi.class);
                if (endPageTabliveApi != null) {
                    String ownerUserIdString = room.getOwnerUserIdString();
                    Intrinsics.checkNotNullExpressionValue(ownerUserIdString, "getOwnerUserIdString(...)");
                    String idStr = room.getIdStr();
                    Intrinsics.checkNotNullExpressionValue(idStr, "<get-idStr>(...)");
                    endPageTabliveData = endPageTabliveApi.getEndPageTabliveData(ownerUserIdString, idStr, "end_page");
                } else {
                    endPageTabliveData = null;
                }
                final AFLambdaS435S0000000_22 aFLambdaS435S0000000_22 = AFLambdaS435S0000000_22.get$arr$(56);
                Observable observableZip = Observable.zip(observableVV2, endPageTabliveData, new BiFunction(aFLambdaS435S0000000_22) { // from class: X.0adt
                    public final /* synthetic */ Function2 LIZ;

                    {
                        Intrinsics.checkNotNullParameter(aFLambdaS435S0000000_22, "function");
                        this.LIZ = aFLambdaS435S0000000_22;
                    }

                    @Override // io.reactivex.functions.BiFunction
                    public final /* synthetic */ Object apply(Object obj, Object obj2) {
                        return this.LIZ.invoke(obj, obj2);
                    }
                });
                if (observableZip != null) {
                    C1637570sbg c1637570sbg = RxUtil.LIZ;
                    Observable observableCompose = observableZip.compose(new C945080aal());
                    if (observableCompose != null && (interfaceC918970Zue2 = (InterfaceC918970Zue) observableCompose.as(C1634230sWI.LIZLLL(this))) != null) {
                        interfaceC918970Zue2.LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, room, 37), 49), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, room, 38), 49));
                    }
                }
            }
        } else {
            Room room2 = this.e;
            if (room2 != null && (observableVV = vV(room2)) != null) {
                C1637570sbg c1637570sbg2 = RxUtil.LIZ;
                Observable observableCompose2 = observableVV.compose(new C945080aal());
                if (observableCompose2 != null && (interfaceC918970Zue = (InterfaceC918970Zue) observableCompose2.as(C1634230sWI.LIZLLL(this))) != null) {
                    interfaceC918970Zue.LIZJ(new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, room2, 35), 49), new AConsumerS109S0100000_22((Function1) new ALambdaS495S0200000_22(this, room2, 36), 49));
                }
            }
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ) {
            Window window2 = requireActivity().getWindow();
            Intrinsics.checkNotNullExpressionValue(window2, "getWindow(...)");
            C071L c071l = C071K.LIZJ;
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_addFlags(window2, Integer.MIN_VALUE);
            if (C1503405np.LIZJ()) {
                View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
                c071l.LIZ();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, 1024);
                window2.setStatusBarColor(0);
                return;
            }
            Bundle bundle2 = this.l;
            if (bundle2 != null && bundle2.getBoolean("enter_from_detail_live", false)) {
                return;
            }
            View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            int iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2));
            c071l.LIZ();
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_WindowFlagLancet_setSystemUiVisibility(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView2, iCom_ss_android_ugc_aweme_lancet_WindowFlagLancet_getSystemUiVisibility & (-1025));
            window2.setStatusBarColor(ViewCompat.MEASURED_STATE_MASK);
        }
    }

    @Override // X.InterfaceC1766906pE
    public final void TO(ILiveRecordService.PublishStatus status, int i) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == ILiveRecordService.PublishStatus.PUBLISH_FINISH) {
            ToastUtil.centerToast(R.string.__res_0x7f11a440);
        }
    }

    @Override // X.C04YA, androidx.fragment.app.Fragment
    public final void onViewCreated(View view, Bundle bundle) {
        LiveEndTitleWidget liveEndTitleWidget;
        float f;
        LiveEndRecommendWidget liveEndRecommendWidget;
        int i;
        LiveEndTitleWidget liveEndTitleWidget2;
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        ((ILiveDouPlusService) ServiceManager.LJIIJ(ILiveDouPlusService.class)).onLiveEnd();
        RecyclableWidgetManager recyclableWidgetManagerGV = RecyclableWidgetManager.GV(this, getView());
        this.f6264m = recyclableWidgetManagerGV;
        recyclableWidgetManagerGV.setDataCenter(this.j);
        this.q = (ViewGroup) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o5f);
        if (PadConfigUtils.LIZJ()) {
            ViewGroup viewGroup = this.q;
            if (viewGroup != null) {
                viewGroup.setMinimumHeight(ScreenUtils.getScreenHeight() - C1621630sBy.LIZJ(330.0f));
            }
        } else {
            ViewGroup viewGroup2 = this.q;
            if (viewGroup2 != null) {
                viewGroup2.setMinimumHeight(C1621630sBy.LIZJ(200.0f));
            }
        }
        RecyclableWidgetManager recyclableWidgetManager = this.f6264m;
        View view2 = null;
        if (recyclableWidgetManager != null) {
            liveEndTitleWidget = (LiveEndTitleWidget) recyclableWidgetManager.vV(R.id.o5f, LiveEndTitleWidget.class);
        } else {
            liveEndTitleWidget = null;
        }
        this.n = liveEndTitleWidget;
        if (liveEndTitleWidget != null) {
            liveEndTitleWidget.L0 = this.f;
            liveEndTitleWidget.y1 = this.o;
            liveEndTitleWidget.j = this.g;
        }
        if (liveEndTitleWidget != null) {
            C947000adr performaceLogger = this.c;
            Intrinsics.checkNotNullParameter(performaceLogger, "performaceLogger");
            liveEndTitleWidget.g2 = performaceLogger;
        }
        Bundle bundle2 = this.l;
        if (bundle2 != null && (i = bundle2.getInt("current_room_position", -1)) > 0 && (liveEndTitleWidget2 = this.n) != null) {
            liveEndTitleWidget2.P0 = i;
        }
        RecyclableWidgetManager recyclableWidgetManager2 = this.f6264m;
        if (recyclableWidgetManager2 != null) {
            if (PadConfigUtils.LIZJ()) {
                liveEndRecommendWidget = (LiveEndRecommendWidget) recyclableWidgetManager2.vV(R.id.o5a, C1404805Vb.class);
            } else {
                liveEndRecommendWidget = (LiveEndRecommendWidget) recyclableWidgetManager2.vV(R.id.o5a, LiveEndRecommendWidget.class);
            }
            if (liveEndRecommendWidget != null) {
                liveEndRecommendWidget.n = this.l;
                C947000adr performaceLogger2 = this.c;
                Intrinsics.checkNotNullParameter(performaceLogger2, "performaceLogger");
                liveEndRecommendWidget.A = performaceLogger2;
            }
        }
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.o4__res_0x7f0a64b3);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        this.p = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        int screenWidth = UIUtils.getScreenWidth(getContext());
        if (_$_findCachedViewById(R.id.o4__res_0x7f0a64b3).getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            ViewGroup.LayoutParams layoutParams = _$_findCachedViewById(R.id.o4__res_0x7f0a64b3).getLayoutParams();
            Intrinsics.checkNotNull(layoutParams, "null cannot be cast to non-null type android.widget.RelativeLayout.LayoutParams");
            ((RelativeLayout.LayoutParams) layoutParams).height = screenWidth;
            _$_findCachedViewById(R.id.o4__res_0x7f0a64b3).requestLayout();
        }
        if (_$_findCachedViewById(R.id._3zw_res_0x7f0ac271).getLayoutParams() instanceof RelativeLayout.LayoutParams) {
            _$_findCachedViewById(R.id._3zw_res_0x7f0ac271).getLayoutParams().height = screenWidth;
            _$_findCachedViewById(R.id._3zw_res_0x7f0ac271).requestLayout();
        }
        if (C1503405np.LIZIZ && C1503405np.LIZJ && C1503405np.LIZJ()) {
            View view3 = this.p;
            if (view3 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("liveEndPlayBackground");
            } else {
                view2 = view3;
            }
            UIUtils.updateLayoutMargin(view2, -3, -C1503405np.LIZ(getContext()), -3, -3);
        }
        if (PadConfigUtils.LIZJ()) {
            if (OrientationUtils.LJIIL()) {
                f = 55.0f;
            } else {
                f = 45.0f;
            }
            LinearLayout.LayoutParams layoutParams2 = new LinearLayout.LayoutParams(-1, -1, f);
            ViewGroup viewGroup3 = this.q;
            if (viewGroup3 != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(viewGroup3, layoutParams2);
            }
        }
        this.c.LJFF();
    }

    public static void uV(FollowInfo followInfo, String str, String str2) {
        String str3;
        String str4 = str;
        InterfaceC947030adu interfaceC947030aduFollowTeaAndTraceMonitor = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).followTeaAndTraceMonitor();
        String strLIZIZ = interfaceC947030aduFollowTeaAndTraceMonitor.LIZIZ(followInfo);
        if (TextUtils.isEmpty(strLIZIZ)) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        FollowStatusDataErrorEvent.FollowDataSource followDataSource = FollowStatusDataErrorEvent.FollowDataSource.END_LIVE_FOLLOW;
        if (str4 == null) {
            str4 = "";
        }
        interfaceC947030aduFollowTeaAndTraceMonitor.LIZ(str3, followDataSource, strLIZIZ, str4, str2, followInfo, "");
    }

    @Override // androidx.fragment.app.Fragment
    public final View onCreateView(LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        if (getContext() != null) {
            if (!PadConfigUtils.LIZJ()) {
                return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bb4, viewGroup, false);
            }
            return GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(getContext()), R.layout.__res_0x7f0d3bb5, viewGroup, false);
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.chatroom.end.ILiveAudienceEndFragment
    public final void setData(Room room, Function0<Boolean> function0, String str, Bundle bundle) {
        Intrinsics.checkNotNullParameter(room, "room");
        this.e = room;
        this.k = function0;
        this.f = str;
        this.l = bundle;
        InterfaceC919620Zvh interfaceC919620ZvhBackToRoomDataUtil = ((IMiddlewareRoomService) ServiceManager.LJIIJ(IMiddlewareRoomService.class)).backToRoomDataUtil();
        Bundle arguments = getArguments();
        interfaceC919620ZvhBackToRoomDataUtil.getClass();
        C278480Ap1.LIZIZ(arguments);
    }
}
