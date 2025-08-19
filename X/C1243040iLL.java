package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.timon.network.hook.api.AbsNetworkHookApi;
import com.bytedance.timon.network.hook.urlconnection.URLConnectionRequestHookImpl;
import java.util.List;
import java.util.Map;
import kotlin.Result;
import kotlin.ResultKt;

/* renamed from: X.0iLL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243040iLL extends AbstractC1242960iLD {
    public boolean LIZ;
    public final URLConnectionRequestHookImpl LIZIZ;
    public final C1250030iWc LIZJ;

    @Override // X.AbstractC1242960iLD
    public final String LJI() {
        return "Not support in URLConnection.";
    }

    @Override // X.InterfaceC1242990iLG
    public final String getTTNetLog() {
        return null;
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String name() {
        return "URLConnection";
    }

    @Override // X.InterfaceC1095720eVj
    public final String LIZ() {
        return this.LIZIZ.LIZ();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getBody() {
        return this.LIZIZ.getBody();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final Map<String, List<String>> getHeaders() {
        return this.LIZIZ.getHeaders();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getHost() {
        return this.LIZIZ.getHost();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getPath() {
        return this.LIZIZ.getPath();
    }

    @Override // X.InterfaceC1095720eVj
    public final Map<String, List<String>> getQueries() {
        return this.LIZIZ.getQueries();
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getSchema() {
        return this.LIZIZ.getSchema();
    }

    @Override // X.AbstractC1242960iLD
    public final Map<String, List<String>> LJII() {
        if (this.LIZ) {
            return this.LIZJ.getHeaders();
        }
        return null;
    }

    @Override // X.InterfaceC1242990iLG
    public final int getStatusCode() {
        if (this.LIZ) {
            return this.LIZJ.getStatusCode();
        }
        return 0;
    }

    @Override // X.InterfaceC1242990iLG
    public final String getStatusMessage() {
        if (this.LIZ) {
            return this.LIZJ.getStatusMessage();
        }
        return "";
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final String getUrl() {
        try {
            return this.LIZIZ.getUrl();
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.tim.n.hoo.urlconnection.URLConnectionTrafficHookImpl", "gur", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return null;
        }
    }

    @Override // com.bytedance.timon.network.hook.api.AbsNetworkHookApi
    public final boolean isModify() {
        if (!this.LIZIZ.isModify() && !this.LIZJ.isModify()) {
            return false;
        }
        return true;
    }

    public C1243040iLL(URLConnectionRequestHookImpl uRLConnectionRequestHookImpl, C1250030iWc c1250030iWc, AbsNetworkHookApi.Stage stage) {
        super(stage);
        this.LIZIZ = uRLConnectionRequestHookImpl;
        this.LIZJ = c1250030iWc;
    }
}
