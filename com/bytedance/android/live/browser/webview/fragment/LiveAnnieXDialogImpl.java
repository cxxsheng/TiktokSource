package com.bytedance.android.live.browser.webview.fragment;

import X.C0HJM;
import X.C1482250oZA;
import X.C1482260oZB;
import X.C1538560q1z;
import X.InterfaceC1421270myo;
import X.InterfaceC1421370myy;
import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.MotionEvent;
import android.view.Window;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog;
import com.bytedance.android.anniex.base.container.IPopupContainer;
import com.bytedance.android.live.browser.webview.fragment.LiveAnnieXDialogImpl;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.chatroom.event.LiveEvent;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.android.livesdkapi.depend.model.FloatWindowBusinessLine;
import com.bytedance.android.livesdkapi.model.InnerContextEntity;
import com.bytedance.android.livesdkapi.service.IMiddlewareLiveVideoFloatWindowService;
import com.bytedance.android.livesdkapi.view.IVideoFloatManager;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS328S0000000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveAnnieXDialogImpl extends Fragment implements ILiveAnnieXDialog, IVideoFloatManager.AutoFloatEnable, InterfaceC1421370myy, InterfaceC1421270myo {
    public Activity activity;
    public IPopupContainer container;
    public C1538560q1z mAnnieXLiveFragmentModel;
    public boolean mEnablePullUpAdapterStatusBar;
    public FrameLayout mFloatView;
    public boolean mIsLongMute;
    public boolean mIsMute;
    public boolean mIsShowLiveFloatWindowNew;
    public boolean mModStatusBar;
    public Boolean originLightStatusBar;
    public final Boolean fixFloatWindowShowStatus = C1482250oZA.LIZ.getValue();
    public final Lazy canShowFloatLive$delegate = LazyKt__LazyJVMKt.lazy(AFLambdaS328S0000000_30.get$arr$(268));

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public String getRequestPage() {
        return "LiveAnnieFragment";
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public boolean isAutoFloatEnable() {
        return true;
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public void onDestroyProxy() {
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public boolean pullUpAdapterStatusBar() {
        return true;
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public boolean getModStatusBar() {
        return this.mModStatusBar;
    }

    @Override // com.bytedance.android.livesdkapi.view.IVideoFloatManager.AutoFloatEnable
    public void finish() {
        IPopupContainer iPopupContainer = this.container;
        if (iPopupContainer != null) {
            iPopupContainer.close();
        }
    }

    @Override // X.InterfaceC1421370myy
    public boolean isShowLiveFloatWindow() {
        return getMIsShowLiveFloatWindowNew();
    }

    private final boolean getCanShowFloatLive() {
        return ((Boolean) this.canShowFloatLive$delegate.getValue()).booleanValue();
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public boolean needAdapterStatusBarColor() {
        if (this.mEnablePullUpAdapterStatusBar && pullUpAdapterStatusBar()) {
            return true;
        }
        return false;
    }

    private final boolean getMIsShowLiveFloatWindowNew() {
        if (this.fixFloatWindowShowStatus.booleanValue()) {
            return ((IMiddlewareLiveVideoFloatWindowService) ServiceManager.LJIIJ(IMiddlewareLiveVideoFloatWindowService.class)).isFloatWindowShowing();
        }
        return this.mIsShowLiveFloatWindowNew;
    }

    private final void initFloatLive() {
        IPopupContainer iPopupContainer = this.container;
        if (iPopupContainer != null) {
            iPopupContainer.registerWeakHolder(InterfaceC1421370myy.class, this);
        }
        IPopupContainer iPopupContainer2 = this.container;
        if (iPopupContainer2 != null) {
            iPopupContainer2.registerWeakHolder(InterfaceC1421270myo.class, this);
        }
    }

    private final boolean isLightStatusBar() {
        Window window;
        Activity activity = this.activity;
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
        final FrameLayout frameLayout = this.mFloatView;
        if (frameLayout != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0Zuw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ((IMiddlewareLiveVideoFloatWindowService) ServiceManager.LJIIJ(IMiddlewareLiveVideoFloatWindowService.class)).hideFloatWindow(this.a, frameLayout);
                }
            });
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public void onDestroyViewProxy() {
        if (getMIsShowLiveFloatWindowNew()) {
            hideLiveFloatWindow();
        }
        if (this.mIsMute && !this.mIsLongMute) {
            handleChangeMuteStatus(false);
        }
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public void onActivityCreatedProxy(Bundle bundle) {
        initFloatLive();
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public void setModStatusBar(boolean z) {
        this.mModStatusBar = z;
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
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
        final FrameLayout frameLayout = this.mFloatView;
        if (frameLayout != null) {
            MainThreadPostUtils.LJ(new Runnable() { // from class: X.0Zut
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
                    LiveAnnieXDialogImpl liveAnnieXDialogImpl = this;
                    FrameLayout frameLayout2 = frameLayout;
                    InnerContextEntity.InnerFloatExtra innerFloatExtra = new InnerContextEntity.InnerFloatExtra();
                    if (strOptString != null) {
                        longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(strOptString);
                    }
                    innerFloatExtra.setEnterRoomId(longOrNull);
                    innerFloatExtra.setMute(zOptBoolean);
                    innerFloatExtra.setMobParams(map);
                    innerFloatExtra.setBusinessLine(floatWindowBusinessLine);
                    iMiddlewareLiveVideoFloatWindowService.showFloatWindow(liveAnnieXDialogImpl, frameLayout2, innerFloatExtra);
                    LiveAnnieXDialogImpl liveAnnieXDialogImpl2 = this;
                    if (liveAnnieXDialogImpl2.mIsMute && !liveAnnieXDialogImpl2.mIsLongMute) {
                        liveAnnieXDialogImpl2.handleChangeMuteStatus(false);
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

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public void handlePullStateChange(int i) {
        boolean z;
        C1538560q1z c1538560q1z = this.mAnnieXLiveFragmentModel;
        if (c1538560q1z != null && c1538560q1z.LIZJ()) {
            z = true;
        } else {
            z = false;
        }
        if (i != 3) {
            if (i == 4) {
                if (z && getCanShowFloatLive() && getMIsShowLiveFloatWindowNew()) {
                    hideLiveFloatWindow();
                }
                if (Intrinsics.areEqual((Object) null, "white")) {
                    Boolean bool = this.originLightStatusBar;
                    Boolean bool2 = Boolean.FALSE;
                    if (Intrinsics.areEqual(bool, bool2)) {
                        C0HJM.LJFF(this.activity);
                    } else {
                        C0HJM.LJI(this.activity, bool2);
                    }
                    this.mModStatusBar = false;
                    this.originLightStatusBar = null;
                    return;
                }
                if (!Intrinsics.areEqual((Object) null, "black")) {
                    return;
                }
                if (Intrinsics.areEqual(this.originLightStatusBar, Boolean.TRUE)) {
                    C0HJM.LJI(this.activity, Boolean.FALSE);
                } else {
                    C0HJM.LJFF(this.activity);
                }
                this.mModStatusBar = false;
                this.originLightStatusBar = null;
                return;
            }
            return;
        }
        if (z && getCanShowFloatLive()) {
            showLiveFloatWindow(null);
        }
        if (Intrinsics.areEqual((Object) null, "white")) {
            if (this.originLightStatusBar == null) {
                this.originLightStatusBar = Boolean.valueOf(isLightStatusBar());
            }
            C0HJM.LJFF(this.activity);
        } else if (Intrinsics.areEqual((Object) null, "black")) {
            if (this.originLightStatusBar == null) {
                this.originLightStatusBar = Boolean.valueOf(isLightStatusBar());
            }
            C0HJM.LJI(this.activity, Boolean.FALSE);
        }
        if (!Intrinsics.areEqual(this.originLightStatusBar, Boolean.FALSE)) {
            return;
        }
        this.mModStatusBar = true;
    }

    @Override // X.InterfaceC1421270myo
    public void setMuteStatus(boolean z, boolean z2) {
        this.mIsMute = z;
        this.mIsLongMute = z;
        handleChangeMuteStatus(z);
    }

    @Override // com.bytedance.android.annie.container.dialog.ILiveAnnieXDialog
    public void attach(FrameLayout floatView, IPopupContainer container, ISchemaModel annieXLiveFragmentModel, boolean z) {
        C1538560q1z c1538560q1z;
        Intrinsics.checkNotNullParameter(floatView, "floatView");
        Intrinsics.checkNotNullParameter(container, "container");
        Intrinsics.checkNotNullParameter(annieXLiveFragmentModel, "annieXLiveFragmentModel");
        this.mFloatView = floatView;
        this.container = container;
        Activity activity = null;
        if (annieXLiveFragmentModel instanceof C1538560q1z) {
            c1538560q1z = (C1538560q1z) annieXLiveFragmentModel;
        } else {
            c1538560q1z = null;
        }
        this.mAnnieXLiveFragmentModel = c1538560q1z;
        this.mEnablePullUpAdapterStatusBar = z;
        Context context = container.getWeakContext().get();
        if (context instanceof Activity) {
            activity = (Activity) context;
        }
        this.activity = activity;
    }
}
