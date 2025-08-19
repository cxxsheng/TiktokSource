package X;

import androidx.lifecycle.ViewModelProvider;
import androidx.lifecycle.ViewModelStoreOwner;
import com.bytedance.android.livesdk.ktvimpl.base.skin.viewmodel.KtvDressViewModel;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Aax, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes51.dex */
public final class C269760Aax {
    @JvmStatic
    public static InterfaceC659110PmU LIZ(ViewModelStoreOwner viewModelStoreOwner) {
        Intrinsics.checkNotNullParameter(viewModelStoreOwner, "viewModelStoreOwner");
        return (InterfaceC659110PmU) new ViewModelProvider(viewModelStoreOwner).get(KtvDressViewModel.class);
    }
}
