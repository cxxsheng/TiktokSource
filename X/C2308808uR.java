package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.08uR, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes45.dex */
public final class C2308808uR {
    @JvmStatic
    public static C2308908uS LIZ(Context context, String str) {
        Intrinsics.checkNotNullParameter(context, "context");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aweme://user/profile/");
        sb.append(str);
        C2308908uS c2308908uS = new C2308908uS(context, StringBuilderCache.release(sb));
        c2308908uS.LIZIZ = str;
        return c2308908uS;
    }
}
