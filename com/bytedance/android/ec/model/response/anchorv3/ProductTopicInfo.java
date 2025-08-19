package com.bytedance.android.ec.model.response.anchorv3;

import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;

/* loaded from: classes53.dex */
public final class ProductTopicInfo implements Serializable {

    @SerializedName("topic_list")
    public final List<TopicItemInfo> topicItemList;

    public final List<TopicItemInfo> getTopicItemList() {
        return this.topicItemList;
    }
}
