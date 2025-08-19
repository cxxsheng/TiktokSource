package X;

import com.google.gson.annotations.SerializedName;
import com.ss.android.ugc.bytex.kt_intermediate.lib.CheckNpe;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Objects;

/* renamed from: X.0Fsn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C408220Fsn {

    @SerializedName("event_name")
    public final String LIZ;

    @SerializedName("match_rules")
    public final HashMap<String, ArrayList<String>> LIZIZ;

    @SerializedName("associated_global_task_id")
    public final ArrayList<String> LIZJ;

    public final Object[] LIZLLL() {
        return new Object[]{this.LIZ, this.LIZIZ, this.LIZJ};
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof C408220Fsn) {
            return CheckNpe.checkEqual(((C408220Fsn) obj).LIZLLL(), LIZLLL());
        }
        return false;
    }

    public final int hashCode() {
        return Objects.hash(LIZLLL());
    }

    public final String toString() {
        return CheckNpe.toStringFormat("SingleEventConfigModel:%s,%s,%s", LIZLLL());
    }

    public final ArrayList<String> LIZ() {
        return this.LIZJ;
    }

    public final String LIZIZ() {
        return this.LIZ;
    }

    public final HashMap<String, ArrayList<String>> LIZJ() {
        return this.LIZIZ;
    }

    public C408220Fsn(String str, HashMap<String, ArrayList<String>> map, ArrayList<String> arrayList) {
        this.LIZ = str;
        this.LIZIZ = map;
        this.LIZJ = arrayList;
    }
}
