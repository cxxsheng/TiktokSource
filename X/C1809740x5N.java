package X;

import com.bytedance.bdp.appbase.base.log.BdpLogger;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.vmsdk.VmSdk;
import com.ss.android.ugc.aweme.minigame_api.merge.depend.IMiniGameBaseLibDepend;
import com.ss.android.ugc.aweme.minigame_impl.merge.MiniGameDependServiceImpl;

/* renamed from: X.0x5N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1809740x5N {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(String str, String str2) {
        String pluginLibAbsPath;
        try {
            pluginLibAbsPath = VmSdk.getPluginLibAbsPath(str, str2);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.mi.me.bd.se.m.int43", "lolib", "java/lang/Throwable", ProfileManager.VERSION);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("vmsdk loadLibrary: lib");
            sb.append(str2);
            sb.append(".so, PluginName: ");
            sb.append(str);
            sb.append(" error:");
            sb.append(th.getMessage());
            BdpLogger.e("MiniAppInitHelper", StringBuilderCache.release(sb));
        }
        if (pluginLibAbsPath != null && pluginLibAbsPath.length() != 0) {
            IMiniGameBaseLibDepend baseLibDepend = MiniGameDependServiceImpl.createIMergeMiniGameDependServicebyMonsterPlugin(false).getBaseLibDepend();
            if (baseLibDepend == null) {
                return false;
            }
            return baseLibDepend.loadSoInHost(str2);
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append(str);
        sb2.append(" plugin's lib ");
        sb2.append(str2);
        sb2.append(".so not found");
        BdpLogger.e("MiniAppInitHelper", StringBuilderCache.release(sb2));
        BdpLogger.i("MiniAppInitHelper", "vmsdk loadLibrary: lib" + str2 + ".so, PluginName: " + str + " Failed");
        return false;
    }
}
