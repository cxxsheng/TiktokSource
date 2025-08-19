package com.bytedance.android.livesdk.chatroom.model.interact;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* loaded from: classes53.dex */
public class ListSearchHintData {

    @SerializedName("source")
    public String LIZ;

    @SerializedName("type")
    public String LIZIZ;

    @SerializedName("words")
    public List<SearchHintWordInfo> LIZJ;

    public List<SearchHintWordInfo> getWords() {
        return this.LIZJ;
    }
}
