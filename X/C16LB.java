package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS124S1000000_29;

/* renamed from: X.16LB, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16LB {
    public final Lazy LIZ;
    public int LIZIZ;
    public long LIZJ;
    public int LIZLLL;
    public int LJ;

    public C16LB() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS124S1000000_29("sp_poi_collection_record", 6));
        this.LIZ = lazy;
        this.LIZLLL = 10;
        this.LJ = 7;
        this.LIZIZ = ((Keva) lazy.getValue()).getInt("key_collect_no_op_count", 0);
        this.LIZJ = ((Keva) lazy.getValue()).getLong("key_collect_hide_expired_time", 0L);
    }

    public final boolean LIZ() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("shouldShow, expireTime:");
        sb.append(this.LIZJ);
        sb.append(", now:");
        sb.append(System.currentTimeMillis());
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        if (this.LIZJ < System.currentTimeMillis()) {
            return true;
        }
        return false;
    }
}
