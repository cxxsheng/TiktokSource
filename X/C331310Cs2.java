package X;

import com.bytedance.android.shopping.anchorv4.vm.AnchorV4VM;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.internal.LinkedTreeMap;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0Cs2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C331310Cs2 {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(AnchorV4VM anchorV4VM) {
        Object objCreateFailure;
        Object obj;
        Object obj2 = null;
        if (anchorV4VM == null) {
            return null;
        }
        try {
            LinkedTreeMap<String, Object> linkedTreeMapIm1 = anchorV4VM.im1();
            if (linkedTreeMapIm1 != null) {
                obj = linkedTreeMapIm1.get("product_type");
            } else {
                obj = null;
            }
            if (obj instanceof String) {
                objCreateFailure = (String) obj;
            } else {
                objCreateFailure = null;
            }
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.sh.ut.tec1", "gpro5ty", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (!Result.m1872isFailureimpl(objCreateFailure)) {
            obj2 = objCreateFailure;
        }
        return (String) obj2;
    }
}
