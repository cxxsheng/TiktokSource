package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* renamed from: X.0agh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948760agh {

    @SerializedName("is_hide")
    public Boolean LIZ;

    @SerializedName("room_id_str")
    public final String LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("create_time")
    public final Long LIZLLL;

    @SerializedName("replay_list")
    public final ArrayList<C948750agg> LJ;

    public final Long LIZ() {
        return this.LIZLLL;
    }

    public final ArrayList<C948750agg> LIZIZ() {
        return this.LJ;
    }

    public final String LIZJ() {
        return this.LIZIZ;
    }

    public final String LIZLLL() {
        return this.LIZJ;
    }

    public final Boolean LJ() {
        return this.LIZ;
    }

    public C948760agh() {
        this(null, null, null, null, null);
    }

    public final void LJFF(Boolean bool) {
        this.LIZ = bool;
    }

    public C948760agh(Boolean bool, String str, String str2, Long l, ArrayList<C948750agg> arrayList) {
        this.LIZ = bool;
        this.LIZIZ = str;
        this.LIZJ = str2;
        this.LIZLLL = l;
        this.LJ = arrayList;
    }
}
