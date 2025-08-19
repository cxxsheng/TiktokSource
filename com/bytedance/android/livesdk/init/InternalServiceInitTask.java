package com.bytedance.android.livesdk.init;

import X.C1713006gX;
import X.C19845312e0;
import X.C935990aM6;
import X.InterfaceC1478710oTS;
import X.InterfaceC442770HHs;
import X.InterfaceC828440WVb;
import com.bytedance.android.live.core.launch.AbsTask;
import com.bytedance.android.live.core.launch.Task;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.player.api.LivePlayer;
import com.bytedance.android.live.uikit.dialog.AlertDialog;
import com.bytedance.android.livesdk.init.InternalServiceInitTask;
import com.bytedance.android.livesdkapi.init.LiveInitAssistant;
import java.util.Arrays;
import java.util.List;

@Task(businessInfo = "WTO_InternalServiceInitTask", value = 2)
/* loaded from: classes25.dex */
public class InternalServiceInitTask extends AbsTask {
    public static /* synthetic */ boolean lambda$run$0() {
        return false;
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public List<Integer> preTasks() {
        return Arrays.asList(1);
    }

    private void initLiveIO() {
        InterfaceC442770HHs interfaceC442770HHsDnsOptimizer = LivePlayer.playerService().dnsOptimizer();
        if (interfaceC442770HHsDnsOptimizer != null) {
            interfaceC442770HHsDnsOptimizer.sync();
            interfaceC442770HHsDnsOptimizer.LIZJ();
        }
    }

    @Override // com.bytedance.android.live.core.launch.AbsTask
    public void run() {
        ALogger.i("ttlive_init", "InternalServiceInitTask run");
        AlertDialog.setNightMode(new InterfaceC828440WVb() { // from class: X.0ofH
            @Override // X.InterfaceC828440WVb
            public final boolean isToggled() {
                return InternalServiceInitTask.lambda$run$0();
            }
        });
        C1713006gX.LIZLLL().getClass();
        ((InterfaceC1478710oTS) C19845312e0.LIZIZ(InterfaceC1478710oTS.class)).LIZ().init();
        if (!C935990aM6.LIZ.getValue().booleanValue()) {
            LiveInitAssistant.INSTANCE.getClass();
            if (!LiveInitAssistant.LJII.LIZIZ) {
                initLiveIO();
            }
        }
    }
}
