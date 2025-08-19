package X;

import com.bytedance.ies.abmock.SettingsManager;
import com.bytedance.ies.abmock.settings.SettingsKey;
import com.ss.android.ugc.aweme.basic.experiment.setting.CdnSchemaConfig;

@SettingsKey("nearby_gecko_cdn_resource_schema")
/* renamed from: X.0CaQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C320390CaQ {
    public static final CdnSchemaConfig LIZ;

    static {
        CdnSchemaConfig cdnSchemaConfig = new CdnSchemaConfig("https://lf3-static.bytednsdoc.com/obj/eden-cn/zljybvzly_lcpahu_lmps_shjvs/ljhwZthlaukjlkulzlp/img/common/nearby/", null);
        CdnSchemaConfig cdnSchemaConfig2 = (CdnSchemaConfig) SettingsManager.getInstance().getValueSafely("nearby_gecko_cdn_resource_schema", CdnSchemaConfig.class, cdnSchemaConfig);
        if (cdnSchemaConfig2 != null) {
            cdnSchemaConfig = cdnSchemaConfig2;
        }
        LIZ = cdnSchemaConfig;
    }
}
