package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0vnb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760280vnb implements ReadWriteProperty<Object, Object> {
    public final /* synthetic */ String a;
    public final /* synthetic */ Function0<Object> b;
    public final /* synthetic */ Function1<Object, Unit> c;

    @Override // kotlin.properties.ReadWriteProperty, kotlin.properties.ReadOnlyProperty
    public final Object getValue(Object thisRef, KProperty<?> property) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" : getValue, ");
        sb.append(property.getName());
        sb.append('=');
        sb.append(this.b.invoke());
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return this.b.invoke();
    }

    public C1760280vnb(Function1 function1, String str, Function0 function0) {
        this.a = str;
        this.b = function0;
        this.c = function1;
    }

    @Override // kotlin.properties.ReadWriteProperty
    public final void setValue(Object thisRef, KProperty<?> property, Object obj) {
        Intrinsics.checkNotNullParameter(thisRef, "thisRef");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" : setValue, ");
        sb.append(property.getName());
        sb.append('=');
        sb.append(obj);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        this.c.invoke(obj);
    }
}
