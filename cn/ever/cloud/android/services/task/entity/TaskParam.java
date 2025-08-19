package cn.ever.cloud.android.services.task.entity;

import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes6.dex */
public final class TaskParam {
    public final HashMap<Class<?>, Object> inner = new HashMap<>();

    public final HashMap<Class<?>, Object> getInner() {
        return this.inner;
    }

    public final /* synthetic */ <T> T get() {
        HashMap<Class<?>, Object> inner = getInner();
        Intrinsics.reifiedOperationMarker(4, "T");
        T t2 = (T) inner.get(Object.class);
        if (t2 != null) {
            Intrinsics.reifiedOperationMarker(1, "T");
            return t2;
        }
        return null;
    }

    public final /* synthetic */ <T> void insert(T t2) {
        HashMap<Class<?>, Object> inner = getInner();
        Intrinsics.reifiedOperationMarker(4, "T");
        if (t2 != null) {
            inner.put(Object.class, t2);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type kotlin.Any");
    }
}
