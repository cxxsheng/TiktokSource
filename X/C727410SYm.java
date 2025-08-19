package X;

import com.ss.android.ugc.tools.sticker.manager.BaseSticker;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SYm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C727410SYm {
    public static final C740220Su1 LIZ(BaseSticker baseSticker) {
        float fLJJJJLI;
        Intrinsics.checkNotNullParameter(baseSticker, "<this>");
        C733290Siq c733290Siq = baseSticker.a;
        float f = c733290Siq.LIZ;
        float f2 = c733290Siq.LIZIZ;
        if (baseSticker instanceof C733600SjL) {
            fLJJJJLI = -baseSticker.LJJJJLI();
        } else {
            fLJJJJLI = baseSticker.LJJJJLI();
        }
        return new C740220Su1(f, f2, baseSticker.LJJJJZI(), fLJJJJLI);
    }
}
