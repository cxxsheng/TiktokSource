package X;

import java.util.ArrayList;

/* renamed from: X.0UXq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778150UXq {
    public static final ArrayList<String> LIZ = new ArrayList<>();

    public static final boolean LIZ(String str) {
        if (str == null) {
            return false;
        }
        ArrayList<String> arrayList = LIZ;
        if (arrayList.contains(str)) {
            return true;
        }
        arrayList.add(str);
        return false;
    }
}
