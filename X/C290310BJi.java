package X;

import O.O;
import android.app.Activity;
import android.net.Uri;
import android.text.TextUtils;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0BJi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C290310BJi implements InterfaceC290330BJk {
    @Override // X.InterfaceC290330BJk
    public final boolean match(String schema) {
        Intrinsics.checkNotNullParameter(schema, "schema");
        if (!C0BA6.LIZ(schema)) {
            if (TextUtils.isEmpty(schema)) {
                return false;
            }
            try {
                Uri uri = Uri.parse(schema);
                new StringBuilder();
                if (!O.C(uri.getHost(), uri.getPath()).startsWith("webcast_open_live")) {
                    return false;
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.a.u.aw.ut.liv501", "wannaToNewLiveRecord", "java/lang/Throwable", ProfileManager.VERSION);
                return false;
            }
        }
        return true;
    }

    @Override // X.InterfaceC290330BJk
    public final void LIZIZ(Activity activity, String str, String str2, Function2 function2, JSONObject jSONObject) {
        C290320BJj.LIZ(this, activity, str, str2, function2, jSONObject);
    }

    @Override // X.InterfaceC290330BJk
    public final boolean LIZ(Activity activity, String schema, String str, boolean z, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(schema, "schema");
        return LiveOuterService.LLLLLLIL().getLive().openLiveRecordBySchema(schema, activity);
    }
}
