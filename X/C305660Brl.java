package X;

import android.os.Bundle;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Brl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C305660Brl {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Bundle bundle) {
        Intrinsics.checkNotNullParameter(bundle, "bundle");
        String string = bundle.getString("enter_from", "");
        String string2 = bundle.getString("enter_method", "");
        boolean z = bundle.getBoolean("is_cold_start_guide");
        boolean z2 = bundle.getBoolean("show_half_page", false);
        if (z) {
            if (!z2) {
                return false;
            }
            return true;
        }
        if (!z2) {
            return false;
        }
        C013W.LIZ.getClass();
        String[] strArr = C013W.LIZJ;
        if (strArr.length == 0) {
            strArr = C013W.LIZIZ;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(string);
        sb.append('_');
        sb.append(string2);
        if (ArraysKt___ArraysKt.contains(strArr, StringBuilderCache.release(sb)) || ArraysKt___ArraysKt.contains(strArr, string)) {
            return false;
        }
        if (string != null && string.length() != 0 && string2 != null && string2.length() != 0) {
            return true;
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("enterFrom or enterMethod is Null or Empty, enterFrom = ");
        sb2.append(string);
        sb2.append(", enterMethod = ");
        sb2.append(string2);
        sb2.append(", use fullscreen");
        AccountLog.LIZJ("LoginShowHalfPageHelper", StringBuilderCache.release(sb2));
        return false;
    }
}
