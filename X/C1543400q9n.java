package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q9n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1543400q9n extends BDXWebKitModel {
    public StringParam LJJ;
    public StringParam LJJI;
    public IntegerParam LJJIFFI;
    public BooleanParam LJJII;
    public IntegerParam LJJIII;
    public BooleanParam LJJIIJ;
    public BooleanParam LJJIIJZLJL;
    public BooleanParam LJJIIZ;
    public BooleanParam LJJIIZI;
    public StringParam LJJIJ;
    public BooleanParam LJJIJIIJI;
    public BooleanParam LJJIJIIJIL;
    public BooleanParam LJJIJIL;

    public final int LIZIZ() {
        IntegerParam integerParam = this.LJJIFFI;
        if (integerParam == null) {
            Intrinsics.throwUninitializedPropertyAccessException("preloadWeb");
        }
        Integer value = integerParam.getValue();
        if (value != null) {
            return value.intValue();
        }
        return 0;
    }

    @Override // com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData iSchemaData) {
        super.initWithData(iSchemaData);
        this.LJJ = new StringParam(iSchemaData, "bundle_web_title", null);
        this.LJJI = new StringParam(iSchemaData, "preload_channel_name", null);
        this.LJJIFFI = new IntegerParam(iSchemaData, "preload_web_status", 0);
        Boolean bool = Boolean.FALSE;
        this.LJJII = new BooleanParam(iSchemaData, "show_not_official_content_warning", bool);
        new BooleanParam(iSchemaData, "safeTemplate", bool);
        new BooleanParam(iSchemaData, "bundle_nav_bar_status_padding", bool);
        this.LJJIII = new IntegerParam(iSchemaData, "preload_is_web_url", 0);
        this.LJJIIJ = new BooleanParam(iSchemaData, "bundle_enable_open_browser_to_download_apk", bool);
        this.LJJIIJZLJL = new BooleanParam(bool);
        Boolean bool2 = Boolean.TRUE;
        this.LJJIIZ = new BooleanParam(iSchemaData, "media_playback_requires_user_gesture", bool2);
        this.LJJIIZI = new BooleanParam(iSchemaData, "use_webview_title", bool2);
        this.LJJIJ = new StringParam(iSchemaData, "topbar_type", null);
        this.LJJIJIIJI = new BooleanParam(iSchemaData, "use_ordinary_web", bool2);
        this.LJJIJIIJIL = new BooleanParam(iSchemaData, "immersive_mode", bool);
        this.LJJIJIL = new BooleanParam(iSchemaData, "copy_link_action", bool);
    }
}
