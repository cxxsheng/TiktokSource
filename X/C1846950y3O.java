package X;

import com.bytedance.common.utility.UIUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeOpt;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontModeScaleOpt;
import com.ss.android.ugc.aweme.im.zoom.IMLargeFontNarrowScreenSize;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0y3O, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1846950y3O extends AbstractC1846960y3P {
    public static final C1846950y3O LIZ = new C1846950y3O();

    @Override // X.AbstractC1846960y3P
    public final boolean LIZIZ() {
        return IMLargeFontModeOpt.LIZ();
    }

    @Override // X.AbstractC1846960y3P
    public final C1846730y32 LIZ(C1846740y33 fontMode) {
        boolean z;
        Intrinsics.checkNotNullParameter(fontMode, "fontMode");
        if (UIUtils.getScreenWidth(C1740710vI2.LIZJ()) <= ((int) UIUtils.dip2Px(C1740710vI2.LIZJ(), ((Number) IMLargeFontNarrowScreenSize.LIZ.getValue()).intValue()))) {
            z = true;
        } else {
            z = false;
        }
        IMModuleTag iMModuleTag = IMModuleTag.LARGE_FONT;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("isNarrowScreen ");
        sb.append(z);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (z && fontMode.LIZ()) {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("middleViewScale ");
            sb2.append(IMLargeFontModeScaleOpt.LIZ().LIZLLL());
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb2), null);
            return new C1846730y32(1.0f, IMLargeFontModeScaleOpt.LIZ().LIZLLL());
        }
        return C1846920y3L.LIZ.LIZ(fontMode);
    }
}
