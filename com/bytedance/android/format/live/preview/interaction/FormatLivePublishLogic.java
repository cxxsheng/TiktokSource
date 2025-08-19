package com.bytedance.android.format.live.preview.interaction;

import X.C0MAP;
import X.C12M5;
import X.C1637570sbg;
import X.C20540215Iv;
import X.C2277211Dy0;
import X.C2277551DyY;
import X.C2277561DyZ;
import X.C2277571Dya;
import X.C2277581Dyb;
import X.C2277641Dyh;
import X.C2277701Dyn;
import X.C2277901Dz7;
import X.C2277931DzA;
import X.C945080aal;
import X.InterfaceC1162204Zt;
import X.InterfaceC1162704Zy;
import X.InterfaceC1702306eo;
import Y.AConsumerS136S0100000_49;
import android.content.Context;
import com.bytedance.android.format.api.FormatApi;
import com.bytedance.android.format.live.FormatLiveEvent$FormatCommonEvent;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveLogServiceLogic;
import com.bytedance.android.format.live.rips.servicelogic.FormatLiveServiceLogic;
import com.bytedance.android.format.model.FormatLivePlayInfo;
import com.bytedance.android.format.model.PublishInteractPlayResponse;
import com.bytedance.android.format.utils.FormatUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.dux.toast.PopupToast;
import com.bytedance.ies.xbridge.event.Event;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.rips.BasicRipsLogic;
import com.ss.android.ugc.aweme.rips.InjectionAware;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.util.HashMap;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS33S1400000_49;
import kotlin.jvm.internal.ALambdaS521S0200000_49;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes46.dex */
public final class FormatLivePublishLogic extends BasicRipsLogic<C20540215Iv> {
    public static final /* synthetic */ KProperty<Object>[] $$delegatedProperties;
    public static final C2277571Dya Companion;
    public Disposable disposable;
    public final ReadOnlyProperty formatLiveServiceLogic$delegate;
    public final ReadOnlyProperty logServiceLogic$delegate;

    private final FormatLiveServiceLogic getFormatLiveServiceLogic() {
        return (FormatLiveServiceLogic) this.formatLiveServiceLogic$delegate.getValue(this, $$delegatedProperties[0]);
    }

    public final FormatLiveLogServiceLogic getLogServiceLogic() {
        return (FormatLiveLogServiceLogic) this.logServiceLogic$delegate.getValue(this, $$delegatedProperties[1]);
    }

    @Override // com.ss.android.ugc.aweme.rips.BasicRipsLogic
    public void onDestroy() {
        super.onDestroy();
        Disposable disposable = this.disposable;
        if (disposable != null) {
            disposable.dispose();
        }
    }

