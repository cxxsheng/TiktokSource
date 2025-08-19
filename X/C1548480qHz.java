package X;

import android.os.Bundle;
import com.bytedance.ies.android.rifle.settings.RifleAdSettingManager;
import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import com.bytedance.ies.bullet.service.sdk.param.UIColorParam;
import com.xiaomi.mipush.sdk.Constants;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qHz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1548480qHz extends C1544560qBf implements InterfaceC1543250q9Y {
    public BooleanParam LJIIIIZZ;
    public StringParam LJIIIZ;
    public C1512440pLr LJIIJ;
    public StringParam LJIIJJI;
    public C1512440pLr LJIIL;
    public IntegerParam LJIILIIL;
    public StringParam LJIILJJIL;
    public BooleanParam LJIILL;
    public IntegerParam LJIILLIIL;
    public StringParam LJIIZILJ;
    public StringParam LJIJ;
    public StringParam LJIJI;
    public StringParam LJIJJ;
    public StringParam LJIJJLI;
    public BooleanParam LJIL;
    public BooleanParam LJJ;
    public StringParam LJJI;
    public StringParam LJJIFFI;
    public StringParam LJJII;
    public StringParam LJJIII;
    public StringParam LJJIIJ;
    public BooleanParam LJJIIJZLJL;
    public IntegerParam LJJIIZ;
    public IntegerParam LJJIIZI;
    public IntegerParam LJJIJ;
    public StringParam LJJIJIIJI;
    public StringParam LJJIJIIJIL;
    public StringParam LJJIJIL;
    public C1512440pLr LJJIJL;
    public BooleanParam LJJIJLIJ;
    public UIColorParam LJJIL;
    public StringParam LJJIZ;
    public StringParam LJJJ;
    public BooleanParam LJJJI;
    public BooleanParam LJJJIL;
    public StringParam LJJJJ;

    public final C1512440pLr LJ() {
        C1512440pLr c1512440pLr = this.LJIIJ;
        if (c1512440pLr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adId");
        }
        return c1512440pLr;
    }

    public final StringParam LJII() {
        StringParam stringParam = this.LJIIJJI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creativeId");
        }
        return stringParam;
    }

    public final String LJIIJJI() {
        StringParam stringParam = this.LJIIIZ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
        }
        return stringParam.getValue();
    }

    public final StringParam LJIIL() {
        StringParam stringParam = this.LJIILJJIL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logExtra");
        }
        return stringParam;
    }

    public final BooleanParam LJIJI() {
        BooleanParam booleanParam = this.LJIIIIZZ;
        if (booleanParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isLynxLandingPage");
        }
        return booleanParam;
    }

    public final String LJFF() {
        String strValueOf;
        C1512440pLr c1512440pLr = this.LJIIJ;
        if (c1512440pLr == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adId");
        }
        Long value = c1512440pLr.getValue();
        if (value != null && (strValueOf = String.valueOf(value.longValue())) != null) {
            return strValueOf;
        }
        return "";
    }

    public final String LJI() {
        StringParam stringParam = this.LJJIII;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("adType");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIIIIZZ() {
        StringParam stringParam = this.LJIJ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadAppName");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIIIZ() {
        StringParam stringParam = this.LJIJJ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadPkgName");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIIJ() {
        StringParam stringParam = this.LJIIZILJ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadUrl");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIILIIL() {
        StringParam stringParam = this.LJIILJJIL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logExtra");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIILJJIL() {
        StringParam stringParam = this.LJJIFFI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("openUrl");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIILL() {
        StringParam stringParam = this.LJJI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("quickAppUrl");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIILLIIL() {
        StringParam stringParam = this.LJJIZ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("trackUrlList");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJIIZILJ() {
        StringParam stringParam = this.LJJII;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("webUrl");
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final boolean LJIJ() {
        BooleanParam booleanParam = this.LJIILL;
        if (booleanParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("isFromAppAd");
        }
        Boolean value = booleanParam.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    @Override // X.InterfaceC1543250q9Y
    public final JSONObject LIZ() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        StringParam stringParam = this.LJIIJJI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("creativeId");
        }
        JSONObject jSONObjectPutOpt = jSONObject.putOpt("ad_creative_id", stringParam.getValue());
        StringParam stringParam2 = this.LJIILJJIL;
        if (stringParam2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("logExtra");
        }
        JSONObject jSONObjectPutOpt2 = jSONObjectPutOpt.putOpt("ad_log_extra", stringParam2.getValue());
        Intrinsics.checkExpressionValueIsNotNull(jSONObjectPutOpt2, "JSONObject()\n           …g_extra\", logExtra.value)");
        return jSONObjectPutOpt2;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final long LIZLLL() {
        /*
            r6 = this;
            X.0pLr r1 = r6.LJIIJ
            if (r1 != 0) goto L9
            java.lang.String r0 = "adId"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
        L9:
            java.lang.Object r5 = r1.getValue()
            java.lang.Long r5 = (java.lang.Long) r5
            com.bytedance.ies.android.base.runtime.depend.IHostContextDepend r0 = X.C1544500qBZ.LIZLLL
            r3 = 0
            if (r0 == 0) goto L2a
            boolean r0 = r0.isDebuggable()
            if (r0 == 0) goto L2a
            if (r5 == 0) goto L25
            long r1 = r5.longValue()
            int r0 = (r1 > r3 ? 1 : (r1 == r3 ? 0 : -1))
            if (r0 > 0) goto L2c
        L25:
            java.lang.String r0 = "AdExtraParamsBundle"
            X.C0KZV.LIZIZ(r0)
        L2a:
            if (r5 == 0) goto L30
        L2c:
            long r3 = r5.longValue()
        L30:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1548480qHz.LIZLLL():long");
    }

    @Override // X.C1544560qBf, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public final void initWithData(ISchemaData iSchemaData) {
        C1512440pLr c1512440pLr;
        StringParam stringParam;
        String string;
        Long lValueOf;
        super.initWithData(iSchemaData);
        Boolean bool = Boolean.FALSE;
        this.LJIIIIZZ = new BooleanParam(iSchemaData, "is_lynx_landing_page", bool);
        this.LJIIIZ = new StringParam(iSchemaData, "group_id", null);
        RifleAdSettingManager.LIZLLL.getClass();
        C1541030q5y c1541030q5yLIZIZ = C1515010pQ0.LIZ().LIZIZ();
        if (c1541030q5yLIZIZ != null && c1541030q5yLIZIZ.LIZ()) {
            Bundle bundle = iSchemaData.getBundle();
            if (bundle != null) {
                lValueOf = Long.valueOf(bundle.getLong("ad_id"));
            } else {
                lValueOf = 0L;
            }
            c1512440pLr = new C1512440pLr(lValueOf);
        } else {
            c1512440pLr = new C1512440pLr(iSchemaData, "ad_id", 0L);
        }
        this.LJIIJ = c1512440pLr;
        C1541030q5y c1541030q5yLIZIZ2 = C1515010pQ0.LIZ().LIZIZ();
        if (c1541030q5yLIZIZ2 != null && c1541030q5yLIZIZ2.LIZ()) {
            Bundle bundle2 = iSchemaData.getBundle();
            if (bundle2 != null) {
                string = bundle2.getString("creative_id");
            } else {
                string = null;
            }
            stringParam = new StringParam(string);
        } else {
            stringParam = new StringParam(iSchemaData, "creative_id", null);
        }
        this.LJIIJJI = stringParam;
        this.LJIIL = new C1512440pLr(iSchemaData, "local_temp_ad_id", 0L);
        this.LJIILIIL = new IntegerParam(iSchemaData, "ad_system_origin", 0);
        this.LJIILJJIL = new StringParam(iSchemaData, "bundle_download_app_log_extra", null);
        this.LJIILL = new BooleanParam(iSchemaData, "bundle_is_from_app_ad", bool);
        this.LJIILLIIL = new IntegerParam(iSchemaData, "bundle_app_ad_from", -1);
        this.LJIIZILJ = new StringParam(iSchemaData, "bundle_download_url", null);
        this.LJIJ = new StringParam(iSchemaData, "bundle_download_app_name", null);
        this.LJIJI = new StringParam(iSchemaData, "bundle_download_app_icon", null);
        this.LJIJJ = new StringParam(iSchemaData, Constants.PACKAGE_NAME, null);
        this.LJIJJLI = new StringParam(iSchemaData, "bundle_download_app_extra", null);
        Boolean bool2 = Boolean.TRUE;
        this.LJIL = new BooleanParam(iSchemaData, "bundle_show_download_status_bar", bool2);
        this.LJJ = new BooleanParam(iSchemaData, "bundle_is_download_not_from_detail", bool);
        this.LJJI = new StringParam(iSchemaData, "bundle_ad_quick_app_url", null);
        this.LJJIFFI = new StringParam(iSchemaData, "bundle_open_url", null);
        this.LJJII = new StringParam(iSchemaData, "bundle_web_url", null);
        this.LJJIII = new StringParam(iSchemaData, "ad_type", null);
        this.LJJIIJ = new StringParam(iSchemaData, "bundle_web_title", null);
        this.LJJIIJZLJL = new BooleanParam(iSchemaData, "show_report", bool);
        this.LJJIIZ = new IntegerParam(iSchemaData, "web_type", 0);
        this.LJJIIZI = new IntegerParam(iSchemaData, "bundle_download_mode", 0);
        this.LJJIJ = new IntegerParam(iSchemaData, "bundle_link_mode", 0);
        this.LJJIJIIJI = new StringParam(iSchemaData, "bundle_app_ad_event", null);
        this.LJJIJIIJIL = new StringParam(iSchemaData, "bundle_open_url", null);
        this.LJJIJIL = new StringParam(iSchemaData, "bundle_web_url", null);
        this.LJJIJL = new C1512440pLr(iSchemaData, "user_click_time", 0L);
        this.LJJIJLIJ = new BooleanParam(iSchemaData, "bundle_support_multiple_download", bool);
        this.LJJIL = new UIColorParam(iSchemaData, "bundle_webview_background", null);
        this.LJJIZ = new StringParam(iSchemaData, "track_url_list", null);
        this.LJJJ = new StringParam(iSchemaData, "second_page_preload_channel_prefix", null);
        new StringParam(iSchemaData, "raw_ad_data", null);
        new BooleanParam(iSchemaData, "bundle_show_lynx_bottom_label", bool);
        new StringParam(iSchemaData, "bundle_lynx_bottom_label_template_url", null);
        new StringParam(iSchemaData, "bundle_lynx_bottom_label_data", null);
        this.LJJJI = new BooleanParam(iSchemaData, "hide_more", bool2);
        this.LJJJIL = new BooleanParam(iSchemaData, "use_ordinary_web", bool2);
        this.LJJJJ = new StringParam(iSchemaData, "compliance_data", null);
    }
}
