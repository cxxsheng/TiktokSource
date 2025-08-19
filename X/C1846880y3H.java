package X;

import com.ss.android.ugc.aweme.im.group.api.exp.ImSafeGroupBigFontSetting;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3H, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846880y3H extends AbstractC1846960y3P {
    public static final C1846880y3H LIZ = new C1846880y3H();

    @Override // X.AbstractC1846960y3P
    public final boolean LIZIZ() {
        return true;
    }

    @Override // X.AbstractC1846960y3P
    public final C1846730y32 LIZ(C1846740y33 fontMode) {
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        if (ImSafeGroupBigFontSetting.LIZ()) {
            return C1846920y3L.LIZ.LIZ(fontMode);
        }
        return new C1846730y32(fontMode);
    }
}
