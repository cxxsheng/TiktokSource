package com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LiveKtvScoreLevelConfig {

    @SerializedName("name")
    public String LIZ;

    @SerializedName("max")
    public float LIZIZ;

    @SerializedName("min")
    public float LIZJ;

    @SerializedName("url")
    public String LIZLLL;

    public final float getMax() {
        return this.LIZIZ;
    }

    public final float getMin() {
        return this.LIZJ;
    }

    public final String getName() {
        return this.LIZ;
    }

    public final String getUrl() {
        return this.LIZLLL;
    }

    public LiveKtvScoreLevelConfig() {
        this("", 0.0f, 0.0f, "");
    }

    @JvmStatic
    public static final List<LiveKtvScoreLevelConfig> LIZIZ() {
        ArrayList arrayList = new ArrayList();
        arrayList.add(new LiveKtvScoreLevelConfig("perfect", 100.0f, 95.0f, ""));
        arrayList.add(new LiveKtvScoreLevelConfig("great", 95.0f, 80.0f, ""));
        arrayList.add(new LiveKtvScoreLevelConfig("good", 80.0f, 60.0f, ""));
        return arrayList;
    }

    @JvmStatic
    public static final List<LiveKtvScoreLevelConfig> LIZ() {
        ArrayList arrayList = new ArrayList();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/ttlive_ktv_score_rating_sss.webp");
        arrayList.add(new LiveKtvScoreLevelConfig("sss", 1.0f, 0.95f, StringBuilderCache.release(sb)));
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/ttlive_ktv_score_rating_ss.webp");
        arrayList.add(new LiveKtvScoreLevelConfig("ss", 0.95f, 0.9f, StringBuilderCache.release(sb2)));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb3.append("/obj/live-android/ttlive_ktv_score_rating_s.webp");
        arrayList.add(new LiveKtvScoreLevelConfig("s", 0.9f, 0.85f, StringBuilderCache.release(sb3)));
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb4.append("/obj/live-android/ttlive_ktv_score_rating_a.webp");
        arrayList.add(new LiveKtvScoreLevelConfig("a", 0.85f, 0.7f, StringBuilderCache.release(sb4)));
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("https://");
        sb5.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb5.append("/obj/live-android/ttlive_ktv_score_rating_b.webp");
        arrayList.add(new LiveKtvScoreLevelConfig("b", 0.7f, 0.5f, StringBuilderCache.release(sb5)));
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("https://");
        sb6.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb6.append("/obj/live-android/ttlive_ktv_score_rating_c.webp");
        arrayList.add(new LiveKtvScoreLevelConfig("c", 0.5f, 0.3f, StringBuilderCache.release(sb6)));
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("https://");
        sb7.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb7.append("/obj/live-android/ttlive_ktv_score_rating_d.webp");
        arrayList.add(new LiveKtvScoreLevelConfig("d", 0.3f, 0.0f, StringBuilderCache.release(sb7)));
        return arrayList;
    }

    public LiveKtvScoreLevelConfig(String name, float f, float f2, String url) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(url, "url");
        this.LIZ = name;
        this.LIZIZ = f;
        this.LIZJ = f2;
        this.LIZLLL = url;
    }
}
