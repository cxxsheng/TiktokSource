package cn.ever.cloud.utils;

import java.util.Iterator;
import java.util.TreeSet;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes34.dex */
public final class CollectKt {
    public static final <T> TreeSet<T> collect(Iterator<? extends T> collect) {
        Intrinsics.checkNotNullParameter(collect, "$this$collect");
        TreeSet<T> treeSet = new TreeSet<>();
        while (collect.hasNext()) {
            treeSet.add(collect.next());
        }
        return treeSet;
    }
}
