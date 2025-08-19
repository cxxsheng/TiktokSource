package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.FastMatchResultTag")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class FastMatchResultTag extends FlexModelBase<IFastMatchResultTag> implements IFastMatchResultTag {

    @SerializedName("tag_name")
    public String tagName;

    @SerializedName("value")
    public String value;

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchResultTag
    public String getTagName() {
        return this.tagName;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.IFastMatchResultTag
    public String getValue() {
        return this.value;
    }

    public FastMatchResultTag() {
        super(IFastMatchResultTag.class);
    }
}
