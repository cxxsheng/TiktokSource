package X;

import android.content.Context;
import android.view.View;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0O1C, reason: invalid class name */
/* loaded from: classes7.dex */
public final class C0O1C<V extends View> implements InterfaceC616950O1q<V> {
    public final Function1<Context, V> LIZ;

    /* JADX WARN: Multi-variable type inference failed */
    public C0O1C(Function1<? super Context, ? extends V> maker) {
        Intrinsics.checkNotNullParameter(maker, "maker");
        this.LIZ = maker;
    }

    @Override // X.InterfaceC616950O1q
    /* renamed from: LIZIZ, reason: merged with bridge method [inline-methods] */
    public final V LIZ(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        long jCurrentTimeMillis = System.currentTimeMillis();
        V vInvoke = this.LIZ.invoke(context);
        boolean z = C0O03.LIZ;
        if (!C0O03.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("make view by ");
            sb.append(this.LIZ);
            sb.append(", cost ");
            sb.append(System.currentTimeMillis() - jCurrentTimeMillis);
            StringBuilderCache.release(sb);
        }
        return vInvoke;
    }
}
