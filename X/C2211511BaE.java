package X;

import com.byted.cast.common.api.IResultListener;
import com.byted.cast.common.source.ServiceInfo;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.cast.command.bean.api.BaseCmd;

/* renamed from: X.1BaE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2211511BaE {
    public final BaseCmd LIZ;
    public final IResultListener LIZIZ;
    public ServiceInfo LIZJ;
    public volatile int LIZLLL;
    public volatile boolean LJ;

    public C2211511BaE() {
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("RetryObject{request=");
        sb.append(this.LIZ);
        sb.append(", resultListener=");
        sb.append(this.LIZIZ);
        sb.append(", clientId='");
        sb.append((String) null);
        sb.append('\'');
        sb.append(", retryCount=");
        sb.append(this.LIZLLL);
        sb.append(", hasReceivedAck=");
        sb.append(this.LJ);
        sb.append('}');
        return StringBuilderCache.release(sb);
    }

    public C2211511BaE(BaseCmd baseCmd, IResultListener iResultListener) {
        this.LIZ = baseCmd;
        this.LIZIZ = iResultListener;
    }
}
