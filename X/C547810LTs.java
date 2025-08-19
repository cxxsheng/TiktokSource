package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0LTs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes6.dex */
public final class C547810LTs implements ISchemaModel {
    public BooleanParam LIZ;
    public StringParam LIZIZ;

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        this.LIZ = new BooleanParam(schemaData, "enable_blank_detect", Boolean.FALSE);
        this.LIZIZ = new StringParam(schemaData, "bdhm_bid", "");
    }
}
