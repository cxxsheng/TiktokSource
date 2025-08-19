package X;

import androidx.lifecycle.LifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0d5d, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1041100d5d {
    public static final void LIZ(LifecycleOwner lifecycleOwner, InterfaceC829830WaA interfaceC829830WaA, String abilityName) {
        Intrinsics.checkNotNullParameter(abilityName, "abilityName");
        if (interfaceC829830WaA == null && C1044770dBY.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(abilityName);
            sb.append(" is null ");
            sb.append(lifecycleOwner);
            C1053000dOp.LJFF(StringBuilderCache.release(sb));
        }
    }
}
