package X;

import android.text.TextUtils;
import com.ss.android.ugc.aweme.app.event.EventJsonBuilder;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0VHQ, reason: invalid class name */
/* loaded from: classes13.dex */
public final class C0VHQ {
    public static final C0VHP LIZ = new C0VHP();
    public static long LIZIZ;

    @JvmStatic
    public static final void LIZJ(int i, int i2, String str, String str2, String str3, String str4) {
        C0VHP.LJIJJLI(i, i2, str, str2, str3, str4, null);
    }

    @JvmStatic
    public static final void LIZIZ(int i, int i2, String platform, String str) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("platform", platform);
        if (i2 != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_thirdparty_auth_bind", i, jSONObjectBuild);
    }

    @JvmStatic
    public static final void LIZLLL(int i, int i2, String platform, String str) {
        Intrinsics.checkNotNullParameter(platform, "platform");
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        eventJsonBuilderNewBuilder.addValuePair("status", Integer.valueOf(i));
        eventJsonBuilderNewBuilder.addValuePair("platform", platform);
        if (i2 != 0) {
            eventJsonBuilderNewBuilder.addValuePair("error_code", Integer.valueOf(i2));
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str);
        }
        JSONObject jSONObjectBuild = eventJsonBuilderNewBuilder.build();
        Intrinsics.checkNotNullExpressionValue(jSONObjectBuild, "build(...)");
        TerminalMonitor.monitorStatusRate("monitor_thirdparty_auth_unbind", i, jSONObjectBuild);
    }

    @JvmStatic
    public static final void LIZ(int i, String str, String str2, String passportUid, String passportSecUid) {
        Intrinsics.checkNotNullParameter(passportUid, "passportUid");
        Intrinsics.checkNotNullParameter(passportSecUid, "passportSecUid");
        if (i == 0) {
            str = null;
        }
        EventJsonBuilder eventJsonBuilderNewBuilder = EventJsonBuilder.newBuilder();
        Intrinsics.checkNotNull(eventJsonBuilderNewBuilder);
        if (!TextUtils.isEmpty(str)) {
            eventJsonBuilderNewBuilder.addValuePair("lite_user_info", str);
        }
        if (!TextUtils.isEmpty(str2)) {
            eventJsonBuilderNewBuilder.addValuePair("error_desc", str2);
        }
        if (!TextUtils.isEmpty(passportUid)) {
            eventJsonBuilderNewBuilder.addValuePair("uid", passportUid);
        }
        if (!TextUtils.isEmpty(passportSecUid)) {
            eventJsonBuilderNewBuilder.addValuePair("sec_uid", passportSecUid);
        }
        TerminalMonitor.monitorStatusRate("monitor_account_profile_combine_data", i, eventJsonBuilderNewBuilder.build());
    }
}
