package X;

import com.ss.android.ugc.aweme.account.saas.impl.arch.di.DIContainer;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0VCy, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798250VCy<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ C0V2S a;

    public C798250VCy(C0V2S c0v2s) {
        this.a = c0v2s;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object obj, KProperty kProperty) {
        C0VD5 c0vd5;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(kProperty, "<unused var>");
        DIContainer dIContainerBH = this.a.BH();
        if (dIContainerBH != null) {
            c0vd5 = dIContainerBH.LIZLLL().get(C0VD1.class);
            if (!(c0vd5 instanceof C0VD1)) {
                c0vd5 = null;
            }
        } else {
            c0vd5 = null;
        }
        if (!(c0vd5 instanceof C0VD1)) {
            return null;
        }
        return c0vd5;
    }
}
