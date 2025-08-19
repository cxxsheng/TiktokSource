package Y;

import X.C1537090pzc;
import X.C1565780qjt;
import X.C1565790qju;
import X.C1891780zDh;
import X.C607202Ih;
import X.C618202Mn;
import X.InterfaceC1565800qjv;
import com.bytedance.android.latch.internal.LatchStateHolder;
import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.ss.android.ugc.aweme.commercialize.depend.CommercialFlowFeedDependImpl;
import com.ss.android.ugc.aweme.feed.model.AwemeRawAd;
import com.ss.android.ugc.aweme.live.model.appoint.LiveCancelAppointmentResp;
import com.ss.android.ugc.aweme.live.model.appoint.LiveMakeAppointmentResp;
import io.reactivex.functions.Consumer;
import io.reactivex.subjects.BehaviorSubject;
import io.reactivex.subjects.PublishSubject;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes26.dex */
public class AConsumerS145S0300000_31 implements Consumer {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
            case 2:
                accept$2(this, obj);
                break;
            case 3:
                accept$3(this, obj);
                break;
        }
    }

    public static final void accept$1(AConsumerS145S0300000_31 aConsumerS145S0300000_31, Object obj) throws JSONException {
        LatchStateHolder.JsonPath jsonPath = (LatchStateHolder.JsonPath) aConsumerS145S0300000_31.l0;
        while (!Intrinsics.areEqual(jsonPath, LatchStateHolder.JsonPath.LIZJ)) {
            obj = C607202Ih.LIZ(TuplesKt.to(jsonPath.LIZ, obj));
            jsonPath = jsonPath.LIZIZ;
            if (jsonPath == null) {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        JSONObject diffObject = C607202Ih.LIZ(TuplesKt.to("data", obj));
        BehaviorSubject<JSONObject> behaviorSubject = ((C1537090pzc) aConsumerS145S0300000_31.l1).i;
        JSONObject value = behaviorSubject.getValue();
        if (value != null) {
            JSONObject jSONObject = value;
            Intrinsics.checkNotNullExpressionValue(diffObject, "diffObject");
            C607202Ih.LIZJ(jSONObject, diffObject);
            behaviorSubject.onNext(jSONObject);
            ((C1537090pzc) aConsumerS145S0300000_31.l1).g.onNext(new Pair<>(C618202Mn.LIZJ((JSONObject) aConsumerS145S0300000_31.l2), diffObject));
            ((C1537090pzc) aConsumerS145S0300000_31.l1).h.decrementAndGet();
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public static final void accept$2(AConsumerS145S0300000_31 aConsumerS145S0300000_31, Object obj) {
        C1565780qjt c1565780qjtLJJLIIIJLJLI;
        LiveCancelAppointmentResp liveCancelAppointmentResp = (LiveCancelAppointmentResp) obj;
        ((CommercialFlowFeedDependImpl) aConsumerS145S0300000_31.l0).LIZ = false;
        if (liveCancelAppointmentResp != null && (c1565780qjtLJJLIIIJLJLI = liveCancelAppointmentResp.LJJLIIIJLJLI()) != null) {
            AwemeRawAd awemeRawAd = (AwemeRawAd) aConsumerS145S0300000_31.l1;
            InterfaceC1565800qjv interfaceC1565800qjv = (InterfaceC1565800qjv) aConsumerS145S0300000_31.l2;
            Integer numLIZ = c1565780qjtLJJLIIIJLJLI.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 1) {
                DmtToast.makeNeutralToast(C1891780zDh.LIZ(), awemeRawAd.getCancelToast()).show();
                interfaceC1565800qjv.onCancelClick();
            } else {
                DmtToast.makeNeutralToast(C1891780zDh.LIZ(), awemeRawAd.getAppointmentFailToast()).show();
            }
        }
    }

    public static final void accept$3(AConsumerS145S0300000_31 aConsumerS145S0300000_31, Object obj) {
        C1565790qju c1565790qjuLJJLIIIJLJLI;
        LiveMakeAppointmentResp liveMakeAppointmentResp = (LiveMakeAppointmentResp) obj;
        ((CommercialFlowFeedDependImpl) aConsumerS145S0300000_31.l0).LIZ = false;
        if (liveMakeAppointmentResp != null && (c1565790qjuLJJLIIIJLJLI = liveMakeAppointmentResp.LJJLIIIJLJLI()) != null) {
            AwemeRawAd awemeRawAd = (AwemeRawAd) aConsumerS145S0300000_31.l1;
            InterfaceC1565800qjv interfaceC1565800qjv = (InterfaceC1565800qjv) aConsumerS145S0300000_31.l2;
            Integer numLIZ = c1565790qjuLJJLIIIJLJLI.LIZ();
            if (numLIZ != null && numLIZ.intValue() == 1) {
                DmtToast.makeNeutralToast(C1891780zDh.LIZ(), awemeRawAd.getAppointmentToast()).show();
                interfaceC1565800qjv.LIZ();
            } else {
                DmtToast.makeNeutralToast(C1891780zDh.LIZ(), awemeRawAd.getAppointmentFailToast()).show();
            }
        }
    }

    public static final void accept$0(AConsumerS145S0300000_31 aConsumerS145S0300000_31, Object obj) throws JSONException {
        LatchStateHolder.JsonPath jsonPath = (LatchStateHolder.JsonPath) aConsumerS145S0300000_31.l0;
        while (!Intrinsics.areEqual(jsonPath, LatchStateHolder.JsonPath.LIZJ)) {
            obj = C607202Ih.LIZ(TuplesKt.to(jsonPath.LIZ, obj));
            jsonPath = jsonPath.LIZIZ;
            if (jsonPath == null) {
                "Required value was null.".toString();
                throw new IllegalArgumentException("Required value was null.");
            }
        }
        JSONObject diffObject = C607202Ih.LIZ(TuplesKt.to("data", obj));
        BehaviorSubject<JSONObject> behaviorSubject = ((LatchStateHolder) aConsumerS145S0300000_31.l1).i;
        JSONObject value = behaviorSubject.getValue();
        if (value != null) {
            JSONObject jSONObject = value;
            Intrinsics.checkNotNullExpressionValue(diffObject, "diffObject");
            C607202Ih.LIZJ(jSONObject, diffObject);
            behaviorSubject.onNext(jSONObject);
            PublishSubject<Pair<String, JSONObject>> publishSubject = ((LatchStateHolder) aConsumerS145S0300000_31.l1).k;
            String string = JSONObjectProtectorUtils.getString((JSONObject) aConsumerS145S0300000_31.l2, "__callback_id");
            Intrinsics.checkNotNullExpressionValue(string, "this.getString(\"__callback_id\")");
            publishSubject.onNext(new Pair<>(string, diffObject));
            if (((LatchStateHolder) aConsumerS145S0300000_31.l1).j.decrementAndGet() == 0) {
                ((LatchStateHolder) aConsumerS145S0300000_31.l1).d.invoke();
                return;
            }
            return;
        }
        "Required value was null.".toString();
        throw new IllegalArgumentException("Required value was null.");
    }

    public AConsumerS145S0300000_31(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }
}
