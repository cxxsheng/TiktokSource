package com.bytedance.android.ec.hybrid.data.entity;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes.dex */
public final class ECPreloadCardConfig implements Serializable {

    @SerializedName("na_mall_card_schema_query_config")
    public List<CardQueryFromSetting> cardDynamicQuery;

    public final ECPreloadCardConfig copy(List<CardQueryFromSetting> list) {
        return new ECPreloadCardConfig(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof ECPreloadCardConfig) && Intrinsics.areEqual(this.cardDynamicQuery, ((ECPreloadCardConfig) obj).cardDynamicQuery);
    }

    public int hashCode() {
        List<CardQueryFromSetting> list = this.cardDynamicQuery;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECPreloadCardConfig(cardDynamicQuery=");
        sb.append(this.cardDynamicQuery);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<CardQueryFromSetting> getCardDynamicQuery() {
        return this.cardDynamicQuery;
    }

    public ECPreloadCardConfig() {
        this(null);
    }

    public final void setCardDynamicQuery(List<CardQueryFromSetting> list) {
        this.cardDynamicQuery = list;
    }

    public ECPreloadCardConfig(List<CardQueryFromSetting> list) {
        this.cardDynamicQuery = list;
    }
}
