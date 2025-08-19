package X;

import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.widget.FrameLayout;
import com.bytedance.android.ec.hybrid.card.api.ECLynxCardErrorType;
import com.bytedance.android.ec.hybrid.card.api.ECLynxUpdateParam;
import com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle;
import com.bytedance.android.ec.hybrid.card.impl.ECLynxCard;
import com.bytedance.android.ec.hybrid.card.util.ECLynxCardPerfSession;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.android.shopping.store.tabkit.view.ECTabKitView;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.lynx.service.model.LynxServiceError;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.lynx.tasm.LynxView;
import com.lynx.tasm.behavior.ui.LynxBaseUI;
import defpackage.v2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mzr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C590960Mzr extends FrameLayout implements IECLynxCardLifeCycle {
    public final ECLynxCard a;
    public final ArrayList<IECLynxCardLifeCycle> b;
    public final HashMap<String, Object> c;
    public final HashMap<String, Object> d;

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRealSuccess() {
    }

    public final void setTabKitView(ECTabKitView eCTabKitView) {
    }

    public final ArrayList<IECLynxCardLifeCycle> getListener() {
        return this.b;
    }

    public final ECLynxCard getLynxCard() {
        return this.a;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onDestroy() {
        IECLynxCardLifeCycle.DefaultImpls.onDestroy(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadStart() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadStart(this);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onRuntimeReady() {
        IECLynxCardLifeCycle.DefaultImpls.onRuntimeReady(this);
    }

    public final ECTabKitView getTabKitView() {
        LynxBaseUI lynxBaseUIFindUIByIdSelector;
        LynxView lynxView;
        View viewOptView = this.a.optView();
        if ((viewOptView instanceof LynxView) && (lynxView = (LynxView) viewOptView) != null) {
            lynxBaseUIFindUIByIdSelector = lynxView.findUIByIdSelector("tabbar");
        } else {
            lynxBaseUIFindUIByIdSelector = null;
        }
        if (!(lynxBaseUIFindUIByIdSelector instanceof ECTabKitView)) {
            return null;
        }
        return (ECTabKitView) lynxBaseUIFindUIByIdSelector;
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onFirstScreen() {
        IECLynxCardLifeCycle.DefaultImpls.onFirstScreen(this);
        Iterator<IECLynxCardLifeCycle> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onFirstScreen();
        }
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadSuccess() {
        IECLynxCardLifeCycle.DefaultImpls.onLoadSuccess(this);
        Iterator<IECLynxCardLifeCycle> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onLoadSuccess();
        }
        getLayoutParams().height = -2;
        requestLayout();
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void createViewDuration(long j) {
        IECLynxCardLifeCycle.DefaultImpls.createViewDuration(this, j);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onCreateKitViewEnd(long j) {
        IECLynxCardLifeCycle.DefaultImpls.onCreateKitViewEnd(this, j);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onPreCreateView(boolean z) {
        IECLynxCardLifeCycle.DefaultImpls.onPreCreateView(this, z);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onReceivedError(LynxServiceError lynxServiceError) {
        IECLynxCardLifeCycle.DefaultImpls.onReceivedError(this, lynxServiceError);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetup(Map<String, ? extends Object> map) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetup(this, map);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingSetupPref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingSetupPref(this, eCLynxCardPerfSession);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTimingUpdatePref(ECLynxCardPerfSession eCLynxCardPerfSession) {
        IECLynxCardLifeCycle.DefaultImpls.onTimingUpdatePref(this, eCLynxCardPerfSession);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void useCache(String str) {
        IECLynxCardLifeCycle.DefaultImpls.useCache(this, str);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C590960Mzr(Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.a = new ECLynxCard();
        this.b = new ArrayList<>();
        HashMap<String, Object> map = new HashMap<>();
        this.c = map;
        HashMap<String, Object> map2 = new HashMap<>();
        map2.put("meta_info", map);
        this.d = map2;
    }

    @Override // android.view.View
    public final boolean onTouchEvent(MotionEvent motionEvent) {
        Boolean boolValueOf = Boolean.valueOf(super.onTouchEvent(motionEvent));
        if (boolValueOf != null) {
            boolean zBooleanValue = boolValueOf.booleanValue();
            try {
                if (ReplayContext.LJFF.LIZIZ && C0XNL.LIZLLL.LIZIZ()) {
                    v2.LIZJ(zBooleanValue, motionEvent, this);
                    return zBooleanValue;
                }
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.tab1.v.HybridTabLayout", "com_bytedance_android_shopping_store_tabkit_view_HybridTabLayout_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onTransDataTime(long j, long j2) {
        IECLynxCardLifeCycle.DefaultImpls.onTransDataTime(this, j, j2);
    }

    public final void LIZ(C603390Neo targetHomeTab, C603390Neo targetTab) {
        Intrinsics.checkNotNullParameter(targetHomeTab, "targetHomeTab");
        Intrinsics.checkNotNullParameter(targetTab, "targetTab");
        HashMap<String, Object> map = this.c;
        map.put("bottom_tab_data", GsonProtectorUtils.toJson(new Gson(), targetHomeTab));
        map.put("tab_data", GsonProtectorUtils.toJson(new Gson(), targetTab));
        this.a.updateData(ECLynxUpdateParam.Companion.fromMap(this.d), false);
    }

    @Override // com.bytedance.android.ec.hybrid.card.api.IECLynxCardLifeCycle
    public final void onLoadFailed(ECLynxCardErrorType type, Integer num, String str) {
        Intrinsics.checkNotNullParameter(type, "type");
        IECLynxCardLifeCycle.DefaultImpls.onLoadFailed(this, type, num, str);
        Iterator<IECLynxCardLifeCycle> it = this.b.iterator();
        while (it.hasNext()) {
            it.next().onLoadFailed(type, num, str);
        }
    }
}
