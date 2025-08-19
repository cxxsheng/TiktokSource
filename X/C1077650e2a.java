package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsJVMKt;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0e2a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077650e2a {
    public static final C1077650e2a LIZ = new C1077650e2a();

    public final String LIZ(long j, String str) {
        Intrinsics.checkNotNullParameter(str, "default");
        return LIZIZ(this, j, str, true, false, false, 24);
    }

    public static String LIZIZ(C1077650e2a c1077650e2a, long j, String str, boolean z, boolean z2, boolean z3, int i) {
        String strLIZ = str;
        if ((i & 4) != 0) {
            z = false;
        }
        if ((i & 8) != 0) {
            z2 = false;
        }
        if ((i & 16) != 0) {
            z3 = false;
        }
        c1077650e2a.getClass();
        Intrinsics.checkNotNullParameter(strLIZ, "default");
        if (j > 0) {
            strLIZ = C1HGI.LIZ(j);
            if (!z2 && LargeFontModeService.LIZ().inFeatureListExperimentGroups()) {
                Intrinsics.checkNotNull(strLIZ);
                if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                    if (j >= 10000000) {
                        StringBuilder sb = StringBuilderCache.get();
                        Intrinsics.checkNotNull(strLIZ);
                        Intrinsics.checkNotNull(strLIZ);
                        String strSubstring = strLIZ.substring(0, StringsKt__StringsKt.indexOf$default((CharSequence) strLIZ, ".", 0, false, 6, (Object) null));
                        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
                        sb.append(strSubstring);
                        sb.append((char) 19975);
                        strLIZ = StringBuilderCache.release(sb);
                    } else {
                        Intrinsics.checkNotNull(strLIZ);
                        strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
                    }
                }
            } else if ((C10HS.LIZ() && z) || z3) {
                Intrinsics.checkNotNull(strLIZ);
                if (StringsKt__StringsKt.contains$default((CharSequence) strLIZ, (CharSequence) "w", false, 2, (Object) null)) {
                    Intrinsics.checkNotNull(strLIZ);
                    strLIZ = StringsKt__StringsJVMKt.replace$default(strLIZ, "w", "万", false, 4, (Object) null);
                }
            }
            Intrinsics.checkNotNull(strLIZ);
        }
        return strLIZ;
    }
}
