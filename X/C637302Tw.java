package X;

import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.02Tw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes.dex */
public class C637302Tw<T> implements InterfaceC637002Tt<T> {
    public final /* synthetic */ InterfaceC637002Tt<T> LIZ;

    public C637302Tw() {
        throw null;
    }

    @Override // X.InterfaceC637002Tt
    public final T value() {
        return this.LIZ.value();
    }

    public C637302Tw(String key, Object obj) {
        Class<?> type = obj.getClass();
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = C1IQT.LIZIZ.buildItem(key, obj, type, false);
    }
}
