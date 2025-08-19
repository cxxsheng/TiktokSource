package X;

import android.content.Context;
import android.widget.LinearLayout;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.core.abtest.ECSettingKeys;
import com.bytedance.android.ec.window.base.setting.WindowSettingKeys;
import com.bytedance.android.window.shop.home.viewmodel.ECWindowViewModel;
import java.util.Iterator;
import kotlin.jvm.internal.ALambdaS143S1200000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Npr, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C610240Npr implements InterfaceC607970NmC {
    public final Context a;
    public final LifecycleOwner b;
    public final ECWindowViewModel c;
    public C610220Npp d;

    @Override // X.InterfaceC607970NmC
    public final void LIZ() {
        C610220Npp c610220Npp = this.d;
        if (c610220Npp != null) {
            Iterator<InterfaceC610270Npu> it = c610220Npp.c.LIZLLL.values().iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            c610220Npp.d.release();
        }
        this.d = null;
    }

    @Override // X.InterfaceC607970NmC
    public final void LIZJ() {
        C610280Npv c610280Npv = new C610280Npv(ECSettingKeys.getWINDOW_USE_LYNX_EVENT_CARD(), WindowSettingKeys.getEC_COMMERCE_WINDOW_LYNX_EVENT_CARD_URL());
        if (!c610280Npv.LIZ) {
            return;
        }
        String str = c610280Npv.LIZIZ;
        Context context = this.a;
        C610220Npp c610220Npp = this.d;
        if (c610220Npp != null) {
            Iterator<InterfaceC610270Npu> it = c610220Npp.c.LIZLLL.values().iterator();
            while (it.hasNext()) {
                it.next().release();
            }
            c610220Npp.d.release();
        }
        C610220Npp c610220Npp2 = new C610220Npp(context, new LinearLayout(context), this.c);
        this.d = c610220Npp2;
        this.c.nl1(new ALambdaS143S1200000_14(c610220Npp2, str, this, 21));
    }

    public C610240Npr(Context context, LifecycleOwner lifecycleOwner, ECWindowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.a = context;
        this.b = lifecycleOwner;
        this.c = viewModel;
    }
}
