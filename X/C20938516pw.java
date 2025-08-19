package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16pw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes39.dex */
public final class C20938516pw extends AbstractC20938816pz {
    public final InterfaceC637280OsN LIZLLL;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("LayerRenderView(render=");
        sb.append(this.LIZIZ);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C20938516pw(InterfaceC637280OsN layer, boolean z) {
        super(layer, z);
        Intrinsics.checkNotNullParameter(layer, "layer");
        this.LIZLLL = layer;
    }
}
