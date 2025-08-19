package com.bytedance.android.ec.model.sku;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes53.dex */
public final class HalfPageFloatContainerManager {
    public static final HalfPageFloatContainerManager INSTANCE = new HalfPageFloatContainerManager();
    public static final List<IHalfPageFloatContainerListener> LIZ = new ArrayList();

    public final void removeContainerListener(IHalfPageFloatContainerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        List<IHalfPageFloatContainerListener> list = LIZ;
        ((ArrayList) list).remove(listener);
        IHalfPageFloatContainerListener iHalfPageFloatContainerListener = (IHalfPageFloatContainerListener) CollectionsKt___CollectionsKt.lastOrNull((List) list);
        if (iHalfPageFloatContainerListener != null) {
            iHalfPageFloatContainerListener.showResult(true);
        }
    }

    public final void requireToShow(IHalfPageFloatContainerListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        listener.showResult(true);
        Iterator<IHalfPageFloatContainerListener> it = LIZ.iterator();
        while (it.hasNext()) {
            it.next().showResult(false);
        }
        ((ArrayList) LIZ).add(listener);
    }
}
