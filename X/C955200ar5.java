package X;

import android.view.ViewGroup;
import com.ss.ugc.aweme.large_font_mode_api.scale.NoZoomStrategy;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;

/* renamed from: X.0ar5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public class C955200ar5 implements InterfaceC1862307Ba {
    public final /* synthetic */ ILargeFontModeService LIZ;

    public C955200ar5(ILargeFontModeService iLargeFontModeService) {
        this.LIZ = iLargeFontModeService;
    }

    public final float LIZ(Number number) {
        ILargeFontModeService iLargeFontModeService = this.LIZ;
        if (iLargeFontModeService != null && iLargeFontModeService.getViewZoomImpl() != null) {
            return this.LIZ.getViewZoomImpl().LIZIZ(number);
        }
        return number.floatValue();
    }

    public final void LIZIZ(ViewGroup viewGroup) {
        NoZoomStrategy noZoomStrategy = NoZoomStrategy.NO_ZOOM_ALL;
        ILargeFontModeService iLargeFontModeService = this.LIZ;
        if (iLargeFontModeService != null && iLargeFontModeService.getViewZoomImpl() != null) {
            this.LIZ.getViewZoomImpl().LIZJ(viewGroup, noZoomStrategy);
        }
    }
}
