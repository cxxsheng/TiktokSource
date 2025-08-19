package X;

import Y.AObjectS332S0100000_43;
import Y.AObjectS502S0100000_22;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.tools.kcp.modelx.runtime.EmptyDataNode;
import com.bytedance.tools.kcp.modelx.runtime.FlexDataNode;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.17yi, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C21247717yi<T> implements InterfaceC21248117ym<T>, InterfaceC21248017yl {
    public final Class<T> a;
    public final C21247617yh b;
    public final List<C21247917yk> c;
    public final boolean d;
    public final Function1<FlexDataNode, T> e;
    public final Lazy f;

    @Override // X.InterfaceC21248117ym
    public final Class<T> LIZ() {
        return this.a;
    }

    @Override // X.InterfaceC21248017yl
    public final List<C21247917yk> getAllFields() {
        return this.c;
    }

    @Override // X.InterfaceC21248017yl
    public final C21247617yh getType() {
        return this.b;
    }

    @Override // X.InterfaceC21248117ym
    public final T LIZJ() {
        return LIZLLL(EmptyDataNode.INSTANCE);
    }

    @Override // X.InterfaceC21248017yl
    public final Map<Integer, C21247917yk> LIZIZ() {
        return (Map) this.f.getValue();
    }

    public final int hashCode() {
        return (this.a.hashCode() * 31) + this.b.hashCode();
    }

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("PlainModelMeta(type=");
        sb.append(this.b);
        sb.append(", jvmClass=");
        sb.append(this.a);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    @Override // X.InterfaceC21248117ym
    public final T LIZLLL(FlexDataNode dataNode) {
        Intrinsics.checkNotNullParameter(dataNode, "dataNode");
        return this.e.invoke(dataNode);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C21247717yi)) {
            return false;
        }
        C21247717yi c21247717yi = (C21247717yi) obj;
        if (Intrinsics.areEqual(this.a, c21247717yi.a) && Intrinsics.areEqual(this.b, c21247717yi.b)) {
            return true;
        }
        return false;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21247717yi(Class<T> jvmClass, C21247617yh type) {
        this(jvmClass, type, CollectionsKt__CollectionsKt.emptyList(), true, new AObjectS332S0100000_43(jvmClass, 64));
        Intrinsics.checkNotNullParameter(jvmClass, "jvmClass");
        Intrinsics.checkNotNullParameter(type, "type");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C21247717yi(Class<T> jvmClass, C21247617yh type, List<C21247917yk> declaredFields, Function1<? super FlexDataNode, ? extends T> creator) {
        this(jvmClass, type, declaredFields, false, creator);
        Intrinsics.checkNotNullParameter(jvmClass, "jvmClass");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(declaredFields, "declaredFields");
        Intrinsics.checkNotNullParameter(creator, "creator");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C21247717yi(Class<T> cls, C21247617yh c21247617yh, List<C21247917yk> list, boolean z, Function1<? super FlexDataNode, ? extends T> function1) {
        this.a = cls;
        this.b = c21247617yh;
        this.c = list;
        this.d = z;
        this.e = function1;
        this.f = LazyKt__LazyJVMKt.lazy(new AObjectS502S0100000_22(this, 3));
    }
}
