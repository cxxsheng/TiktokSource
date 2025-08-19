package X;

import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0PPx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C648740PPx {
    public static final void LIZ(int i, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullExpressionValue(jSONObject.put("lyrics_type", i), "put(...)");
    }

    public static final void LIZIZ(long j, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullExpressionValue(jSONObject.put("music_id", String.valueOf(j)), "put(...)");
    }

    public static final void LIZJ(String musicName, JSONObject jSONObject) {
        Intrinsics.checkNotNullParameter(jSONObject, "<this>");
        Intrinsics.checkNotNullParameter(musicName, "musicName");
        Intrinsics.checkNotNullExpressionValue(jSONObject.put("music_name", musicName), "put(...)");
    }
}
