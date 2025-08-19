package com.bytedance.android.ec.hybrid.ui;

import X.C0O5A;
import X.C0O5E;
import X.C0O5F;
import X.C0O5J;
import android.animation.ValueAnimator;
import android.app.Activity;
import android.content.Context;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.GlobalProxyLancet;
import com.bytedance.android.ec.hybrid.card.event.ECEventCenter;
import com.bytedance.android.ec.hybrid.card.event.ECJs2NativeEvent;
import com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber;
import com.bytedance.android.ec.hybrid.list.util.CommonUtilKt;
import com.bytedance.android.ec.hybrid.ui.ECMallHoleOverMaskLayer;
import com.bytedance.common.utility.Logger;
import com.bytedance.forest.utils.LoaderUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.lynx.react.bridge.Dynamic;
import com.lynx.react.bridge.ReadableMap;
import com.lynx.react.bridge.ReadableType;
import com.lynx.tasm.EventEmitter;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.LynxUIMethod;
import com.lynx.tasm.behavior.ui.view.UISimpleView;
import com.lynx.tasm.event.LynxDetailEvent;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.UUID;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECLynxMediaWrapperView extends UISimpleView<ECMediaWrapperForLynx> {
    public static final C0O5E Companion = new Object() { // from class: X.0O5E
    };
    public String curMediaType;
    public final ECJsEventSubscriber deepFeedFiltersSubscriber;
    public String enterId;
    public ECMallHoleOverMaskLayer overMaskLayer;
    public String transitionElementId;
    public View transitionView;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ECLynxMediaWrapperView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.deepFeedFiltersSubscriber = new ECJsEventSubscriber() { // from class: X.0N3w
            @Override // com.bytedance.android.ec.hybrid.card.event.ECJsEventSubscriber
            public void onReceiveJsEvent(ECJs2NativeEvent jsEvent) {
                String str;
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                Map<String, Object> params = jsEvent.getParams();
                String str2 = "";
                Object objLJ = null;
                if (params != null) {
                    objLJ = CommonUtilKt.LJ("", "filters", params);
                }
                if ((objLJ instanceof String) && (str = (String) objLJ) != null) {
                    str2 = str;
                }
                if (str2.length() > 0) {
                    this.LIZ.sendCustomEvents("updateFilters", MapsKt__MapsKt.mutableMapOf(TuplesKt.to("filters", str2)));
                }
                ECEventCenter.unregisterJsEventSubscriber("ec.event.deepFeedFilters", this);
            }
        };
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public ECMediaWrapperForLynx createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new ECMediaWrapperForLynx(context);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v4, types: [android.view.View] */
    @LynxUIMethod
    public final void enterDetail(ReadableMap readableMap) {
        HashMap<String, Object> hashMap;
        String str;
        String string;
        if (readableMap != null && (hashMap = readableMap.toHashMap()) != null) {
            hashMap.put("jsb_end_time", Long.valueOf(System.currentTimeMillis()));
            Object obj = hashMap.get("schema");
            if ((obj instanceof String) && (str = (String) obj) != null) {
                this.transitionView = getView();
                String str2 = this.transitionElementId;
                if (str2 != null && str2.length() > 0) {
                    string = this.transitionElementId;
                } else {
                    string = UUID.randomUUID().toString();
                }
                this.enterId = string;
                if (str.length() > 0) {
                    ((ECMediaWrapperForLynx) getView()).LIZIZ(this.transitionView, this.enterId, hashMap);
                    if (Intrinsics.areEqual(this.curMediaType, ECMediaType.DEEP_FEED.getType())) {
                        ECEventCenter eCEventCenter = ECEventCenter.LIZ;
                        ECEventCenter.registerJsEventSubscriber$default("ec.event.deepFeedFilters", this.deepFeedFiltersSubscriber, "ec_mall_deep_feed", 0L, null, 24, null);
                    }
                }
            }
        }
    }

    @LynxUIMethod
    public final void hideGlobalMask(ReadableMap readableMap) {
        long jLongValue;
        float fFloatValue;
        float fFloatValue2;
        C0O5A overMask = parseOverMask(readableMap);
        if (overMask != null) {
            Long l = overMask.LJ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 300;
            }
            float[] fArr = new float[2];
            Float f = overMask.LIZJ;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.4f;
            }
            fArr[0] = fFloatValue;
            Float f2 = overMask.LIZLLL;
            if (f2 != null) {
                fFloatValue2 = f2.floatValue();
            } else {
                fFloatValue2 = 0.0f;
            }
            fArr[1] = fFloatValue2;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            valueAnimatorOfFloat.setRepeatCount(0);
            valueAnimatorOfFloat.setDuration(jLongValue);
            ECMallHoleOverMaskLayer eCMallHoleOverMaskLayer = this.overMaskLayer;
            if (eCMallHoleOverMaskLayer != null) {
                Intrinsics.checkNotNull(valueAnimatorOfFloat);
                eCMallHoleOverMaskLayer.startOverMaskAnimation(valueAnimatorOfFloat);
            }
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ECLynxMediaWrapperView_hideGlobalMask");
            transmitHandler.postDelayed(new Runnable() { // from class: X.0O5B
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    ECMallHoleOverMaskLayer eCMallHoleOverMaskLayer2 = this.a.overMaskLayer;
                    if (eCMallHoleOverMaskLayer2 != null) {
                        eCMallHoleOverMaskLayer2.dismissAllowingStateLoss();
                    }
                    this.a.overMaskLayer = null;
                }
            }, jLongValue);
            return;
        }
        ECMallHoleOverMaskLayer eCMallHoleOverMaskLayer2 = this.overMaskLayer;
        if (eCMallHoleOverMaskLayer2 != null) {
            eCMallHoleOverMaskLayer2.dismissAllowingStateLoss();
        }
        this.overMaskLayer = null;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "aweme")
    public final void setAweme(Dynamic dynamic) {
        ReadableType type;
        ReadableType type2;
        String strName = null;
        if (dynamic != null && (type2 = dynamic.getType()) != null && C0O5F.LIZ[type2.ordinal()] == 1) {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(dynamic.asString())) {
                ECMediaWrapperForLynx eCMediaWrapperForLynx = (ECMediaWrapperForLynx) getView();
                String strAsString = dynamic.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
                eCMediaWrapperForLynx.setAweme(strAsString);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setAweme: Not supported aweme type: ");
        if (dynamic != null && (type = dynamic.getType()) != null) {
            strName = type.name();
        }
        sb.append(strName);
        Logger.e("ECLynxMediaWrapperView", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "livedata")
    public final void setLiveData(Dynamic dynamic) {
        ReadableType type;
        ReadableType type2;
        String strName = null;
        if (dynamic != null && (type2 = dynamic.getType()) != null && C0O5F.LIZ[type2.ordinal()] == 1) {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(dynamic.asString())) {
                ECMediaWrapperForLynx eCMediaWrapperForLynx = (ECMediaWrapperForLynx) getView();
                String strAsString = dynamic.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
                eCMediaWrapperForLynx.setLiveData(strAsString);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setLiveData: Not supported LiveData type: ");
        if (dynamic != null && (type = dynamic.getType()) != null) {
            strName = type.name();
        }
        sb.append(strName);
        Logger.e("ECLynxMediaWrapperView", StringBuilderCache.release(sb));
    }

    @LynxProp(name = "transition_element_id")
    public final void setTransitionElementId(Dynamic dynamic) {
        ReadableType type;
        ReadableType type2;
        String strName = null;
        if (dynamic != null && (type2 = dynamic.getType()) != null && C0O5F.LIZ[type2.ordinal()] == 1) {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(dynamic.asString())) {
                this.transitionElementId = dynamic.asString();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setTransitionElementId: Not supported id type: ");
        if (dynamic != null && (type = dynamic.getType()) != null) {
            strName = type.name();
        }
        sb.append(strName);
        Logger.e("ECLynxMediaWrapperView", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "mediatype")
    public final void setType(Dynamic dynamic) {
        ReadableType type;
        ReadableType type2;
        String strName = null;
        if (dynamic != null && (type2 = dynamic.getType()) != null && C0O5F.LIZ[type2.ordinal()] == 1) {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(dynamic.asString())) {
                ECMediaWrapperForLynx eCMediaWrapperForLynx = (ECMediaWrapperForLynx) getView();
                String strAsString = dynamic.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
                eCMediaWrapperForLynx.setMediaType(strAsString);
                this.curMediaType = dynamic.asString();
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setMediaType: Not supported data type: ");
        if (dynamic != null && (type = dynamic.getType()) != null) {
            strName = type.name();
        }
        sb.append(strName);
        Logger.e("ECLynxMediaWrapperView", StringBuilderCache.release(sb));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxProp(name = "videodata")
    public final void setVideoData(Dynamic dynamic) {
        ReadableType type;
        ReadableType type2;
        String strName = null;
        if (dynamic != null && (type2 = dynamic.getType()) != null && C0O5F.LIZ[type2.ordinal()] == 1) {
            if (LoaderUtils.INSTANCE.isNotNullOrEmpty(dynamic.asString())) {
                ECMediaWrapperForLynx eCMediaWrapperForLynx = (ECMediaWrapperForLynx) getView();
                String strAsString = dynamic.asString();
                Intrinsics.checkNotNullExpressionValue(strAsString, "asString(...)");
                eCMediaWrapperForLynx.setVideoData(strAsString);
                return;
            }
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setVideoData: Not supported video data type: ");
        if (dynamic != null && (type = dynamic.getType()) != null) {
            strName = type.name();
        }
        sb.append(strName);
        Logger.e("ECLynxMediaWrapperView", StringBuilderCache.release(sb));
    }

    private final C0O5A parseOverMask(ReadableMap readableMap) {
        HashMap<String, Object> mapAsHashMap;
        String str;
        Integer numValueOf;
        Float fValueOf;
        Float fValueOf2;
        Long l;
        double dDoubleValue;
        double dDoubleValue2;
        Double d;
        Double d2;
        Double d3;
        Double d4;
        Double d5;
        if (readableMap == null || (mapAsHashMap = readableMap.asHashMap()) == null) {
            return null;
        }
        Object obj = mapAsHashMap.get("color");
        if (obj instanceof String) {
            str = (String) obj;
        } else {
            str = null;
        }
        Object obj2 = mapAsHashMap.get("radius");
        if ((obj2 instanceof Double) && (d5 = (Double) obj2) != null) {
            numValueOf = Integer.valueOf((int) d5.doubleValue());
        } else {
            numValueOf = null;
        }
        Object obj3 = mapAsHashMap.get("startAlpha");
        if ((obj3 instanceof Double) && (d4 = (Double) obj3) != null) {
            fValueOf = Float.valueOf((float) d4.doubleValue());
        } else {
            fValueOf = null;
        }
        Object obj4 = mapAsHashMap.get("endAlpha");
        if ((obj4 instanceof Double) && (d3 = (Double) obj4) != null) {
            fValueOf2 = Float.valueOf((float) d3.doubleValue());
        } else {
            fValueOf2 = null;
        }
        Object obj5 = mapAsHashMap.get("animationDuration");
        if (obj5 instanceof Long) {
            l = (Long) obj5;
        } else {
            l = null;
        }
        Object obj6 = mapAsHashMap.get("maxDuration");
        if ((obj6 instanceof Double) && (d2 = (Double) obj6) != null) {
            dDoubleValue = d2.doubleValue();
        } else {
            dDoubleValue = 3000.0d;
        }
        long j = (long) dDoubleValue;
        Object obj7 = mapAsHashMap.get("minHeight");
        if ((obj7 instanceof Double) && (d = (Double) obj7) != null) {
            dDoubleValue2 = d.doubleValue();
        } else {
            dDoubleValue2 = 0.0d;
        }
        return new C0O5A(str, numValueOf, fValueOf, fValueOf2, l, j, (int) dDoubleValue2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @LynxUIMethod
    public final void showGlobalMask(ReadableMap readableMap) {
        FragmentActivity fragmentActivity;
        FragmentManager supportFragmentManager;
        float fFloatValue;
        float fFloatValue2;
        long jLongValue;
        C0O5A overMask = parseOverMask(readableMap);
        if (overMask == null || !getVisibility()) {
            return;
        }
        LynxContext lynxContext = getLynxContext();
        Intrinsics.checkNotNullExpressionValue(lynxContext, "getLynxContext(...)");
        Activity activity = lynxContext.getActivity();
        if ((activity instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) activity) != null && (supportFragmentManager = fragmentActivity.getSupportFragmentManager()) != null) {
            float[] fArr = new float[2];
            Float f = overMask.LIZJ;
            if (f != null) {
                fFloatValue = f.floatValue();
            } else {
                fFloatValue = 0.0f;
            }
            fArr[0] = fFloatValue;
            Float f2 = overMask.LIZLLL;
            if (f2 != null) {
                fFloatValue2 = f2.floatValue();
            } else {
                fFloatValue2 = 0.4f;
            }
            fArr[1] = fFloatValue2;
            ValueAnimator valueAnimatorOfFloat = ValueAnimator.ofFloat(fArr);
            valueAnimatorOfFloat.setRepeatCount(0);
            Long l = overMask.LJ;
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 300;
            }
            valueAnimatorOfFloat.setDuration(jLongValue);
            T view = getView();
            Intrinsics.checkNotNullExpressionValue(view, "getView(...)");
            ECMediaWrapperForLynx eCMediaWrapperForLynx = (ECMediaWrapperForLynx) view;
            Integer num = overMask.LIZIZ;
            String str = overMask.LIZ;
            if (str == null) {
                str = "#FFFFFF";
            }
            ECMallHoleOverMaskLayer eCMallHoleOverMaskLayer = new ECMallHoleOverMaskLayer(new C0O5J(str, eCMediaWrapperForLynx, num, valueAnimatorOfFloat, overMask.LJI));
            this.overMaskLayer = eCMallHoleOverMaskLayer;
            eCMallHoleOverMaskLayer.show(supportFragmentManager, "ec_hole_over_mask_layer");
            if (overMask.LJFF > 0) {
                TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
                QmiHandler.setName2(transmitHandler, "ECLynxMediaWrapperView_showGlobalMask");
                transmitHandler.postDelayed(new Runnable() { // from class: X.0O5C
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        ECMallHoleOverMaskLayer eCMallHoleOverMaskLayer2 = this.a.overMaskLayer;
                        if (eCMallHoleOverMaskLayer2 != null) {
                            eCMallHoleOverMaskLayer2.dismissAllowingStateLoss();
                        }
                        this.a.overMaskLayer = null;
                    }
                }, overMask.LJFF);
            }
        }
    }

    public final void sendCustomEvents(String str, Map<String, ? extends Object> map) {
        EventEmitter eventEmitter;
        int sign = getSign();
        if (map == null) {
            map = new LinkedHashMap<>();
        }
        LynxDetailEvent lynxDetailEvent = new LynxDetailEvent(sign, str, map);
        LynxContext lynxContext = getLynxContext();
        if (lynxContext != null && (eventEmitter = lynxContext.getEventEmitter()) != null) {
            eventEmitter.sendCustomEvent(lynxDetailEvent);
        }
    }
}
