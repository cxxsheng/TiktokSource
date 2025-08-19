package X;

import android.content.Context;
import com.bytedance.android.gamecp.business.GameCPService;
import com.bytedance.android.gamecp.host_api.service.depend.IPluginInstallCallback;
import org.json.JSONObject;

/* renamed from: X.11fI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19598511fI implements IPluginInstallCallback {
    public final /* synthetic */ GameCPService LIZ;
    public final /* synthetic */ Context LIZIZ;
    public final /* synthetic */ JSONObject LIZJ;
    public final /* synthetic */ InterfaceC647180PJx LIZLLL;

    @Override // com.bytedance.android.gamecp.host_api.service.depend.IPluginInstallCallback
    public final void onResult(boolean z) {
        if (z) {
            this.LIZ.LIZIZ(this.LIZIZ, this.LIZJ, this.LIZLLL);
        }
    }

    public C19598511fI(GameCPService gameCPService, Context context, JSONObject jSONObject, InterfaceC647180PJx interfaceC647180PJx) {
        this.LIZ = gameCPService;
        this.LIZIZ = context;
        this.LIZJ = jSONObject;
        this.LIZLLL = interfaceC647180PJx;
    }
}
