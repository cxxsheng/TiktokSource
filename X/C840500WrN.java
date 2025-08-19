package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0WrN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes14.dex */
public final class C840500WrN {

    @SerializedName("enable")
    public final boolean LIZ;

    @SerializedName("enable_new_panel")
    public final boolean LIZIZ;

    @SerializedName("should_show_subjective_reasons")
    public final boolean LIZLLL;

    @SerializedName("panel_title")
    public final String LIZJ = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f116316);

    @SerializedName("subjective_reasons_index")
    public final int LJ = 1;

    @SerializedName("keyword_position")
    public final String LJFF = "";

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final String LIZJ() {
        return this.LJFF;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }
}
