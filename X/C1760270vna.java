package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.tools.CukaieManifest;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;

/* renamed from: X.0vna, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes30.dex */
public final class C1760270vna implements ReadWriteProperty<Object, Object> {
    public final /* synthetic */ String a;
    public final /* synthetic */ C02S5<Object> b;

    public C1760270vna(C02S5 c02s5, String str) {
        this.a = str;
        this.b = c02s5;
    }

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
        sb.append(this.b.LIZ);
        interfaceC699930RQuLJFF.i(StringBuilderCache.release(sb));
        return this.b.LIZ;
    }

    /* JADX WARN: Multi-variable type inference failed */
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
        this.b.LIZ = obj;
    }
}
