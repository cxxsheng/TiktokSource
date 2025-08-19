package com.bytedance.android.live.browser.webview.fragment;

import X.C0HJM;
import X.C1482250oZA;
import X.C1482260oZB;
import X.C1538560q1z;
import X.InterfaceC1421270myo;
import X.InterfaceC1421370myy;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.annie.business.container.AnnieXLiveFragment;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieXFragment;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveAnnieXFragment extends AnnieXLiveFragment implements IVideoFloatManager.AutoFloatEnable, InterfaceC1421370myy, InterfaceC1421270myo {
    public boolean mIsLongMute;
    public boolean mIsMute;
    public boolean mIsShowLiveFloatWindowNew;
    public Boolean originLightStatusBar;
    public final Boolean fixFloatWindowShowStatus = C1482250oZA.LIZ.getValue();
    public final Lazy canShowFloatLive$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(269));

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void addOnPreDrawListener() {
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public String getRequestPage() {
        return "LiveAnnieFragment";
    }

    @Override // com.bytedance.android.annie.business.container.AnnieXLiveFragment, com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneFullName() {
        return "com/bytedance/android/live/browser/webview/fragment/LiveAnnieXFragment";
    }

    @Override // com.bytedance.android.annie.business.container.AnnieXLiveFragment, com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.scalpel.scenemanager.core.SceneInterface
    public String getSceneSimpleName() {
        return "LiveAnnieXFragment";
    }

    @Override // com.bytedance.android.annie.api.container.HybridFragment, com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.annie.business.container.AnnieXLiveFragment
    public boolean pullUpAdapterStatusBar() {
        return true;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public void finish() {
        close();
    }

    @Override // com.bytedance.android.annie.business.container.AnnieXLiveFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
    }

    @Override // X.InterfaceC1421370myy
    public boolean isShowLiveFloatWindow() {
        return getMIsShowLiveFloatWindowNew();
    }

    private final boolean getCanShowFloatLive() {
        return ((Boolean) this.canShowFloatLive$delegate.getValue()).booleanValue();
    }

    private final boolean getMIsShowLiveFloatWindowNew() {
        if (this.fixFloatWindowShowStatus.booleanValue()) {
            return ((IMiddlewareLiveVideoFloatWindowService) ServiceManager.LJIIJ(IMiddlewareLiveVideoFloatWindowService.class)).isFloatWindowShowing();
        }
        return this.mIsShowLiveFloatWindowNew;
    }

    private final boolean isLightStatusBar() {
        Window window;
        FragmentActivity activity = getActivity();
        if (activity != null && (window = activity.getWindow()) != null) {
            return C1482260oZB.LIZ(window);
        }
        return false;
    }

    @Override // X.InterfaceC1421370myy
    public void hideLiveFloatWindow() {
        if (!getMIsShowLiveFloatWindowNew()) {
            return;
        }
        this.mIsShowLiveFloatWindowNew = false;
        final FrameLayout mFloatView = getMFloatView();
        if (mFloatView != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0Zuy
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((IMiddlewareLiveVideoFloatWindowService) ServiceManager.LJIIJ(IMiddlewareLiveVideoFloatWindowService.class)).hideFloatWindow(this.a, mFloatView);
                }
            });
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        if (getMIsShowLiveFloatWindowNew()) {
            hideLiveFloatWindow();
        }
        if (this.mIsMute && !this.mIsLongMute) {
            handleChangeMuteStatus(false);
        }
    }

    private final void initFloatLive() {
        C1538560q1z mAnnieXLiveFragmentModel = getMAnnieXLiveFragmentModel();
        if (mAnnieXLiveFragmentModel != null && mAnnieXLiveFragmentModel.LIZJ() && getCanShowFloatLive()) {
            showLiveFloatWindow(null);
        }
        registerWeakHolder(InterfaceC1421370myy.class, this);
        registerWeakHolder(InterfaceC1421270myo.class, this);
    }

    @Override // com.bytedance.android.annie.business.container.AnnieXLiveFragment, androidx.fragment.app.Fragment
    public void onActivityCreated(Bundle bundle) {
        super.onActivityCreated(bundle);
        initFloatLive();
    }

    @Override // com.bytedance.android.annie.business.container.AnnieXLiveFragment
    public boolean inIgnoreArea(MotionEvent event) {
        Intrinsics.checkNotNullParameter(event, "event");
        return ((IMiddlewareLiveVideoFloatWindowService) ServiceManager.LJIIJ(IMiddlewareLiveVideoFloatWindowService.class)).onFloatWindowInterceptTouchEvent(this, event);
    }

    @Override // X.InterfaceC1421370myy
    public void showLiveFloatWindow(final JSONObject jSONObject) {
        if (getMIsShowLiveFloatWindowNew()) {
            return;
        }
        this.mIsShowLiveFloatWindowNew = true;
        final FrameLayout mFloatView = getMFloatView();
        if (mFloatView != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0Zuv
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    String strOptString;
                    String strOptString2;
                    boolean zOptBoolean;
                    JSONObject jSONObjectOptJSONObject;
                    String strOptString3;
                    String strOptString4;
                    String strOptString5;
                    FloatWindowBusinessLine floatWindowBusinessLine;
                    String strOptString6;
                    JSONObject jSONObject2 = jSONObject;
                    Long longOrNull = null;
                    if (jSONObject2 != null) {
                        strOptString = jSONObject2.optString("room_id");
                    } else {
                        strOptString = null;
                    }
                    JSONObject jSONObject3 = jSONObject;
                    String str = "";
                    if (jSONObject3 == null || (strOptString2 = jSONObject3.optString("business_line")) == null) {
                        strOptString2 = "";
                    }
                    JSONObject jSONObject4 = jSONObject;
                    if (jSONObject4 != null) {
                        zOptBoolean = jSONObject4.optBoolean("is_mute");
                    } else {
                        zOptBoolean = false;
                    }
                    JSONObject jSONObject5 = jSONObject;
                    if (jSONObject5 != null) {
                        jSONObjectOptJSONObject = jSONObject5.optJSONObject("enter_live_params");
                    } else {
                        jSONObjectOptJSONObject = null;
                    }
                    if (jSONObjectOptJSONObject == null || (strOptString3 = jSONObjectOptJSONObject.optString("EVENT_ORIGIN_FEATURE")) == null) {
                        strOptString3 = "";
                    }
                    if (jSONObjectOptJSONObject == null || (strOptString4 = jSONObjectOptJSONObject.optString("enter_method")) == null) {
                        strOptString4 = "";
                    }
                    if (jSONObjectOptJSONObject == null || (strOptString5 = jSONObjectOptJSONObject.optString("enter_from_merge")) == null) {
                        strOptString5 = "";
                    }
                    if (jSONObjectOptJSONObject != null && (strOptString6 = jSONObjectOptJSONObject.optString("ecom_live_params")) != null) {
                        str = strOptString6;
                    }
                    HashMap<String, String> map = new HashMap<>();
                    if (strOptString3.length() != 0) {
                        map.put("EVENT_ORIGIN_FEATURE", strOptString3);
                    }
                    if (strOptString4.length() != 0) {
                        map.put("enter_method", strOptString4);
                    }
                    if (strOptString5.length() != 0) {
                        map.put("enter_from_merge", strOptString5);
                    }
                    if (str.length() != 0) {
                        map.put("ecom_live_params", str);
                    }
                    if (Intrinsics.areEqual("game", strOptString2)) {
                        floatWindowBusinessLine = FloatWindowBusinessLine.Game;
                    } else {
                        floatWindowBusinessLine = null;
                    }
                    IMiddlewareLiveVideoFloatWindowService iMiddlewareLiveVideoFloatWindowService = (IMiddlewareLiveVideoFloatWindowService) ServiceManager.LJIIJ(IMiddlewareLiveVideoFloatWindowService.class);
                    LiveAnnieXFragment liveAnnieXFragment = this;
                    FrameLayout frameLayout = mFloatView;
                    InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                    if (strOptString != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString);
                    }
                    innerFloatExtra.setEnterRoomId(longOrNull);
                    innerFloatExtra.setMute(zOptBoolean);
                    innerFloatExtra.setMobParams(map);
                    innerFloatExtra.setBusinessLine(floatWindowBusinessLine);
                    iMiddlewareLiveVideoFloatWindowService.showFloatWindow(liveAnnieXFragment, frameLayout, innerFloatExtra);
                    LiveAnnieXFragment liveAnnieXFragment2 = this;
                    if (liveAnnieXFragment2.mIsMute && !liveAnnieXFragment2.mIsLongMute) {
                        liveAnnieXFragment2.handleChangeMuteStatus(false);
                    }
                }
            });
        }
    }

    public final void handleChangeMuteStatus(boolean z) {
        if (z) {
            RxBus.LIZJ().LIZ(new LiveEvent(47));
        } else {
            RxBus.LIZJ().LIZ(new LiveEvent(48));
        }
        ((IMiddlewareLiveVideoFloatWindowService) ServiceManager.LJIIJ(IMiddlewareLiveVideoFloatWindowService.class)).toggleLiveAudio(z);
    }

    @Override // com.bytedance.android.annie.business.container.AnnieXLiveFragment
    public void handlePullStateChange(int i) {
        boolean z;
        C1538560q1z mAnnieXLiveFragmentModel = getMAnnieXLiveFragmentModel();
        if (mAnnieXLiveFragmentModel != null && mAnnieXLiveFragmentModel.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        getMAnnieXLiveFragmentModel();
        if (i != 3) {
            if (i == 4) {
                if (z && getCanShowFloatLive() && getMIsShowLiveFloatWindowNew()) {
                    hideLiveFloatWindow();
                }
                if (Intrinsics.areEqual((Object) null, "white")) {
                    Boolean bool = this.originLightStatusBar;
                    Boolean bool2 = Boolean.FALSE;
                    if (Intrinsics.areEqual(bool, bool2)) {
                        C0HJM.LJFF(getActivity());
                    } else {
                        C0HJM.LJI(getActivity(), bool2);
                    }
                    setMModStatusBar(false);
                    this.originLightStatusBar = null;
                } else if (Intrinsics.areEqual((Object) null, "black")) {
                    if (Intrinsics.areEqual(this.originLightStatusBar, Boolean.TRUE)) {
                        C0HJM.LJI(getActivity(), Boolean.FALSE);
                    } else {
                        C0HJM.LJFF(getActivity());
                    }
                    setMModStatusBar(false);
                    this.originLightStatusBar = null;
                }
            }
        } else {
            if (z && getCanShowFloatLive()) {
                showLiveFloatWindow(null);
            }
            if (Intrinsics.areEqual((Object) null, "white")) {
                if (this.originLightStatusBar == null) {
                    this.originLightStatusBar = Boolean.valueOf(isLightStatusBar());
                }
                C0HJM.LJFF(getActivity());
            } else if (Intrinsics.areEqual((Object) null, "black")) {
                if (this.originLightStatusBar == null) {
                    this.originLightStatusBar = Boolean.valueOf(isLightStatusBar());
                }
                C0HJM.LJI(getActivity(), Boolean.FALSE);
            }
            if (Intrinsics.areEqual(this.originLightStatusBar, Boolean.FALSE)) {
                setMModStatusBar(true);
            }
        }
        super.handlePullStateChange(i);
    }

    @Override // X.InterfaceC1421270myo
    public void setMuteStatus(boolean z, boolean z2) {
        this.mIsMute = z;
        this.mIsLongMute = z;
        handleChangeMuteStatus(z);
    }
}
