package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qI3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548520qI3 extends BDXLynxKitModel {
    public BooleanParam LJJIJL;
    public StringParam LJJIJLIJ;

    @Override // com.bytedance.ies.bullet.service.schema.model.BDXLynxKitModel, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Boolean bool = Boolean.FALSE;
        this.LJJIJL = new BooleanParam(schemaData, "is_lynx_landing_page", bool);
        this.LJJIJLIJ = new StringParam(schemaData, "lynx_channel_name", null);
        new BooleanParam(schemaData, "show_report", bool);
        new BooleanParam(schemaData, "lp_dislike", bool);
        new IntegerParam(schemaData, "lp_dislike_seconds", 0);
        new StringParam(schemaData, "aweme_id", null);
    }
}
