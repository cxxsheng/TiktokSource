package X;

import com.google.gson.annotations.SerializedName;
import kotlin.text.Regex;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0ofV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1486180ofV {
    public Regex LIZ;

    @SerializedName("enable")
    public boolean LIZIZ;

    @SerializedName("active_path")
    public String LIZJ = "";

    @SerializedName("common_param_key")
    public String LIZLLL = "";

    @SerializedName("common_param_value")
    public String LJ = "";

    public final String LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZLLL;
    }

    public final String LJ() {
        return this.LJ;
    }

    public final Regex LIZIZ() {
        Regex regex = this.LIZ;
        if (regex == null) {
            if (!StringsKt__StringsKt.isBlank(this.LIZJ)) {
                regex = new Regex(this.LIZJ);
            } else {
                regex = null;
            }
        }
        this.LIZ = regex;
        return regex;
    }
}
