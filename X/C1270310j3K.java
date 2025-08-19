package X;

import android.os.Bundle;
import com.bytedance.ies.abmock.annotations.ABKey;
import kotlin.text.StringsKt__StringsJVMKt;

@ABKey("restore_aweme_id_problem_opt_ab")
/* renamed from: X.0j3K, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1270310j3K {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Bundle bundle, Bundle bundle2, String str, String str2) {
        if (!bundle2.containsKey(str2) || !bundle.containsKey(str)) {
            return false;
        }
        return StringsKt__StringsJVMKt.equals$default(bundle2.getString(str2), bundle.getString(str), false, 2, null);
    }
}
