package com.bytedance.android.ec.model.response;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.Constants;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;

/* loaded from: classes23.dex */
public final class MoreActions implements Serializable {

    @SerializedName("actions")
    public List<Action> actions;

    @SerializedName("track_params")
    public Map<String, String> trackParams;

    public final List<Action> getActions() {
        return this.actions;
    }

    public final Map<String, String> getTrackParams() {
        return this.trackParams;
    }

    public String toString() {
        List<Action> list = this.actions;
        if (list != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(((Action) it.next()).getTitle());
            }
            String strJoinToString$default = CollectionsKt___CollectionsKt.joinToString$default(arrayList, Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null);
            if (strJoinToString$default != null) {
                return strJoinToString$default;
            }
        }
        return "";
    }

    public final void setActions(List<Action> list) {
        this.actions = list;
    }

    public final void setTrackParams(Map<String, String> map) {
        this.trackParams = map;
    }
}
