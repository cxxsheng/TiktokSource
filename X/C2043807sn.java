package X;

import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.07sn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2043807sn {
    public static final /* synthetic */ int LIZIZ = 0;
    public final HashMap<String, String> LIZ = new HashMap<>();

    public static void LIZ(C2043807sn c2043807sn, String str, String str2) {
        HashMap<String, String> map = c2043807sn.LIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals("null", str2)) {
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = "";
        }
        map.put(str, str2);
    }
}
