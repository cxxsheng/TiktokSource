package X;

import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Mxz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C589800Mxz implements Cloneable {
    public Double a;
    public List<Float> b;
    public Integer c;

    /* renamed from: LIZ, reason: merged with bridge method [inline-methods] */
    public final C589800Mxz clone() {
        List<Float> list;
        Object objClone = super.clone();
        Intrinsics.checkNotNull(objClone, "null cannot be cast to non-null type com.bytedance.android.ec.hybrid.list.entity.ECHybridListItemStyleVO");
        C589800Mxz c589800Mxz = (C589800Mxz) objClone;
        List<Float> list2 = this.b;
        if (list2 != null) {
            list = CollectionsKt___CollectionsKt.toList(list2);
        } else {
            list = null;
        }
        c589800Mxz.b = list;
        return c589800Mxz;
    }
}
