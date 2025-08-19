package com.bytedance.android.livesdk.config;

import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;

/* loaded from: classes52.dex */
public class KtvAudioVolumeAnimConfig {

    @SerializedName("male_low_animation")
    public String LIZ;

    @SerializedName("male_default_animation")
    public String LIZIZ;

    @SerializedName("male_high_animation")
    public String LIZJ;

    @SerializedName("female_low_animation")
    public String LIZLLL;

    @SerializedName("female_default_animation")
    public String LJ;

    @SerializedName("female_high_animation")
    public String LJFF;

    @SerializedName("unknown_low_animation")
    public String LJI;

    @SerializedName("unknown_default_animation")
    public String LJII;

    @SerializedName("unknown_high_animation")
    public String unkownHighAnim;

    public KtvAudioVolumeAnimConfig() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        sb.append("p6-webcast.douyinpic.com");
        sb.append("/img/webcast/audio_bg_test5_speak_male_low.webp~tplv-obj.image");
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append("p6-webcast.douyinpic.com");
        sb2.append("/img/webcast/audio_bg_test5_speak_male_default.webp~tplv-obj.image");
        this.LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append("p6-webcast.douyinpic.com");
        sb3.append("/img/webcast/audio_bg_test5_speak_male_high.webp~tplv-obj.image");
        this.LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append("p6-webcast.douyinpic.com");
        sb4.append("/img/webcast/audio_bg_test5_speak_female_low.webp~tplv-obj.image");
        this.LIZLLL = StringBuilderCache.release(sb4);
        StringBuilder sb5 = StringBuilderCache.get();
        sb5.append("https://");
        sb5.append("p6-webcast.douyinpic.com");
        sb5.append("/img/webcast/audio_bg_test5_speak_female_default.webp~tplv-obj.image");
        this.LJ = StringBuilderCache.release(sb5);
        StringBuilder sb6 = StringBuilderCache.get();
        sb6.append("https://");
        sb6.append("p6-webcast.douyinpic.com");
        sb6.append("/img/webcast/audio_bg_test5_speak_female_high.webp~tplv-obj.image");
        this.LJFF = StringBuilderCache.release(sb6);
        StringBuilder sb7 = StringBuilderCache.get();
        sb7.append("https://");
        sb7.append("p6-webcast.douyinpic.com");
        sb7.append("/img/webcast/audio_bg_test5_speak_unknown_low.webp~tplv-obj.image");
        this.LJI = StringBuilderCache.release(sb7);
        StringBuilder sb8 = StringBuilderCache.get();
        sb8.append("https://");
        sb8.append("p6-webcast.douyinpic.com");
        sb8.append("/img/webcast/audio_bg_test5_speak_unknown_default.webp~tplv-obj.image");
        this.LJII = StringBuilderCache.release(sb8);
        StringBuilder sb9 = StringBuilderCache.get();
        sb9.append("https://");
        sb9.append("p6-webcast.douyinpic.com");
        sb9.append("/img/webcast/audio_bg_test5_speak_unknown_high.webp~tplv-obj.image");
        this.unkownHighAnim = StringBuilderCache.release(sb9);
    }

    public final String LIZ(int i, int i2, int i3) {
        if (i3 == 3) {
            if (i == 1) {
                if (i2 == 1) {
                    return this.LIZ;
                }
                if (i2 == 2) {
                    return this.LIZIZ;
                }
                return this.LIZJ;
            }
            if (i == 2) {
                if (i2 == 1) {
                    return this.LIZLLL;
                }
                if (i2 == 2) {
                    return this.LJ;
                }
                return this.LJFF;
            }
            if (i2 == 1) {
                return this.LJI;
            }
            if (i2 == 2) {
                return this.LJII;
            }
            return this.unkownHighAnim;
        }
        if (i3 == 2) {
            if (i == 1) {
                return this.LIZIZ;
            }
            if (i == 2) {
                return this.LJ;
            }
            return this.LJII;
        }
        if (i2 == 1) {
            return this.LJI;
        }
        if (i2 == 2) {
            return this.LJII;
        }
        return this.unkownHighAnim;
    }
}