    /* JADX WARN: Type inference failed for: r0v4, types: [X.1Dya] */
    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(FormatLivePublishLogic.class, "formatLiveServiceLogic", "getFormatLiveServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl);
        PropertyReference1Impl propertyReference1Impl2 = new PropertyReference1Impl(FormatLivePublishLogic.class, "logServiceLogic", "getLogServiceLogic()Lcom/bytedance/android/format/live/rips/servicelogic/FormatLiveLogServiceLogic;", 0);
        Reflection.property1(propertyReference1Impl2);
        $$delegatedProperties = new KProperty[]{propertyReference1Impl, propertyReference1Impl2};
        Companion = new Object() { // from class: X.1Dya
        };
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v6, types: [T, com.bytedance.dux.toast.PopupToast] */
    /* JADX WARN: Type inference failed for: r1v2, types: [X.1DoP] */
    public final void publish() {
        final String value;
        final int iIntValue;
        final C2277641Dyh value2;
        final C2277641Dyh value3;
        Observable<C12M5<PublishInteractPlayResponse>> observableError;
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyGl1;
        C2277931DzA c2277931DzA2;
        InterfaceC1162704Zy<C2277641Dyh> interfaceC1162704ZyFl1;
        C2277931DzA c2277931DzA3;
        InterfaceC1162204Zt<Integer> interfaceC1162204ZtKl1;
        C2277931DzA c2277931DzA4;
        InterfaceC1702306eo<String> interfaceC1702306eoZl1;
        FormatLiveServiceLogic formatLiveServiceLogic = getFormatLiveServiceLogic();
        if (formatLiveServiceLogic == null || (c2277931DzA4 = formatLiveServiceLogic.c) == null || (interfaceC1702306eoZl1 = c2277931DzA4.zl1()) == null || (value = interfaceC1702306eoZl1.getValue()) == null) {
            value = "";
        }
        FormatLiveServiceLogic formatLiveServiceLogic2 = getFormatLiveServiceLogic();
        if (formatLiveServiceLogic2 != null && (c2277931DzA3 = formatLiveServiceLogic2.c) != null && (interfaceC1162204ZtKl1 = c2277931DzA3.Kl1()) != null) {
            iIntValue = interfaceC1162204ZtKl1.getValue().intValue();
        } else {
            iIntValue = 0;
        }
        FormatLiveServiceLogic formatLiveServiceLogic3 = getFormatLiveServiceLogic();
        if (formatLiveServiceLogic3 != null && (c2277931DzA2 = formatLiveServiceLogic3.c) != null && (interfaceC1162704ZyFl1 = c2277931DzA2.fl1()) != null) {
            value2 = interfaceC1162704ZyFl1.getValue();
        } else {
            value2 = null;
        }
        FormatLiveServiceLogic formatLiveServiceLogic4 = getFormatLiveServiceLogic();
        if (formatLiveServiceLogic4 != null && (c2277931DzA = formatLiveServiceLogic4.c) != null && (interfaceC1162704ZyGl1 = c2277931DzA.gl1()) != null) {
            value3 = interfaceC1162704ZyGl1.getValue();
        } else {
            value3 = null;
        }
        final Ref.ObjectRef objectRef = new Ref.ObjectRef();
        ?? LIZ = C0MAP.LIZ((Context) getInjectionAware().get(Context.class, null), "作品发布中", new DuxToast.onLoadingCancelListener() { // from class: X.0MCz
            @Override // com.bytedance.dux.toast.DuxToast.onLoadingCancelListener
            public final void LIZ(PopupToast popupToast) {
                PopupToast popupToast2 = objectRef.element;
                if (popupToast2 != null) {
                    popupToast2.dismiss();
                }
            }
        });
        objectRef.element = LIZ;
        LIZ.allowClickable();
        PopupToast popupToast = (PopupToast) objectRef.element;
        if (popupToast != null) {
            popupToast.LIZ();
        }
        FormatApi formatApi = C2277901Dz7.LIZ;
        ?? r1 = new Object(value, iIntValue, value3, value2) { // from class: X.1DoP

            @SerializedName("play_id")
            public final String LIZ;

            @SerializedName("task_type")
            public final int LIZIZ;

            @SerializedName("bgm")
            public final C2277641Dyh LIZJ;

            @SerializedName("bg_image")
            public final C2277641Dyh LIZLLL;

            public final boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                if (!(obj instanceof C2271261DoP)) {
                    return false;
                }
                C2271261DoP c2271261DoP = (C2271261DoP) obj;
                return Intrinsics.areEqual(this.LIZ, c2271261DoP.LIZ) && this.LIZIZ == c2271261DoP.LIZIZ && Intrinsics.areEqual(this.LIZJ, c2271261DoP.LIZJ) && Intrinsics.areEqual(this.LIZLLL, c2271261DoP.LIZLLL);
            }

            public final int hashCode() {
                int iHashCode = ((this.LIZ.hashCode() * 31) + this.LIZIZ) * 31;
                C2277641Dyh c2277641Dyh = this.LIZJ;
                int iHashCode2 = (iHashCode + (c2277641Dyh == null ? 0 : c2277641Dyh.hashCode())) * 31;
                C2277641Dyh c2277641Dyh2 = this.LIZLLL;
                return iHashCode2 + (c2277641Dyh2 != null ? c2277641Dyh2.hashCode() : 0);
            }

            public final String toString() {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("PublishInteractPlayRequest(playId=");
                sb.append(this.LIZ);
                sb.append(", taskType=");
                sb.append(this.LIZIZ);
                sb.append(", bgm=");
                sb.append(this.LIZJ);
                sb.append(", bgImage=");
                sb.append(this.LIZLLL);
                sb.append(')');
                return StringBuilderCache.release(sb);
            }

            {
                Intrinsics.checkNotNullParameter(value, "playId");
                this.LIZ = value;
                this.LIZIZ = iIntValue;
                this.LIZJ = value3;
                this.LIZLLL = value2;
            }
        };
        FormatApi formatApi2 = C2277901Dz7.LIZ;
        if (formatApi2 == 0 || (observableError = formatApi2.publishInteractPlay(r1)) == null) {
            observableError = Observable.error(new IllegalStateException("formatApi is null"));
            Intrinsics.checkNotNullExpressionValue(observableError, "error(...)");
        }
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        this.disposable = observableError.compose(new C945080aal()).subscribe(new AConsumerS136S0100000_49((Function1) new ALambdaS33S1400000_49(objectRef, (Ref.ObjectRef<PopupToast>) this, (FormatLivePublishLogic) value, (String) value2, value3, (C2277641Dyh) 2), 12), new AConsumerS136S0100000_49((Function1) new ALambdaS521S0200000_49(objectRef, (Ref.ObjectRef<PopupToast>) this, (FormatLivePublishLogic) 3), 12));
        mobClickEvent(value2, value3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FormatLivePublishLogic(InjectionAware injectionAware) {
        super(injectionAware);
        Intrinsics.checkNotNullParameter(injectionAware, "injectionAware");
        this.formatLiveServiceLogic$delegate = getInjectionAware().LJI(this, FormatLiveServiceLogic.class, null);
        this.logServiceLogic$delegate = getInjectionAware().LJIIIZ(this, FormatLiveLogServiceLogic.class, null);
    }

    public final void sendEventToWebview(String status) {
        Intrinsics.checkNotNullParameter(status, "status");
        if (Intrinsics.areEqual(status, "success")) {
            EventBusWrapper.post(new FormatLiveEvent$FormatCommonEvent(FormatLiveEvent$FormatCommonEvent.CODE.EXIT_BY_PUBLISH_SUCCESS));
        }
        Event event = new Event("format_live_preview_publish", System.currentTimeMillis(), null);
        event.setMapParams(MapsKt__MapsKt.mapOf(TuplesKt.to("status", status), TuplesKt.to("publish_type", "publish")));
        EventCenter.enqueueEvent(event);
    }

    private final void mobClickEvent(C2277641Dyh c2277641Dyh, C2277641Dyh c2277641Dyh2) {
        C2277931DzA c2277931DzA;
        InterfaceC1162704Zy<FormatLivePlayInfo> interfaceC1162704ZyOl1;
        FormatLivePlayInfo value;
        C2277701Dyn c2277701DynLIZIZ;
        C2277701Dyn c2277701DynLIZIZ2;
        FormatLiveServiceLogic formatLiveServiceLogic = getFormatLiveServiceLogic();
        if (formatLiveServiceLogic != null && (c2277931DzA = formatLiveServiceLogic.c) != null && (interfaceC1162704ZyOl1 = c2277931DzA.ol1()) != null && (value = interfaceC1162704ZyOl1.getValue()) != null) {
            FormatLiveLogServiceLogic logServiceLogic = getLogServiceLogic();
            HashMap map = new HashMap();
            TransmitHandler transmitHandler = FormatUtil.LIZ;
            map.put("production_type", FormatUtil.LJII(value.getTaskType()));
            map.put("production_name", FormatUtil.LJIIIZ(value));
            map.put("click_type", "publish");
            C2277581Dyb interactPlayData = value.getInteractPlayData();
            if (interactPlayData != null && (c2277701DynLIZIZ2 = interactPlayData.LIZIZ()) != null) {
                map.put("play_script_id", String.valueOf(c2277701DynLIZIZ2.LJFF()));
            }
            logServiceLogic.LJIIZILJ("format_production_preview_page_click", map);
            FormatLiveLogServiceLogic logServiceLogic2 = getLogServiceLogic();
            HashMap map2 = new HashMap();
            map2.put("production_type", FormatUtil.LJII(value.getTaskType()));
            map2.put("production_name", FormatUtil.LJIIIZ(value));
            C2277581Dyb interactPlayData2 = value.getInteractPlayData();
            if (interactPlayData2 != null && (c2277701DynLIZIZ = interactPlayData2.LIZIZ()) != null) {
                map2.put("play_script_id", String.valueOf(c2277701DynLIZIZ.LJFF()));
            }
            map2.put("scene_tab_name", "avatar_interactive");
            if (c2277641Dyh != null) {
                map2.put("background_id", String.valueOf(c2277641Dyh.LIZLLL()));
            }
            if (c2277641Dyh2 != null) {
                map2.put("music_id", String.valueOf(c2277641Dyh2.LIZJ()));
            }
            logServiceLogic2.LJIIZILJ("format_production_publish", map2);
        }
    }

    public final void updatePlayInfo(String str, C2277641Dyh c2277641Dyh, C2277641Dyh c2277641Dyh2) {
        C2277581Dyb interactPlayData;
        C2277551DyY c2277551DyYLIZJ;
        FormatLivePlayInfo formatLivePlayInfoLIZ = C2277211Dy0.LIZ(str);
        if (formatLivePlayInfoLIZ != null && (interactPlayData = formatLivePlayInfoLIZ.getInteractPlayData()) != null && (c2277551DyYLIZJ = interactPlayData.LIZJ()) != null) {
            c2277551DyYLIZJ.LJFF(c2277641Dyh2);
            C2277561DyZ c2277561DyZ = new C2277561DyZ();
            c2277561DyZ.LIZIZ(c2277641Dyh);
            c2277551DyYLIZJ.LJI(c2277561DyZ);
        }
    }
}
