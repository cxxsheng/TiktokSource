package X;

import com.bytedance.ies.android.rifle.initializer.DefaultConfigProvider;
import com.bytedance.ies.android.rifle.initializer.RifleBuilder;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0igd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1256240igd implements ReadWriteProperty<Object, RifleBuilder> {
    public RifleBuilder a;
    public volatile boolean b;

    public final RifleBuilder LIZ() {
        if (!this.b && this.a == null) {
            synchronized (this) {
                if (!this.b && this.a == null) {
                    DefaultConfigProvider.LIZJ.getClass();
                    Lazy lazy = DefaultConfigProvider.LIZIZ;
                    KProperty[] kPropertyArr = DefaultConfigProvider.LIZ;
                    this.a = (RifleBuilder) lazy.getValue();
                    this.b = true;
                    RifleBuilder rifleBuilder = this.a;
                    if (rifleBuilder == null) {
                        Intrinsics.throwNpe();
                    }
                    return rifleBuilder;
                }
                RifleBuilder rifleBuilder2 = this.a;
                if (rifleBuilder2 == null) {
                    Intrinsics.throwNpe();
                }
                return rifleBuilder2;
            }
        }
        RifleBuilder rifleBuilder3 = this.a;
        if (rifleBuilder3 == null) {
            Intrinsics.throwNpe();
        }
        return rifleBuilder3;
    }

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final /* bridge */ /* synthetic */ Object getValue(Object obj, KProperty kProperty) {
        return LIZ();
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object obj, KProperty kProperty, RifleBuilder rifleBuilder) {
        RifleBuilder rifleBuilder2 = rifleBuilder;
        synchronized (this) {
            this.a = rifleBuilder2;
            this.b = true;
        }
    }
}
