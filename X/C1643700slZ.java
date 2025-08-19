package X;

import com.bytedance.android.livesdk.gift.model.IGiftPage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0slZ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1643700slZ {
    public final List<IGiftPage> LIZ;
    public final long LIZIZ;
    public final int LIZJ;
    public final long LIZLLL;
    public final String LJ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1643700slZ(List<? extends IGiftPage> giftPages, long j, int i, long j2, String logId) {
        Intrinsics.checkNotNullParameter(giftPages, "giftPages");
        Intrinsics.checkNotNullParameter(logId, "logId");
        this.LIZ = giftPages;
        this.LIZIZ = j;
        this.LIZJ = i;
        this.LIZLLL = j2;
        this.LJ = logId;
    }
}
