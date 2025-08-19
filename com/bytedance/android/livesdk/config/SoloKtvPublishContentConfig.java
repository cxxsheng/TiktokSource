package com.bytedance.android.livesdk.config;

import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes8.dex */
public final class SoloKtvPublishContentConfig {

    @SerializedName("type")
    public final String LIZ;

    @SerializedName("conditions")
    public final List<String> LIZIZ;

    @SerializedName("start_time")
    public final String LIZJ;

    @SerializedName("end_time")
    public final String LIZLLL;

    @SerializedName("contents")
    public final List<SoloKtvPublishContentsInfo> LJ;

    @SerializedName("challenges")
    public final List<SoloKtvPublishContentsInfo> LJFF;

    public final List<SoloKtvPublishContentsInfo> getChallenges() {
        return this.LJFF;
    }

    public final List<String> getCondition() {
        return this.LIZIZ;
    }

    public final List<SoloKtvPublishContentsInfo> getContents() {
        return this.LJ;
    }

    public final String getEndTime() {
        return this.LIZLLL;
    }

    public final String getStartTime() {
        return this.LIZJ;
    }

    public final String getType() {
        return this.LIZ;
    }

    public SoloKtvPublishContentConfig() {
        this("", CollectionsKt__CollectionsKt.emptyList(), "", "", CollectionsKt__CollectionsKt.emptyList(), CollectionsKt__CollectionsKt.emptyList());
    }

    public SoloKtvPublishContentConfig(String type, List<String> condition, String startTime, String endTime, List<SoloKtvPublishContentsInfo> contents, List<SoloKtvPublishContentsInfo> challenges) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(condition, "condition");
        Intrinsics.checkNotNullParameter(startTime, "startTime");
        Intrinsics.checkNotNullParameter(endTime, "endTime");
        Intrinsics.checkNotNullParameter(contents, "contents");
        Intrinsics.checkNotNullParameter(challenges, "challenges");
        this.LIZ = type;
        this.LIZIZ = condition;
        this.LIZJ = startTime;
        this.LIZLLL = endTime;
        this.LJ = contents;
        this.LJFF = challenges;
    }
}
