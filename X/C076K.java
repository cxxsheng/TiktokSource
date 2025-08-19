package X;

import com.bytedance.android.live.base.model.user.User;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.google.gson.annotations.SerializedName;

/* renamed from: X.076K, reason: invalid class name */
/* loaded from: classes34.dex */
public final class C076K extends C076L {

    @SerializedName("user")
    public User LJII;

    @SerializedName("room")
    public Room LJIIIIZZ;

    @SerializedName("from_source")
    public String LJIIIZ;

    @SerializedName("report_source")
    public String LJIIJ;

    @SerializedName("is_vertical")
    public boolean LJIIJJI = true;

    @SerializedName("report_type")
    public String LJIIL;

    public final String LJIIIIZZ() {
        return this.LJIIIZ;
    }

    public final String LJIIIZ() {
        return this.LJIIJ;
    }

    public final String LJIIJ() {
        return this.LJIIL;
    }

    public final Room LJIIJJI() {
        return this.LJIIIIZZ;
    }

    public final User LJIIL() {
        return this.LJII;
    }
}
