package X;

import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0G0f, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes2.dex */
public final class C412740G0f {
    @JvmStatic
    public static final String LIZ(String str) {
        if (str == null || str.length() == 0) {
            String string = AppContextManager.INSTANCE.getApplicationContext().getString(R.string.__res_0x7f1122f4);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            return string;
        }
        return str;
    }
}
