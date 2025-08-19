package X;

import androidx.compose.foundation.layout.LayoutWeightElement;
import androidx.compose.foundation.layout.VerticalAlignElement;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0F5u, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C388710F5u {
    public static final C388710F5u LIZ = new C388710F5u();

    public final InterfaceC387190Ezy LIZ(InterfaceC387190Ezy interfaceC387190Ezy) {
        return interfaceC387190Ezy.LJIIIZ(new VerticalAlignElement());
    }

    public final InterfaceC387190Ezy LIZIZ(InterfaceC387190Ezy interfaceC387190Ezy, boolean z) {
        if (1.0f > 0.0d) {
            return interfaceC387190Ezy.LJIIIZ(new LayoutWeightElement(RangesKt___RangesKt.coerceAtMost(1.0f, Float.MAX_VALUE), z));
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("invalid weight ");
        sb.append(1.0f);
        sb.append("; must be greater than zero");
        String strRelease = StringBuilderCache.release(sb);
        strRelease.toString();
        throw new IllegalArgumentException(strRelease);
    }
}
