package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aWV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942440aWV {

    @SerializedName("dislike_action_position")
    public final int LIZ;

    @SerializedName("dislike_action_type")
    public final int LIZIZ;

    @SerializedName("dislike_button_text")
    public final String LIZJ;

    @SerializedName("bar_dislike_button_text")
    public final String LIZLLL;

    @SerializedName("dislike_cancel_button_text")
    public final String LJ;

    @SerializedName("dislike_button_alert_title")
    public final String LJFF;

    @SerializedName("dislike_bottom_bar_text")
    public final String LJI;

    @SerializedName("dislike_guidance_skip_n_videos")
    public final int LJII;

    @SerializedName("dislike_action_alert_show_selection")
    public final int LJIIIIZZ;

    public final String LIZ() {
        return this.LJ;
    }

    public final int LIZIZ() {
        return this.LIZ;
    }

    public final String LIZJ() {
        return this.LIZJ;
    }

    public final int LIZLLL() {
        return this.LIZIZ;
    }

    public final String LJ() {
        return this.LJI;
    }

    public final String LJFF() {
        return this.LIZLLL;
    }

    public C942440aWV() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        this.LIZJ = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116314);
        this.LIZLLL = appContextManager.getApplicationContext().getString(R.string.__res_0x7f116314);
        String string = appContextManager.getApplicationContext().getString(R.string.__res_0x7f110fa7);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        this.LJ = string;
        this.LJFF = "对该视频不感兴趣？";
        this.LJI = "视频怎么样？";
        this.LJIIIIZZ = 1;
    }
}
