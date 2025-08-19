package X;

import com.bytedance.android.ad.sdk.api.video.IAdVideoStatusListener;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import com.ss.ttvideoengine.TTVideoEngine;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18v6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class C21480118v6 {
    public final TTVideoEngine LIZ;
    public final long LIZIZ;
    public final List<IAdVideoStatusListener> LIZJ;
    public PthreadHandlerThreadV2 LIZLLL;
    public TransmitHandler LJ;
    public int LJFF;

    public C21480118v6(TTVideoEngine tTVideoEngine, long j, List<IAdVideoStatusListener> listeners) {
        Intrinsics.checkNotNullParameter(listeners, "listeners");
        this.LIZ = tTVideoEngine;
        this.LIZIZ = j;
        this.LIZJ = listeners;
    }
}
