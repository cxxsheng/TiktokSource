package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.DoubleParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.PopupType;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q4O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1540050q4O implements ISchemaModel {
    public BooleanParam LIZ;
    public BooleanParam LIZIZ;
    public C1540080q4R LIZJ;
    public DoubleParam LIZLLL;
    public UIColorParam LJ;
    public DoubleParam LJFF;
    public DoubleParam LJI;
    public DoubleParam LJII;

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Boolean bool = Boolean.FALSE;
        this.LIZ = new BooleanParam(schemaData, "disable_outside_click_close", bool);
        this.LIZIZ = new BooleanParam(schemaData, "enable_pull_down_close", bool);
        this.LIZJ = new C1540080q4R(schemaData, "gravity", PopupType.BOTTOM);
        this.LIZLLL = new DoubleParam(schemaData, "height", null);
        this.LJ = new UIColorParam(schemaData, "mask_bg_color", null);
        this.LJFF = new DoubleParam(schemaData, "radius", Double.valueOf(8.0d));
        this.LJI = new DoubleParam(schemaData, "radius", null);
        new BooleanParam(schemaData, "show_mask", bool);
        new IntegerParam(schemaData, "transition_animation", 0);
        this.LJII = new DoubleParam(schemaData, "width", null);
    }
}
