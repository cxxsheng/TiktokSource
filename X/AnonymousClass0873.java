package X;

import com.bytedance.ies.dmt.ui.toast.DmtToast;
import com.ss.android.ugc.aweme.base.api.BaseResponse;
import com.ss.android.ugc.aweme.teen.base.utils.UiExtKt;
import io.reactivex.functions.Consumer;

/* renamed from: X.0873, reason: invalid class name */
/* loaded from: classes45.dex */
public final class AnonymousClass0873<T> implements Consumer {
    public final /* synthetic */ String a;

    public AnonymousClass0873(String str) {
        this.a = str;
    }

    @Override // io.reactivex.functions.Consumer
    public final void accept(Object obj) {
        BaseResponse baseResponse = (BaseResponse) obj;
        if (baseResponse.status_code == 0) {
            String str = this.a;
            if (str != null) {
                DmtToast.makeNeutralToast(UiExtKt.LJI(), str).show();
                return;
            }
            return;
        }
        DmtToast.makeNeutralToast(UiExtKt.LJI(), baseResponse.status_msg).show();
    }
}
