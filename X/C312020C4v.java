package X;

import com.bytedance.android.live.browser.jsbridge.base.UpdateLinkmicStatusResultModel;
import com.google.gson.JsonObject;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0C4v, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C312020C4v {
    public static void LIZ(C0C3W updateCallback, JsonObject jsonObject) {
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Success, "", jsonObject);
    }

    public static void LIZIZ(C0C3W updateCallback, String errorMsg) {
        Intrinsics.checkNotNullParameter(updateCallback, "updateCallback");
        Intrinsics.checkNotNullParameter(errorMsg, "errorMsg");
        updateCallback.LIZ(UpdateLinkmicStatusResultModel.Code.Failed, errorMsg, null);
    }
}
