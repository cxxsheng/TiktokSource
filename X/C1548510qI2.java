package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qI2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548510qI2 extends BDXLynxKitModel {
    public StringParam LJJIJL;
    public BooleanParam LJJIJLIJ;

    @Override // com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        this.LJJIJL = new StringParam(schemaData, "lynx_channel_name", null);
        this.LJJIJLIJ = new BooleanParam(schemaData, "hide_lynx_button", Boolean.FALSE);
    }
}
