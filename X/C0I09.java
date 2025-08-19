package X;

import android.net.Uri;
import com.bytedance.android.ug.expore.UserEngagementManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.user.engagement.service.SysSuggestionService;
import com.bytedance.user.engagement.service.model.ReportAction;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0I09, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0I09 {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(ReportAction action, C463750I0k itemMessage) throws JSONException {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(itemMessage, "itemMessage");
        String strLIZLLL = itemMessage.LIZLLL();
        if (strLIZLLL == null) {
            strLIZLLL = "";
        }
        Uri uri = Uri.parse(strLIZLLL);
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("result", true);
            jSONObject.put("donate_type", "insert");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.ug.exp.sug.ReportUtils", "reportSysSuggestionAction", "java/lang/Exception", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("reportSysSuggestionAction error ");
            sb.append(e.getMessage());
            C463150HzC.LIZ(6, "OppoSeedlingCard", StringBuilderCache.release(sb));
        }
        int i = UserEngagementManager.LIZ;
        SysSuggestionService sysSuggestionServiceLIZIZ = C463200HzH.LIZ.LIZIZ();
        Intrinsics.checkNotNull(uri);
        sysSuggestionServiceLIZIZ.reportSysSuggestionAction(action, uri, jSONObject);
    }
}
