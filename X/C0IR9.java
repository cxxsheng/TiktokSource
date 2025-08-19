package X;

import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0IR9, reason: invalid class name */
/* loaded from: classes4.dex */
public final class C0IR9 {
    public static final /* synthetic */ int LIZIZ = 0;
    public final HashMap<String, String> LIZ = new HashMap<>();

    public static void LIZ(C0IR9 c0ir9, String str, String str2) {
        HashMap<String, String> map = c0ir9.LIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals("null", str2)) {
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = "";
        }
        map.put(str, str2);
    }
}
