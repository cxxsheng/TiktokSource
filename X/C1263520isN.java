package X;

import O.O;
import android.text.TextUtils;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0isN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1263520isN {
    public static boolean LIZ() {
        AppContextManager appContextManager = AppContextManager.INSTANCE;
        String strC = O.C("gray_", String.valueOf(appContextManager.getUpdateVersionCode()));
        Intrinsics.checkNotNullExpressionValue(strC, "toString(...)");
        if (!TextUtils.isEmpty(appContextManager.getChannel()) && appContextManager.getChannel().equals(strC) && appContextManager.getUpdateVersionCode() % 100 == 0) {
            return true;
        }
        return false;
    }
}
