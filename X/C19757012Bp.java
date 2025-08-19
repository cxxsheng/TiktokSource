package X;

import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;

/* renamed from: X.12Bp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19757012Bp {

    @SerializedName("landscape_bg_url")
    public String LIZ;

    @SerializedName("landscape_pad_bg_url")
    public String LIZIZ;

    @SerializedName("portrait_bg_url")
    public String LIZJ;

    @SerializedName("portrait_pad_bg_url")
    public String LIZLLL;

    @SerializedName("hide_loading_delay")
    public Long LJ;

    @SerializedName("show_tips_delay")
    public Long LJFF;

    @SerializedName("enable_loading_bg_animation")
    public boolean LJI;

    public final boolean LIZ() {
        return this.LJI;
    }

    public final Long LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZ;
    }

    public final String LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LIZJ;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public final Long LJI() {
        return this.LJFF;
    }

    public C19757012Bp() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("https://");
        String str = C19704211wL.LIZ;
        String str2 = C19704211wL.LIZIZ;
        sb.append(str2);
        sb.append("/obj/live-android/cloud_game_launch_ani_landscape.webp");
        this.LIZ = StringBuilderCache.release(sb);
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("https://");
        sb2.append(str2);
        sb2.append("/obj/live-android/cloud_game_launch_ani_landscape_pad.webp");
        this.LIZIZ = StringBuilderCache.release(sb2);
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("https://");
        sb3.append(str2);
        sb3.append("/obj/live-android/cloud_game_launch_ani_portrait.webp");
        this.LIZJ = StringBuilderCache.release(sb3);
        StringBuilder sb4 = StringBuilderCache.get();
        sb4.append("https://");
        sb4.append(str2);
        sb4.append("/obj/live-android/cloud_game_launch_ani_portrait_pad.webp");
        this.LIZLLL = StringBuilderCache.release(sb4);
        this.LJ = Long.valueOf(PageSessionHandleDelay.DEFAULT);
        this.LJFF = Long.valueOf(ImSdkSlowDbOpCostLimitSettings.DEFAULT);
        this.LJI = true;
    }
}
