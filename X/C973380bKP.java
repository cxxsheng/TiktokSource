package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0bKP, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C973380bKP {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ() {
        LIZJ(C976630bPe.class);
        LIZJ(C963900b57.class);
        LIZJ(C963910b58.class);
        LIZJ(C973420bKT.class);
        LIZJ(C963680b4l.class);
        LIZJ(C963700b4n.class);
        LIZJ(C963720b4p.class);
        LIZJ(C963670b4k.class);
        LIZJ(C963440b4N.class);
        LIZJ(C973440bKV.class);
    }

    public static void LIZJ(Class objectClass) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        try {
            objCreateFailure = GsonUtil.getGson().fromJson("{}", objectClass);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.gro21", "saffj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        Result.m1872isFailureimpl(objCreateFailure);
    }

    public static Object LIZIZ(JsonObject jsonObject, Class objectClass) {
        Object objCreateFailure;
        Intrinsics.checkNotNullParameter(objectClass, "objectClass");
        if (jsonObject == null) {
            return null;
        }
        try {
            objCreateFailure = GsonUtil.getGson().fromJson((JsonElement) jsonObject, (Class<Object>) objectClass);
            Result.m1866constructorimpl(objCreateFailure);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.lo.aw.groupon.bas1.ut.gro21", "saffj", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (Result.m1872isFailureimpl(objCreateFailure)) {
            return null;
        }
        return objCreateFailure;
    }
}
