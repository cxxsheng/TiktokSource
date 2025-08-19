package X;

import com.ss.android.ecom.pigeon.imcloudproxy.IMProxyMessage;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0ecg, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1100030ecg {
    public final List<IMProxyMessage> LIZ;
    public final String LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1100030ecg(List<? extends IMProxyMessage> msgList, String nextCursor) {
        Intrinsics.checkNotNullParameter(msgList, "msgList");
        Intrinsics.checkNotNullParameter(nextCursor, "nextCursor");
        this.LIZ = msgList;
        this.LIZIZ = nextCursor;
    }
}
