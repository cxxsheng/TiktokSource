package X;

import com.bytedance.ies.ugc.aweme.plugin.service.IPluginService;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Dns, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2270931Dns {
    public static boolean LIZ = true;
    public static final IPluginService LIZIZ;

    static {
        IPluginService iPluginServiceCreateIPluginServicebyMonsterPlugin = OldPluginService.createIPluginServicebyMonsterPlugin(false);
        Intrinsics.checkNotNullExpressionValue(iPluginServiceCreateIPluginServicebyMonsterPlugin, "getService(...)");
        LIZIZ = iPluginServiceCreateIPluginServicebyMonsterPlugin;
    }
}
