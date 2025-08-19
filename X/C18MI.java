package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.18MI, reason: invalid class name */
/* loaded from: classes40.dex */
public class C18MI extends C21288218Cn {
    public final String LIZLLL;
    public final int LJ;

    public int LIZJ() {
        return this.LJ;
    }

    @Override // X.C21288218Cn, X.AbstractC21288118Cm
    /* renamed from: LIZLLL, reason: merged with bridge method [inline-methods] */
    public String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("code: ");
        sb.append(LIZJ());
        sb.append(", type: ");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21288118Cm
    /* renamed from: LJ, reason: merged with bridge method [inline-methods] */
    public JSONObject LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("code", LIZJ());
        jSONObject.put("type", this.LIZLLL);
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C18MI(String type, int i) {
        super("error");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZLLL = type;
        this.LJ = i;
    }
}
