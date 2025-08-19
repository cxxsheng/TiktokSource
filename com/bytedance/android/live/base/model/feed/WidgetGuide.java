package com.bytedance.android.live.base.model.feed;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;

@ProtoMessage("webcast.api.feed.WidgetGuide")
/* loaded from: classes51.dex */
public class WidgetGuide implements Serializable {

    @SerializedName("button_schema_url")
    public String buttonSchemaUrl;

    @SerializedName("button_text")
    public String buttonText;

    @SerializedName("button_type")
    public String buttonType;

    @SerializedName("guide_text")
    public String guideText;

    @SerializedName("guide_text_tag")
    public String guideTextTag;

    @SerializedName("is_anchor")
    public Boolean isAnchor;
}
