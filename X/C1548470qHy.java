package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qHy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1548470qHy extends BDXWebKitModel {
    public StringParam LJJI;
    public StringParam LJJIFFI;
    public StringParam LJJII;
    public StringParam LJJIII;
    public StringParam LJJIIJ;
    public StringParam LJJIIJZLJL;
    public IntegerParam LJJIIZ;
    public BooleanParam LJJIIZI;
    public BooleanParam LJJIJ;
    public BooleanParam LJJIJIIJI;
    public BooleanParam LJJIJIIJIL;
    public IntegerParam LJJIJIL;
    public BooleanParam LJJIJL;
    public BooleanParam LJJIJLIJ;
    public StringParam LJJIL;
    public BooleanParam LJJIZ;
    public C1512440pLr LJJJI;
    public StringParam LJJJIL;
    public BooleanParam LJJJJ;
    public BooleanParam LJJJJI;
    public BooleanParam LJJ = new BooleanParam(Boolean.FALSE);
    public StringParam LJJJ = new StringParam(null);

    public final String LIZIZ() {
        StringParam stringParam = this.LJJII;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("awemeId");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LIZJ() {
        StringParam stringParam = this.LJJIIJ;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("enterFrom");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LIZLLL() {
        StringParam stringParam = this.LJJIII;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("groupId");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJ() {
        StringParam stringParam = this.LJJI;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("bundleOriginUrl");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final String LJFF() {
        StringParam stringParam = this.LJJIIJZLJL;
        if (stringParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preloadChannel");
            stringParam = null;
        }
        String value = stringParam.getValue();
        if (value == null) {
            return "";
        }
        return value;
    }

    public final int LJI() {
        IntegerParam integerParam = this.LJJIIZ;
        if (integerParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preloadWeb");
            integerParam = null;
        }
        Integer value = integerParam.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        Boolean bool = Boolean.FALSE;
        this.LJJ = new BooleanParam(schemaData, "copy_link_action", bool);
        this.LJJI = new StringParam(schemaData, "bundle_origin_url", null);
        this.LJJIFFI = new StringParam(schemaData, "owner_id", null);
        this.LJJII = new StringParam(schemaData, "aweme_id", null);
        this.LJJIII = new StringParam(schemaData, "group_id", null);
        this.LJJIIJ = new StringParam(schemaData, "enter_from", null);
        this.LJJIIJZLJL = new StringParam(schemaData, "preload_channel_name", null);
        this.LJJIIZ = new IntegerParam(schemaData, "preload_web_status", 0);
        new StringParam(schemaData, "add_common", null);
        this.LJJIIZI = new BooleanParam(schemaData, "show_not_official_content_warning", bool);
        new BooleanParam(schemaData, "control_request_url", bool);
        this.LJJIJ = new BooleanParam(schemaData, "from_notification", bool);
        this.LJJIJIIJI = new BooleanParam(schemaData, "bundle_auto_play_audio", bool);
        new BooleanParam(schemaData, "safeTemplate", bool);
        this.LJJIJIIJIL = new BooleanParam(schemaData, "bundle_nav_bar_status_padding", bool);
        this.LJJIJIL = new IntegerParam(schemaData, "preload_is_web_url", 0);
        this.LJJIJL = new BooleanParam(schemaData, "bundle_enable_open_browser_to_download_apk", bool);
        this.LJJIJLIJ = new BooleanParam(schemaData, "use_webview_title", bool);
        this.LJJIL = new StringParam(schemaData, "bundle_web_title", null);
        this.LJJIZ = new BooleanParam(schemaData, "is_from_lynx_land_page", bool);
        this.LJJJ = new StringParam(schemaData, "second_page_preload_channel_name", null);
        this.LJJJI = new C1512440pLr(schemaData, "source_container_id", 0L);
        this.LJJJIL = new StringParam(schemaData, "topbar_type", null);
        this.LJJJJ = new BooleanParam(schemaData, "use_ordinary_web", Boolean.TRUE);
        this.LJJJJI = new BooleanParam(schemaData, "immersive_mode", bool);
    }
}
