package X;

import com.bytedance.platform.aio.context.AioCallContext;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.17Zq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final /* synthetic */ class C21093517Zq implements ReadOnlyProperty {
    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty property) {
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(property, "property");
        return new AioCallContext.Key(property.getName());
    }
}
