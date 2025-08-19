package X;

import com.ss.android.ugc.aweme.toolbar.AbsToolbarItemConfiguration;
import com.ss.android.ugc.aweme.toolbar.ToolbarSection;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mID, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1394860mID {
    public static boolean LIZ(InterfaceC1394870mIE provider, AbsToolbarItemConfiguration config) {
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(config, "config");
        if ((provider.LIZ(config.LJJIJIL()) == ToolbarSection.SECTION_NORMAL || provider.LIZ(config.LJJIJIL()) == ToolbarSection.SECTION_PERMANENT) && !Intrinsics.areEqual(config.LJJIJIL(), C1353740lDt.q)) {
            return true;
        }
        return false;
    }
}
