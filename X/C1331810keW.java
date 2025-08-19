package X;

import bytekn.foundation.logger.Log;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.common.presenter.BaseListPresenter;

/* renamed from: X.0keW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes22.dex */
public final class C1331810keW extends BaseListPresenter<C1332300kfJ> {
    public boolean a;

    @Override // com.ss.android.ugc.aweme.common.presenter.BaseListPresenter, X.C2244551CmQ, X.InterfaceC410620Fwf
    public final void onSuccess() {
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onSuccess, stickerInfoRequestSuccess: ");
        sb.append(this.a);
        log.d("hykk", StringBuilderCache.release(sb));
        if (!this.a) {
            return;
        }
        super.onSuccess();
    }

    public final void LJJJJZI(boolean z) {
        this.a = z;
        if (z && !((AbstractC1023460cdB) this.mModel).isDataEmpty()) {
            onSuccess();
        }
        Log log = Log.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("setStickerInfoRequestSuccess: ");
        sb.append(z);
        sb.append(", isDataEmpty: ");
        sb.append(((AbstractC1023460cdB) this.mModel).isDataEmpty());
        log.d("hykk", StringBuilderCache.release(sb));
    }
}
