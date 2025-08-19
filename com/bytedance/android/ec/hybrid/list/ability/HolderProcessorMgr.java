package com.bytedance.android.ec.hybrid.list.ability;

import com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemVO;
import com.bytedance.android.ec.hybrid.list.holder.BaseViewHolder;
import java.util.Iterator;
import java.util.LinkedHashSet;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class HolderProcessorMgr {
    public final LinkedHashSet<HolderProcessor> LIZ = new LinkedHashSet<>();

    public final void addProcessors(HolderProcessor... processors) {
        Intrinsics.checkNotNullParameter(processors, "processors");
        CollectionsKt__MutableCollectionsKt.addAll(this.LIZ, processors);
    }

    public final void removeProcessor(HolderProcessor processor) {
        Intrinsics.checkNotNullParameter(processor, "processor");
        this.LIZ.remove(processor);
    }

    public final void LIZ(BaseViewHolder holder, ECHybridListItemVO eCHybridListItemVO, int i) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        Iterator<HolderProcessor> it = this.LIZ.iterator();
        while (it.hasNext()) {
            it.next().process(holder, eCHybridListItemVO, i);
        }
    }
}
