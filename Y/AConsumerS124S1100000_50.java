package Y;

import X.C2314051FbE;
import X.C2314061FbF;
import X.C2323661Fqj;
import X.C2323751Fqs;
import android.graphics.Typeface;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.functions.Consumer;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes47.dex */
public class AConsumerS124S1100000_50 implements Consumer {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        switch (this.$t) {
            case 0:
                accept$0(this, obj);
                break;
            case 1:
                accept$1(this, obj);
                break;
        }
    }

    public static final void accept$0(AConsumerS124S1100000_50 aConsumerS124S1100000_50, Object obj) {
        Long l = (Long) obj;
        C2323661Fqj c2323661Fqj = C2323661Fqj.LIZLLL;
        Intrinsics.checkNotNull(l);
        c2323661Fqj.LJIIIIZZ(l.longValue(), ((C2323751Fqs) aConsumerS124S1100000_50.l1).LIZ, aConsumerS124S1100000_50.s0);
    }

    public static final void accept$1(AConsumerS124S1100000_50 aConsumerS124S1100000_50, Object obj) {
        C2314051FbE c2314051FbE = (C2314051FbE) aConsumerS124S1100000_50.l1;
        String str = aConsumerS124S1100000_50.s0;
        c2314051FbE.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("font download succeed: ");
        sb.append(str);
        ALogger.d("LiveFontManager", StringBuilderCache.release(sb));
        c2314051FbE.b.LIZ.onNext(new C2314061FbF(str, (Typeface) obj));
    }

    public AConsumerS124S1100000_50(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
