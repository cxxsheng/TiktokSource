package Y;

import X.C1501060p3V;
import android.os.SystemClock;
import com.bytedance.android.annie.business.container.AnnieXLiveHybridComponent;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.business.chat.feature.aistream.SSERequestManager;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import io.reactivex.functions.Action;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.internal.Ref;

/* loaded from: classes26.dex */
public class AActionS115S1100000_31 implements Action {
    public final int $t;
    public Object l1;
    public String s0;

    @Override // io.reactivex.functions.Action
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
        }
    }

    public static final void run$0(AActionS115S1100000_31 aActionS115S1100000_31) {
        ((AnnieXLiveHybridComponent) aActionS115S1100000_31.l1).LIZLLL(aActionS115S1100000_31.s0);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static final void run$1(AActionS115S1100000_31 aActionS115S1100000_31) {
        long jLongValue;
        IMModuleTag iMModuleTag = IMModuleTag.PETAI;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("openRequest complete, uniqueId = ");
        sb.append(aActionS115S1100000_31.s0);
        sb.append(", cost = ");
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        Long l = ((C1501060p3V) ((Ref.ObjectRef) aActionS115S1100000_31.l1).element).LJ;
        if (l != null) {
            jLongValue = l.longValue();
        } else {
            jLongValue = 0;
        }
        sb.append(jElapsedRealtime - jLongValue);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        SSERequestManager sSERequestManager = SSERequestManager.LIZ;
        String str = aActionS115S1100000_31.s0;
        sSERequestManager.getClass();
        C1501060p3V c1501060p3V = (C1501060p3V) ((ConcurrentHashMap) SSERequestManager.LIZIZ.getValue()).remove(str);
        if (c1501060p3V != null) {
            c1501060p3V.LIZIZ.clear();
            c1501060p3V.LIZLLL = null;
            c1501060p3V.LIZJ = null;
        }
    }

    public AActionS115S1100000_31(Object obj, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.s0 = str;
    }
}
