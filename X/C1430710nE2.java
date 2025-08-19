package X;

import com.bytedance.android.annie.Annie;
import com.bytedance.android.annie.service.protobuf.IExternalProtobufDecoder;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.browser.ReadonlyJSONObjectMap;
import com.bytedance.android.live.browser.UtilsKt;
import com.bytedance.android.livesdk.jsbridge.methods.draft.SerializeUtilKt;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import com.google.gson.JsonObject;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0nE2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1430710nE2 {
    public static final JsonObject LIZ(byte[] bArr, JsonObject jsonObject, String str, String str2) {
        Object objCreateFailure;
        IExternalProtobufDecoder iExternalProtobufDecoderLJJJJLI;
        Object objCreateFailure2;
        if (bArr != null && str != null && str2 != null) {
            try {
                objCreateFailure = (JsonObject) GsonHelper.get().fromJson(str, JsonObject.class);
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.bu.di.v3.h.ExtraUtilsKt", "decodeObject", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            InterfaceC672020QHl interfaceC672020QHl = (InterfaceC672020QHl) Annie.LJIIIZ(InterfaceC672020QHl.class, "host");
            Object obj = null;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = null;
            }
            JsonObject jsonObject2 = (JsonObject) objCreateFailure;
            if (jsonObject2 == null || (iExternalProtobufDecoderLJJJJLI = interfaceC672020QHl.LJJJJLI(jsonObject2)) == null || !iExternalProtobufDecoderLJJJJLI.LIZ(str2, null)) {
                return null;
            }
            try {
                Gson gson = C0E5W.LIZJ;
                JSONObject jSONObjectLIZIZ = iExternalProtobufDecoderLJJJJLI.LIZIZ(str2, bArr);
                Lazy lazy = UtilsKt.LIZ;
                Intrinsics.checkNotNullParameter(jSONObjectLIZIZ, "<this>");
                objCreateFailure2 = (JsonObject) gson.fromJson(SerializeUtilKt.toJson(new ReadonlyJSONObjectMap(jSONObjectLIZIZ)), JsonObject.class);
                Result.m1866constructorimpl(objCreateFailure2);
            } catch (Throwable th2) {
                CatcherTrace.reportThrowable(th2, "c.b.a.li.gi.pla.bu.di.v3.h.ExtraUtilsKt", "decodeObject", "java/lang/Throwable", ProfileManager.VERSION);
                objCreateFailure2 = ResultKt.createFailure(th2);
                Result.m1866constructorimpl(objCreateFailure2);
            }
            if (!Result.m1872isFailureimpl(objCreateFailure2)) {
                obj = objCreateFailure2;
            }
            return (JsonObject) obj;
        }
        return jsonObject;
    }
}
