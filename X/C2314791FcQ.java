package X;

import com.ss.ugc.effectplatform.bridge.network.INetworkClient;
import com.ss.ugc.effectplatform.download.DownloadType;
import com.ss.ugc.effectplatform.model.algorithm.FetchModelType;
import com.ss.ugc.effectplatform.model.algorithm.ModelInfo;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FcQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2314791FcQ {
    public final C2314921Fcd LIZ;
    public final INetworkClient LIZIZ;
    public ModelInfo LIZJ;
    public FetchModelType LIZLLL;
    public String LJ;
    public final C2315791Fe2 LJFF;

    public C2314791FcQ(C2314921Fcd algorithmModelCache, INetworkClient netWorker) {
        Intrinsics.checkNotNullParameter(algorithmModelCache, "algorithmModelCache");
        Intrinsics.checkNotNullParameter(netWorker, "netWorker");
        this.LIZ = algorithmModelCache;
        this.LIZIZ = netWorker;
        this.LJ = "";
        C2314511Fby c2314511Fby = new C2314511Fby();
        c2314511Fby.LIZIZ = netWorker;
        c2314511Fby.LIZ = new InterfaceC2316061FeT() { // from class: X.1Fcg
            /* JADX WARN: Removed duplicated region for block: B:112:0x0268 A[Catch: Exception -> 0x026c, TRY_LEAVE, TryCatch #4 {Exception -> 0x026c, blocks: (B:110:0x025b, B:112:0x0268), top: B:144:0x025b }] */
            /* JADX WARN: Removed duplicated region for block: B:148:0x0251 A[EXC_TOP_SPLITTER, SYNTHETIC] */
            /* JADX WARN: Removed duplicated region for block: B:36:0x0109  */
            /* JADX WARN: Removed duplicated region for block: B:88:0x01fa  */
            /* JADX WARN: Removed duplicated region for block: B:90:0x01fd A[Catch: all -> 0x020d, Exception -> 0x0210, TRY_ENTER, TRY_LEAVE, TryCatch #1 {Exception -> 0x0210, blocks: (B:33:0x00fe, B:38:0x010c, B:90:0x01fd), top: B:140:0x00fe }] */
            @Override // X.InterfaceC2316061FeT
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final java.lang.String LIZ(X.C2315921FeF r24, long r25, X.InterfaceC2316021FeP r27) throws java.lang.Throwable {
                /*
                    Method dump skipped, instructions count: 732
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C2314951Fcg.LIZ(X.1FeF, long, X.1FeP):java.lang.String");
            }
        };
        c2314511Fby.LIZJ = DownloadType.ALGORITHM;
        this.LJFF = c2314511Fby.LIZ();
    }
}
