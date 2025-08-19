package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Ju, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public final class C611102Ju {
    @JvmStatic
    public static final void LIZ(String str) {
        C610102Jk c610102JkLIZIZ = C610102Jk.LIZIZ();
        Intrinsics.checkExpressionValueIsNotNull(c610102JkLIZIZ, "ConfigurationManager.getInstance()");
        if (c610102JkLIZIZ.LIZJ()) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("@=>abmock  ");
            sb.append(str);
            System.out.println((Object) StringBuilderCache.release(sb));
        }
    }
}
