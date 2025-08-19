package X;

import com.bytedance.memoryx.StringBuilderCache;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0FEn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes54.dex */
public final class C390980FEn implements C0FSH {
    public final String LIZ;
    public final String LIZIZ;

    @Override // X.C0FSH
    public final String getId() {
        return this.LIZIZ;
    }

    public C390980FEn(String conversationId) {
        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
        this.LIZ = conversationId;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("AIUseGuideData_");
        sb.append(conversationId);
        this.LIZIZ = StringBuilderCache.release(sb);
    }
}
