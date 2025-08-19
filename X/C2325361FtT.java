package X;

import android.os.SystemClock;
import com.ss.android.ugc.aweme.commerce.sdk.assistant.repo.content.HistorySendTextItem;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1FtT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes47.dex */
public final class C2325361FtT extends AbstractC2325341FtR {
    public final HistorySendTextItem LIZIZ;
    public final C2325391FtW LIZJ;
    public final long LIZLLL;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2325361FtT(HistorySendTextItem historySendData, C2325391FtW uiSendMsg, long j) {
        super(j);
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Intrinsics.checkNotNullParameter(historySendData, "historySendData");
        Intrinsics.checkNotNullParameter(uiSendMsg, "uiSendMsg");
        this.LIZIZ = historySendData;
        this.LIZJ = uiSendMsg;
        this.LIZLLL = jElapsedRealtime;
    }
}
