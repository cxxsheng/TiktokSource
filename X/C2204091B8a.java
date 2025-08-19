package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1B8a, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2204091B8a implements InterfaceC534800KrT {
    public final String LIZ;

    public final String toString() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("ScrollSwitchStateChangeEvent, currentPageName:");
        sb.append(this.LIZ);
        return StringBuilderCache.release(sb);
    }

    public C2204091B8a(String currentPageName) {
        Intrinsics.checkNotNullParameter(currentPageName, "currentPageName");
        this.LIZ = currentPageName;
    }
}
