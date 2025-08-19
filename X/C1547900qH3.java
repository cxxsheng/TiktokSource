package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qH3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1547900qH3 implements ISchemaModel {
    public BooleanParam LIZ;
    public BooleanParam LIZIZ;

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        new BooleanParam(schemaData, "show_mini_game_loading", null);
        new BooleanParam(schemaData, "show_mini_game_title_bar", null);
        this.LIZ = new BooleanParam(schemaData, "inject_mini_game_js_core", Boolean.TRUE);
        this.LIZIZ = new BooleanParam(schemaData, "report_mini_game_monitor", Boolean.FALSE);
    }
}
