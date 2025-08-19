package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0vnd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760300vnd<T, V> implements ReadOnlyProperty {
    public final /* synthetic */ String a;
    public final /* synthetic */ Function0<T> b;

    /* JADX WARN: Multi-variable type inference failed */
    public C1760300vnd(String str, Function0<? extends T> function0) {
        this.a = str;
        this.b = function0;
    }

    @Override // kotlin.properties.ReadOnlyProperty
    public final T getValue(Object obj, KProperty<?> property) {
        String string;
        Intrinsics.checkNotNullParameter(obj, "<unused var>");
        Intrinsics.checkNotNullParameter(property, "property");
        InterfaceC699930RQu interfaceC699930RQuLJFF = CukaieManifest.LJFF();
        StringBuilder sb = StringBuilderCache.get();
        sb.append(this.a);
        sb.append(" : ");
        sb.append(property.getName());
        sb.append(" = ");
        T tInvoke = this.b.invoke();
        if (tInvoke != null) {
            string = tInvoke.toString();
        } else {
            string = null;
        }
        sb.append(string);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return this.b.invoke();
    }
}
