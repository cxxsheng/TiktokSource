package com.bytedance.android.annie.business.ability.schema.model;

import android.net.Uri;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS862S0100000_31;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes26.dex */
public class AnnieXLiveCardModel implements ISchemaModel {
    public StringParam LIZ;
    public StringParam LIZIZ;
    public Uri LIZJ;
    public BooleanParam LIZLLL;
    public final Lazy LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS862S0100000_31(this, 7));

    public final String LIZ() {
        String string;
        Uri uri = this.LIZJ;
        if (uri == null || (string = uri.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String LIZIZ() {
        String value;
        StringParam stringParam = this.LIZ;
        if (stringParam == null || (value = stringParam.getValue()) == null) {
            return "";
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        this.LIZ = new StringParam(schemaData, "annie_x_url", null);
        this.LIZIZ = new StringParam(schemaData, "error_page_theme", null);
        this.LIZJ = schemaData.getOriginUrl();
        Boolean bool = Boolean.FALSE;
        new BooleanParam(schemaData, "_close_after_open_success", bool);
        new StringParam(schemaData, "is_out_url", "");
        this.LIZLLL = new BooleanParam(schemaData, "screen_size_adaptation", bool);
    }
}
