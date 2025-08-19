package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.common.base.Stopwatch;
import com.ss.android.ugc.aweme.base.TerminalMonitor;
import com.ss.android.ugc.aweme.effectplatform.MobEventFetchCategoryListener;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.CategoryPageModel;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0lf1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1370560lf1 implements IFetchCategoryEffectListener {
    public final String LIZ;
    public final int LIZIZ;
    public final int LIZJ;
    public final IFetchCategoryEffectListener LIZLLL;
    public final Stopwatch LJ;

    @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchCategoryEffectListener
    public final void onFail(ExceptionResult exceptionResult) {
        int errorCode;
        String msg;
        if (exceptionResult == null) {
            errorCode = -2;
            msg = "unknown error";
        } else {
            errorCode = exceptionResult.getErrorCode();
            msg = exceptionResult.getMsg();
            Intrinsics.checkNotNullExpressionValue(msg, "getMsg(...)");
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("errorCode", errorCode);
            jSONObject.put("errorDesc", msg);
            jSONObject.put("count", this.LIZIZ);
            jSONObject.put("cursor", this.LIZJ);
            jSONObject.put("panel", this.LIZ);
            TerminalMonitor.monitorStatusRate("sticker_list_error_rate", 1, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eff1.mon19", "ofa", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        IFetchCategoryEffectListener iFetchCategoryEffectListener = this.LIZLLL;
        if (iFetchCategoryEffectListener != null) {
            iFetchCategoryEffectListener.onFail(exceptionResult);
        }
    }

    @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
    public final void onSuccess(CategoryPageModel categoryPageModel) {
        long jElapsed = this.LJ.elapsed(TimeUnit.MILLISECONDS);
        IFetchCategoryEffectListener iFetchCategoryEffectListener = this.LIZLLL;
        if (iFetchCategoryEffectListener != null) {
            iFetchCategoryEffectListener.onSuccess(categoryPageModel);
        }
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("duration", jElapsed);
            jSONObject.put("abParam", 2);
            jSONObject.put("count", this.LIZIZ);
            jSONObject.put("cursor", this.LIZJ);
            jSONObject.put("panel", this.LIZ);
            TerminalMonitor.monitorStatusRate("sticker_list_error_rate", 0, jSONObject);
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.eff1.mon19", "osu", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
    }

    public C1370560lf1(String str, int i, int i2, MobEventFetchCategoryListener mobEventFetchCategoryListener) {
        this.LIZ = str;
        this.LIZIZ = i;
        this.LIZJ = i2;
        this.LIZLLL = mobEventFetchCategoryListener;
        Stopwatch stopwatchCreateStarted = Stopwatch.createStarted();
        Intrinsics.checkNotNullExpressionValue(stopwatchCreateStarted, "createStarted(...)");
        this.LJ = stopwatchCreateStarted;
    }

    @JvmStatic
    public static final C1370560lf1 LIZ(String panel, String category, int i, int i2, IFetchCategoryEffectListener listener, boolean z, boolean z2, boolean z3, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(panel, "panel");
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(listener, "listener");
        return new C1370560lf1(panel, i, i2, new MobEventFetchCategoryListener(panel, category, i, i2, listener, z, z2, z3, map));
    }
}
