package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.0Znx, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C914820Znx {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("log_type_allowlist")
    public ArrayList<String> LIZIZ = new ArrayList<>();

    @SerializedName("message_allowlist")
    public ArrayList<String> LIZJ = new ArrayList<>();

    @SerializedName("crash_in_virtualenv")
    public boolean LIZLLL = true;

    public final boolean LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final ArrayList<String> LIZJ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZLLL() {
        return this.LIZJ;
    }
}
