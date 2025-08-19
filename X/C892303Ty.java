package X;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Ty, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C892303Ty {

    @SerializedName("entry_list")
    public ArrayList<String> LIZ;

    public C892303Ty() {
        this(new ArrayList());
    }

    public C892303Ty(ArrayList<String> arrayList) {
        this.LIZ = arrayList;
    }

    public final boolean LIZ(String entry) {
        Boolean boolValueOf;
        Intrinsics.checkNotNullParameter(entry, "entry");
        ArrayList<String> arrayList = this.LIZ;
        if (arrayList != null && (boolValueOf = Boolean.valueOf(arrayList.contains(entry))) != null) {
            return boolValueOf.booleanValue();
        }
        return false;
    }
}
