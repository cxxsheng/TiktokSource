package X;

import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0bLU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C974050bLU implements ReadOnlyProperty<Object, Object> {
    public static final /* synthetic */ KProperty<Object>[] d;
    public final C974070bLW a;
    public Object b;
    public final /* synthetic */ Object c;

    static {
        PropertyReference1Impl propertyReference1Impl = new PropertyReference1Impl(C974050bLU.class, "value", "getValue()Ljava/lang/Object;", 0);
        Reflection.property1(propertyReference1Impl);
        d = new KProperty[]{propertyReference1Impl};
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        Object obj = this.b;
        if (obj != null) {
            return obj;
        }
        C974070bLW c974070bLW = this.a;
        KProperty<?>[] kPropertyArr = d;
        if (c974070bLW.getValue(this, kPropertyArr[0]) != this.c) {
            this.b = this.a.getValue(this, kPropertyArr[0]);
            return this.a.getValue(this, kPropertyArr[0]);
        }
        return null;
    }

    public C974050bLU(String configKey, Object defaultConfig, C974080bLX c974080bLX, Function0 isEnable, Function2 function2) {
        this.c = defaultConfig;
        Intrinsics.checkNotNullParameter(configKey, "configKey");
        Intrinsics.checkNotNullParameter(defaultConfig, "defaultConfig");
        Intrinsics.checkNotNullParameter(isEnable, "isEnable");
        this.a = new C974070bLW(configKey, defaultConfig, c974080bLX, isEnable, function2);
    }
}
