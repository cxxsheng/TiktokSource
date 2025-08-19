package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;

/* renamed from: X.0agA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C948430agA {

    @SerializedName("video_list")
    public ArrayList<C948400ag7> LIZ;

    @SerializedName("has_more")
    public Boolean LIZIZ;

    @SerializedName("top_video_list")
    public ArrayList<C948400ag7> LIZJ;

    public final Boolean LIZ() {
        return this.LIZIZ;
    }

    public final ArrayList<C948400ag7> LIZIZ() {
        return this.LIZJ;
    }

    public final ArrayList<C948400ag7> LIZJ() {
        return this.LIZ;
    }

    public C948430agA() {
        this(null, null, null);
    }

    public final void LIZLLL(ArrayList<C948400ag7> arrayList) {
        this.LIZJ = arrayList;
    }

    public final void LJ(ArrayList<C948400ag7> arrayList) {
        this.LIZ = arrayList;
    }

    public C948430agA(ArrayList<C948400ag7> arrayList, Boolean bool, ArrayList<C948400ag7> arrayList2) {
        this.LIZ = arrayList;
        this.LIZIZ = bool;
        this.LIZJ = arrayList2;
    }
}
