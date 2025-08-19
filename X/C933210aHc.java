package X;

import com.ss.android.ugc.aweme.xtab.newtab.viewmodel.RefreshMethod;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aHc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C933210aHc {
    public static final C384370EvQ LIZ(RefreshMethod refreshMethod) {
        Intrinsics.checkNotNullParameter(refreshMethod, "<this>");
        switch (C933200aHb.LIZ[refreshMethod.ordinal()]) {
            case 1:
                return new C384370EvQ("REFRESH_AUTO");
            case 2:
                return new C384370EvQ("REFRESH_NAV");
            case 3:
                return new C384370EvQ("MANUAL_REFRESH");
            case 4:
                return new C384370EvQ("ERROR_TRIGGER_MANUAL");
            case 5:
                return new C384370EvQ("preload");
            case 6:
                return new C384370EvQ("REFRESH_AUTO_FORCE");
            case 7:
                return new C384370EvQ("REVISIT_FORCE_REFRESH");
            default:
                return null;
        }
    }
}
