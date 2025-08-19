package X;

import android.content.Context;
import com.GlobalProxyLancet;
import com.bytedance.android.ug.expore.widget.live.LiveSmallWidgetCarouselExp;
import com.bytedance.android.ug.expore.widget.live.RefreshWidgetUtils$updateAppWidget$1;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.DeviceUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.example.ug.explore.api.widget.AppWidgetKey;
import com.example.ug.explore.api.widget.utils.AppWidgetUtils;
import com.example.ug.explore.api.widget.utils.InstallStatusUtil;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0eyy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1113850eyy {
    public static final /* synthetic */ int LIZ = 0;

    public static void LIZ(AppWidgetKey appWidgetKey, boolean z) {
        Object objCreateFailure;
        Context applicationContext;
        int[] iArrLJ;
        try {
            applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            AppWidgetUtils.LIZ.getClass();
            AppWidgetUtils.LIZIZ().getClass();
            iArrLJ = InstallStatusUtil.LJ(applicationContext, appWidgetKey);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.ug.exp.w.l.ref19", "autusrefwid", "java/lang/Throwable", ProfileManager.VERSION);
            objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
        }
        if (((C403480Fl9) LiveSmallWidgetCarouselExp.LIZIZ.getValue()).LIZIZ() && !DeviceUtils.isVivo() && z) {
            for (int i : iArrLJ) {
                C1113860eyz.LIZ(i, applicationContext);
            }
            return;
        }
        LIZIZ(applicationContext, true, z, iArrLJ);
        objCreateFailure = Unit.INSTANCE;
        Result.m1866constructorimpl(objCreateFailure);
        Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
        if (thM1869exceptionOrNullimpl != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("secret account switched, Error is ");
            sb.append(thM1869exceptionOrNullimpl.getMessage());
            CrashlyticsWrapper.log(4, "RefreshWidgetUtils", StringBuilderCache.release(sb));
        }
    }

    public static void LIZIZ(Context context, boolean z, boolean z2, int[] widgetIds) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(widgetIds, "widgetIds");
        BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new RefreshWidgetUtils$updateAppWidget$1(widgetIds, z, z2, context, null), 2, null);
    }
}
