package X;

import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NDl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594540NDl {
    public static final C594540NDl LIZ = new C594540NDl();

    public static void LIZ(C1281390jLC snapshot) {
        OldPluginService.createIPluginServicebyMonsterPlugin(false).reportPluginsTrigger(new String[]{"com.bytedance.android.shopping.lite", "m.l.plugin.veffect_engine", "m.l.live.plugin"}, snapshot);
        Intrinsics.checkNotNullParameter(snapshot, "snapshot");
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        C2219431Bn0 c2219431Bn0 = new C2219431Bn0();
        c2219431Bn0.LIZIZ = "com.bytedance.android.shopping.lite";
        c2219431Bn0.LIZIZ("m.l.plugin.veffect_engine");
        c2219431Bn0.LIZIZ("m.l.live.plugin");
        c2219431Bn0.LJ = snapshot;
        c2219431Bn0.LIZJ = true;
        iPluginServiceCreateIPluginServicebyMonsterPlugin.install(new C2219421Bmz(c2219431Bn0));
    }
}
