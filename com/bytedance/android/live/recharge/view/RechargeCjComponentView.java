package com.bytedance.android.live.recharge.view;

import X.C1641050shI;
import X.C21145217iB;
import X.C21146517iO;
import X.C21154017jb;
import X.C21160317kc;
import X.C21163017l3;
import X.C21223317um;
import X.C279740Ar3;
import X.InterfaceC21156717k2;
import X.InterfaceC21157517kA;
import X.InterfaceC21157917kE;
import X.InterfaceC21184017oR;
import X.InterfaceC405430FoI;
import android.app.Activity;
import android.content.Context;
import android.graphics.Rect;
import android.view.View;
import com.GlobalProxyLancet;
import com.android.ttcjpaysdk.base.service.IErrorInfo;
import com.android.ttcjpaysdk.base.service.IHostApi;
import com.android.ttcjpaysdk.base.service.IPayLifecycle;
import com.android.ttcjpaysdk.base.service.ITTCJPayComponent;
import com.android.ttcjpaysdk.base.service.PayMsg;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.recharge.view.RechargeCjComponentView;
import com.bytedance.android.livesdkapi.depend.model.IDiamondRenderDataInfo;
import com.bytedance.android.livesdkapi.depend.model.IPrePayCashierInfo;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.shadow.ShadowNode;
import com.lynx.tasm.behavior.ui.LynxUI;
import com.lynx.tasm.event.EventsListener;
import com.lynx.tasm.event.LynxCustomEvent;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.math.MathKt__MathJVMKt;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class RechargeCjComponentView extends LynxUI<View> {
    public static final /* synthetic */ int f = 0;
    public View a;
    public ITTCJPayComponent b;
    public Integer c;
    public Set<String> d;
    public String e;

    static {
        C1641050shI.LIZ(66);
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        InterfaceC21184017oR interfaceC21184017oRLJI = C21160317kc.LJI(C21163017l3.LIZIZ());
        String str = this.e;
        if (str == null) {
            str = "";
        }
        interfaceC21184017oRLJI.release(str);
        this.e = null;
        this.b = null;
        this.d = null;
        this.a = null;
        this.c = null;
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void onPropsUpdated() {
        CJShadowNode cJShadowNode;
        super.onPropsUpdated();
        this.mView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = this.mView.getMeasuredHeight();
        LynxContext lynxContext = getLynxContext();
        ShadowNode shadowNodeFindShadowNodeBySign = null;
        if (lynxContext != null) {
            shadowNodeFindShadowNodeBySign = lynxContext.findShadowNodeBySign(getSign());
        }
        if ((shadowNodeFindShadowNodeBySign instanceof CJShadowNode) && (cJShadowNode = (CJShadowNode) shadowNodeFindShadowNodeBySign) != null) {
            float f2 = measuredHeight;
            if (cJShadowNode.a != f2 && f2 >= 0.0f) {
                cJShadowNode.a = f2;
                cJShadowNode.markDirty();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RechargeCjComponentView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void setEvents(Map<String, EventsListener> map) {
        Set<String> setKeySet;
        super.setEvents(map);
        if (map != null) {
            setKeySet = map.keySet();
        } else {
            setKeySet = null;
        }
        this.d = setKeySet;
    }

    @LynxProp(name = "panel-height")
    public final void setPanelHeight(double d) {
        if (d > 0.0d) {
            this.c = Integer.valueOf(MathKt__MathJVMKt.roundToInt(d));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        View payView;
        Intrinsics.checkNotNullParameter(context, "context");
        ITTCJPayComponent iTTCJPayComponentLJJJJ = C21160317kc.LJI(C21163017l3.LIZIZ()).LJJJJ(new IPayLifecycle() { // from class: X.0Upy
            @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
            public final void onInitEnd(IErrorInfo iErrorInfo) {
            }

            @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
            public final void onInitStart() {
            }

            @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
            public final void onRefreshEnd(IErrorInfo iErrorInfo) {
            }

            @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
            public final void onRefreshStart() {
            }

            @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
            public final void onPayMethodChange() {
                RechargeCjComponentView rechargeCjComponentView = this.LIZ;
                int i = RechargeCjComponentView.f;
                rechargeCjComponentView.sendEvent("PayMethodChange", new LinkedHashMap());
            }

            @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
            public final void onConfirm(IErrorInfo iErrorInfo) {
                Integer numValueOf;
                RechargeCjComponentView rechargeCjComponentView = this.LIZ;
                Pair[] pairArr = new Pair[2];
                String msg = null;
                if (iErrorInfo != null) {
                    numValueOf = Integer.valueOf(iErrorInfo.getCode());
                } else {
                    numValueOf = null;
                }
                pairArr[0] = TuplesKt.to("code", numValueOf);
                if (iErrorInfo != null) {
                    msg = iErrorInfo.getMsg();
                }
                pairArr[1] = TuplesKt.to("msg", msg);
                rechargeCjComponentView.sendEvent("PayConfirm", MapsKt__MapsKt.mutableMapOf(pairArr));
            }

            @Override // com.android.ttcjpaysdk.base.service.IPayLifecycle
            public final void onPayMsgUpdate(Map<PayMsg, ? extends Object> map) {
                Map<String, Object> mutableMap;
                RechargeCjComponentView rechargeCjComponentView = this.LIZ;
                if (map != null) {
                    LinkedHashMap linkedHashMap = new LinkedHashMap(MapsKt__MapsJVMKt.mapCapacity(map.size()));
                    Iterator<T> it = map.entrySet().iterator();
                    while (it.hasNext()) {
                        Map.Entry entry = (Map.Entry) it.next();
                        linkedHashMap.put(((PayMsg) entry.getKey()).toString(), entry.getValue());
                    }
                    mutableMap = MapsKt__MapsKt.toMutableMap(linkedHashMap);
                } else {
                    mutableMap = null;
                }
                rechargeCjComponentView.sendEvent("PayMsgUpdate", mutableMap);
            }
        }, new IHostApi() { // from class: X.17oS
            @Override // com.android.ttcjpaysdk.base.service.IHostApi
            public final void clickConfirmBtn() {
                RechargeCjComponentView rechargeCjComponentView = this.LIZ;
                int i = RechargeCjComponentView.f;
                rechargeCjComponentView.sendEvent("ClickConfirmBtn", new LinkedHashMap());
            }

            @Override // com.android.ttcjpaysdk.base.service.IHostApi
            public final void fetchRenderData() {
                RechargeCjComponentView rechargeCjComponentView = this.LIZ;
                int i = RechargeCjComponentView.f;
                rechargeCjComponentView.sendEvent("FetchRenderData", new LinkedHashMap());
            }

            @Override // com.android.ttcjpaysdk.base.service.IHostApi
            public final int getPageHeight() {
                Integer num = this.LIZ.c;
                if (num != null) {
                    return num.intValue();
                }
                return 470;
            }

            @Override // com.android.ttcjpaysdk.base.service.IHostApi
            public final Activity getContext() {
                Activity activity = this.LIZ.getLynxContext().getActivity();
                if (activity != null) {
                    return activity;
                }
                throw new RuntimeException("context not activity!");
            }
        });
        this.b = iTTCJPayComponentLJJJJ;
        if (iTTCJPayComponentLJJJJ != null) {
            payView = iTTCJPayComponentLJJJJ.getPayView(new JSONObject());
        } else {
            payView = null;
        }
        this.a = payView;
        if (payView == null) {
            View view = new View(context);
            UtilityKotlinExtentionsKt.LJIJI(view);
            return view;
        }
        return payView;
    }

    @LynxProp(name = "render-info")
    public final void setRenderInfo(String str) {
        Object objCreateFailure;
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString;
        JSONObject dynamicBizParams;
        boolean zRefresh;
        if (str == null) {
            return;
        }
        try {
            ITTCJPayComponent iTTCJPayComponent = this.b;
            if (iTTCJPayComponent != null) {
                zRefresh = iTTCJPayComponent.refresh(new JSONObject(str));
            } else {
                zRefresh = false;
            }
            objCreateFailure = Boolean.valueOf(zRefresh);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.rec5.v.RechargeCjComponentView", "setRenderInfo", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Boolean bool = Boolean.FALSE;
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            objCreateFailure = bool;
        }
        boolean zBooleanValue = ((Boolean) objCreateFailure).booleanValue();
        Pair[] pairArr = new Pair[2];
        pairArr[0] = TuplesKt.to("is_success", C279740Ar3.LIZIZ(zBooleanValue));
        ITTCJPayComponent iTTCJPayComponent2 = this.b;
        if (iTTCJPayComponent2 == null || (dynamicBizParams = iTTCJPayComponent2.getDynamicBizParams()) == null || (strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(dynamicBizParams)) == null) {
            strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = "";
        }
        pairArr[1] = TuplesKt.to("caijing_pay_params", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        sendEvent("RefreshResult", MapsKt__MapsKt.mutableMapOf(pairArr));
    }

    @LynxProp(name = Scene.SCENE_SERVICE)
    public final void setCurrentScene(String scene) {
        String renderData;
        String renderData2;
        String renderData3;
        IDiamondRenderDataInfo iDiamondRenderDataInfo;
        InterfaceC21157917kE<InterfaceC21156717k2> interfaceC21157917kELJI;
        InterfaceC21156717k2 value;
        IPrePayCashierInfo iPrePayCashierInfoLJII;
        Intrinsics.checkNotNullParameter(scene, "scene");
        ITTCJPayComponent iTTCJPayComponent = this.b;
        if (iTTCJPayComponent == null) {
            return;
        }
        boolean z = true;
        if (scene.length() > 0 && C21160317kc.LJI(C21163017l3.LIZIZ()).LIZ(scene) == null) {
            this.e = scene;
            C21160317kc.LJI(C21163017l3.LIZIZ()).LJJLI(scene, iTTCJPayComponent);
            if (Intrinsics.areEqual(this.e, "custom_recharge")) {
                InterfaceC21157517kA interfaceC21157517kALIZ = C21154017jb.LIZ();
                Map<Long, IDiamondRenderDataInfo> renderDataMap = null;
                if (interfaceC21157517kALIZ != null && (interfaceC21157917kELJI = interfaceC21157517kALIZ.LJI()) != null && (value = interfaceC21157917kELJI.getValue()) != null && (iPrePayCashierInfoLJII = value.LJII()) != null) {
                    renderDataMap = iPrePayCashierInfoLJII.getRenderDataMap();
                }
                String str = "";
                if (renderDataMap == null || (iDiamondRenderDataInfo = renderDataMap.get(0L)) == null || (renderData = iDiamondRenderDataInfo.getRenderData()) == null) {
                    renderData = "";
                }
                if (C21145217iB.LIZ.getEnableCache() && renderData.length() == 0) {
                    InterfaceC405430FoI interfaceC405430FoI = C21146517iO.LIZ.get(0L);
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("cache write, price: ");
                    sb.append(0L);
                    sb.append(", data is null: ");
                    if (interfaceC405430FoI != null && (renderData3 = interfaceC405430FoI.getRenderData()) != null && renderData3.length() != 0) {
                        z = false;
                    }
                    sb.append(z);
                    C21223317um.LIZ("Recharge/PreCashierInfoMemoryCache", StringBuilderCache.release(sb));
                    if (interfaceC405430FoI != null && (renderData2 = interfaceC405430FoI.getRenderData()) != null) {
                        str = renderData2;
                    }
                    renderData = str;
                }
                setRenderInfo(renderData);
            }
        }
    }

    public final void sendEvent(String str, Map<String, Object> map) {
        Set<String> set = this.d;
        if (set != null && set.contains(str)) {
            getLynxContext().getEventEmitter().sendCustomEvent(new LynxCustomEvent(getSign(), str, map));
        }
    }

    @Override // com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void updateLayoutInfo(int i, int i2, int i3, int i4, int i5, int i6, int i7, int i8, int i9, int i10, int i11, int i12, int i13, int i14, int i15, int i16, Rect rect) {
        CJShadowNode cJShadowNode;
        this.mView.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
        int measuredHeight = this.mView.getMeasuredHeight();
        LynxContext lynxContext = getLynxContext();
        ShadowNode shadowNodeFindShadowNodeBySign = null;
        if (lynxContext != null) {
            shadowNodeFindShadowNodeBySign = lynxContext.findShadowNodeBySign(getSign());
        }
        if ((shadowNodeFindShadowNodeBySign instanceof CJShadowNode) && (cJShadowNode = (CJShadowNode) shadowNodeFindShadowNodeBySign) != null) {
            float f2 = measuredHeight;
            if (cJShadowNode.a != f2 && f2 >= 0.0f) {
                cJShadowNode.a = f2;
                cJShadowNode.markDirty();
            }
        }
        super.updateLayoutInfo(i, i2, i3, measuredHeight, i5, i6, i7, i8, i9, i10, i11, i12, i13, i14, i15, i16, rect);
    }
}
