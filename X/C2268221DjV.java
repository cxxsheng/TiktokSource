package X;

import android.app.Application;
import com.bytedance.ies.ugc.aweme.plugin.v2.ext.ServiceManagerExt;
import com.ss.android.ugc.aweme.port.in.IAVInitialIzerConfigProviderService;

/* renamed from: X.1DjV, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public final class C2268221DjV {
    public static volatile Application LIZ;
    public static volatile InterfaceC765020Tsv LIZIZ;

    public static Application LIZIZ() {
        if (LIZ == null && ServiceManagerExt.getOrNull(IAVInitialIzerConfigProviderService.class) != null) {
            LIZ = ((IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(IAVInitialIzerConfigProviderService.class)).getApplication();
        }
        return LIZ;
    }

    public static InterfaceC765020Tsv LIZ() {
        if (LIZIZ == null) {
            synchronized (InterfaceC765020Tsv.class) {
                if (LIZIZ == null && ServiceManagerExt.getOrNull(IAVInitialIzerConfigProviderService.class) != null) {
                    LIZIZ = ((IAVInitialIzerConfigProviderService) ServiceManagerExt.getOrNull(IAVInitialIzerConfigProviderService.class)).getIAVEnvApi();
                }
            }
        }
        return LIZIZ;
    }
}
