package X;

import android.text.TextUtils;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0dmS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1067650dmS {
    public static final /* synthetic */ int LIZJ = 0;
    public final HashMap<String, String> LIZ = new HashMap<>();
    public String LIZIZ;

    public static void LIZ(C1067650dmS c1067650dmS, String str, String str2) {
        HashMap<String, String> map = c1067650dmS.LIZ;
        if (!TextUtils.isEmpty(str2) && !TextUtils.equals("null", str2)) {
            Intrinsics.checkNotNull(str2);
        } else {
            str2 = "";
        }
        map.put(str, str2);
    }
}
