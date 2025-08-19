package X;

import com.bytedance.android.live.core.log.ALogger;
import java.io.File;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0PbI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C652170PbI {
    public static final float LIZ = C1621630sBy.LJIJJ();

    public static final void LIZLLL(String content) {
        Intrinsics.checkNotNullParameter(content, "content");
        ALogger.i("lib-lyric", content);
    }

    public static final void LIZ(C652880PcR c652880PcR) {
        Intrinsics.checkNotNullParameter(c652880PcR, "<this>");
        int[] iArr = c652880PcR.LJI;
        if (iArr == null) {
            return;
        }
        int i = 0;
        for (int i2 : iArr) {
            i += i2;
        }
        c652880PcR.LJIILIIL = Integer.valueOf(i);
    }

    public static final String LIZIZ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, separator, 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1) {
            String strSubstring = filePath.substring(iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }

    public static final String LIZJ(String filePath) {
        Intrinsics.checkNotNullParameter(filePath, "filePath");
        String separator = File.separator;
        Intrinsics.checkNotNullExpressionValue(separator, "separator");
        int iLastIndexOf$default = StringsKt__StringsKt.lastIndexOf$default((CharSequence) filePath, separator, 0, false, 6, (Object) null);
        if (iLastIndexOf$default != -1) {
            String strSubstring = filePath.substring(0, iLastIndexOf$default);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            return strSubstring;
        }
        return null;
    }

    public static final Object LJ(int i, List list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        if (i >= 0 && i < list.size()) {
            return list.get(i);
        }
        return null;
    }
}
