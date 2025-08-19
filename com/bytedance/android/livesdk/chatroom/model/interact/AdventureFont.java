package com.bytedance.android.livesdk.chatroom.model.interact;

import com.bytedance.android.tools.pbadapter.annotation.ProtoMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@ProtoMessage("webcast.data.AdventurFont")
@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes51.dex */
public class AdventureFont extends FlexModelBase<IAdventureFont> implements IAdventureFont {

    @SerializedName("color")
    public String color;

    @SerializedName("text")
    public String text;

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureFont
    public String getColor() {
        return this.color;
    }

    @Override // com.bytedance.android.livesdk.chatroom.model.interact.IAdventureFont
    public String getText() {
        return this.text;
    }

    public AdventureFont() {
        super(IAdventureFont.class);
        this.text = "";
        this.color = "";
    }
}
