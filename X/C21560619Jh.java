package X;

import com.bytedance.bdp.appbase.base.entity.SandboxJsonObject;
import com.bytedance.bdp.appbase.cpapi.contextservice.config.BdpCpApiInvokeParam;

/* renamed from: X.19Jh, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21560619Jh {
    public final SandboxJsonObject LIZ = new SandboxJsonObject();

    public final BdpCpApiInvokeParam LIZ() {
        return new BdpCpApiInvokeParam(this.LIZ);
    }

    public final void LIZIZ(String str) {
        this.LIZ.put("socketId", str);
    }

    public final void LIZJ(String str) {
        this.LIZ.put("state", str);
    }
}
