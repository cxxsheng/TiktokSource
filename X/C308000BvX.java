package X;

import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.HashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0BvX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes52.dex */
public final class C308000BvX {
    public final HashMap<C0CAT, InterfaceC308020BvZ> LIZ = new HashMap<>();

    public final void LIZ(C0CAT c0cat, AbstractC307990BvW store, Object obj) {
        InterfaceC308020BvZ interfaceC308020BvZ;
        Intrinsics.checkNotNullParameter(store, "store");
        if (c0cat != null && (!this.LIZ.isEmpty()) && (interfaceC308020BvZ = this.LIZ.get(c0cat)) != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("do action has effect action:");
            sb.append(c0cat);
            ALogger.i("EffectCollect", StringBuilderCache.release(sb));
            interfaceC308020BvZ.LIZ(store, obj);
        }
    }
}
