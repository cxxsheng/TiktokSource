package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pM2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512550pM2 implements ISchemaModel {
    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        new C1512050pLE(schemaData, "static_settings_keys", null);
    }
}
