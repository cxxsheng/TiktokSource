package X;

import com.bd.im.model.font.IMFontType;
import com.ss.android.ugc.aweme.im.service.experiment.IMMessageTabBigFontOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3M, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846930y3M extends AbstractC1846960y3P {
    public static final C1846930y3M LIZ = new C1846930y3M();

    @Override // X.AbstractC1846960y3P
    public final boolean LIZIZ() {
        C1846920y3L.LIZ.getClass();
        return C1847050y3Y.LIZ();
    }

    @Override // X.AbstractC1846960y3P
    public final C1846730y32 LIZ(C1846740y33 fontMode) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        if (IMMessageTabBigFontOpt.LIZ()) {
            if (fontMode.LIZ()) {
                return new C1846730y32(1.15f, 1.0f);
            }
            if (fontMode.LIZJ == IMFontType.LargeFont115V2) {
                return new C1846730y32(1.05f, 1.0f);
            }
        }
        return C1846920y3L.LIZ.LIZ(fontMode);
    }
}
