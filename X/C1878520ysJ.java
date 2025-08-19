package X;

import com.ss.android.ugc.aweme.pad_api.common.IPadCommonServiceDelegate;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.0ysJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes32.dex */
public final class C1878520ysJ {
    public static final C1878520ysJ LIZ = new C1878520ysJ();

    public final boolean LIZIZ() {
        return IPadCommonServiceDelegate.INSTANCE.isPad();
    }

    public final float LIZ() {
        return LargeFontModeService.LIZ().getCurrentFontScale();
    }
}
