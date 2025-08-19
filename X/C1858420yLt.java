package X;

import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.IMError;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yLt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1858420yLt implements IRequestListener<Boolean> {
    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onFailure(IMError error) {
        Intrinsics.checkNotNullParameter(error, "error");
    }

    @Override // com.bytedance.im.core.client.callback.IRequestListener
    public final void onSuccess(Boolean bool) {
        if (Intrinsics.areEqual(bool, Boolean.TRUE)) {
            C1861990yRe c1861990yReLJFF = C1861990yRe.LJFF();
            c1861990yReLJFF.getClass();
            IMLog2.LJIIJ(IMModuleTag.UNREAD, "IMSessionUnreadManager_refresh", null);
            c1861990yReLJFF.LJIIIZ.LIZJ.sendEmptyMessage(1);
        }
    }
}
