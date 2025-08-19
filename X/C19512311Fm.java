package X;

import com.bytedance.bdp.app.miniapp.core.AppContextManager;
import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.bytedance.bdp.bdpbase.context.BdpAppContextService;
import java.util.List;

/* renamed from: X.11Fm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19512311Fm implements BdpAppContextService {
    @Override // com.bytedance.bdp.bdpbase.context.BdpAppContextService
    public final List<BdpAppContext> getAllAppContext() {
        return AppContextManager.getAllAppContext();
    }
}
