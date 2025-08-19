package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BzH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2227041BzH implements ISchemaModel {
    public BooleanParam LIZ;

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        this.LIZ = new BooleanParam(schemaData, "enable_prefetch", Boolean.FALSE);
    }
}
