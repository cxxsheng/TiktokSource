package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qBf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1544560qBf implements ISchemaModel {
    public StringParam LIZ;
    public StringParam LIZIZ;
    public StringParam LIZJ;
    public BooleanParam LIZLLL;
    public BooleanParam LJ;
    public BooleanParam LJFF;
    public StringParam LJI;
    public boolean LJII;

    public final String LIZJ() {
        StringParam stringParam = this.LIZJ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("rifleId");
        }
        return stringParam.getValue();
    }

    public final String LIZIZ() {
        StringParam stringParam = this.LIZ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bundleOriginUrl");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData iSchemaData) {
        this.LIZ = new StringParam(iSchemaData, "bundle_origin_url", null);
        this.LIZIZ = new StringParam(iSchemaData, "enter_from", null);
        new StringParam(iSchemaData, "add_common", null);
        Boolean bool = Boolean.FALSE;
        new BooleanParam(iSchemaData, "from_notification", bool);
        this.LIZJ = new StringParam(iSchemaData, "rifle_id", null);
        this.LIZLLL = new BooleanParam(iSchemaData, "bundle_disable_download_dialog", Boolean.TRUE);
        this.LJ = new BooleanParam(iSchemaData, "prerender", bool);
        this.LJFF = new BooleanParam(iSchemaData, "reuse", bool);
        this.LJI = new StringParam(iSchemaData, "disable_pop_gesture", null);
    }
}
