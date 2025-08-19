package X;

import com.tt.miniapp.storage.kv.AbsKVStorage;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BtL, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes43.dex */
public final class C2223361BtL extends AbsKVStorage implements InterfaceC2223401BtP {
    public final String LIZ;

    @Override // X.InterfaceC2223401BtP
    public final String LIZ() {
        return this.LIZ;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2223361BtL(String bookId) {
        super(bookId, "tma_novel_sdk_storage", 2147483647L, 2147483647L);
        Intrinsics.checkNotNullParameter(bookId, "bookId");
        this.LIZ = bookId;
    }
}
