package X;

import com.bytedance.bdp.appbase.change.BdpBreakingChangeService;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.manager.BdpManager;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Izh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class C488940Izh {
    public static final BdpBreakingChangeService LIZ = (BdpBreakingChangeService) BdpManager.getInst().getService(BdpBreakingChangeService.class);

    public static String LIZ(BdpAppContext appContext, String name) {
        Intrinsics.checkNotNullParameter(appContext, "appContext");
        Intrinsics.checkNotNullParameter(name, "name");
        return LIZ.getNativeBreakingChangeType(appContext, name, "unchanged");
    }
}
