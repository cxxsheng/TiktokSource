package X;

import com.bytedance.memoryx.StringBuilderCache;

/* renamed from: X.13cv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final /* synthetic */ class C20093413cv {
    public static String LIZ(InterfaceC20093313cu interfaceC20093313cu) {
        if (interfaceC20093313cu == null) {
            return "null";
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append(interfaceC20093313cu.getSourceId());
        sb.append("_");
        sb.append(interfaceC20093313cu.LIZIZ());
        return StringBuilderCache.release(sb);
    }
}
