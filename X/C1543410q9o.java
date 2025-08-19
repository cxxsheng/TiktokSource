package X;

import com.bytedance.ies.bullet.service.schema.ISchemaData;
import com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel;
import com.bytedance.ies.bullet.service.sdk.param.BooleanParam;
import com.bytedance.ies.bullet.service.sdk.param.IntegerParam;
import com.bytedance.ies.bullet.service.sdk.param.StringParam;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0q9o, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public class C1543410q9o extends BDXWebKitModel {
    public StringParam LJJ;
    public BooleanParam LJJI;
    public BooleanParam LJJIFFI;
    public BooleanParam LJJII;
    public BooleanParam LJJIII;
    public BooleanParam LJJIIJ;
    public StringParam LJJIIJZLJL;
    public BooleanParam LJJIIZ;
    public BooleanParam LJJIIZI;
    public BooleanParam LJJIJ;

    @Override // com.bytedance.ies.bullet.service.schema.model.BDXWebKitModel, X.C1525740phJ, com.bytedance.ies.bullet.service.schema.ISchemaModel
    public void initWithData(ISchemaData schemaData) {
        Intrinsics.checkNotNullParameter(schemaData, "schemaData");
        super.initWithData(schemaData);
        this.LJJ = new StringParam(schemaData, "bundle_web_title", null);
        new StringParam(schemaData, "preload_channel_name", null);
        new IntegerParam(schemaData, "preload_web_status", 0);
        Boolean bool = Boolean.FALSE;
        this.LJJI = new BooleanParam(schemaData, "show_not_official_content_warning", bool);
        new BooleanParam(schemaData, "safeTemplate", bool);
        new BooleanParam(schemaData, "bundle_nav_bar_status_padding", bool);
        new IntegerParam(schemaData, "preload_is_web_url", 0);
        this.LJJIFFI = new BooleanParam(schemaData, "bundle_enable_open_browser_to_download_apk", bool);
        Boolean bool2 = Boolean.TRUE;
        this.LJJII = new BooleanParam(schemaData, "enable_long_click", bool2);
        this.LJJIII = new BooleanParam(schemaData, "media_playback_requires_user_gesture", bool2);
        this.LJJIIJ = new BooleanParam(schemaData, "use_webview_title", bool2);
        this.LJJIIJZLJL = new StringParam(schemaData, "topbar_type", null);
        this.LJJIIZ = new BooleanParam(schemaData, "use_ordinary_web", bool2);
        this.LJJIIZI = new BooleanParam(schemaData, "immersive_mode", bool);
        this.LJJIJ = new BooleanParam(schemaData, "copy_link_action", bool);
    }
}
