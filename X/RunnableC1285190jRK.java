package X;

import com.bytedance.apm.data.type.ApiData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONObject;

/* renamed from: X.0jRK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class RunnableC1285190jRK implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ long a;
    public final /* synthetic */ long b;
    public final /* synthetic */ String c;
    public final /* synthetic */ String d;
    public final /* synthetic */ String e = "";
    public final /* synthetic */ int f;
    public final /* synthetic */ JSONObject g;

    @Override // java.lang.Runnable
    public final void run() {
        C1286200jSx.LIZ.LIZIZ(new ApiData("api_all", this.a, this.b, this.c, this.d, this.e, this.f, this.g));
    }

    public RunnableC1285190jRK(long j, long j2, String str, String str2, int i, JSONObject jSONObject) {
        this.a = j;
        this.b = j2;
        this.c = str;
        this.d = str2;
        this.f = i;
        this.g = jSONObject;
    }
}
