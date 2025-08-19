package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yTF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1862980yTF {
    public static void LIZ(C1862980yTF c1862980yTF, String info, String str, int i) {
        if ((i & 2) != 0) {
            str = null;
        }
        c1862980yTF.getClass();
        Intrinsics.checkNotNullParameter(info, "info");
        IMModuleTag iMModuleTag = IMModuleTag.STREAK;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("NewStreak ");
        sb.append(info);
        C1749990vX0.LIZ(iMModuleTag, StringBuilderCache.release(sb), str, null, 16);
    }
}
