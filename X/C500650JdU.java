package X;

import bolts.Continuation;
import bolts.Task;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.services.IExternalService;
import com.ss.android.ugc.aweme.services.external.IIMService;
import com.ss.android.ugc.aweme.utils.ToolsServiceHelper;

/* renamed from: X.0JdU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes5.dex */
public final class C500650JdU<TTaskResult, TContinuationResult> implements Continuation {
    public final /* synthetic */ String a;

    public C500650JdU(String str) {
        this.a = str;
    }

    @Override // bolts.Continuation
    public final Object then(Task task) {
        IIMService iIMServiceImService;
        long jCurrentTimeMillis = System.currentTimeMillis();
        IExternalService iExternalServiceLIZ = ToolsServiceHelper.LIZ();
        if (iExternalServiceLIZ != null && (iIMServiceImService = iExternalServiceLIZ.imService()) != null) {
            iIMServiceImService.preloadAvEnv();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("doPreload start,from ");
        sb.append(this.a);
        sb.append(" ,cost ");
        sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
        sb.append(" isInit ");
        sb.append(C500660JdV.LIZ);
        StringBuilderCache.release(sb);
        return 0;
    }
}
