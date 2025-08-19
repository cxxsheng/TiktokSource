package X;

import com.bytedance.ies.hunter.base.HunterContext;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import java.lang.ref.WeakReference;
import kotlin.collections.MapsKt__MapsKt;
import org.json.JSONObject;

/* renamed from: X.08Ch, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2120408Ch {
    public final HunterContext LIZ;
    public final WeakReference<HunterContext> LIZIZ;

    public C2120408Ch(HunterContext hunterContext) {
        this.LIZ = hunterContext;
        this.LIZIZ = new WeakReference<>(this.LIZ);
    }

    public final void LIZ(String str) {
        C1802810wuC.LIZJ(new RunnableC2120308Cg(this, MapsKt__MapsKt.emptyMap(), str));
    }

    public static void LIZIZ(String str, JSONObject jSONObject) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("xMsg:");
        sb.append(str);
        sb.append("|xContent:");
        sb.append(jSONObject);
        ALog.e("hunter", StringBuilderCache.release(sb));
    }
}
