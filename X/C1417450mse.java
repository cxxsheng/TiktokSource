package X;

import com.bytedance.android.live.base.abtest.ClientABTestKey;
import com.bytedance.android.live.browser.jsbridge.newmethods.ExposeAccurateExperimentResultModel;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mse, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1417450mse extends AbstractC1411380mir<C1417460msf, ExposeAccurateExperimentResultModel> {
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r2v1, types: [X.0msg] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) throws NumberFormatException {
        int i;
        boolean zBooleanValue;
        String string;
        C1417460msf params = (C1417460msf) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        if (params.LIZJ() == null) {
            ExposeAccurateExperimentResultModel exposeAccurateExperimentResultModel = new ExposeAccurateExperimentResultModel();
            exposeAccurateExperimentResultModel.LIZ(ExposeAccurateExperimentResultModel.Code.Failed);
            exposeAccurateExperimentResultModel.LIZJ("key未定义");
            finishWithResult(exposeAccurateExperimentResultModel);
            return;
        }
        Map<String, ? extends String> value = new SSettingKey<Map<String, ? extends String>>() { // from class: X.01jN
            {
                new LinkedHashMap();
                new LinkedHashMap();
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        String str = value.get(params.LIZJ());
        if (str == null) {
            ExposeAccurateExperimentResultModel exposeAccurateExperimentResultModel2 = new ExposeAccurateExperimentResultModel();
            exposeAccurateExperimentResultModel2.LIZ(ExposeAccurateExperimentResultModel.Code.Failed);
            exposeAccurateExperimentResultModel2.LIZJ("不能映射精准实验key，请去https://cloud.bytedance.net/dolphin/cn/bizline/45/group/1246891/rules进行配置");
            finishWithResult(exposeAccurateExperimentResultModel2);
            return;
        }
        Class cls = Integer.TYPE;
        String strLIZ = params.LIZ();
        boolean zBooleanValue2 = false;
        if (strLIZ != null) {
            i = Integer.parseInt(strLIZ);
        } else {
            i = 0;
        }
        Integer numValueOf = Integer.valueOf(i);
        Boolean boolLIZLLL = params.LIZLLL();
        if (boolLIZLLL != null) {
            zBooleanValue = boolLIZLLL.booleanValue();
        } else {
            zBooleanValue = true;
        }
        ClientABTestKey clientABTestKey = new ClientABTestKey(str, cls, numValueOf, zBooleanValue, 1);
        Boolean boolLIZIZ = params.LIZIZ();
        if (boolLIZIZ != null) {
            zBooleanValue2 = boolLIZIZ.booleanValue();
        }
        Integer num = (Integer) C0QEX.LIZIZ(clientABTestKey, zBooleanValue2);
        ExposeAccurateExperimentResultModel exposeAccurateExperimentResultModel3 = new ExposeAccurateExperimentResultModel();
        exposeAccurateExperimentResultModel3.LIZ(ExposeAccurateExperimentResultModel.Code.Success);
        ?? r2 = new Object() { // from class: X.0msg

            @SerializedName("experimentValue")
            public String LIZ;

            public final void LIZ(String str2) {
                this.LIZ = str2;
            }
        };
        if (num != null && num.intValue() == 9999) {
            string = params.LIZ();
        } else {
            string = num.toString();
        }
        r2.LIZ(string);
        exposeAccurateExperimentResultModel3.LIZIZ(r2);
        finishWithResult(exposeAccurateExperimentResultModel3);
    }
}
