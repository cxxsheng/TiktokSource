package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pti, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1533430pti extends C1548470qHy {
    public StringParam LJJJJIZL;
    public StringParam LJJJJJ;

    @Override // X.C1548470qHy, com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        this.LJJJJIZL = new StringParam(schemaData, "dou_plus_fail_monitor_url", null);
        this.LJJJJJ = new StringParam(schemaData, "dou_plus_page_enter_from", null);
    }
}
