package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes45.dex */
public final class ECETagsDTO implements Serializable {
    public final transient Map<Integer, Boolean> a;

    @SerializedName("etag_list")
    public final List<Map<String, Object>> eTagList;

    @SerializedName("etag_list_splitter")
    public final String eTagListSplitter;

    public final ECETagsDTO copy(List<? extends Map<String, ? extends Object>> list, String str) {
        return new ECETagsDTO(list, str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECETagsDTO)) {
            return false;
        }
        ECETagsDTO eCETagsDTO = (ECETagsDTO) obj;
        return Intrinsics.areEqual(this.eTagList, eCETagsDTO.eTagList) && Intrinsics.areEqual(this.eTagListSplitter, eCETagsDTO.eTagListSplitter);
    }

    public int hashCode() {
        List<Map<String, Object>> list = this.eTagList;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.eTagListSplitter;
        return iHashCode + (str != null ? str.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECETagsDTO(eTagList=");
        sb.append(this.eTagList);
        sb.append(", eTagListSplitter=");
        sb.append(this.eTagListSplitter);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final List<Map<String, Object>> getETagList() {
        return this.eTagList;
    }

    public final String getETagListSplitter() {
        return this.eTagListSplitter;
    }

    public final Map<Integer, Boolean> getTagsIsUsable() {
        return this.a;
    }

    public ECETagsDTO() {
        this(null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECETagsDTO(List<? extends Map<String, ? extends Object>> list, String str) {
        this.eTagList = list;
        this.eTagListSplitter = str;
        this.a = new LinkedHashMap();
    }
}
