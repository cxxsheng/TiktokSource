package X;

import com.bytedance.ies.ugc.aweme.plugin.v2.PluginLoadTask;
import com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.Hive;
import com.ss.android.ugc.aweme.plugin.OldPluginService;
import com.ss.android.ugc.aweme.video.simkit.SimKitConfigImpl;
import com.ss.android.ugc.playerkit.coldboot.Cbof;

/* renamed from: X.13gy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20118513gy {
    public static SimKitConfigImpl LIZ;
    public static boolean LIZIZ;

    public static void LIZ() {
        PluginLoadTask pluginLoadTaskAddOnFail = Hive.INSTANCE.getPlugin("com.ss.android.ugc.aweme.bvc2dsp").addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.13gz
            public final /* synthetic */ String LIZ = "bmpgpu";
            public final /* synthetic */ String LIZIZ = "byteVC2dec";

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                String str2 = this.LIZ;
                String str3 = this.LIZIZ;
                Hive.INSTANCE.getClass();
                Hive.LIZLLL(str3, str2);
                Cbof.LJFF = OldPluginService.createIPluginServicebyMonsterPlugin(false).getNativeLibraryDir("com.ss.android.ugc.aweme.bvc2dsp", OldPluginService.createIPluginServicebyMonsterPlugin(false).getInstalledVersionInCurrentProcess("com.ss.android.ugc.aweme.bvc2dsp"));
            }
        }).addOnFail(new C502540JgX());
        pluginLoadTaskAddOnFail.LJFF(null);
        pluginLoadTaskAddOnFail.requireByUser("bvc2dsp_plugin");
    }

    public static void LIZIZ() {
        PluginLoadTask pluginLoadTaskAddOnFail = Hive.INSTANCE.getPlugin("com.ss.android.ugc.aweme.ttmp_pgo").addOnSuccess(new PluginLoadSuccessCallback() { // from class: X.13h0
            public final /* synthetic */ String LIZ = "ttmplayerpgo";
            public final /* synthetic */ String LIZIZ = "byterts";

            @Override // com.bytedance.ies.ugc.aweme.plugin.v2.abs.PluginLoadSuccessCallback
            public final void onSuccess(String str) {
                String str2 = this.LIZ;
                String str3 = this.LIZIZ;
                Hive.INSTANCE.getClass();
                Hive.LIZLLL(str2, str3);
            }
        }).addOnFail(new C502540JgX());
        pluginLoadTaskAddOnFail.LJFF(null);
        pluginLoadTaskAddOnFail.requireByUser("ttmp_pgo_plugin");
    }

    public static void LIZJ() {
        if (LIZIZ) {
            SimKitConfigImpl simKitConfigImpl = LIZ;
            if (simKitConfigImpl == null) {
                return;
            }
            simKitConfigImpl.getPlayerGlobalConfig().setForceHttps(false);
            return;
        }
        C01VX.LIZ().getConfig().getPlayerGlobalConfig().setForceHttps(false);
    }
}
