package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.List;

/* renamed from: X.0ZRO, reason: invalid class name */
/* loaded from: classes16.dex */
public final class C0ZRO {

    @SerializedName("enable")
    public boolean LIZ;

    @SerializedName("entrance_list")
    public List<String> LIZIZ = new ArrayList();

    @SerializedName("duration")
    public Long LIZJ = 450L;

    @SerializedName("is_delay_show_room")
    public boolean LIZLLL = true;

    public final Long LIZ() {
        return this.LIZJ;
    }

    public final boolean LIZIZ() {
        return this.LIZ;
    }

    public final List<String> LIZJ() {
        return this.LIZIZ;
    }

    public final boolean LIZLLL() {
        return this.LIZLLL;
    }
}
