package com.bytedance.android.livesdk.chatroom.model;

import com.bytedance.android.live.base.model.message.IText;
import com.bytedance.android.livesdk.message.model.ILuckyBoxMessage;
import com.bytedance.tools.kcp.modelx.runtime.FlexModelBase;
import com.bytedance.tools.kcp.modelx.runtime.internal.decode.FlexModelJsonAdapter;
import com.google.gson.annotations.JsonAdapter;
import com.google.gson.annotations.SerializedName;

@JsonAdapter(FlexModelJsonAdapter.class)
/* loaded from: classes27.dex */
public class LuckyBoxTextMessageParams extends FlexModelBase<ILuckyBoxMessage.ITextMessageParams> implements ILuckyBoxMessage.ITextMessageParams {

    @SerializedName("text")
    public IText text;

    @Override // com.bytedance.android.livesdk.message.model.ILuckyBoxMessage.ITextMessageParams
    public IText getText() {
        return this.text;
    }

    public LuckyBoxTextMessageParams() {
        super(ILuckyBoxMessage.ITextMessageParams.class);
    }
}
