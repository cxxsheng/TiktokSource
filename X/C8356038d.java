package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.038d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C8356038d {
    public static final boolean LIZ(Effect effect) {
        String extra;
        Object objCreateFailure;
        if (effect != null && (extra = effect.getExtra()) != null) {
            try {
                objCreateFailure = Boolean.valueOf(Intrinsics.areEqual(new JSONObject(extra).optString("type"), ProfileManager.VERSION));
                Result.m1866constructorimpl(objCreateFailure);
            } catch (Throwable th) {
                objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
            }
            Boolean bool = Boolean.FALSE;
            if (Result.m1872isFailureimpl(objCreateFailure)) {
                objCreateFailure = bool;
            }
            return ((Boolean) objCreateFailure).booleanValue();
        }
        return false;
    }
}
