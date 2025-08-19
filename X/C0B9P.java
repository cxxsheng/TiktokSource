package X;

import com.bytedance.android.live.base.exception.ApiException;
import com.bytedance.android.live.base.exception.ApiServerException;
import com.bytedance.android.live.broadcast.preview.base.PreviewDataContext;
import com.bytedance.android.live.core.monitor.BaseMonitor;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.AFLambdaS390S0000000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0B9P, reason: invalid class name */
/* loaded from: classes52.dex */
public final class C0B9P extends PreviewDataContext {
    public static final /* synthetic */ KProperty<Object>[] f;
    public final C951570alE e = C1606420rnR.LIZ(this, Boolean.FALSE, AFLambdaS390S0000000_32.get$arr$(332));

    public final InterfaceC1162204Zt<Boolean> bl1() {
        return (InterfaceC1162204Zt) this.e.LIZ(this, f[0]);
    }

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C0B9P.class, "isSelected", "isSelected()Lcom/bytedance/live/datacontext/IMutableNonNull;", 0);
        Reflection.property1(propertyReference1Impl);
        f = new KProperty[]{propertyReference1Impl};
    }

    public final void cl1(Throwable th) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (th instanceof ApiServerException) {
            BaseMonitor.LJIILJJIL(jSONObject, "error_code", String.valueOf(((ApiException) th).getErrorCode()));
        }
        BaseMonitor.LJIILJJIL(jSONObject, "error_msg", th.toString());
    }

    public final void al1(String extra) throws JSONException {
        Object objCreateFailure;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        Intrinsics.checkNotNullParameter(extra, "extra");
        try {
            jsonElement = C0E5W.LIZLLL.parse(extra);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.vie1.pre50", "hciex", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (jsonElement != null && (asJsonObject = jsonElement.getAsJsonObject()) != null) {
            bl1().setValue(Boolean.valueOf(asJsonObject.get("is_selected").getAsBoolean()));
            objCreateFailure = Unit.INSTANCE;
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            if (thM1869exceptionOrNullimpl != null) {
                cl1(thM1869exceptionOrNullimpl);
            }
        }
    }
}
