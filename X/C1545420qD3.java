package X;

import android.os.Bundle;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.Param;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qD3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545420qD3 extends C1543410q9o {
    public IntegerParam LJJIJIIJI;
    public BooleanParam LJJIJIIJIL;
    public BooleanParam LJJIJIL;
    public StringParam LJJIJL;
    public BooleanParam LJJIJLIJ;
    public UIColorParam LJJIL;
    public BooleanParam LJJIZ;

    public final List<Param<?>> LIZIZ() {
        Param[] paramArr = new Param[7];
        IntegerParam integerParam = this.LJJIJIIJI;
        BooleanParam booleanParam = null;
        if (integerParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webType");
            integerParam = null;
        }
        paramArr[0] = integerParam;
        BooleanParam booleanParam2 = this.LJJIJIL;
        if (booleanParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enableWebReport");
            booleanParam2 = null;
        }
        paramArr[1] = booleanParam2;
        BooleanParam booleanParam3 = this.LJJIJLIJ;
        if (booleanParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("forbidJsCalculate");
            booleanParam3 = null;
        }
        paramArr[2] = booleanParam3;
        StringParam stringParam = this.LJJIJL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adJsUrl");
            stringParam = null;
        }
        paramArr[3] = stringParam;
        BooleanParam booleanParam4 = this.LJJIJIIJIL;
        if (booleanParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showReport");
            booleanParam4 = null;
        }
        paramArr[4] = booleanParam4;
        UIColorParam uIColorParam = this.LJJIL;
        if (uIColorParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adLandPageBackgroundColor");
            uIColorParam = null;
        }
        paramArr[5] = uIColorParam;
        BooleanParam booleanParam5 = this.LJJIZ;
        if (booleanParam5 != null) {
            booleanParam = booleanParam5;
        } else {
            Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
        }
        paramArr[6] = booleanParam;
        return CollectionsKt__CollectionsKt.listOf((Object[]) paramArr);
    }

    @Override // X.C1543410q9o, com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        StringParam stringParam;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        this.LJJIJIIJI = new IntegerParam(schemaData, "web_type", 0);
        Boolean bool = Boolean.FALSE;
        this.LJJIJIIJIL = new BooleanParam(schemaData, "show_report", bool);
        this.LJJIJIL = new BooleanParam(schemaData, "enable_web_report", bool);
        Bundle bundle = schemaData.getBundle();
        if (bundle != null) {
            stringParam = new StringParam(bundle.getString("ad_js_url"));
        } else {
            stringParam = new StringParam(null);
        }
        this.LJJIJL = stringParam;
        this.LJJIJLIJ = new BooleanParam(schemaData, "disable_js_calculate", bool);
        this.LJJIL = new UIColorParam(schemaData, "bundle_webview_background", null);
        this.LJJIZ = new BooleanParam(schemaData, "hide_web_button", bool);
    }
}
