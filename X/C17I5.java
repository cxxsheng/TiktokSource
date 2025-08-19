package X;

import com.bytedance.android.live.link.ILinkServiceExternal;
import com.bytedance.android.live.utility.ServiceManager;

/* renamed from: X.17I5, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17I5 {
    public static final /* synthetic */ C17I5 LIZ = new C17I5();

    public static C20991116yQ LIZ() {
        InterfaceC20920216mz connectService = ((ILinkServiceExternal) ServiceManager.LJIIJ(ILinkServiceExternal.class)).getConnectService();
        if (connectService != null) {
            return new C20991116yQ(connectService);
        }
        return null;
    }
}
