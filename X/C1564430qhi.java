package X;

import com.bytedance.ies.bullet.lynx.init.LynxConfig;
import com.bytedance.ies.bullet.service.base.IKitConfig;
import com.bytedance.ies.bullet.service.base.IKitService;
import com.bytedance.ies.bullet.service.base.impl.ServiceCenter;
import com.bytedance.ies.bullet.service.base.lynx.ILynxKitService;
import com.bytedance.nita.Nita;
import com.ss.ugc.aweme.large_font_mode_api.enums.FontMode;
import com.ss.ugc.aweme.large_font_mode_api.service.ILargeFontModeService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0qhi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1564430qhi implements InterfaceC20643615jT {
    public static final C1564430qhi LIZ = new C1564430qhi();

    @Override // X.InterfaceC20643615jT
    public final void LIZ(FontMode oldMode, FontMode newMode, boolean z) {
        LynxConfig lynxConfig;
        Intrinsics.checkNotNullParameter(oldMode, "oldMode");
        Intrinsics.checkNotNullParameter(newMode, "newMode");
        ILargeFontModeService iLargeFontModeService = C20643815jV.LIZ;
        if (z) {
            IKitService iKitService = (IKitService) ServiceCenter.Companion.instance().get(ILynxKitService.class);
            IKitConfig kitConfig = null;
            if (iKitService != null) {
                kitConfig = iKitService.getKitConfig();
            }
            if ((kitConfig instanceof LynxConfig) && (lynxConfig = (LynxConfig) kitConfig) != null) {
                lynxConfig.setFontScale(Float.valueOf(C20643815jV.LIZ.getCurrentFontScale()));
            }
            Nita.INSTANCE.getClass();
            Nita.LIZLLL();
        }
    }
}
