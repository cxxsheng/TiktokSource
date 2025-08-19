package com.bytedance.android.live.browser.jsbridge.newmethods;

import X.AbstractC301830Bla;
import X.C301920Blj;
import android.graphics.Paint;
import com.bytedance.android.live.browser.jsbridge.base.MeasureTextResultModel;
import com.bytedance.ies.web.jsbridge2.CallContext;
import com.google.gson.annotations.SerializedName;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS302S0000000_6;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MeasureTextMethod extends AbstractC301830Bla<C301920Blj, MeasureTextResultModel> {
    public final Lazy a = LazyKt__LazyJVMKt.lazy(AFLambdaS302S0000000_6.get$arr$(13));

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [X.0BlZ] */
    /* JADX WARN: Type inference failed for: r1v5, types: [X.0BlZ] */
    @Override // com.bytedance.ies.web.jsbridge2.BaseStatefulMethod
    public final void invoke(Object obj, CallContext context) {
        C301920Blj params = (C301920Blj) obj;
        Intrinsics.checkNotNullParameter(params, "params");
        Intrinsics.checkNotNullParameter(context, "context");
        Integer numLIZ = params.LIZ();
        String strLIZIZ = params.LIZIZ();
        if (numLIZ != null && strLIZIZ != null) {
            ((Paint) this.a.getValue()).setTextSize(numLIZ.intValue());
            float fMeasureText = ((Paint) this.a.getValue()).measureText(params.LIZIZ());
            MeasureTextResultModel measureTextResultModel = new MeasureTextResultModel();
            ?? r1 = new Object() { // from class: X.0BlZ

                @SerializedName("width")
                public Number LIZ;

                public final void LIZ(Number number) {
                    this.LIZ = number;
                }
            };
            r1.LIZ(Float.valueOf(fMeasureText));
            measureTextResultModel.LIZ(r1);
            finishWithResult(measureTextResultModel);
            return;
        }
        MeasureTextResultModel measureTextResultModel2 = new MeasureTextResultModel();
        ?? r12 = new Object() { // from class: X.0BlZ

            @SerializedName("width")
            public Number LIZ;

            public final void LIZ(Number number) {
                this.LIZ = number;
            }
        };
        r12.LIZ(Float.valueOf(0.0f));
        measureTextResultModel2.LIZ(r12);
        finishWithResult(measureTextResultModel2);
    }
}
