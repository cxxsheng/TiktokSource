package com.bytedance.android.atm.api.model.trackconfig;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import java.util.Objects;

/* loaded from: classes13.dex */
public final class TrackContent implements Serializable {

    @SerializedName("add")
    public final Map<String, Object> add;

    @SerializedName("copy")
    public final Map<String, Object> copy;

    @SerializedName("remove")
    public final List<String> remove;

    @SerializedName("update")
    public final Map<String, Object> update;

    public final Object[] LIZ() {
        return new Object[]{this.add, this.update, this.remove, this.copy};
    }

    public final TrackContent copy(Map<String, ? extends Object> map, Map<String, ? extends Object> map2, List<String> list, Map<String, ? extends Object> map3) {
        return new TrackContent(map, map2, list, map3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof TrackContent) {
            return CheckNpe.checkEqual(((TrackContent) obj).LIZ(), LIZ());
        }
        return false;
    }

    public int hashCode() {
        return Objects.hash(LIZ());
    }

    public String toString() {
        return CheckNpe.toStringFormat("TrackContent:%s,%s,%s,%s", LIZ());
    }

    public final Map<String, Object> getAdd() {
        return this.add;
    }

    public final Map<String, Object> getCopy() {
        return this.copy;
    }

    public final List<String> getRemove() {
        return this.remove;
    }

    public final Map<String, Object> getUpdate() {
        return this.update;
    }

    public TrackContent() {
        this(null, null, null, null);
    }

    public TrackContent(Map<String, ? extends Object> map, Map<String, ? extends Object> map2, List<String> list, Map<String, ? extends Object> map3) {
        this.add = map;
        this.update = map2;
        this.remove = list;
        this.copy = map3;
    }
}
