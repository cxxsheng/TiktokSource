package X;

import android.net.Uri;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.KotlinNothingValueException;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.022J, reason: invalid class name */
/* loaded from: classes.dex */
public final class C022J {
    public static final /* synthetic */ int LIZ = 0;

    public static JsonObject LIZ(String str) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        Uri uri = Uri.parse(str);
        if (uri.isOpaque()) {
            return new JsonObject();
        }
        String queryParameter = uri.getQueryParameter("meta_params");
        if (queryParameter != null && queryParameter.length() != 0) {
            JsonObject jsonObject = (JsonObject) GsonUtil.fromJson(queryParameter, JsonObject.class);
            if (jsonObject == null) {
                return new JsonObject();
            }
            return jsonObject;
        }
        return new JsonObject();
    }

    public static String LIZIZ(JsonObject jsonObject, String key) {
        Intrinsics.checkNotNullParameter(jsonObject, "<this>");
        Intrinsics.checkNotNullParameter(key, "key");
        try {
            JsonElement jsonElement = jsonObject.get(key);
            if (jsonElement != null) {
                String asString = jsonElement.getAsString();
                if (asString != null) {
                    return asString;
                }
            }
            return "";
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.qr.pla.qrc10", "gparfmet1p", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            if (Result.m1869exceptionOrNullimpl(objCreateFailure) != null) {
                return "";
            }
            throw new KotlinNothingValueException();
        }
    }
}
