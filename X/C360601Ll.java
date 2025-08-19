package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.01Ll, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C360601Ll {

    @SerializedName("enableIntercept")
    public final boolean LIZ;

    @SerializedName("enableMonitor")
    public final boolean LIZIZ = true;

    @SerializedName("extraKeys")
    public final ArrayList<String> LIZJ = new ArrayList<>();

    @SerializedName("whitelist")
    public final ArrayList<String> LIZLLL = new ArrayList<>();

    public final boolean LIZ() {
        return this.LIZ;
    }

    public final boolean LIZIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<String> LIZJ() {
        return this.LIZJ;
    }

    public final ArrayList<String> LIZLLL() {
        return this.LIZLLL;
    }
}
