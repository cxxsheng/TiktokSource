package X;

import android.content.Context;
import com.ss.android.ugc.aweme.common.MobClickHelper;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.12Zf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19818412Zf {
    public static final C19818412Zf LIZ = new C19818412Zf();

    public final void onEvent(Context context, String str) throws JSONException {
        C19818512Zg.onEvent(context, str);
    }

    public final void onEvent(Context context, String str, String str2, long j, long j2) {
        MobClickHelper.onEvent(context, str, str2, j, j2);
    }

    public final void onEvent(Context context, String str, String str2, String str3, long j, JSONObject jSONObject) {
        MobClickHelper.onEvent(context, str, str2, str3, j, jSONObject);
    }

    public final void onEvent(String str, String str2, String str3, String str4, long j, JSONObject jSONObject) {
        MobClickHelper.onEvent(str, str2, str3, str4, j, jSONObject);
    }

    public final void onEvent(Context context, String str, String str2, String str3, String value, long j) {
        Intrinsics.checkNotNullParameter(value, "value");
        MobClickHelper.onEvent(context, str, str2, str3, value, j);
    }

    public final void onEvent(String str, String str2, String str3, long j, long j2, JSONObject jSONObject) {
        onEvent(str, str2, str3, String.valueOf(j), j2, jSONObject);
    }

    public final void onEvent(Context context, String str, String str2, long j, long j2, JSONObject jSONObject) {
        onEvent(context, str, str2, String.valueOf(j), j2, jSONObject);
    }

    public final void onEvent(Context context, String str, String str2, String str3, long j, long j2) {
        onEvent(context, str, str2, str3, String.valueOf(j), j2);
    }
}
