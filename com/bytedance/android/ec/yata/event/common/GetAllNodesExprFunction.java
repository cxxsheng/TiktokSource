package com.bytedance.android.ec.yata.event.common;

import X.C0E6Y;
import X.C363380E6j;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.expr.IYataExprFunction;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.AFLambdaS359S0000000_7;

/* loaded from: classes53.dex */
public final class GetAllNodesExprFunction implements IYataExprFunction {
    public final IYaTaInstance LIZ;

    public GetAllNodesExprFunction(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.common.expr.IYataExprFunction
    public final Object execute(List<? extends Object> list) {
        List<C0E6Y> listLJIJI = this.LIZ.LJIJI(AFLambdaS359S0000000_7.get$arr$(36));
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIJI, 10));
        Iterator<C0E6Y> it = listLJIJI.iterator();
        while (it.hasNext()) {
            arrayList.add(C363380E6j.LIZ(it.next()));
        }
        return arrayList;
    }
}
