package X;

import com.bytedance.android.ec.hybrid.list.ability.HolderProcessor;
import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import com.bytedance.android.ec.hybrid.list.holder.ECLynxCardHolder;
import com.bytedance.android.window.shop.holder.WindowHybridToolBarHolder;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.SetsKt__SetsJVMKt;
import kotlin.jvm.internal.ALambdaS634S0200000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NPl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C597660NPl {
    public boolean LIZ = true;
    public final ConcurrentHashMap<BaseViewHolder, C597640NPj> LIZIZ = new ConcurrentHashMap<>();
    public final List<Integer> LIZJ;
    public final Set<Class<WindowHybridToolBarHolder>> LIZLLL;
    public final C597670NPm LJ;
    public final C597650NPk LJFF;

    /* JADX WARN: Type inference failed for: r0v6, types: [X.0NPm] */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.0NPk] */
    public C597660NPl() {
        new LinkedHashMap();
        this.LIZJ = new ArrayList();
        this.LIZLLL = SetsKt__SetsJVMKt.setOf(WindowHybridToolBarHolder.class);
        this.LJ = new HolderProcessor() { // from class: X.0NPm
            @Override // com.bytedance.android.ec.hybrid.list.ability.HolderProcessor
            public final void process(BaseViewHolder holder, ECHybridListItemVO eCHybridListItemVO, int i) {
                Integer itemType;
                Intrinsics.checkNotNullParameter(holder, "holder");
                C597660NPl c597660NPl = this.LIZ;
                if (!CollectionsKt___CollectionsKt.contains(c597660NPl.LIZLLL, holder.getClass())) {
                    ConcurrentHashMap<BaseViewHolder, C597640NPj> concurrentHashMap = c597660NPl.LIZIZ;
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    boolean z = holder instanceof ECLynxCardHolder;
                    Integer numValueOf = Integer.valueOf(holder.getLayoutPosition());
                    if (eCHybridListItemVO != null) {
                        itemType = eCHybridListItemVO.getItemType();
                    } else {
                        itemType = null;
                    }
                    concurrentHashMap.put(holder, new C597640NPj(jCurrentTimeMillis, z, numValueOf, false, -1L, itemType));
                }
            }
        };
        this.LJFF = new HolderProcessor() { // from class: X.0NPk
            @Override // com.bytedance.android.ec.hybrid.list.ability.HolderProcessor
            public final void process(BaseViewHolder holder, ECHybridListItemVO eCHybridListItemVO, int i) {
                Intrinsics.checkNotNullParameter(holder, "holder");
                C597660NPl c597660NPl = this.LIZ;
                c597660NPl.getClass();
                if (holder instanceof C0NBV) {
                    C0NBV c0nbv = (C0NBV) holder;
                    ALambdaS634S0200000_14 aLambdaS634S0200000_14 = new ALambdaS634S0200000_14(c597660NPl, holder, 4);
                    c0nbv.getClass();
                    c0nbv.T = aLambdaS634S0200000_14;
                    return;
                }
                C597640NPj c597640NPj = c597660NPl.LIZIZ.get(holder);
                if (c597640NPj == null) {
                    return;
                }
                c597640NPj.LIZIZ = System.currentTimeMillis();
            }
        };
    }
}
