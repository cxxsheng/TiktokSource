package X;

import com.bytedance.ies.bullet.service.base.IConditionCallKt;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pdR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1523340pdR extends SchemaInterceptor {
    public final String LIZ;

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final String getName() {
        return "AnnieXLiteForestInterceptor";
    }

    public C1523340pdR(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = bid;
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final boolean convert(ISchemaMutableData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        schemaData.addParam("delay_preload", new IntegerParam(0), true);
        if (IConditionCallKt.enableLitePageForestPreload() && Intrinsics.areEqual(this.LIZ, "webcast")) {
            schemaData.addParam("enable_preload", new StringParam("main"), true);
        }
        return true;
    }
}
