package X;

import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.download.DownloadType;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1Fby, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314511Fby {
    public InterfaceC2316061FeT LIZ;
    public INetworkClient LIZIZ;
    public DownloadType LIZJ;
    public InterfaceC2316341Fev LIZLLL;
    public String LJ;

    public final C2315791Fe2 LIZ() {
        if (this.LIZIZ != null) {
            if (this.LIZ != null) {
                INetworkClient iNetworkClient = this.LIZIZ;
                InterfaceC2316061FeT interfaceC2316061FeT = null;
                if (iNetworkClient == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("networkClient");
                    iNetworkClient = null;
                }
                InterfaceC2316061FeT interfaceC2316061FeT2 = this.LIZ;
                if (interfaceC2316061FeT2 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("writeDisk");
                } else {
                    interfaceC2316061FeT = interfaceC2316061FeT2;
                }
                return new C2315791Fe2(iNetworkClient, interfaceC2316061FeT, this.LIZLLL, this.LIZJ, this.LJ);
            }
            throw new IllegalArgumentException("cacheStrategy is required to setup!");
        }
        throw new IllegalArgumentException("networkClient is required to setup!");
    }
}
