package X;

import Y.AObjectS104S1100000_43;
import Y.AObjectS35S1300000_43;
import Y.AObjectS67S1200000_43;
import com.bytedance.tools.kcp.spongepreference.runtime.Preference;
import java.lang.reflect.Type;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KProperty;

/* renamed from: X.17W6, reason: invalid class name */
/* loaded from: classes39.dex */
public final class C17W6 implements InterfaceC21082017Vf, C07VH {
    public final C17RQ a;

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    public C17W6(C17RQ pluginPropertyService) {
        Intrinsics.checkNotNullParameter(pluginPropertyService, "pluginPropertyService");
        this.a = pluginPropertyService;
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.17W7] */
    @Override // X.InterfaceC21082017Vf
    public final C17W7 S0(String key, Object obj, Type type) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(type, "type");
        final AObjectS35S1300000_43 aObjectS35S1300000_43 = new AObjectS35S1300000_43(this, key, type, obj, 1);
        final AObjectS67S1200000_43 aObjectS67S1200000_43 = new AObjectS67S1200000_43(this, key, type, 4);
        final AObjectS104S1100000_43 aObjectS104S1100000_43 = new AObjectS104S1100000_43(this, key, 4);
        return new Preference<T>(aObjectS35S1300000_43, aObjectS67S1200000_43, aObjectS104S1100000_43) { // from class: X.17W7
            public final Function0<T> a;
            public final Function1<T, Unit> b;
            public final Function0<Unit> c;

            @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
            public final T getValue(Object obj2, KProperty<?> property) {
                Intrinsics.checkNotNullParameter(property, "property");
                return this.a.invoke();
            }

            @Override // kotlin.properties.ReadWriteProperty
            public final void setValue(Object obj2, KProperty<?> property, T t2) {
                Intrinsics.checkNotNullParameter(property, "property");
                this.b.invoke(t2);
            }

            {
                Intrinsics.checkNotNullParameter(aObjectS35S1300000_43, "getValue");
                Intrinsics.checkNotNullParameter(aObjectS67S1200000_43, "setValue");
                Intrinsics.checkNotNullParameter(aObjectS104S1100000_43, "_clearValue");
                this.a = aObjectS35S1300000_43;
                this.b = aObjectS67S1200000_43;
                this.c = aObjectS104S1100000_43;
            }
        };
    }
}
