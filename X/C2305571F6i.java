package X;

import com.bytedance.nita.INitaConfigService;
import com.ss.android.ugc.aweme.services.NitaConfigServiceImpl;

/* renamed from: X.1F6i, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2305571F6i {
    public static final /* synthetic */ int LIZ = 0;

    public static int LIZ() {
        INitaConfigService iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin = NitaConfigServiceImpl.createINitaConfigServicebyMonsterPlugin(false);
        if (iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin == null) {
            return 0;
        }
        return iNitaConfigServiceCreateINitaConfigServicebyMonsterPlugin.isOpt();
    }
}
