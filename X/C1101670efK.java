package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lvideo.videotask.common.LVTVideoTaskDelegate;

/* renamed from: X.0efK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C1101670efK {
    public static final C1101670efK LIZIZ = new C1101670efK();
    public static LVTVideoTaskDelegate LIZJ;
    public final /* synthetic */ C832380WeH LIZ = C832370WeG.LIZ("task_holder");

    public final LVTVideoTaskDelegate LIZ() {
        this.LIZ.LIZ.log("get delegate", null);
        LVTVideoTaskDelegate lVTVideoTaskDelegate = LIZJ;
        if (lVTVideoTaskDelegate == null) {
            LVTVideoTaskDelegate lVTVideoTaskDelegate2 = new LVTVideoTaskDelegate();
            C832390WeI c832390WeI = LIZIZ.LIZ.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("delegate newInstance ");
            sb.append(lVTVideoTaskDelegate2);
            c832390WeI.log(StringBuilderCache.release(sb), null);
            LIZJ = lVTVideoTaskDelegate2;
            lVTVideoTaskDelegate2.LIZIZ();
            return lVTVideoTaskDelegate2;
        }
        return lVTVideoTaskDelegate;
    }
}
