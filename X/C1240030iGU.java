package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.feed.cache.loader.store.FeedContentFiller;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.AFLambdaS356S0000000_4;
import kotlin.jvm.internal.ALambdaS552S0200000_27;
import kotlin.jvm.internal.ALambdaS911S0100000_27;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iGU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1240030iGU implements InterfaceC1240140iGf<C1240050iGW> {
    public final List<InterfaceC1240020iGT> LIZ;
    public final int LIZIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C1240030iGU(List<? extends InterfaceC1240020iGT> depDistributors, int i) {
        Intrinsics.checkNotNullParameter(depDistributors, "depDistributors");
        this.LIZ = depDistributors;
        this.LIZIZ = i;
    }

    @Override // X.InterfaceC1240140iGf
    public final void LIZ(C1240130iGe<C1240050iGW> pipeline, C1240050iGW c1240050iGW) {
        C1240050iGW model = c1240050iGW;
        Intrinsics.checkNotNullParameter(pipeline, "pipeline");
        Intrinsics.checkNotNullParameter(model, "model");
        int iLLII = 0;
        for (InterfaceC1240020iGT interfaceC1240020iGT : this.LIZ) {
            if (!Intrinsics.areEqual(interfaceC1240020iGT.getProvider(), "sati_stand_by") && iLLII < this.LIZIZ) {
                iLLII += interfaceC1240020iGT.LLII() - interfaceC1240020iGT.LLIFFJFJJ();
            }
        }
        int i = this.LIZIZ - iLLII;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("maxAvailableCount: ");
        sb.append(this.LIZIZ);
        sb.append(' ');
        sb.append(i);
        StringBuilderCache.release(sb);
        if (i <= 0) {
            pipeline.LIZIZ(model);
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = this.LIZ.iterator();
        loop1: while (it.hasNext()) {
            Iterator<T> it2 = ((InterfaceC1240020iGT) it.next()).LLFZ(i - arrayList.size()).iterator();
            while (it2.hasNext()) {
                arrayList.add(it2.next());
                if (arrayList.size() == i) {
                    break loop1;
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("pending: ");
        sb2.append(CollectionsKt___CollectionsKt.joinToString$default(arrayList, null, null, null, 0, null, AFLambdaS356S0000000_4.get$arr$(284), 31, null));
        StringBuilderCache.release(sb2);
        FeedContentFiller.LIZ(arrayList, 0, this.LIZIZ, true, null, new ALambdaS911S0100000_27(this, 42), new ALambdaS552S0200000_27((C1240130iGe) pipeline, (C1240130iGe<C1240050iGW>) model, (C1240050iGW) 30));
    }
}
