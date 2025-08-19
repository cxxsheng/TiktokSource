package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pvj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1534680pvj extends BDXWebKitModel {
    @Override // com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        new BooleanParam(schemaData, "disable_hash", null);
        new BooleanParam(schemaData, "disable_tt_referer", null);
        new BooleanParam(schemaData, "disable_tt_ua", null);
        new StringParam(schemaData, "gd_ext_json", null);
        new StringParam(schemaData, "gd_label", null);
        new BooleanParam(schemaData, "use_monitor", null);
    }
}
