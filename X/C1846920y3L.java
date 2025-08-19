package X;

import com.bd.im.model.font.IMFontType;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeScaleOpt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3L, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846920y3L extends AbstractC1846960y3P {
    public static final C1846920y3L LIZ = new C1846920y3L();

    @Override // X.AbstractC1846960y3P
    public final boolean LIZIZ() {
        return C1847050y3Y.LIZ();
    }

    @Override // X.AbstractC1846960y3P
    public final C1846730y32 LIZ(C1846740y33 fontMode) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        if (IMLargeFontModeScaleOpt.LIZ().LIZ()) {
            if (fontMode.LIZ()) {
                return new C1846730y32(IMLargeFontModeScaleOpt.LIZ().LIZIZ(), IMLargeFontModeScaleOpt.LIZ().LIZJ());
            }
            if (fontMode.LIZJ == IMFontType.LargeFont115V2) {
                return new C1846730y32(1.0f, IMLargeFontModeScaleOpt.LIZ().LIZLLL());
            }
        }
        return new C1846730y32(fontMode);
    }
}
