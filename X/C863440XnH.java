package X;

import com.ss.android.ugc.aweme.base.SearchCardParams;
import com.ss.android.ugc.aweme.base.card.SearchBasePresenter;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0XnH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes15.dex */
public class C863440XnH extends SearchBasePresenter {
    public void c0(C865830Xr8 config) {
        Intrinsics.checkNotNullParameter(config, "config");
    }

    @Override // com.ss.android.ugc.aweme.base.card.SearchBasePresenter
    public final void Y(SearchCardParams model) {
        C865830Xr8 c865830Xr8;
        Intrinsics.checkNotNullParameter(model, "model");
        if ((model instanceof InterfaceC863380XnB) && (c865830Xr8 = model.b) != null) {
            c0(c865830Xr8);
        }
    }
}
