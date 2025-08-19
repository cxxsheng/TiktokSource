package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.listener.DeleteParams;
import com.ss.android.ugc.aweme.framework.analysis.CrashlyticsWrapper;
import java.util.ArrayList;

/* renamed from: X.083V, reason: invalid class name */
/* loaded from: classes45.dex */
public final class C083V extends C083W {
    public DeleteParams LIZIZ;
    public ArrayList<C1967707gW> LIZLLL;
    public final String LIZ = "DeleteResult";
    public int LIZJ = -1;

    public final void LIZ(int i) {
        this.LIZJ = i;
        String str = this.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("statusCode = ");
        sb.append(i);
        CrashlyticsWrapper.log(6, str, StringBuilderCache.release(sb));
    }
}
