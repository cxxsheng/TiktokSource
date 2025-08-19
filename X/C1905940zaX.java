package X;

import Y.AObjectS174S0100000_37;
import android.content.Context;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.bytedance.android.replay.ReplayContext;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.aweme.tempo.api.ILoaderDelegate;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.newdetail.component.AssignComponentByGecko;
import com.ss.android.ugc.aweme.newdetail.component.PoiTempoView;
import com.ss.android.ugc.aweme.poi.model.PoiBundle;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import defpackage.v2;
import kotlin.jvm.internal.Intrinsics;
import org.greenrobot.eventbus.Subscribe;
import org.json.JSONException;
import org.json.JSONObject;

@AssignComponentByGecko(bundle = "headInfo/template", channel = "poi_detail_dito_dsl")
/* renamed from: X.0zaX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1905940zaX extends PoiTempoView {
    public boolean Q;
    public final AObjectS174S0100000_37 R;
    public final AObjectS174S0100000_37 S;

    @Override // com.ss.android.ugc.aweme.newdetail.component.PoiTempoView, com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onCreate() {
        super.onCreate();
        EventBusWrapper.register(this);
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void onDestroy() {
        super.onDestroy();
        EventBusWrapper.unregister(this);
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJI() throws JSONException {
        super.LJJJJI();
        getDataCenter().LJJJJZ(1, "poiHeadShowPics").observe(this, this.R);
        getDataCenter().LJJJJZ(1, "ugc_comment_intent_action").observe(this, this.S);
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView
    public final void LJJJJJL() {
        super.LJJJJJL();
        getDataCenter().LJJJJZ(1, "poiHeadShowPics").removeObserver(this.R);
        getDataCenter().LJJJJZ(1, "ugc_comment_intent_action").removeObserver(this.S);
    }

    @Override // com.ss.android.ugc.aweme.newdetail.component.PoiTempoView, com.ss.android.ugc.aweme.newdetail.component.DitoTempoView, com.bytedance.ies.ugc.aweme.dito.core.BaseDitoView, com.bytedance.ies.ugc.aweme.dito.baseview.RoundFrameLayout, android.view.View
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
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.new1.com3.PoiHeadInfoRefactorTempoView", "com_ss_android_ugc_aweme_newdetail_component_PoiHeadInfoRefactorTempoView_com_bytedance_android_replay_business_touch_TouchEventLancet_onTouchEvent", "java/lang/Exception", ProfileManager.VERSION);
            }
            return zBooleanValue;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Boolean");
    }

    @Subscribe
    public final void onGoodsDialogEvent(C1905980zab event) throws JSONException {
        String str;
        Intrinsics.checkNotNullParameter(event, "event");
        if (event.LIZIZ) {
            LJJLI();
            return;
        }
        LJJLIIIIJ();
        LJJL();
        if (this.Q) {
            return;
        }
        String str2 = event.LIZ;
        PoiBundle poiBundle = getPoiBundle();
        if (poiBundle != null) {
            str = poiBundle.poiId;
        } else {
            str = null;
        }
        if (!TextUtils.equals(str2, str)) {
            return;
        }
        this.Q = true;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "project");
        String str3 = getDitoViewModel().y.get("dito_trace_session_id");
        if (str3 == null) {
            str3 = "";
        }
        jSONObject.put("trace_session_id", str3);
        ILoaderDelegate delegate = getDelegate();
        if (delegate == null) {
            return;
        }
        delegate.LJFF("doIntentAction", C396601Zh.LIZ(jSONObject));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1905940zaX(Context context, AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        Intrinsics.checkNotNullParameter(context, "context");
        this.R = new AObjectS174S0100000_37(this, 70);
        this.S = new AObjectS174S0100000_37(this, 71);
    }
}
