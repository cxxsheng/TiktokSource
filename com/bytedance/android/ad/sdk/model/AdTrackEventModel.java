package com.bytedance.android.ad.sdk.model;

import X.C21433618nb;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes40.dex */
public final class AdTrackEventModel {
    public static final C21433618nb Companion = new Object() { // from class: X.18nb
    };
    public final JSONObject adExtJson;
    public final long adId;
    public final Map<String, String> contextMacroMap;
    public final boolean isStandard;
    public final String logExtra;
    public final long nonStdAdid;
    public final String trackLabel;
    public final List<String> urls;

    public final JSONObject getAdExtJson() {
        return this.adExtJson;
    }

    public final long getAdId() {
        return this.adId;
    }

    public final Map<String, String> getContextMacroMap() {
        return this.contextMacroMap;
    }

    public final String getLogExtra() {
        return this.logExtra;
    }

    public final long getNonStdAdid() {
        return this.nonStdAdid;
    }

    public final String getTrackLabel() {
        return this.trackLabel;
    }

    public final List<String> getUrls() {
        return this.urls;
    }

    public final boolean isStandard() {
        return this.isStandard;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTrackEventModel(String trackLabel, List<String> list, long j, String str, JSONObject jSONObject) {
        this(trackLabel, list, j, str, jSONObject, true, -1L, null);
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
    }

    public String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TrackEventModel(trackLabel='");
        sb.append(this.trackLabel);
        sb.append("', urls=");
        sb.append(this.urls);
        sb.append(", adId=");
        sb.append(this.adId);
        sb.append(", logExtra=");
        sb.append(this.logExtra);
        sb.append(", adExtJson=");
        sb.append(this.adExtJson);
        sb.append(", isStandard=");
        sb.append(this.isStandard);
        sb.append(", nonStdAdid=");
        sb.append(this.nonStdAdid);
        sb.append(", contextMacroMap=");
        sb.append(this.contextMacroMap);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTrackEventModel(String trackLabel) {
        this(trackLabel, null, -1L, null, null, true, -1L, null);
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTrackEventModel(String trackLabel, List<String> list) {
        this(trackLabel, list, -1L, null, null, true, -1L, null);
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTrackEventModel(String trackLabel, List<String> list, long j) {
        this(trackLabel, list, j, null, null, true, -1L, null);
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTrackEventModel(String trackLabel, List<String> list, long j, String str) {
        this(trackLabel, list, j, str, null, true, -1L, null);
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTrackEventModel(String trackLabel, List<String> list, long j, String str, JSONObject jSONObject, boolean z) {
        this(trackLabel, list, j, str, jSONObject, z, -1L, null);
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public AdTrackEventModel(String trackLabel, List<String> list, long j, String str, JSONObject jSONObject, boolean z, long j2) {
        this(trackLabel, list, j, str, jSONObject, z, j2, null);
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
    }

    public AdTrackEventModel(String trackLabel, List<String> list, long j, String str, JSONObject jSONObject, boolean z, long j2, Map<String, String> map) {
        Intrinsics.checkNotNullParameter(trackLabel, "trackLabel");
        this.trackLabel = trackLabel;
        this.urls = list;
        this.adId = j;
        this.logExtra = str;
        this.adExtJson = jSONObject;
        this.isStandard = z;
        this.nonStdAdid = j2;
        this.contextMacroMap = map;
    }
}
