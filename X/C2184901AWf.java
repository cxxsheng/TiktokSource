package X;

import com.google.gson.annotations.SerializedName;
import com.xiaomi.mipush.sdk.MiPushMessage;
import java.util.ArrayList;

/* renamed from: X.1AWf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2184901AWf {

    @SerializedName("income_data")
    public final C2184931AWi LIZ;

    @SerializedName("interaction_reward_list")
    public final ArrayList<C2184921AWh> LIZIZ;

    @SerializedName(MiPushMessage.KEY_TITLE)
    public final String LIZJ;

    @SerializedName("diy_info")
    public final C2184941AWj LIZLLL;

    @SerializedName("has_free_chance")
    public final boolean LJ;

    @SerializedName("has_balance_chance")
    public final boolean LJFF;

    public final C2184941AWj LIZ() {
        return this.LIZLLL;
    }

    public final boolean LIZIZ() {
        return this.LJFF;
    }

    public final C2184931AWi LIZJ() {
        return this.LIZ;
    }

    public final ArrayList<C2184921AWh> LIZLLL() {
        return this.LIZIZ;
    }

    public C2184901AWf() {
        this(new C2184931AWi(0, ""), new ArrayList(), "", new C2184941AWj(false, 0, 0), true, true);
    }

    public C2184901AWf(C2184931AWi c2184931AWi, ArrayList<C2184921AWh> arrayList, String str, C2184941AWj c2184941AWj, boolean z, boolean z2) {
        this.LIZ = c2184931AWi;
        this.LIZIZ = arrayList;
        this.LIZJ = str;
        this.LIZLLL = c2184941AWj;
        this.LJ = z;
        this.LJFF = z2;
    }
}
