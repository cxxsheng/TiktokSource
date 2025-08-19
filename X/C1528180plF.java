package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0plF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1528180plF implements ISchemaModel {
    public BooleanParam LIZ;
    public BooleanParam LIZIZ;
    public BooleanParam LIZJ;

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        this.LIZ = new BooleanParam(schemaData, "enable_prefetch", Boolean.FALSE);
        Boolean bool = Boolean.TRUE;
        this.LIZIZ = new BooleanParam(schemaData, "enable_model_pre_create", bool);
        this.LIZJ = new BooleanParam(schemaData, "enable_engine_preload", bool);
    }
}
