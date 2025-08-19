package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.plantform.utils.IMStreamInfoSender;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.05xb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes34.dex */
public final class C1564005xb {
    public boolean LIZ;
    public boolean LIZIZ;
    public InterfaceC639450Ovs LIZJ;

    public final AnonymousClass0775 LIZ() {
        final InterfaceC639450Ovs interfaceC639450Ovs;
        AnonymousClass0775 anonymousClass0775 = new AnonymousClass0775();
        if (this.LIZ) {
            anonymousClass0775.LIZ(2, new IMStreamInfoSender());
        }
        if (this.LIZIZ && (interfaceC639450Ovs = this.LIZJ) != null) {
            anonymousClass0775.LIZ(1, new AnonymousClass0776(interfaceC639450Ovs) { // from class: X.05xc
                public final InterfaceC639450Ovs LIZ;

                @Override // X.AnonymousClass0776
                public final void onClose() {
                }

                {
                    this.LIZ = interfaceC639450Ovs;
                }

                @Override // X.AnonymousClass0776
                public final void LIZ(String str, JSONObject jSONObject) {
                    if (this.LIZ == null) {
                        ALogger.e("SeiStreamInfoSender", "livestream is null");
                    }
                    InterfaceC639450Ovs interfaceC639450Ovs2 = this.LIZ;
                    if (interfaceC639450Ovs2 != null) {
                        interfaceC639450Ovs2.addSeiField(str, jSONObject, 1, false, false);
                    }
                }
            });
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("build: IM:");
        sb.append(this.LIZ);
        sb.append(",SEI:");
        sb.append(this.LIZIZ);
        sb.append(", liveStream:");
        sb.append(this.LIZJ);
        ALogger.i("LiveStreamInfoSenderManager", StringBuilderCache.release(sb));
        return anonymousClass0775;
    }

    public final void LIZIZ(boolean z) {
        this.LIZ = z;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableIM：");
        sb.append(this.LIZ);
        ALogger.i("LiveStreamInfoSenderManager", StringBuilderCache.release(sb));
    }

    public final void LIZJ(InterfaceC639450Ovs liveStream, boolean z) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        this.LIZIZ = z;
        this.LIZJ = liveStream;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("enableSei：");
        sb.append(this.LIZIZ);
        ALogger.i("LiveStreamInfoSenderManager", StringBuilderCache.release(sb));
    }
}
