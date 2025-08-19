package X;

import com.bytedance.bdp.serviceapi.hostimpl.largemode.BdpLargeModeService;
import com.ss.ugc.aweme.large_font_mode_impl.service.LargeFontModeService;

/* renamed from: X.11KY, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11KY implements BdpLargeModeService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.largemode.BdpLargeModeService
    public final float getFontScale() {
        return LargeFontModeService.LIZ().getFontMode().getFontScale();
    }
}
