package X;

import com.bytedance.android.live.ktv.common.model.api.RateRange;
import com.bytedance.android.live.ktv.common.util.KtvSettingHelper;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0PTi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C649630PTi {
    public static final /* synthetic */ int LJ = 0;
    public int LIZIZ;
    public int LIZJ;
    public int LIZ = -1;
    public final ArrayList<InterfaceC649640PTj> LIZLLL = new ArrayList<>();

    public final void LIZ() {
        this.LIZIZ = 0;
        this.LIZJ = 0;
        this.LIZ = -1;
    }

    public final int LIZIZ(float f, int i, Map<String, RateRange> map) {
        if (i == this.LIZ) {
            return 0;
        }
        int iLIZ = C656280Phv.LIZ(f, map);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("score :");
        sb.append(f);
        sb.append(" curHitType : ");
        sb.append(iLIZ);
        sb.append(" lastHitType : ");
        sb.append(this.LIZIZ);
        sb.append(" sentenceIndex: ");
        sb.append(i);
        sb.append(" lastSentenceIndex: ");
        sb.append(this.LIZ);
        C661500PqL.LIZIZ("HitComboCalculator", StringBuilderCache.release(sb));
        if (iLIZ == 3 && iLIZ == this.LIZIZ) {
            this.LIZJ++;
        } else {
            this.LIZJ = 1;
        }
        this.LIZIZ = iLIZ;
        this.LIZ = i;
        if (KtvSettingHelper.LJIJJLI()) {
            KtvSettingHelper.LJIIIZ();
        } else {
            C668970Q5s.LJIL();
        }
        Iterator<InterfaceC649640PTj> it = this.LIZLLL.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            InterfaceC649640PTj next = it.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            next.LIZ();
        }
        return this.LIZJ;
    }
}
