package com.bytedance.android.ec.model.promotion;

import X.C0ON1;
import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.io.Serializable;

/* loaded from: classes7.dex */
public final class ECFindSimilarConfig implements Serializable {
    public static final C0ON1 Companion = new Object() { // from class: X.0ON1
    };

    @SerializedName("type")
    public final int type;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String title = "找相似";

    @SerializedName("schema")
    public final String schema = "sslocal://webcast_webview?type=popup&web_bg_color=%23FFFFFF&url=https%3A%2F%2Fffh.jinritemai.com%2Frender%2Fecommerce_mall_similar_find%2Findex.html%3F__pia_manifest__%3D%257B%2522worker%2522%253Atrue%252C%2522page_name%2522%253A%2522index%2522%252C%2522public_path%2522%253A%2522https%253A%252F%252Flf-webcast-sourcecdn-tos.bytegecko.com%252Fobj%252Fbyte-gurd-source%252F10181%252Fgecko%252Fresource%252Fecommerce_mall_similar_find%252F%2522%257D%26enter_from%3Dlive_list_card%26product_id%3D123456%26half_screen%3D1%26disable_slide_fetch%3D1%26next_page_half%3D1%26show_same_shop_rec%3D1%26show_mall_entrance%3D1&hide_nav_bar=1&title=%E6%89%BE%E7%9B%B8%E4%BC%BC&status_bar_color=black&status_font_dark=1&trans_status_bar=1&use_wk_falcon=1&use_pia=1&gravity=bottom&height_percent=73&add_safe_area_height=0&use_real_screen_height=1";

    @SerializedName("schema_params_type")
    public final String schemaParamsType = "find_similar";

    public final String getSchema() {
        return this.schema;
    }

    public final String getSchemaParamsType() {
        return this.schemaParamsType;
    }

    public final String getTitle() {
        return this.title;
    }

    public final int getType() {
        return this.type;
    }
}
