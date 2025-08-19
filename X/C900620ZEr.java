package X;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.search.utils.SearchTool;
import com.ss.android.ugc.aweme.setting.ResetAppThemeSetting;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ZEr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public final class C900620ZEr {
    public static final C0ZET LIZ;

    static {
        C0ZET c0zet = new C0ZET("search");
        c0zet.LIZLLL = new C0ZFW() { // from class: X.0gOy
            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v6, types: [T, kotlin.Unit] */
            @Override // X.C0ZFW
            public final View LIZ(Context context, int i) {
                Intrinsics.checkNotNullParameter(context, "context");
                try {
                    if (context instanceof C0QLV) {
                        return ((C0QLV) context).getInflater().LIZ(i);
                    }
                    View viewInflate = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
                    Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                    return viewInflate;
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.s.a.u.aw.d.ui.fee1.SearchCachalot$cachalot$1$1", "inf", "java/lang/Exception", ProfileManager.VERSION);
                    if (SearchTool.LJIIIZ()) {
                        C0ZET c0zet2 = C900620ZEr.LIZ;
                        if (ResetAppThemeSetting.INSTANCE.isEnable()) {
                            context.setTheme(R.style.__res_0x7f1201f5);
                        }
                    }
                    CallScope callScope = new CallScope();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    AwemePaasTargetUtilsKt.getCurrentAppTarget();
                    if (!callScope.getHasMatched()) {
                        callScope.getCallResult().value = Unit.INSTANCE;
                    }
                    callScope.getCallResult();
                    View viewInflate2 = LayoutInflater.from(context).inflate(i, (ViewGroup) null);
                    Intrinsics.checkNotNullExpressionValue(viewInflate2, "inflate(...)");
                    return viewInflate2;
                }
            }
        };
        LIZ = c0zet;
    }
}
