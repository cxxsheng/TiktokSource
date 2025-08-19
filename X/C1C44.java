package X;

import android.content.Context;
import com.bytedance.bdp.appbase.network.BdpNetRequest;
import com.bytedance.bdp.appbase.network.IBdpNetCall;
import com.bytedance.bdp.appbase.network.request.BdpRequestCallback;
import java.util.concurrent.atomic.AtomicInteger;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1C44, reason: invalid class name */
/* loaded from: classes43.dex */
public final class C1C44 {
    public final int LIZ;
    public final Context LIZIZ;
    public final BdpNetRequest LIZJ;
    public final BdpRequestCallback LIZLLL;
    public final AtomicInteger LJ;
    public IBdpNetCall LJFF;

    public C1C44(int i, Context context, BdpNetRequest request, BdpRequestCallback bdpRequestCallback) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(request, "request");
        this.LIZ = i;
        this.LIZIZ = context;
        this.LIZJ = request;
        this.LIZLLL = bdpRequestCallback;
        this.LJ = new AtomicInteger(1);
    }
}
