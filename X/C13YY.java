package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13YY, reason: invalid class name */
/* loaded from: classes36.dex */
public final class C13YY extends C13YX<String> {
    public final String d;

    @Override // X.InterfaceC788800UqB
    public final String LJJJJZI() {
        StringBuilder sb = StringBuilderCache.get();
        sb.append("DecryptionKey(");
        sb.append(this.d);
        sb.append(')');
        return StringBuilderCache.release(sb);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C13YY(String decryptionKey) {
        super(decryptionKey, true);
        Intrinsics.checkNotNullParameter(decryptionKey, "decryptionKey");
        this.d = decryptionKey;
    }
}
