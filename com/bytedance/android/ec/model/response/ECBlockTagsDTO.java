package com.bytedance.android.ec.model.response;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.io.Serializable;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class ECBlockTagsDTO implements Serializable {

    @SerializedName("etags")
    public final ECETagsDTO eTags;

    @SerializedName("event_params")
    public final List<Map<String, String>> eventParams;

    @SerializedName("label_names")
    public final List<String> labelNames;

    @SerializedName("server_time")
    public final Long serverTime;

    @SerializedName("track_tags")
    public final List<String> trackTags;

    public final ECBlockTagsDTO copy(ECETagsDTO eCETagsDTO, List<String> list, List<String> list2, List<? extends Map<String, String>> list3, Long l) {
        return new ECBlockTagsDTO(eCETagsDTO, list, list2, list3, l);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ECBlockTagsDTO)) {
            return false;
        }
        ECBlockTagsDTO eCBlockTagsDTO = (ECBlockTagsDTO) obj;
        return Intrinsics.areEqual(this.eTags, eCBlockTagsDTO.eTags) && Intrinsics.areEqual(this.labelNames, eCBlockTagsDTO.labelNames) && Intrinsics.areEqual(this.trackTags, eCBlockTagsDTO.trackTags) && Intrinsics.areEqual(this.eventParams, eCBlockTagsDTO.eventParams) && Intrinsics.areEqual(this.serverTime, eCBlockTagsDTO.serverTime);
    }

    public int hashCode() {
        ECETagsDTO eCETagsDTO = this.eTags;
        int iHashCode = (eCETagsDTO == null ? 0 : eCETagsDTO.hashCode()) * 31;
        List<String> list = this.labelNames;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.trackTags;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        List<Map<String, String>> list3 = this.eventParams;
        int iHashCode4 = (iHashCode3 + (list3 == null ? 0 : list3.hashCode())) * 31;
        Long l = this.serverTime;
        return iHashCode4 + (l != null ? l.hashCode() : 0);
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ECBlockTagsDTO(eTags=");
        sb.append(this.eTags);
        sb.append(", labelNames=");
        sb.append(this.labelNames);
        sb.append(", trackTags=");
        sb.append(this.trackTags);
        sb.append(", eventParams=");
        sb.append(this.eventParams);
        sb.append(", serverTime=");
        sb.append(this.serverTime);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    public final ECETagsDTO getETags() {
        return this.eTags;
    }

    public final List<Map<String, String>> getEventParams() {
        return this.eventParams;
    }

    public final List<String> getLabelNames() {
        return this.labelNames;
    }

    public final Long getServerTime() {
        return this.serverTime;
    }

    public final List<String> getTrackTags() {
        return this.trackTags;
    }

    public ECBlockTagsDTO() {
        this(null, null, null, null, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public ECBlockTagsDTO(ECETagsDTO eCETagsDTO, List<String> list, List<String> list2, List<? extends Map<String, String>> list3, Long l) {
        this.eTags = eCETagsDTO;
        this.labelNames = list;
        this.trackTags = list2;
        this.eventParams = list3;
        this.serverTime = l;
    }
}
