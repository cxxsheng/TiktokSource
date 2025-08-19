package X;

import com.bytedance.android.ec.hybrid.ECHybrid;
import com.bytedance.android.ec.hybrid.hostapi.IHybridHostService;
import com.bytedance.android.ec.hybrid.monitor.HybridAppInfoService;
import com.bytedance.android.shopping.mall.homepage.card.BigFontAdapter;

/* renamed from: X.0N2h, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C591640N2h {
    public static int LIZ() {
        float fFloatValue;
        InterfaceC589760Mxv iHybridHostAppInfo;
        Float currentFontScale;
        IHybridHostService iHybridHostServiceObtainECHostService = ECHybrid.INSTANCE.obtainECHostService();
        if (iHybridHostServiceObtainECHostService != null && (iHybridHostAppInfo = iHybridHostServiceObtainECHostService.getIHybridHostAppInfo()) != null && (currentFontScale = iHybridHostAppInfo.getCurrentFontScale()) != null) {
            fFloatValue = currentFontScale.floatValue();
        } else {
            fFloatValue = 1.0f;
        }
        BigFontAdapter.FontType fontType = BigFontAdapter.FontType.MEDIUM;
        if (fFloatValue < fontType.getScale() - 1.0E-4f) {
            return BigFontAdapter.FontType.MINI.getSize();
        }
        BigFontAdapter.FontType fontType2 = BigFontAdapter.FontType.LARGE;
        if (fFloatValue < fontType2.getScale() - 1.0E-4f) {
            return fontType.getSize();
        }
        BigFontAdapter.FontType fontType3 = BigFontAdapter.FontType.LARGER;
        if (fFloatValue < fontType3.getScale() - 1.0E-4f) {
            return fontType2.getSize();
        }
        HybridAppInfoService.INSTANCE.getClass();
        if (HybridAppInfoService.LJIIJJI()) {
            return fontType2.getSize();
        }
        return fontType3.getSize();
    }
}
