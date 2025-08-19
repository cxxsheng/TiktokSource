package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;

/* renamed from: X.1Cab, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2237221Cab {
    public final void LIZ(C2237351Cao traceMeta) {
        String strRelease;
        Intrinsics.checkNotNullParameter(traceMeta, "traceMeta");
        String str = traceMeta.LJ;
        if (str == null) {
            str = "webcast_client_default";
        }
        traceMeta.LJ = str;
        if (StringsKt__StringsJVMKt.startsWith$default(traceMeta.LIZ, "ttlive_", false, 2, null)) {
            strRelease = traceMeta.LIZ;
        } else {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("ttlive_");
            sb.append(traceMeta.LIZ);
            strRelease = StringBuilderCache.release(sb);
        }
        Intrinsics.checkNotNullParameter(strRelease, "<set-?>");
        traceMeta.LIZ = strRelease;
    }
}
