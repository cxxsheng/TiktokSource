package X;

import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0pg5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1524980pg5 extends C1522510pc6 {

    @SerializedName("enable_inject_jsb_auth_token")
    public boolean LIZ;

    @SerializedName("inject_script_info_list")
    public List<C1525000pg7> LIZIZ;

    @SerializedName("handle_content_security_policy")
    public boolean LIZJ;

    @SerializedName("black_list")
    public List<String> LIZLLL;

    public final List<String> LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final boolean LIZJ() {
        return this.LIZJ;
    }

    public final List<C1525000pg7> LIZLLL() {
        return this.LIZIZ;
    }

    public C1524980pg5() {
        this(false, null, false, null);
    }

    public C1524980pg5(boolean z, List<C1525000pg7> list, boolean z2, List<String> list2) {
        this.LIZ = z;
        this.LIZIZ = list;
        this.LIZJ = z2;
        this.LIZLLL = list2;
    }
}
