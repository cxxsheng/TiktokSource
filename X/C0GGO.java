package X;

import com.ss.android.ugc.aweme.aigc.AigcTaskServiceImpl;
import com.ss.android.ugc.aweme.aigc.error.UploadTaskException;
import java.util.Map;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlinx.coroutines.CoroutineExceptionHandler;
import kotlinx.coroutines.Job;

/* renamed from: X.0GGO, reason: invalid class name */
/* loaded from: classes2.dex */
public final class C0GGO extends AbstractCoroutineContextElement implements CoroutineExceptionHandler {
    public final /* synthetic */ AigcTaskServiceImpl a;
    public final /* synthetic */ C0GFD b;
    public final /* synthetic */ long c;
    public final /* synthetic */ Map d;

    @Override // kotlinx.coroutines.CoroutineExceptionHandler
    public final void handleException(CoroutineContext coroutineContext, Throwable th) {
        C0GF6 c0gf6;
        int errorCode;
        UploadTaskException uploadTaskException;
        C0GGR c0ggr = (C0GGR) coroutineContext.get(C0GGR.b);
        Job job = (Job) coroutineContext.get(Job.Key);
        if (c0ggr != null && (c0gf6 = c0ggr.a) != null) {
            AigcTaskServiceImpl aigcTaskServiceImpl = this.a;
            C0GFD c0gfd = this.b;
            long j = this.c;
            Map map = this.d;
            if ((th instanceof UploadTaskException) && (uploadTaskException = (UploadTaskException) th) != null) {
                errorCode = uploadTaskException.getErrorCode();
            } else {
                errorCode = -1;
            }
            map.put("error_code", Integer.valueOf(errorCode));
            aigcTaskServiceImpl.getClass();
            AigcTaskServiceImpl.LJIIIZ(job, th, c0gf6, c0gfd, j);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0GGO(CoroutineExceptionHandler.Key key, AigcTaskServiceImpl aigcTaskServiceImpl, C0GFD c0gfd, long j, Map map) {
        super(key);
        this.a = aigcTaskServiceImpl;
        this.b = c0gfd;
        this.c = j;
        this.d = map;
    }
}
