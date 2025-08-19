package X;

import android.content.Context;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.shopping.api.IEShoppingService;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Dcn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C347340Dcn implements InterfaceC624990OWo {
    @Override // X.InterfaceC624990OWo
    public final void LIZ() {
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            iEShoppingService.agreeXiaoDianLaw();
        }
    }

    @Override // X.InterfaceC624990OWo
    public final void checkLawHint(Context context, long j, Function2<? super Boolean, ? super Boolean, Unit> callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        IEShoppingService iEShoppingService = (IEShoppingService) ECSdk.INSTANCE.getService(IEShoppingService.class);
        if (iEShoppingService != null) {
            iEShoppingService.checkLawHint(context, j, null, callback);
        }
    }
}
