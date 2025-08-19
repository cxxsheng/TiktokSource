package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.Objects;

/* renamed from: X.0Uif, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C784140Uif {

    @SerializedName("is_enable")
    public final int LIZ;

    @SerializedName("global_task_id_list")
    public final ArrayList<String> LIZIZ;

    @SerializedName("event_config")
    public final ArrayList<C408220Fsn> LIZJ;

    public final Object[] LIZJ() {
        return new Object[]{Integer.valueOf(this.LIZ), this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C784140Uif) {
            return CheckNpe.checkEqual(((C784140Uif) obj).LIZJ(), LIZJ());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZJ());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("TaskFullPathConfig:%s,%s,%s", LIZJ());
    }

    public final ArrayList<C408220Fsn> LIZ() {
        return this.LIZJ;
    }

    public final ArrayList<String> LIZIZ() {
        return this.LIZIZ;
    }

    public final int LIZLLL() {
        return this.LIZ;
    }

    public C784140Uif(int i, ArrayList<String> arrayList, ArrayList<C408220Fsn> arrayList2) {
        this.LIZ = i;
        this.LIZIZ = arrayList;
        this.LIZJ = arrayList2;
    }
}
