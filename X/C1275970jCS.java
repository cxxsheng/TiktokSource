package X;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.ss.android.ugc.aweme.experiment.ScreenAdjustSetting;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0jCS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1275970jCS {
    public static final InterfaceC439440H4x LIZ;
    public static final ILargeFontModeService LIZIZ;

    static {
        InterfaceC439440H4x interfaceC439440H4x;
        new C1275970jCS();
        ILargeFontModeService iLargeFontModeService = C1275990jCU.LIZ;
        if (iLargeFontModeService != null && iLargeFontModeService.isLargeFontMode()) {
            interfaceC439440H4x = new InterfaceC439440H4x() { // from class: X.0jCT
                @Override // X.InterfaceC439440H4x
                public final void LIZ(Resources resources) {
                    Intrinsics.checkNotNullParameter(resources, "resources");
                }

                @Override // X.InterfaceC439440H4x
                public final int getDefaultBitmapDensity() {
                    ILargeFontModeService iLargeFontModeService2 = C1275990jCU.LIZ;
                    if (iLargeFontModeService2 != null) {
                        return iLargeFontModeService2.getDefaultBitmapDensity();
                    }
                    return -1;
                }

                @Override // X.InterfaceC439440H4x
                public final void setBitmapDensity(Bitmap bitmap) {
                    ILargeFontModeService iLargeFontModeService2 = C1275990jCU.LIZ;
                    if (iLargeFontModeService2 != null) {
                        iLargeFontModeService2.setBitmapDensity(bitmap);
                    }
                }
            };
        } else {
            interfaceC439440H4x = ScreenAdjustSetting.LIZ;
        }
        LIZ = interfaceC439440H4x;
        LIZIZ = LargeFontModeService.LIZ();
    }

    @JvmStatic
    public static final void LIZ(Bitmap bitmap) {
        LIZ.setBitmapDensity(bitmap);
    }

    @JvmStatic
    public static final void LIZIZ(Context context, Resources resources) {
        if (resources == null) {
            return;
        }
        ILargeFontModeService iLargeFontModeService = LIZIZ;
        if (iLargeFontModeService != null) {
            iLargeFontModeService.updateResourceFontScale(resources, context);
        }
        LIZ.LIZ(resources);
    }
}
