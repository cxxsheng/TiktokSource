package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.android.live.broadcast.LiveCameraResManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.NetworkUtils;
import com.bytedance.android.livehostapi.foundation.depend.NewPluginType;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.0ncH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1445740ncH implements InterfaceC2270621DnN {
    public final /* synthetic */ C1445710ncE LIZ;
    public final /* synthetic */ long LIZIZ;

    @Override // X.InterfaceC2270621DnN
    public final void onCancel(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        this.LIZ.getClass();
        ALogger.e("EnterBroadcastWidget", "onCancel");
        final C1445710ncE c1445710ncE = this.LIZ;
        c1445710ncE.G.post(new Runnable() { // from class: X.0ncR
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                C1445710ncE c1445710ncE2 = c1445710ncE;
                if (c1445710ncE2.H < 2) {
                    c1445710ncE2.v7();
                    c1445710ncE.H++;
                    return;
                }
                c1445710ncE2.Hh();
            }
        });
    }

    @Override // X.InterfaceC2270621DnN
    public final void onSuccess(String packageName) {
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        if (!NetworkUtils.LJ(this.LIZ.context)) {
            C1445280nbX.LIZ(2);
            C1478810oTc.LIZ(this.LIZ.context, R.string.__res_0x7f11947e);
            this.LIZ.Hh();
            return;
        }
        C1445710ncE c1445710ncE = this.LIZ;
        if (NetworkUtils.LIZIZ(c1445710ncE.context, c1445710ncE.N) == NetworkUtils.NetworkType.MOBILE_2G) {
            C1445280nbX.LIZ(3);
            C1478810oTc.LIZ(this.LIZ.context, R.string.__res_0x7f11a7c5);
            this.LIZ.Hh();
            return;
        }
        C1445710ncE c1445710ncE2 = this.LIZ;
        long j = this.LIZIZ;
        c1445710ncE2.getClass();
        HashMap map = new HashMap();
        map.put("duration", String.valueOf(System.currentTimeMillis() - j));
        C2359291HGy.LIZLLL().sendLog("livesdk_live_plugin_load_duration", map, new Object[0]);
        NewPluginType newPluginType = NewPluginType.LiveResource;
        newPluginType.preload();
        newPluginType.load(this.LIZ.context, true);
        if (this.LIZ.context == null) {
            C1445280nbX.LIZ(4);
            this.LIZ.Hh();
        } else {
            if (Intrinsics.areEqual(Looper.myLooper(), GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper())) {
                if (!LiveCameraResManager.INST.isLoadedRes()) {
                    this.LIZ.zi();
                    return;
                } else {
                    this.LIZ.zh("live_take_page");
                    return;
                }
            }
            this.LIZ.getClass();
            ALogger.e("EnterBroadcastWidget", new Throwable("not main thread"));
            this.LIZ.G.post(new Runnable() { // from class: X.0ncN
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C1445740ncH c1445740ncH = this.a;
                    c1445740ncH.getClass();
                    if (!LiveCameraResManager.INST.isLoadedRes()) {
                        c1445740ncH.LIZ.zi();
                    } else {
                        c1445740ncH.LIZ.zh("live_take_page");
                    }
                }
            });
        }
    }

    public C1445740ncH(C1445710ncE c1445710ncE, long j) {
        this.LIZ = c1445710ncE;
        this.LIZIZ = j;
    }
}
