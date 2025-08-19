package X;

import Y.AConsumerS124S0100000_37;
import Y.AOSubscribeS768S0100000_19;
import Y.AObserverS249S0100000_19;
import Y.AObserverS267S0100000_37;
import android.content.Context;
import android.util.AttributeSet;
import android.util.Base64;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.bpea.cert.token.TokenCert;
import com.bytedance.bpea.core.BPEATransmit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.locallife.biz.common.utils.HostServiceUtilsKt;
import com.bytedance.locallife.dito.core.BaseDitoView;
import com.bytedance.locallife.model.poi.resp.PoiDetail;
import com.bytedance.locallife.model.poi.resp.PoiUgcBottomBarResponse;
import com.bytedance.locallife.poi.newdetail.api.PoiFeedApi;
import com.bytedance.locallife.poi.newdetail.widget.PoiInDoorBottomBar;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import defpackage.v2;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.Consumer;
import io.reactivex.schedulers.Schedulers;
import java.nio.charset.Charset;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.json.JSONObject;

/* renamed from: X.0zeK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1908290zeK extends BaseDitoView<C1909030zfW> implements InterfaceC20787516Fy {
    public PoiBundle v;
    public PoiDetail w;
    public C2226608hB x;
    public PoiInDoorBottomBar y;
    public final AnonymousClass0968 z;

    @Override // X.InterfaceC20787516Fy
    public final void BJ() {
    }

    @Override // X.InterfaceC20787516Fy
    public final void L8() {
    }

    public final void getLocationAndRequest() {
        boolean zTransmitTokenInfo = BPEATransmit.transmitTokenInfo("bpea-poi_in_door_bottom_bar", "");
        try {
            LJJJJIZL();
        } finally {
            if (zTransmitTokenInfo) {
                BPEATransmit.restore();
            }
        }
    }

    @Override // X.InterfaceC20787516Fy
    public final void kd() {
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        this.z.LIZ(this);
    }

    public final void LJJJJIZL() {
        String str;
        Single<PoiUgcBottomBarResponse> singleSubscribeOn;
        Single<PoiUgcBottomBarResponse> singleObserveOn;
        C1908300zeL c1908300zeLLJI = HostServiceUtilsKt.LJJIIZI().LJI(TokenCert.Companion.with("bpea-poi_in_door_bottom_bar"));
        if (!c1908300zeLLJI.LIZ()) {
            return;
        }
        String strValueOf = String.valueOf(c1908300zeLLJI.LIZ);
        Charset charset = Charsets.UTF_8;
        byte[] bytes = strValueOf.getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
        String strEncodeToString = Base64.encodeToString(bytes, 0);
        byte[] bytes2 = String.valueOf(c1908300zeLLJI.LIZIZ).getBytes(charset);
        Intrinsics.checkNotNullExpressionValue(bytes2, "getBytes(...)");
        String strEncodeToString2 = Base64.encodeToString(bytes2, 0);
        PoiFeedApi poiFeedApi = (PoiFeedApi) HostServiceUtilsKt.LJJIJLIJ().create(HostServiceUtilsKt.LJJIJLIJ().LIZIZ(), PoiFeedApi.class);
        if (strEncodeToString2 == null) {
            strEncodeToString2 = "";
        }
        if (strEncodeToString == null) {
            strEncodeToString = "";
        }
        PoiBundle poiBundle = this.v;
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        Single<PoiUgcBottomBarResponse> poiDetailBottom = poiFeedApi.getPoiDetailBottom(strEncodeToString2, strEncodeToString, str);
        if (poiDetailBottom != null && (singleSubscribeOn = poiDetailBottom.subscribeOn(Schedulers.io())) != null && (singleObserveOn = singleSubscribeOn.observeOn(AndroidSchedulers.mainThread())) != null) {
            singleObserveOn.subscribe(new AConsumerS124S0100000_37(this, 28), new Consumer() { // from class: X.04Z0
                @Override // io.reactivex.functions.Consumer
                public final /* bridge */ /* synthetic */ void accept(Object obj) {
                }
            });
        }
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView
    public final void onCreate() {
        PoiBundle poiBundle;
        PoiDetail poiDetail;
        super.onCreate();
        Object obj = getDitoViewModel().A.get("poi_bundle");
        C2226608hB c2226608hB = null;
        if (obj instanceof PoiBundle) {
            poiBundle = (PoiBundle) obj;
        } else {
            poiBundle = null;
        }
        this.v = poiBundle;
        Object obj2 = getDitoViewModel().A.get("poi_detail");
        if (obj2 instanceof PoiDetail) {
            poiDetail = (PoiDetail) obj2;
        } else {
            poiDetail = null;
        }
        this.w = poiDetail;
        Object obj3 = getDitoViewModel().A.get("skin_style");
        if (obj3 instanceof C2226608hB) {
            c2226608hB = (C2226608hB) obj3;
        }
        this.x = c2226608hB;
        getDataCenter().LJJJJIZL().observe(this, new AObserverS249S0100000_19(this, 7));
        Observable.create(new AOSubscribeS768S0100000_19(this, 0)).subscribeOn(Schedulers.computation()).subscribe();
        this.z.LIZIZ(this);
        getDataCenter().LJJJJZI(1, "poi_footer_card_refresh_event").observe(this, new AObserverS267S0100000_37(this, 126));
    }

    @Override // X.InterfaceC20787516Fy
    public void onImShareDialogEvent(boolean z) {
        C096R.onImShareDialogEvent(this, z);
    }

    @Override // X.InterfaceC20787516Fy
    public final void bK(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC20787516Fy
    public final void wn(C1001440c3f event) {
        Intrinsics.checkNotNullParameter(event, "event");
    }

    @Override // com.bytedance.locallife.dito.core.BaseDitoView, com.bytedance.locallife.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.b.lo.p.new1.com3.poi137", "com_bytedance_locallife_poi_newdetail_component_PoiInDoorBottomDitoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Override // X.InterfaceC20787516Fy
    public void onPoiComboCollectEvent(String str, String str2) {
        C096R.onPoiComboCollectEvent(this, str, str2);
    }

    @Override // X.InterfaceC20787516Fy
    public void onJsEvent(String eventName, JSONObject params) {
        String strOptString;
        PoiInDoorBottomBar poiInDoorBottomBar;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(params, "params");
        if (Intrinsics.areEqual(eventName, "poi_comment_page_back")) {
            JSONObject jSONObjectOptJSONObject = params.optJSONObject("data");
            String str = null;
            if (jSONObjectOptJSONObject != null) {
                strOptString = jSONObjectOptJSONObject.optString("poiID");
            } else {
                strOptString = null;
            }
            PoiBundle poiBundle = this.v;
            if (poiBundle != null) {
                str = poiBundle.poiId;
            }
            if (Intrinsics.areEqual(strOptString, str) && (poiInDoorBottomBar = this.y) != null) {
                poiInDoorBottomBar.f = true;
            }
        }
    }

    @Override // X.InterfaceC20787516Fy
    public void onAwemeVideoEvent(int i, String str, Object obj) {
        C096R.onAwemeVideoEvent(this, i, str, obj);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1908290zeK(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.z = HostServiceUtilsKt.LJIJI();
    }

    @Override // X.InterfaceC20787516Fy
    public void onCollectEvent(String str, int i, boolean z, boolean z2, String str2, int i2) {
        C096R.onCollectEvent(this, str, i, z, z2, str2, i2);
    }
}
