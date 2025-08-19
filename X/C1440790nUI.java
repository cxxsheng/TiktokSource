package X;

import com.bytedance.android.live.base.model.user.User;
import com.google.gson.annotations.SerializedName;
import java.util.List;

/* renamed from: X.0nUI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1440790nUI {

    @SerializedName("visibleType")
    public Number LIZ;

    @SerializedName("userList")
    public List<? extends User> LIZIZ;

    @SerializedName("duration")
    public Number LIZJ;

    public final Number LIZ() {
        return this.LIZJ;
    }

    public final List<User> LIZIZ() {
        return this.LIZIZ;
    }

    public final Number LIZJ() {
        return this.LIZ;
    }

    public final void LIZLLL(Number number) {
        this.LIZJ = number;
    }

    public final void LJ(List<? extends User> list) {
        this.LIZIZ = list;
    }

    public final void LJFF(Number number) {
        this.LIZ = number;
    }
}
