package X;

import com.bytedance.ies.qcomponent.lifecycle.ChainLifecycleOwner;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0e0G, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1076210e0G {
    public static final ChainLifecycleOwner LIZ(ChainLifecycleOwner chainLifecycleOwner) {
        Intrinsics.checkNotNullParameter(chainLifecycleOwner, "<this>");
        return LIZJ(chainLifecycleOwner, ChainLifecycleOwner.Scope.ACTIVITY, "The owner does not have a ActivityOwner");
    }

    public static ChainLifecycleOwner LIZIZ(ChainLifecycleOwner chainLifecycleOwner) {
        Intrinsics.checkNotNullParameter(chainLifecycleOwner, "<this>");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The owner does not have a depth of ");
        sb.append(0);
        sb.append(" FragmentOwner");
        StringBuilderCache.release(sb);
        return LIZJ(chainLifecycleOwner, ChainLifecycleOwner.Scope.FRAGMENT, null);
    }

    public static final ChainLifecycleOwner LIZLLL(ChainLifecycleOwner chainLifecycleOwner) {
        Intrinsics.checkNotNullParameter(chainLifecycleOwner, "<this>");
        ChainLifecycleOwner chainLifecycleOwnerSR = chainLifecycleOwner;
        do {
            int i = C1076220e0H.LIZ[chainLifecycleOwnerSR.kL().ordinal()];
            if (i != 1 && i != 2) {
                chainLifecycleOwnerSR = chainLifecycleOwnerSR.SR();
            } else {
                return chainLifecycleOwnerSR;
            }
        } while (chainLifecycleOwnerSR != null);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("The owner does not have a scope of page ");
        sb.append(Reflection.getOrCreateKotlinClass(chainLifecycleOwner.getClass()).getSimpleName());
        throw new IllegalStateException(StringBuilderCache.release(sb));
    }

    public static final ChainLifecycleOwner LIZJ(ChainLifecycleOwner chainLifecycleOwner, ChainLifecycleOwner.Scope scope, String str) {
        for (ChainLifecycleOwner chainLifecycleOwnerSR = chainLifecycleOwner; chainLifecycleOwnerSR != null; chainLifecycleOwnerSR = chainLifecycleOwnerSR.SR()) {
            if (chainLifecycleOwnerSR.kL() == scope) {
                return chainLifecycleOwnerSR;
            }
        }
        if (str == null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("The owner does not have a scope of ");
            sb.append(scope);
            sb.append(' ');
            sb.append(Reflection.getOrCreateKotlinClass(chainLifecycleOwner.getClass()).getSimpleName());
            str = StringBuilderCache.release(sb);
        }
        throw new IllegalStateException(str);
    }
}
