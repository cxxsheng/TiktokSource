package com.bytedance.android.livesdk.config;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class LinkIntegrationGuideSimpleResConfig {

    @SerializedName("res_1v6_dynamic")
    public String LIZ;

    @SerializedName("res_1v6_pin")
    public String LIZIZ;

    @SerializedName("res_equal_dynamic")
    public String LIZJ;

    @SerializedName("res_equal_pin")
    public String LIZLLL;
    public final String LJ;
    public final String LJFF;
    public final String LJI;
    public final String LJII;

    public final String getEqualDynamic() {
        if (TextUtils.isEmpty(this.LIZJ)) {
            return this.LJI;
        }
        String str = this.LIZJ;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String getEqualPin() {
        if (TextUtils.isEmpty(this.LIZLLL)) {
            return this.LJII;
        }
        String str = this.LIZLLL;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String getRes1v6Dynamic() {
        if (TextUtils.isEmpty(this.LIZ)) {
            return this.LJ;
        }
        String str = this.LIZ;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public final String getRes1v6Pin() {
        if (TextUtils.isEmpty(this.LIZIZ)) {
            return this.LJFF;
        }
        String str = this.LIZIZ;
        Intrinsics.checkNotNull(str);
        return str;
    }

    public LinkIntegrationGuideSimpleResConfig() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb.append("/obj/live-android/link_integration_guide_sample_1v6_dynamic.png");
        this.LJ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb2.append("/obj/live-android/link_integration_guide_sample_1v6_pin.png");
        this.LJFF = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb3.append("/obj/live-android/link_integration_guide_sample_equal_dynamic.png");
        this.LJI = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append("lf1-webcastcdn-tos.douyinstatic.com");
        sb4.append("/obj/live-android/link_integration_guide_sample_equal_pin.png");
        this.LJII = StringBuilderCache.release(sb4);
    }
}
