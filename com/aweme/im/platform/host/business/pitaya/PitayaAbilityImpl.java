package com.aweme.im.platform.host.business.pitaya;

import X.AnonymousClass0211;
import X.C1222980hoz;
import X.C14TO;
import X.C2247971Crw;
import X.C840820Wrt;
import X.InterfaceC2247951Cru;
import X.InterfaceC2247961Crv;
import com.bytedance.pitaya.api.IPitayaCore;
import com.bytedance.pitaya.api.PTYMessageHandler;
import com.bytedance.pitaya.api.PTYTaskResultCallback;
import com.bytedance.pitaya.api.PitayaCoreFactory;
import com.bytedance.pitaya.api.PitayaFE;
import com.bytedance.pitaya.api.bean.PTYError;
import com.bytedance.pitaya.api.bean.PTYPackageInfo;
import com.bytedance.pitaya.api.bean.PTYTaskConfig;
import com.bytedance.pitaya.api.bean.PTYTaskData;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes44.dex */
public final class PitayaAbilityImpl implements InterfaceC2247951Cru {
    public static final PitayaAbilityImpl LIZ = new PitayaAbilityImpl();

    /* JADX WARN: Type inference failed for: r0v3, types: [X.1Crw] */
    @Override // X.InterfaceC2247951Cru
    public final C2247971Crw LIZIZ() {
        final IPitayaCore core = PitayaCoreFactory.getCore(String.valueOf(C840820Wrt.LIZIZ()));
        Intrinsics.checkNotNullParameter(core, "<this>");
        return new InterfaceC2247961Crv(core) { // from class: X.1Crw
            public final IPitayaCore LIZ;

            @Override // X.C15EJ
            public final Object LIZ() {
                return this.LIZ;
            }

            @Override // X.C15EJ
            public final <T> T LJIJ() {
                return (T) this.LIZ;
            }

            {
                this.LIZ = core;
            }
        };
    }

    @Override // X.InterfaceC2247951Cru
    public final boolean LIZJ(InterfaceC2247961Crv pitayaSdk) {
        Intrinsics.checkNotNullParameter(pitayaSdk, "pitayaSdk");
        return ((IPitayaCore) pitayaSdk.LJIJ()).isReady();
    }

    @Override // X.InterfaceC2247951Cru
    public final void LIZ(InterfaceC2247961Crv pitayaSdk, String name) {
        Intrinsics.checkNotNullParameter(pitayaSdk, "pitayaSdk");
        Intrinsics.checkNotNullParameter(name, "name");
        ((PitayaFE) pitayaSdk.LJIJ()).removeMessageHandler(name);
    }

    @Override // X.InterfaceC2247951Cru
    public final void LJ(InterfaceC2247961Crv pitayaSdk, String name, final C14TO handler) {
        Intrinsics.checkNotNullParameter(pitayaSdk, "pitayaSdk");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(handler, "handler");
        ((PitayaFE) pitayaSdk.LJIJ()).registerMessageHandler(name, new PTYMessageHandler() { // from class: com.aweme.im.platform.host.business.pitaya.PitayaAbilityImpl$registerMessageHandler$1
            @Override // com.bytedance.pitaya.api.PTYMessageHandler
            public JSONObject onMessage(JSONObject message) {
                Intrinsics.checkNotNullParameter(message, "message");
                handler.onMessage(message);
                return null;
            }
        });
    }

    @Override // X.InterfaceC2247951Cru
    public final void LIZLLL(InterfaceC2247961Crv pitayaSdk, String name, JSONObject inputParam, C1222980hoz c1222980hoz, final Function1<? super AnonymousClass0211, Unit> callback) {
        Intrinsics.checkNotNullParameter(pitayaSdk, "pitayaSdk");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(inputParam, "inputParam");
        Intrinsics.checkNotNullParameter(callback, "callback");
        IPitayaCore iPitayaCore = (IPitayaCore) pitayaSdk.LJIJ();
        PTYTaskConfig pTYTaskConfig = new PTYTaskConfig(c1222980hoz.LIZ, c1222980hoz.LIZIZ, c1222980hoz.LIZJ);
        pTYTaskConfig.setCallType(c1222980hoz.LIZLLL);
        iPitayaCore.runTask(name, new PTYTaskData(inputParam), pTYTaskConfig, new PTYTaskResultCallback() { // from class: com.aweme.im.platform.host.business.pitaya.PitayaAbilityImpl$runTask$1
            @Override // com.bytedance.pitaya.api.PTYTaskResultCallback
            public void onResult(boolean z, PTYError pTYError, PTYTaskData pTYTaskData, PTYPackageInfo pTYPackageInfo) {
                JSONObject params;
                String string;
                Function1<AnonymousClass0211, Unit> function1 = callback;
                if (pTYTaskData != null) {
                    params = pTYTaskData.getParams();
                } else {
                    params = null;
                }
                if (pTYError == null || (string = pTYError.toString()) == null) {
                    string = "";
                }
                function1.invoke(new AnonymousClass0211(string, params, z));
            }
        });
    }
}
