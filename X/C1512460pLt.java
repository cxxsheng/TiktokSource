package X;

import android.os.Bundle;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.ISchemaModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0pLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1512460pLt implements ISchemaModel {
    public Long LIZ;
    public StringParam LIZIZ;
    public IntegerParam LIZJ;
    public Long LIZLLL;
    public StringParam LJ;
    public StringParam LJFF;
    public StringParam LJI;
    public C1512440pLr LJII;
    public BooleanParam LJIIIIZZ;
    public StringParam LJIIIZ;
    public StringParam LJIIJ;
    public StringParam LJIIJJI;

    @Override // com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        this.LIZ = Long.valueOf(LIZ(schemaData, "ad_id"));
        this.LIZIZ = new StringParam(schemaData, "ad_info_json", null);
        this.LIZJ = new IntegerParam(schemaData, "ad_system_origin", 0);
        this.LIZLLL = Long.valueOf(LIZ(schemaData, "cid"));
        this.LJ = new StringParam(schemaData, "download_app_name", null);
        this.LJFF = new StringParam(schemaData, "download_url", null);
        this.LJI = new StringParam(schemaData, "extra_ad_type", null);
        this.LJII = new C1512440pLr(schemaData, "group_id", 0L);
        this.LJIIIIZZ = new BooleanParam(schemaData, "has_ad_info_json", Boolean.FALSE);
        this.LJIIIZ = new StringParam(schemaData, "log_extra", null);
        this.LJIIJ = new StringParam(schemaData, "bundle_download_app_log_extra", null);
        this.LJIIJJI = new StringParam(schemaData, "aweme_package_name", null);
    }

    public static long LIZ(ISchemaData schemaData, String key) {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        Intrinsics.checkNotNullParameter(key, "key");
        Bundle bundle = schemaData.getBundle();
        if (bundle != null) {
            long j = bundle.getLong(key, 0L);
            if (j <= 0) {
                String string = bundle.getString(key);
                if (string != null) {
                    lValueOf = Long.valueOf(Long.parseLong(string));
                }
            } else {
                lValueOf = Long.valueOf(j);
            }
            if (lValueOf != null) {
                return lValueOf.longValue();
            }
        }
        Long value = new C1512440pLr(schemaData, key, null).getValue();
        if (value == null) {
            return 0L;
        }
        return value.longValue();
    }
}
