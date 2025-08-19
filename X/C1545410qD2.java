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
import org.json.JSONObject;

/* renamed from: X.0qD2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1545410qD2 extends C1543400q9n implements InterfaceC1543250q9Y {
    public static final String LJJJJI = C1545410qD2.class.getSimpleName();
    public IntegerParam LJJIJL;
    public BooleanParam LJJIJLIJ;
    public BooleanParam LJJIL;
    public BooleanParam LJJIZ;
    public StringParam LJJJ;
    public BooleanParam LJJJI;
    public UIColorParam LJJJIL;
    public BooleanParam LJJJJ;

    @Override // X.InterfaceC1543250q9Y
    public final JSONObject LIZ() {
        return new JSONObject();
    }

    public final List<Param<?>> LIZJ() {
        Param[] paramArr = new Param[8];
        IntegerParam integerParam = this.LJJIJL;
        if (integerParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webType");
        }
        paramArr[0] = integerParam;
        BooleanParam booleanParam = this.LJJIZ;
        if (booleanParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enableWebReport");
        }
        paramArr[1] = booleanParam;
        BooleanParam booleanParam2 = this.LJJIJLIJ;
        if (booleanParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("forbidJump");
        }
        paramArr[2] = booleanParam2;
        BooleanParam booleanParam3 = this.LJJJI;
        if (booleanParam3 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("forbidJsCalculate");
        }
        paramArr[3] = booleanParam3;
        StringParam stringParam = this.LJJJ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adJsUrl");
        }
        paramArr[4] = stringParam;
        BooleanParam booleanParam4 = this.LJJIL;
        if (booleanParam4 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("showReport");
        }
        paramArr[5] = booleanParam4;
        UIColorParam uIColorParam = this.LJJJIL;
        if (uIColorParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adLandPageBackgroundColor");
        }
        paramArr[6] = uIColorParam;
        BooleanParam booleanParam5 = this.LJJJJ;
        if (booleanParam5 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("hideWebButton");
        }
        paramArr[7] = booleanParam5;
        return CollectionsKt__CollectionsKt.listOf((Object[]) paramArr);
    }

    @Override // X.C1543400q9n, com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData iSchemaData) {
        StringParam stringParam;
        super.initWithData(iSchemaData);
        this.LJJIJL = new IntegerParam(iSchemaData, "web_type", 0);
        Boolean bool = Boolean.FALSE;
        this.LJJIJLIJ = new BooleanParam(iSchemaData, "bundle_forbidden_jump", bool);
        this.LJJIL = new BooleanParam(iSchemaData, "show_report", bool);
        this.LJJIZ = new BooleanParam(iSchemaData, "enable_web_report", bool);
        Bundle bundle = iSchemaData.getBundle();
        if (bundle != null) {
            stringParam = new StringParam(bundle.getString("ad_js_url"));
        } else {
            stringParam = new StringParam(null);
        }
        this.LJJJ = stringParam;
        this.LJJJI = new BooleanParam(iSchemaData, "disable_js_calculate", bool);
        this.LJJJIL = new UIColorParam(iSchemaData, "bundle_webview_background", null);
        this.LJJJJ = new BooleanParam(iSchemaData, "hide_web_button", bool);
    }
}
