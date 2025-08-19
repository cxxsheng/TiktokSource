package X;

import com.ss.android.ugc.aweme.feed.model.Aweme;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.03PK, reason: invalid class name */
/* loaded from: classes12.dex */
public final class C03PK {
    public static Object LIZ(Aweme aweme) {
        Object objOpt;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        JSONObject extraInfoJson = aweme.getExtraInfoJson();
        if (extraInfoJson == null || (objOpt = extraInfoJson.opt("coldstart_applog_fast_emit_score")) == null) {
            return null;
        }
        return objOpt;
    }
}
