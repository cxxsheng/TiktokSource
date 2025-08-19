package com.bytedance.android.annie.api.card;

import X.AnonymousClass0489;
import X.C0XNL;
import X.InterfaceC1418980mv7;
import X.InterfaceC1538090q1E;
import X.InterfaceC646602Xl;
import android.app.Activity;
import android.content.Context;
import android.net.Uri;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import com.bytedance.android.annie.api.card.IHybridComponent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.BaseStatefulMethod;
import com.bytedance.ies.web.jsbridge2.BaseStatelessMethod;
import com.bytedance.qss.common.catcher.CatcherTrace;
import defpackage.v2;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public abstract class HybridCard extends AnonymousClass0489 implements IHybridComponent {
    public boolean destroyedFlag;
    public boolean isLoaded;
    public boolean isPreRender;
    public boolean loadSuccess;
    public IHybridComponent mCurrentHybridComponent;
    public boolean mReleasedFlag;

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean canGoBack() {
        return false;
    }

    public boolean com_bytedance_android_annie_api_card_HybridCard__onTouchEvent$___twin___(MotionEvent motionEvent) {
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ String getBizKey();

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ Map getExtraPerfInfo() {
        return null;
    }

    public abstract /* synthetic */ <T extends InterfaceC646602Xl> T getService(Class<? extends T> cls);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ void goBack() {
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void hide() {
    }

    public boolean isAnnieXCard() {
        return false;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public /* bridge */ /* synthetic */ boolean isPopup() {
        return false;
    }

    public void loadSchema(Uri schema, Map<String, ? extends Object> map) {
        Intrinsics.checkNotNullParameter(schema, "schema");
    }

    public abstract void onPause();

    public abstract void onRedirectSuccess(String str);

    public abstract void onResume();

    @Override // X.AnonymousClass0489, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        return com_bytedance_android_annie_api_card_HybridCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(this, motionEvent);
    }

    public void registerCrashMonitor() {
    }

    public void registerLynxLifecycleCallback(InterfaceC1538090q1E lynxCallback) {
        Intrinsics.checkNotNullParameter(lynxCallback, "lynxCallback");
    }

    public abstract /* synthetic */ <T extends InterfaceC646602Xl> void registerService(Class<? extends InterfaceC646602Xl> cls, T t2);

    public void registerWebLifecycleCallback(InterfaceC1538090q1E webCallback) {
        Intrinsics.checkNotNullParameter(webCallback, "webCallback");
    }

    public abstract void setCustomMonitorKey(CardCustomMonitorKey cardCustomMonitorKey, Object obj);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setOnScrollChangeListener(IHybridComponent.IOnScrollChangeListener l) {
        Intrinsics.checkNotNullParameter(l, "l");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void show() {
    }

    public abstract void showErrorPage(Function0<Unit> function0, String str);

    public void unRegisterCrashMonitor() {
    }

    public abstract void updateActivity(Activity activity);

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public abstract /* synthetic */ void updateGlobalProps(Map<String, ? extends Object> map);

    public abstract boolean updateParam(String str, Object obj);

    public void updateScreenMetrics(int i, int i2) {
    }

    public abstract void visibleChange(boolean z, String str);

    public final boolean getDestroyedFlag() {
        return this.destroyedFlag;
    }

    public final boolean getLoadSuccess() {
        return this.loadSuccess;
    }

    public final IHybridComponent getMCurrentHybridComponent() {
        return this.mCurrentHybridComponent;
    }

    public final boolean getMReleasedFlag() {
        return this.mReleasedFlag;
    }

    public final boolean isLoaded() {
        return this.isLoaded;
    }

    public final boolean isPreRender() {
        return this.isPreRender;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void addOnPreDrawListener() {
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.addOnPreDrawListener();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void close() {
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.close();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void release() {
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.release();
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public String containerId() {
        String strContainerId;
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent == null || (strContainerId = iHybridComponent.containerId()) == null) {
            return "";
        }
        return strContainerId;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public View getHybridView() {
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            return iHybridComponent.getHybridView();
        }
        return null;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public IHybridComponent.HybridType hybridType() {
        IHybridComponent.HybridType hybridType;
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent == null || (hybridType = iHybridComponent.hybridType()) == null) {
            return IHybridComponent.HybridType.H5;
        }
        return hybridType;
    }

    public final void setDestroyedFlag(boolean z) {
        this.destroyedFlag = z;
    }

    public final void setLoadSuccess(boolean z) {
        this.loadSuccess = z;
    }

    public final void setMCurrentHybridComponent(IHybridComponent iHybridComponent) {
        this.mCurrentHybridComponent = iHybridComponent;
    }

    public final void setMReleasedFlag(boolean z) {
        this.mReleasedFlag = z;
    }

    public final void setPreRender(boolean z) {
        this.isPreRender = z;
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void reloadTemplate(Map<String, ? extends Object> map) {
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.reloadTemplate(map);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void setJSBridgeListener(InterfaceC1418980mv7 listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.setJSBridgeListener(listener);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void updateData(Map<String, ? extends Object> data) {
        Intrinsics.checkNotNullParameter(data, "data");
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.updateData(data);
        }
    }

    @Override // X.AnonymousClass0489, X.InterfaceC1486820ogX
    public void setRadius(float f) {
        if (hybridType() == IHybridComponent.HybridType.LYNX) {
            super.setRadius(f);
            return;
        }
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent == null) {
            return;
        }
        iHybridComponent.setRadius(f);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HybridCard(Context context) {
        this(context, null, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void load(String str, Map<String, ? extends Object> map) {
        this.isLoaded = true;
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.load(str, map);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public HybridCard(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public void registerMethod(String name, BaseStatefulMethod.Provider method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.registerMethod(name, method);
        }
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <T> void sendJsEvent(String name, T data) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.sendJsEvent(name, data);
        }
    }

    public static boolean com_bytedance_android_annie_api_card_HybridCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent(HybridCard hybridCard, MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(hybridCard.com_bytedance_android_annie_api_card_HybridCard__onTouchEvent$___twin___(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, hybridCard);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.api.car.HybridCard", "com_bytedance_android_annie_api_card_HybridCard_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.annie.api.card.IHybridComponent
    public <P, R> void registerMethod(String name, BaseStatelessMethod<P, R> method) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(method, "method");
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent != null) {
            iHybridComponent.registerMethod(name, method);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HybridCard(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // X.AnonymousClass0489, X.InterfaceC1486820ogX
    public void setRadius(float f, float f2, float f3, float f4) {
        if (hybridType() == IHybridComponent.HybridType.LYNX) {
            super.setRadius(f, f2, f3, f4);
            return;
        }
        IHybridComponent iHybridComponent = this.mCurrentHybridComponent;
        if (iHybridComponent == null) {
            return;
        }
        iHybridComponent.setRadius(f, f2, f3, f4);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void loadSchema$default(HybridCard hybridCard, Uri uri, Map map, int i, Object obj) {
        if (obj == null) {
            if ((i & 2) != 0) {
                map = null;
            }
            hybridCard.loadSchema(uri, map);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: loadSchema");
    }
}
