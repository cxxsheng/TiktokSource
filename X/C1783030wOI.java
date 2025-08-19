package X;

import com.bytedance.memoryx.StringBuilderCache;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0wOI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1783030wOI extends C21288218Cn {
    public final String LIZLLL;
    public long LJ;
    public final long LJFF;

    @Override // X.C21288218Cn, X.AbstractC21288118Cm
    public final Object LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("name: ");
        sb.append(this.LIZLLL);
        sb.append(", duration: ");
        sb.append(this.LJ);
        sb.append(", time_stamp: ");
        sb.append(this.LJFF);
        return StringBuilderCache.release(sb);
    }

    @Override // X.AbstractC21288118Cm
    public final Object LIZIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("time", new SimpleDateFormat("HH:mm:ss", Locale.US).format(new Date(this.LJFF)));
        jSONObject.put("duration", this.LJ);
        jSONObject.put("name", this.LIZLLL);
        return jSONObject;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1783030wOI(String stateName, String stateClassName) {
        super(stateName);
        Intrinsics.checkNotNullParameter(stateName, "stateName");
        Intrinsics.checkNotNullParameter(stateClassName, "stateClassName");
        this.LIZLLL = stateClassName;
        this.LJFF = System.currentTimeMillis();
    }
}
