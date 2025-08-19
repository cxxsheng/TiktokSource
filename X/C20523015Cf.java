package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.15Cf, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes38.dex */
public final class C20523015Cf {
    public static String LIZ(InterfaceC20523115Cg interfaceC20523115Cg) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC20523115Cg.LLIZ());
        sb.append('.');
        sb.append(interfaceC20523115Cg.getComponentName());
        sb.append('.');
        sb.append(interfaceC20523115Cg.hashCode());
        return StringBuilderCache.release(sb);
    }
}
