package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0phJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1525740phJ implements ISchemaModel {
    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        new BooleanParam(schemaData, "disable_bounce", Boolean.FALSE);
    }
}
