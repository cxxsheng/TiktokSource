package X;

import com.bytedance.android.anniex.base.depend.AnnieXRuntime;
import com.bytedance.ies.bullet.service.base.BulletSettings;
import com.bytedance.ies.bullet.service.base.ISettingService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.schema.ISchemaMutableData;
import com.bytedance.ies.bullet.service.sdk.SchemaInterceptor;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimation;
import com.bytedance.ies.bullet.service.sdk.param.OutAnimationParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ps2, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1532390ps2 extends SchemaInterceptor {
    public final String LIZ;
    public final String LIZIZ;

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final String getName() {
        return this.LIZIZ;
    }

    public C1532390ps2(String bid) {
        Intrinsics.checkNotNullParameter(bid, "bid");
        this.LIZ = bid;
        this.LIZIZ = "WebStandardInterceptor";
    }

    @Override // com.bytedance.ies.bullet.service.sdk.SchemaInterceptor, com.bytedance.ies.bullet.service.schema.ISchemaInterceptor
    public final boolean convert(ISchemaMutableData schemaData) {
        ISettingService iSettingService;
        BulletSettings bulletSettingsProvideBulletSettings;
        Set<String> blockEntranceForm;
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        if (!schemaData.isWeb() || (iSettingService = (ISettingService) ServiceCenter.Companion.instance().get(ISettingService.class)) == null || (bulletSettingsProvideBulletSettings = iSettingService.provideBulletSettings()) == null || !bulletSettingsProvideBulletSettings.getEnableWebStandard()) {
            return true;
        }
        Set<String> blockBid = bulletSettingsProvideBulletSettings.getBlockBid();
        if (blockBid != null && blockBid.contains(this.LIZ)) {
            return true;
        }
        String value = new StringParam(schemaData, "entrance_form", null).getValue();
        if (value != null && (blockEntranceForm = bulletSettingsProvideBulletSettings.getBlockEntranceForm()) != null && blockEntranceForm.contains(value)) {
            return true;
        }
        String value2 = new StringParam(schemaData, "url", null).getValue();
        if (value2 == null) {
            value2 = schemaData.getOriginUrl().toString();
            Intrinsics.checkNotNullExpressionValue(value2, "schemaData.originUrl.toString()");
        }
        int iLIZJ = AnnieXRuntime.LIZ().LIZJ(value2);
        if (iLIZJ != 1) {
            schemaData.addParam("web_domain_party", new IntegerParam(Integer.valueOf(iLIZJ)), true);
            schemaData.addParam("enable_webview_select_search", new BooleanParam(Boolean.TRUE), false);
            schemaData.addParam("need_out_animation", new OutAnimationParam(OutAnimation.RIGHT), true);
            List<String> blockSchema = bulletSettingsProvideBulletSettings.getBlockSchema();
            if (blockSchema != null) {
                Iterator<String> it = blockSchema.iterator();
                while (it.hasNext()) {
                    if (schemaData.getQueryItems().containsKey(it.next())) {
                    }
                }
            }
            schemaData.addParam("enable_third_party_web_ui", new BooleanParam(Boolean.TRUE), true);
            return true;
        }
        return true;
    }
}
