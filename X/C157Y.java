package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.157Y, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C157Y {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZIZ(JSONObject jSONObject) throws JSONException {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        jSONObject.put("enable_interactive_group_update_optimise", true);
        jSONObject.put("enable_notice_count_optimise", true);
    }

    @JvmStatic
    public static final void LIZ(int i, int i2, int i3) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("count ");
        sb.append(i);
        sb.append(" currentGroup ");
        sb.append(i2);
        sb.append(" interactiveShowType ");
        sb.append(i3);
        CrashlyticsWrapper.log(4, "Interactive_group", StringBuilderCache.release(sb));
    }
}
