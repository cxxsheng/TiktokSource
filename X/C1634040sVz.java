package X;

import com.bytedance.jedi.model.sync.ISyncReceipt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0sVz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class C1634040sVz implements ISyncReceipt {
    public final C1634030sVy<ISyncReceipt> a = new C1634030sVy<>(32);

    @Override // com.bytedance.jedi.model.sync.ISyncReceipt
    public final void release() {
        ISyncReceipt[] iSyncReceiptArr = this.a.LJ;
        Intrinsics.checkNotNullExpressionValue(iSyncReceiptArr, "hashSet.keys()");
        for (ISyncReceipt iSyncReceipt : iSyncReceiptArr) {
            if (iSyncReceipt instanceof ISyncReceipt) {
                iSyncReceipt.release();
                this.a.LIZIZ(iSyncReceipt);
            }
        }
    }
}
