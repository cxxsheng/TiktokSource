package X;

import com.bytedance.ies.popviewmanager.IPizzaPopViewRegistry;
import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.0UhO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C783350UhO {
    public static String LIZ(IPizzaPopViewRegistry iPizzaPopViewRegistry) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(iPizzaPopViewRegistry.getClass().getSimpleName());
        sb.append('_');
        sb.append(iPizzaPopViewRegistry.getComponentId());
        return StringBuilderCache.release(sb);
    }
}
