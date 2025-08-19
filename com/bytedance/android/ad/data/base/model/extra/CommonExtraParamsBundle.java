package com.bytedance.android.ad.data.base.model.extra;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class CommonExtraParamsBundle implements ISchemaModel {
    public StringParam LIZ;
    public StringParam LIZIZ;
    public BooleanParam LIZJ;
    public BooleanParam LIZLLL;
    public BooleanParam LJ;
    public StringParam LJFF;
    public boolean LJI;

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        this.LIZ = new StringParam(schemaData, "bundle_origin_url", null);
        this.LIZIZ = new StringParam(schemaData, "enter_from", null);
        new StringParam(schemaData, "add_common", null);
        Boolean bool = Boolean.FALSE;
        new BooleanParam(schemaData, "from_notification", bool);
        this.LIZJ = new BooleanParam(schemaData, "bundle_disable_download_dialog", Boolean.TRUE);
        this.LIZLLL = new BooleanParam(schemaData, "prerender", bool);
        this.LJ = new BooleanParam(schemaData, "reuse", bool);
        this.LJFF = new StringParam(schemaData, "disable_pop_gesture", null);
    }
}
