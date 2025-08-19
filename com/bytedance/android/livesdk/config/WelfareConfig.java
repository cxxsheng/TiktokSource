package com.bytedance.android.livesdk.config;

import X.C1812906we;
import com.google.gson.annotations.SerializedName;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;

/* loaded from: classes25.dex */
public final class WelfareConfig {

    @SerializedName("welfare_toolbar_animation")
    public int LIZ;

    @SerializedName("welfare_message_opt")
    public int LIZIZ;

    @SerializedName("welfare_card_opt")
    public int LIZJ;

    @SerializedName("welfare_card_default_frequency")
    public long LIZLLL = 15;

    @SerializedName("welfare_card_frequencies")
    public List<Integer> LJ = CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{10, 15, 30});

    @SerializedName("welfare_report_interval")
    public long LJFF = 30;

    @SerializedName("welfare_toolbar_animation_interval")
    public long LJI = 10;

    @SerializedName("toolbar_normal_animate_url")
    public String LJII = C1812906we.LIZ("obj/live-android/ttlive_toolbar_welfare_normal.webp");

    @SerializedName("toolbar_out_animate_url")
    public String LJIIIIZZ = C1812906we.LIZ("obj/live-android/ttlive_toolbar_welfare_out.webp");

    @SerializedName("toolbar_in_animate_url")
    public String LJIIIZ = C1812906we.LIZ("obj/live-android/ttlive_toolbar_welfare_in.webp");

    public final long getAnimationInterval() {
        return this.LJI;
    }

    public final String getInToolbarAnimateUrl() {
        return this.LJIIIZ;
    }

    public final String getNormalToolbarAnimateUrl() {
        return this.LJII;
    }

    public final String getOutToolbarAnimateUrl() {
        return this.LJIIIIZZ;
    }

    public final long getReportInterval() {
        return this.LJFF;
    }

    public final long getWelfareCardDefaultFrequency() {
        return this.LIZLLL;
    }

    public final List<Integer> getWelfareCardFrequency() {
        return this.LJ;
    }

    public final boolean isToolbarAnimatedEnable() {
        if (this.LIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean isUserEnterMessage() {
        if (this.LIZIZ == 1) {
            return true;
        }
        return false;
    }

    public final boolean isWelfareCardBottomRight() {
        if (this.LIZJ == 1) {
            return true;
        }
        return false;
    }
}
