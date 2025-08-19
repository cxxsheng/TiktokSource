package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18Vu, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21338318Vu extends C21288218Cn {
    public String LIZLLL;
    public String LJ;
    public int LJFF;
    public int LJI;
    public int LJII;

    @Override // X.C21288218Cn, X.AbstractC21288118Cm
    public final Object LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("style: ");
        sb.append(this.LJ);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21288118Cm
    public final Object LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("style_id", this.LJFF);
        jSONObject.put("style_name", this.LJ);
        jSONObject.put("transit_name", this.LIZLLL);
        int i = this.LJII;
        if (i != -1) {
            jSONObject.put("transit_error", i);
        } else {
            jSONObject.put("transit_success", true);
        }
        int i2 = this.LJI;
        if (i2 != -1) {
            jSONObject.put("style_error", i2);
            return jSONObject;
        }
        jSONObject.put("style_success", true);
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C21338318Vu(String traceKey) {
        super(traceKey);
        Intrinsics.checkNotNullParameter(traceKey, "traceKey");
        this.LJFF = -1;
        this.LJI = -1;
        this.LJII = -1;
    }
}
