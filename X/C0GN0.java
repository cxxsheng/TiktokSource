package X;

import android.app.Activity;
import androidx.lifecycle.LifecycleCoroutineScope;
import com.ss.android.ugc.aweme.shortvideo.editmodel.EditReportModel;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0GN0, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GN0 {
    public static C418660GMz LIZ(Activity activity, LifecycleCoroutineScope lifeCycleScope, CreationData creationData, C416920GGh retryData, C0GN6 retryActionHandler) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(lifeCycleScope, "lifeCycleScope");
        Intrinsics.checkNotNullParameter(creationData, "creationData");
        Intrinsics.checkNotNullParameter(retryData, "retryData");
        Intrinsics.checkNotNullParameter(retryActionHandler, "retryActionHandler");
        C0GN1 c0gn1 = new C0GN1();
        String strLIZ = C417700GJh.LIZ(creationData.getEditReportModel().getEnterFrom());
        Intrinsics.checkNotNullParameter(strLIZ, "<set-?>");
        c0gn1.LIZLLL = strLIZ;
        c0gn1.LIZ = strLIZ;
        c0gn1.LIZIZ = strLIZ;
        EditReportModel editReportModel = creationData.getEditReportModel();
        String shootWay = editReportModel.getShootWay();
        if (shootWay == null) {
            shootWay = "shoot";
        }
        c0gn1.LJ = shootWay;
        String shootEnterFrom = editReportModel.getShootEnterFrom();
        if (shootEnterFrom == null) {
            shootEnterFrom = "shootEnterFrom";
        }
        c0gn1.LJFF = shootEnterFrom;
        String enterMethod = editReportModel.getEnterMethod();
        Intrinsics.checkNotNullParameter(enterMethod, "<set-?>");
        c0gn1.LIZJ = enterMethod;
        return new C418660GMz(activity, lifeCycleScope, creationData, retryData, retryActionHandler, c0gn1);
    }
}
