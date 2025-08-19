package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.live.model.LiveVerifyChecklist;

/* renamed from: X.0mxq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1420670mxq {
    public static final C1420670mxq LJI = new C1420670mxq();
    public LiveVerifyChecklist LIZ;
    public String LIZIZ;
    public String LIZJ = "live_take";
    public String LIZLLL;
    public int LJ;
    public boolean LJFF;

    public final String LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live&&enter_from=");
        sb.append(this.LIZJ);
        sb.append("&live_type=");
        sb.append(this.LIZIZ);
        sb.append("&account_type=");
        sb.append(this.LIZLLL);
        return StringBuilderCache.release(sb);
    }
}
