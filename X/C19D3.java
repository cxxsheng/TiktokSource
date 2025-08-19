package X;

import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.19D3, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C19D3 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Function1 block) {
        Intrinsics.checkNotNullParameter(block, "block");
        JSONObject jSONObject = new JSONObject();
        block.invoke(jSONObject);
        TrackerAttributionWrapper.mobClickHelperOnEventV3("post_locate_req_res_monitor", jSONObject, "com.ss.android.ugc.aweme.profile.tab.util.PostLocateMobHelper", "com.ss.android.ugc.aweme.profile.tab.util.PostLocateMobHelper", "mobLocateResMonitor", "(Lkotlin/jvm/functions/Function1;)V", "0");
    }
}
