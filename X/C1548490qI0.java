package X;

import android.os.Bundle;
import com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qI0, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548490qI0 extends CommonExtraParamsBundle {
    public StringParam LJII;
    public C1512440pLr LJIIIIZZ;
    public C1512440pLr LJIIIZ;
    public IntegerParam LJIIJ;
    public StringParam LJIIJJI;
    public BooleanParam LJIIL;
    public StringParam LJIILIIL;
    public StringParam LJIILJJIL;
    public StringParam LJIILL;
    public StringParam LJIILLIIL;
    public StringParam LJIIZILJ;
    public BooleanParam LJIJ;
    public BooleanParam LJIJI;
    public StringParam LJIJJ;
    public StringParam LJIJJLI;
    public StringParam LJIL;
    public StringParam LJJ;
    public StringParam LJJI;
    public BooleanParam LJJIFFI;
    public IntegerParam LJJII;
    public IntegerParam LJJIII;
    public IntegerParam LJJIIJ;
    public StringParam LJJIIJZLJL;
    public StringParam LJJIIZ;
    public StringParam LJJIIZI;
    public C1512440pLr LJJIJ;
    public BooleanParam LJJIJIIJI;
    public UIColorParam LJJIJIIJIL;
    public StringParam LJJIJIL;
    public StringParam LJJIJL;
    public BooleanParam LJJIJLIJ;
    public BooleanParam LJJIL;
    public StringParam LJJIZ;

    public final C1512440pLr LIZIZ() {
        C1512440pLr c1512440pLr = this.LJIIIIZZ;
        if (c1512440pLr != null) {
            return c1512440pLr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("adId");
        return null;
    }

    public final C1512440pLr LIZLLL() {
        C1512440pLr c1512440pLr = this.LJIIIZ;
        if (c1512440pLr != null) {
            return c1512440pLr;
        }
        Intrinsics.throwUninitializedPropertyAccessException("creativeId");
        return null;
    }

    public final long LIZ() {
        Long value = LIZIZ().getValue();
        if (value != null) {
            return value.longValue();
        }
        return 0L;
    }

    public final String LIZJ() {
        String string;
        Long value = LIZIZ().getValue();
        if (value == null || (string = value.toString()) == null) {
            return "";
        }
        return string;
    }

    public final String LJ() {
        StringParam stringParam = this.LJIILL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadAppIcon");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJFF() {
        StringParam stringParam = this.LJIILJJIL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadAppName");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJI() {
        StringParam stringParam = this.LJIILLIIL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadPkgName");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJII() {
        StringParam stringParam = this.LJIILIIL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadUrl");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIIIIZZ() {
        StringParam stringParam = this.LJII;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            stringParam = null;
        }
        return stringParam.getValue();
    }

    public final String LJIIIZ() {
        StringParam stringParam = this.LJIIJJI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logExtra");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIIJ() {
        StringParam stringParam = this.LJIJJLI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openUrl");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIIJJI() {
        StringParam stringParam = this.LJIJJ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickAppUrl");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIIL() {
        StringParam stringParam = this.LJIL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webUrl");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final boolean LJIILIIL() {
        BooleanParam booleanParam = this.LJIIL;
        if (booleanParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isFromAppAd");
            booleanParam = null;
        }
        Boolean value = booleanParam.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // com.bytedance.android.ad.data.base.model.extra.CommonExtraParamsBundle, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Boolean bool = Boolean.FALSE;
        new BooleanParam(schemaData, "is_lynx_landing_page", bool);
        this.LJII = new StringParam(schemaData, "group_id", null);
        C1512440pLr c1512440pLrLJIILJJIL = LJIILJJIL(schemaData, "ad_id");
        Intrinsics.checkNotNullParameter(c1512440pLrLJIILJJIL, "<set-?>");
        this.LJIIIIZZ = c1512440pLrLJIILJJIL;
        C1512440pLr c1512440pLrLJIILJJIL2 = LJIILJJIL(schemaData, "creative_id");
        Intrinsics.checkNotNullParameter(c1512440pLrLJIILJJIL2, "<set-?>");
        this.LJIIIZ = c1512440pLrLJIILJJIL2;
        new C1512440pLr(schemaData, "local_temp_ad_id", 0L);
        this.LJIIJ = new IntegerParam(schemaData, "ad_system_origin", 0);
        this.LJIIJJI = new StringParam(schemaData, "bundle_download_app_log_extra", null);
        this.LJIIL = new BooleanParam(schemaData, "bundle_is_from_app_ad", bool);
        new IntegerParam(schemaData, "bundle_app_ad_from", -1);
        this.LJIILIIL = new StringParam(schemaData, "bundle_download_url", null);
        this.LJIILJJIL = new StringParam(schemaData, "bundle_download_app_name", null);
        this.LJIILL = new StringParam(schemaData, "bundle_download_app_icon", null);
        this.LJIILLIIL = new StringParam(schemaData, Constants.PACKAGE_NAME, null);
        this.LJIIZILJ = new StringParam(schemaData, "bundle_download_app_extra", null);
        Boolean bool2 = Boolean.TRUE;
        this.LJIJ = new BooleanParam(schemaData, "bundle_show_download_status_bar", bool2);
        this.LJIJI = new BooleanParam(schemaData, "bundle_is_download_not_from_detail", bool);
        this.LJIJJ = new StringParam(schemaData, "bundle_ad_quick_app_url", null);
        this.LJIJJLI = new StringParam(schemaData, "bundle_open_url", null);
        this.LJIL = new StringParam(schemaData, "bundle_web_url", null);
        this.LJJ = new StringParam(schemaData, "ad_type", null);
        this.LJJI = new StringParam(schemaData, "bundle_web_title", null);
        this.LJJIFFI = new BooleanParam(schemaData, "show_report", bool);
        this.LJJII = new IntegerParam(schemaData, "web_type", 0);
        this.LJJIII = new IntegerParam(schemaData, "bundle_download_mode", 0);
        this.LJJIIJ = new IntegerParam(schemaData, "bundle_link_mode", 0);
        this.LJJIIJZLJL = new StringParam(schemaData, "bundle_app_ad_event", null);
        this.LJJIIZ = new StringParam(schemaData, "bundle_open_url", null);
        this.LJJIIZI = new StringParam(schemaData, "bundle_web_url", null);
        this.LJJIJ = new C1512440pLr(schemaData, "user_click_time", 0L);
        this.LJJIJIIJI = new BooleanParam(schemaData, "bundle_support_multiple_download", bool);
        this.LJJIJIIJIL = new UIColorParam(schemaData, "bundle_webview_background", null);
        this.LJJIJIL = new StringParam(schemaData, "track_url_list", null);
        this.LJJIJL = new StringParam(schemaData, "second_page_preload_channel_prefix", null);
        new StringParam(schemaData, "raw_ad_data", null);
        new BooleanParam(schemaData, "bundle_show_lynx_bottom_label", bool);
        new StringParam(schemaData, "bundle_lynx_bottom_label_template_url", null);
        new StringParam(schemaData, "bundle_lynx_bottom_label_data", null);
        this.LJJIJLIJ = new BooleanParam(schemaData, "hide_more", bool2);
        this.LJJIL = new BooleanParam(schemaData, "use_ordinary_web", bool2);
        this.LJJIZ = new StringParam(schemaData, "compliance_data", null);
    }

    public static C1512440pLr LJIILJJIL(ISchemaData iSchemaData, String str) {
        Bundle bundle = iSchemaData.getBundle();
        if (bundle != null) {
            Long lValueOf = Long.valueOf(bundle.getLong(str));
            if (lValueOf.longValue() > 0) {
                return new C1512440pLr(Long.valueOf(lValueOf.longValue()));
            }
        }
        return new C1512440pLr(iSchemaData, str, 0L);
    }
}
