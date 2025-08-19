package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0psE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532510psE extends BDXWebKitModel {
    @Override // com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Boolean bool = Boolean.FALSE;
        new BooleanParam(schemaData, "use_webview_title", bool);
        new StringParam(schemaData, "bundle_web_title", null);
        new BooleanParam(schemaData, "bundle_auto_play_audio", bool);
        new BooleanParam(schemaData, "use_ordinary_web", Boolean.TRUE);
        new BooleanParam(schemaData, "immersive_mode", bool);
    }
}
