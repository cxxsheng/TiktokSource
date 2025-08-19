package X;

import com.bytedance.android.annie.bridge.method.abs.ReportALogParamModel;
import com.bytedance.android.annie.bridge.method.abs.ReportALogResultModel;
import com.bytedance.android.annie.log.LogLevel;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0nEe, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1431090nEe extends AbstractC1411220mib<ReportALogParamModel, ReportALogResultModel> {
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        String strLIZ;
        String strLIZIZ;
        ReportALogParamModel params = (ReportALogParamModel) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        String strLIZJ = params.LIZJ();
        int iIntValue = 0;
        if (strLIZJ != null && !StringsKt__StringsKt.isBlank(strLIZJ)) {
            if (params.LIZIZ() == null) {
                ReportALogResultModel reportALogResultModel = new ReportALogResultModel();
                reportALogResultModel.LIZ(ReportALogResultModel.Code.InvalidParam);
                reportALogResultModel.LIZIZ("level is not in enum");
                finishWithResult(reportALogResultModel);
                return;
            }
            String strLIZJ2 = params.LIZJ();
            Intrinsics.checkNotNull(strLIZJ2);
            String strLIZLLL = params.LIZLLL();
            ReportALogParamModel.Level levelLIZIZ = params.LIZIZ();
            C1431100nEf c1431100nEfLIZ = params.LIZ();
            if (c1431100nEfLIZ != null) {
                Integer numLIZJ = c1431100nEfLIZ.LIZJ();
                Intrinsics.checkNotNull(numLIZJ);
                iIntValue = numLIZJ.intValue();
                strLIZIZ = c1431100nEfLIZ.LIZIZ();
                Intrinsics.checkNotNull(strLIZIZ);
                strLIZ = c1431100nEfLIZ.LIZ();
                Intrinsics.checkNotNull(strLIZ);
            } else {
                strLIZ = "";
                strLIZIZ = "";
            }
            try {
                String strValueOf = String.valueOf(levelLIZIZ);
                String bizKey = context.getBizKey();
                Intrinsics.checkNotNullExpressionValue(bizKey, "context.bizKey");
                C1483510obC.LIZ(iIntValue, strLIZJ2, strLIZLLL, strValueOf, strLIZ, strLIZIZ, bizKey);
                ReportALogResultModel reportALogResultModel2 = new ReportALogResultModel();
                reportALogResultModel2.LIZ(ReportALogResultModel.Code.Success);
                reportALogResultModel2.LIZIZ("Report Success !");
                finishWithResult(reportALogResultModel2);
                return;
            } catch (IllegalArgumentException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.ann.br.met.rep93", "inv1", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                List<C18N8> list = C18N3.LIZ;
                C18N3.LIZ(new C18N5("[ReportALogMethod]", LogLevel.ERROR, e, null, 8), true);
                ReportALogResultModel reportALogResultModel3 = new ReportALogResultModel();
                reportALogResultModel3.LIZ(ReportALogResultModel.Code.Failed);
                reportALogResultModel3.LIZIZ("Level is illegal!");
                finishWithResult(reportALogResultModel3);
                return;
            }
        }
        ReportALogResultModel reportALogResultModel4 = new ReportALogResultModel();
        reportALogResultModel4.LIZ(ReportALogResultModel.Code.InvalidParam);
        reportALogResultModel4.LIZIZ("message is null or blank");
        finishWithResult(reportALogResultModel4);
    }
}
