package X;

import com.ss.android.ugc.aweme.search.monitor.looper.SearchLooperMsgRecordExperiment;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.pthread.base.proxy.PthreadHandlerThreadV2;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

/* renamed from: X.1HCf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2358061HCf {
    public static C2358061HCf LJII;
    public PthreadHandlerThreadV2 LIZ;
    public TransmitHandler LIZIZ;
    public boolean LIZLLL;
    public long LJ;
    public final long LIZJ = (long) (((Number) SearchLooperMsgRecordExperiment.LIZLLL.getValue()).longValue() * 0.8d);
    public final RunnableC2358021HCb LJFF = new RunnableC2358021HCb();
    public final Map<Long, C2358051HCe> LJI = new ConcurrentHashMap();
}
