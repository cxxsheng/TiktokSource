package X;

import com.xiaomi.clientreport.data.Config;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19mg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public final class C21682719mg {
    public final long LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;

    public C21682719mg(JSONObject json) {
        Intrinsics.checkNotNullParameter(json, "json");
        long jOptLong = json.optLong("max_event_size");
        this.LIZ = jOptLong <= 0 ? Config.DEFAULT_MAX_FILE_LENGTH : jOptLong;
        long jOptLong2 = json.optLong("max_request_body_size");
        this.LIZIZ = jOptLong2 <= 0 ? 3145728L : jOptLong2;
        int iOptInt = json.optInt("max_request_event_count");
        this.LIZJ = iOptInt <= 0 ? Constants.ASSEMBLE_PUSH_RETRY_INTERVAL : iOptInt;
        long jOptLong3 = json.optLong("event_ttl");
        this.LIZLLL = jOptLong3 <= 0 ? 604800L : jOptLong3;
    }
}
