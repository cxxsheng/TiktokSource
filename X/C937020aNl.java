package X;

import android.util.Log;
import com.bytedance.android.livesdk.room.LiveScope;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0aNl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C937020aNl {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(Throwable e, String str, LiveScope liveScope, String str2, String str3, String str4, String str5) throws JSONException {
        Intrinsics.checkNotNullParameter(e, "e");
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("error_code", str);
        jSONObject.put("error_scope", String.valueOf(liveScope));
        if (str3 == null) {
            str3 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        jSONObject.put("enter_from_merge", str3);
        if (str4 == null) {
            str4 = GeckoXAdapter.INVALID_BUCKET_ID;
        }
        jSONObject.put("enter_method", str4);
        if (str5 == null) {
            str5 = "";
        }
        jSONObject.put("source", str5);
        JSONObject jSONObject2 = new JSONObject();
        jSONObject2.put("error_msg", Log.getStackTraceString(e));
        if (str2 == null) {
            str2 = "";
        }
        jSONObject2.put("room_id", str2);
        InterfaceC936920aNb interfaceC936920aNbLJIIIZ = C936980aNh.LJIIIZ();
        Unit unit = null;
        if (interfaceC936920aNbLJIIIZ != null) {
            interfaceC936920aNbLJIIIZ.monitorEvent("livesdk_room_framework_error", jSONObject, null, jSONObject2);
        }
        try {
            InterfaceC925620a5N interfaceC925620a5NLIZJ = C936980aNh.LIZJ();
            if (interfaceC925620a5NLIZJ != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("category:");
                sb.append(jSONObject);
                sb.append(" extra:");
                sb.append(jSONObject2);
                interfaceC925620a5NLIZJ.i("livesdk_room_framework_error", StringBuilderCache.release(sb));
                unit = Unit.INSTANCE;
            }
            Result.m1866constructorimpl(unit);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.r.log.RoomFlowReport", "rer", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }
}
