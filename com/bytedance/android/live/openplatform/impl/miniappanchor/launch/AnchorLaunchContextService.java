package com.bytedance.android.live.openplatform.impl.miniappanchor.launch;

import X.AbstractC1469590oEk;
import X.C1469600oEl;
import com.bytedance.android.live.openplatform.impl.base.context.OpenPlatformContext;
import com.bytedance.common.profilesdk.ProfileManager;
import java.util.Map;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes25.dex */
public class AnchorLaunchContextService extends AbstractC1469590oEk {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AnchorLaunchContextService(OpenPlatformContext openPlatformContext) {
        super(openPlatformContext);
        Intrinsics.checkNotNullParameter(openPlatformContext, "openPlatformContext");
    }

    @Override // X.AbstractC1469590oEk
    public void openMiniApp(String schema, C1469600oEl launchParams, Function0<Unit> function0) {
        String str;
        Intrinsics.checkNotNullParameter(schema, "schema");
        Intrinsics.checkNotNullParameter(launchParams, "launchParams");
        Map<String, String> map = launchParams.LJI;
        if (getOpenPlatformContext().LJ()) {
            str = "in_live";
        } else {
            str = "before_live";
        }
        map.put("live_status", str);
        if (!launchParams.LJIIJ) {
            launchParams.LJIIIZ.put("shelf_ability", ProfileManager.VERSION);
        }
        super.openMiniApp(schema, launchParams, function0);
    }
}
