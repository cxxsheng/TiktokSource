package X;

import Y.ADListenerS711S0100000_25;
import android.app.Activity;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.compliance.api.ComplianceServiceProvider;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ITeenModeService;
import com.ss.android.ugc.aweme.compliance.api.services.teenmode.ShowTeenDialogFrom;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.aweme.paas.AwemePaasTargetUtilsKt;
import com.ss.aweme.paas.CallScope;
import java.lang.ref.WeakReference;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0f1u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1115670f1u extends AbstractC1022380cbR {
    public final ShowTeenDialogFrom a;
    public final WeakReference<Activity> b;
    public C856600XcF c;

    @Override // X.InterfaceC1022390cbS
    public final boolean canShowByAppEnvironment(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return true;
    }

    @Override // X.AbstractC19821912aE, X.C11DT
    public final boolean canShowWithOtherTriggerPop() {
        return false;
    }

    @Override // X.AbstractC19821912aE
    public final void dismiss() {
        ComplianceServiceProvider.teenModeService().dismissTeenModeGuideDialog();
    }

    @Override // X.InterfaceC549150LYw
    public final void runAsyncTask(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C549160LYx.LIZ(this, true);
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC1022400cbT
    public final boolean canShowBySync(C112J context) {
        Intrinsics.checkNotNullParameter(context, "context");
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        C1115680f1v.LIZ.getClass();
        if (300 == C1115680f1v.LIZIZ) {
            return true;
        }
        boolean zShouldShowTeenModeGuideDialog = ComplianceServiceProvider.teenModeService().shouldShowTeenModeGuideDialog(this.a);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("teenage dialog should show ");
        sb.append(zShouldShowTeenModeGuideDialog);
        String log = StringBuilderCache.release(sb);
        Intrinsics.checkNotNullParameter(log, "log");
        if (ComplianceServiceProvider.businessService().isGuestMode() || !zShouldShowTeenModeGuideDialog) {
            return false;
        }
        return true;
    }

    public C1115670f1u(WeakReference<Activity> activityReference, ShowTeenDialogFrom showTeenDialogFrom) {
        Intrinsics.checkNotNullParameter(activityReference, "activityReference");
        Intrinsics.checkNotNullParameter(showTeenDialogFrom, "showTeenDialogFrom");
        this.a = showTeenDialogFrom;
        this.b = activityReference;
    }

    /* JADX WARN: Type inference failed for: r0v7, types: [T, kotlin.Unit] */
    @Override // X.InterfaceC19820312Zy
    public final void showPopView(C112J context, C856600XcF wrapper) {
        String str;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(wrapper, "wrapper");
        this.c = wrapper;
        EventBusWrapper.post(new C1000420c21());
        Activity activity = this.b.get();
        CallScope callScope = new CallScope();
        AwemePaasTargetUtilsKt.getCurrentAppTarget();
        if (!callScope.getHasMatched()) {
            callScope.getCallResult().value = Unit.INSTANCE;
        }
        callScope.getCallResult();
        if (activity != null) {
            ITeenModeService iTeenModeServiceTeenModeService = ComplianceServiceProvider.teenModeService();
            Activity activity2 = activity;
            C856600XcF c856600XcF = this.c;
            if (c856600XcF != null) {
                str = c856600XcF.LIZIZ;
            } else {
                str = null;
            }
            iTeenModeServiceTeenModeService.showTeenModeGuideDialogWithDismissListener(activity2, str, new ADListenerS711S0100000_25(this, 4));
        }
    }
}
