package X;

import android.net.Uri;
import android.text.TextUtils;
import kotlin.jvm.JvmStatic;

/* renamed from: X.0UaM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C778990UaM {
    @JvmStatic
    public static final Uri LIZ(String str) {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        return Uri.parse(str);
    }
}
