package com.bytedance.android.dynamic.model;

import X.C948680agZ;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* loaded from: classes16.dex */
public final class HTSLivePaidLiveContainer implements Cloneable {

    @SerializedName("has_more")
    public Boolean hasMore;

    @SerializedName("last_ticket_id")
    public String lastTicketId;

    @SerializedName("max_time")
    public Long maxTime;

    @SerializedName("paid_live")
    public ArrayList<C948680agZ> paidLive;

    public final Boolean getHasMore() {
        return this.hasMore;
    }

    public final String getLastTicketId() {
        return this.lastTicketId;
    }

    public final Long getMaxTime() {
        return this.maxTime;
    }

    public final ArrayList<C948680agZ> getPaidLive() {
        return this.paidLive;
    }

    public HTSLivePaidLiveContainer() {
        this(null, null, null, null);
    }

    public Object clone() {
        return super.clone();
    }

    public final void setHasMore(Boolean bool) {
        this.hasMore = bool;
    }

    public final void setLastTicketId(String str) {
        this.lastTicketId = str;
    }

    public final void setMaxTime(Long l) {
        this.maxTime = l;
    }

    public final void setPaidLive(ArrayList<C948680agZ> arrayList) {
        this.paidLive = arrayList;
    }

    public HTSLivePaidLiveContainer(ArrayList<C948680agZ> arrayList, Boolean bool, Long l, String str) {
        this.paidLive = arrayList;
        this.hasMore = bool;
        this.maxTime = l;
        this.lastTicketId = str;
    }
}
