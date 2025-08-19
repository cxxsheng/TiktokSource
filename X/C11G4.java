package X;

import android.app.Application;
import com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService;
import com.bytedance.ies.ugc.appcontext.AppContextManager;

/* renamed from: X.11G4, reason: invalid class name */
/* loaded from: classes35.dex */
public final class C11G4 implements BdpContextService {
    @Override // com.bytedance.bdp.serviceapi.hostimpl.info.BdpContextService
    public final Application getHostApplication() {
        return (Application) AppContextManager.INSTANCE.getApplicationContext();
    }
}
