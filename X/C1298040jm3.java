package X;

import android.os.Bundle;
import android.text.TextUtils;

/* renamed from: X.0jm3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1298040jm3 {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Bundle bundle) {
        String string;
        if (bundle != null) {
            string = bundle.getString("playableUrl");
        } else {
            string = null;
        }
        return !TextUtils.isEmpty(string);
    }
}
