package X;

import com.bytedance.keva.Keva;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS124S1000000_29;

/* renamed from: X.16LA, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16LA {
    public final Lazy LIZ;
    public long LIZIZ;
    public int LIZJ;
    public int LIZLLL;

    public final void LIZIZ() {
        this.LIZIZ = System.currentTimeMillis();
        ((Keva) this.LIZ.getValue()).storeLong("key_collect_button_count_time", this.LIZIZ);
        this.LIZJ = 0;
        ((Keva) this.LIZ.getValue()).storeInt("key_collect_button_show_count", this.LIZJ);
    }

    public C16LA() {
        Lazy lazy = LazyKt__LazyJVMKt.lazy(new ALambdaS124S1000000_29("sp_poi_collection_record", 5));
        this.LIZ = lazy;
        this.LIZIZ = -1L;
        this.LIZJ = -1;
        this.LIZLLL = 5;
        this.LIZIZ = ((Keva) lazy.getValue()).getLong("key_collect_button_count_time", System.currentTimeMillis());
        this.LIZJ = ((Keva) lazy.getValue()).getInt("key_collect_button_show_count", 0);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("frequency strategy load data[");
        sb.append(this.LIZJ);
        sb.append(", ");
        sb.append(this.LIZIZ);
        sb.append(']');
        ALog.d("RecommendFeedCollectActionPresenter", StringBuilderCache.release(sb));
        if (LIZ(this.LIZIZ, System.currentTimeMillis())) {
            LIZIZ();
        }
    }

    public static boolean LIZ(long j, long j2) {
        long j3 = 86400000;
        if ((j2 - (j2 % j3)) - (j - (j % j3)) >= 86400000) {
            return true;
        }
        return false;
    }
}
