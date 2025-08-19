package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18MH, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C18MH extends C18MI {
    public final Map<String, Object> LJFF;
    public int LJI;

    @Override // X.C18MI, X.C21288218Cn, X.AbstractC21288118Cm
    public final /* bridge */ /* synthetic */ Object LIZ() {
        return LIZ();
    }

    @Override // X.C18MI, X.AbstractC21288118Cm
    public final /* bridge */ /* synthetic */ Object LIZIZ() {
        return LIZIZ();
    }

    @Override // X.C18MI
    /* renamed from: LIZLLL */
    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(LIZJ());
        sb.append(", type: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    @Override // X.C18MI
    /* renamed from: LJ */
    public final JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", LIZJ());
        jSONObject.put("type", this.LIZLLL);
        return jSONObject;
    }

    @Override // X.C18MI
    public final int LIZJ() {
        Object objCreateFailure;
        Object obj;
        JSONObject jSONObject;
        JSONArray jSONArray;
        Object obj2 = this.LJFF.get("total_count");
        if (obj2 == null) {
            obj2 = 0;
        }
        if (Intrinsics.areEqual(obj2, (Object) 0)) {
            return 10500;
        }
        int i = this.LJI;
        if (i == 0) {
            Object obj3 = null;
            try {
                Object obj4 = this.LJFF.get("pick_reasons");
                if ((obj4 instanceof JSONArray) && (jSONArray = (JSONArray) obj4) != null) {
                    obj = jSONArray.get(0);
                } else {
                    obj = null;
                }
                if ((obj instanceof JSONObject) && (jSONObject = (JSONObject) obj) != null) {
                    objCreateFailure = Integer.valueOf(JSONObjectProtectorUtils.getInt(jSONObject, "error_code"));
                } else {
                    objCreateFailure = null;
                }
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.ie.u.aw.com1.spl.log.poi198.sdk5", "gercod", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure)) {
                obj3 = objCreateFailure;
            }
            Integer num = (Integer) obj3;
            if (num == null) {
                return 0;
            }
            return num.intValue();
        }
        return i;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18MH(Map<String, ? extends Object> params) {
        super("SDK", 0);
        Intrinsics.checkNotNullParameter(params, "params");
        this.LJFF = params;
    }
}
