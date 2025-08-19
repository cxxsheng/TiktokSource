package X;

import android.text.TextUtils;
import com.google.gson.annotations.SerializedName;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cGn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C1009580cGn {

    @SerializedName("has_show_playlet_tab_bubble")
    public boolean LIZIZ;

    @SerializedName("has_enter_playlet_tab")
    public boolean LIZJ;

    @SerializedName("has_show_taost")
    public boolean LIZLLL;

    @SerializedName("time_stamp")
    public String LIZ = "";

    @SerializedName("can_show_bubble_from_server")
    public boolean LJ = true;

    @SerializedName("play_more_than_5s_aids")
    public ArrayList<String> LJFF = new ArrayList<>();

    public final void LJI() {
        this.LJ = false;
    }

    public final void LJII() {
        this.LIZJ = true;
    }

    public final void LJIIIIZZ() {
        this.LIZIZ = true;
    }

    public final boolean LIZIZ() {
        return this.LJ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final boolean LIZLLL() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LJ() {
        return this.LJFF;
    }

    public final String LJFF() {
        return this.LIZ;
    }

    public final void LIZ() {
        String str = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
        if (!TextUtils.equals(this.LIZ, str)) {
            this.LJFF.clear();
            this.LIZIZ = false;
            this.LIZJ = false;
            this.LIZLLL = false;
            this.LJ = true;
        }
        Intrinsics.checkNotNull(str);
        this.LIZ = str;
    }
}
