package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlinx.serialization.SerializationException;

/* renamed from: X.0bFv, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C970600bFv {
    public static final void LIZ(int i) {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("An unknown field for index ");
        sb.append(i);
        throw new SerializationException(StringBuilderCache.release(sb));
    }
}
