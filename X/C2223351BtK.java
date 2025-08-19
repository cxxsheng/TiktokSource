package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.tt.miniapp.storage.kv.AbsKVStorage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BtK, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223351BtK extends AbsKVStorage implements InterfaceC2223401BtP {
    public final String LIZ;

    @Override // X.InterfaceC2223401BtP
    public final String LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2223351BtK(String bookId, String appId) {
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        Intrinsics.checkNotNullParameter(appId, "appId");
        StringBuilder sb = StringBuilderCache.get();
        sb.append(appId);
        sb.append('_');
        sb.append(bookId);
        super(StringBuilderCache.release(sb), "tma_novel_user_storage", 2147483647L, 2147483647L);
        this.LIZ = bookId;
    }
}
