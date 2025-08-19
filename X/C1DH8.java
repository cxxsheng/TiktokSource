package X;

import com.bytedance.android.livesdk.config.message.LiveMessageMemOptConfig;
import com.bytedance.android.livesdk.message.config.depend.ZstdDecompressException;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.googlecode.mp4parser.boxes.EC3SpecificBox;
import com.ss.ugc.live.sdk.message.data.PayloadItem;
import com.ss.ugc.live.sdk.msg.network.IWSClient;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* renamed from: X.1DH8, reason: invalid class name */
/* loaded from: classes44.dex */
public final class C1DH8 implements C1DH4, C1DHA {
    public final IWSClient LIZ;
    public boolean LIZIZ;
    public final boolean LIZJ;
    public final C1DH4 LIZLLL;
    public final C1DH4 LJ;

    @Override // X.C1DH4
    public final Map<String, String> LIZIZ() {
        if (!this.LIZIZ) {
            return this.LJ.LIZIZ();
        }
        return this.LIZLLL.LIZIZ();
    }

    @Override // X.C1DHA
    public final List<C1602920rhn> getInfo() {
        C1DHA c1dha;
        List<C1602920rhn> info;
        C1DHA c1dha2;
        List<C1602920rhn> info2;
        if (this.LIZJ) {
            ArrayList arrayList = new ArrayList();
            C1DH4 c1dh4 = this.LJ;
            if ((c1dh4 instanceof C1DHA) && (c1dha2 = (C1DHA) c1dh4) != null && (info2 = c1dha2.getInfo()) != null) {
                arrayList.addAll(info2);
            }
            if (!Intrinsics.areEqual(this.LJ, this.LIZLLL)) {
                C1DH4 c1dh42 = this.LIZLLL;
                if ((c1dh42 instanceof C1DHA) && (c1dha = (C1DHA) c1dh42) != null && (info = c1dha.getInfo()) != null) {
                    arrayList.addAll(info);
                }
            }
            return arrayList;
        }
        return CollectionsKt__CollectionsKt.emptyList();
    }

    public C1DH8(C1DGI c1dgi) {
        C1DH4 c1dh3;
        this.LIZ = c1dgi;
        boolean decodeOpt = LiveMessageMemOptConfig.Companion.get().getDecodeOpt();
        this.LIZJ = decodeOpt;
        if (decodeOpt) {
            c1dh3 = new C1DH9();
        } else {
            c1dh3 = new C1DH3();
        }
        this.LIZLLL = c1dh3;
        byte[] bArr = C1DHB.LIZJ;
        if (C1DHB.LJ() && bArr != null) {
            c1dh3 = new C1DH7(bArr, C1DHB.LIZIZ, c1dh3);
        }
        this.LJ = c1dh3;
    }

    @Override // X.C1DH4
    public final byte[] LIZ(PayloadItem payloadItem) throws JSONException {
        C1DGI c1dgi;
        Intrinsics.checkNotNullParameter(payloadItem, "payloadItem");
        if (!this.LIZIZ) {
            try {
                return this.LJ.LIZ(payloadItem);
            } catch (ZstdDecompressException e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.mes.con1.dep.mes13", EC3SpecificBox.TYPE, "com/bytedance/android/livesdk/message/config/depend/ZstdDecompressException", ProfileManager.VERSION);
                C1DGN.LIZ("zstd decompress failed, fallback");
                this.LIZIZ = true;
                IWSClient iWSClient = this.LIZ;
                if (iWSClient instanceof C1DGI) {
                    c1dgi = (C1DGI) iWSClient;
                } else {
                    c1dgi = null;
                }
                if (c1dgi != null) {
                    c1dgi.LIZIZ("zstd decompress failed");
                }
                return new byte[0];
            }
        }
        try {
            return this.LIZLLL.LIZ(payloadItem);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.li.mes.con1.dep.mes13", EC3SpecificBox.TYPE, "java/lang/Throwable", ProfileManager.VERSION);
            C1DHB.LIZIZ("gzip", "decompress exception", th);
            return new byte[0];
        }
    }
}
