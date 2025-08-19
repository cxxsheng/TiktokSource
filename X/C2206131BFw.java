package X;

import Y.AObjectS96S0200000_46;
import Y.ARunnableS45S1200000_46;
import android.content.Context;
import android.view.View;
import androidx.core.app.ComponentActivity;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.scwang.smartrefresh.layout.SmartRefreshLayout;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BFw, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2206131BFw extends AbstractC2206101BFt {
    public final SmartRefreshLayout LJFF;
    public final InterfaceC1163310gGk LJI;

    @Override // X.AbstractC2206101BFt
    public final void LIZJ(ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
    }

    @Override // X.AbstractC2206101BFt
    public final void LJ() {
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C2206131BFw(SmartRefreshLayout middlePageC2CardView) {
        super(middlePageC2CardView);
        Intrinsics.checkNotNullParameter(middlePageC2CardView, "middlePageC2CardView");
        this.LJFF = middlePageC2CardView;
        C788130Up6 c788130Up6 = C788130Up6.LIZ;
        Context context = middlePageC2CardView.getContext();
        Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        c788130Up6.getClass();
        this.LJI = (InterfaceC1163310gGk) C788130Up6.LJFF(InterfaceC1163310gGk.class, (ComponentActivity) context);
    }

    @Override // X.AbstractC2206101BFt
    public final void LIZLLL(ARunnableS45S1200000_46 callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!LJI(LIZIZ())) {
            callback.run();
        } else {
            LIZ().LJI();
            LIZ().LJII();
        }
        InterfaceC1163310gGk interfaceC1163310gGk = this.LJI;
        if (interfaceC1163310gGk != null) {
            Context context = this.LJFF.getContext();
            Intrinsics.checkNotNull(context, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
            interfaceC1163310gGk.N41((ComponentActivity) context, new AObjectS96S0200000_46(this, callback, 9));
        }
    }

    public final boolean LJI(View view) {
        int iIJ0;
        InterfaceC1163310gGk interfaceC1163310gGk = this.LJI;
        if (interfaceC1163310gGk == null || !interfaceC1163310gGk.isKeyboardShowing()) {
            return false;
        }
        InterfaceC1163310gGk interfaceC1163310gGk2 = this.LJI;
        if (interfaceC1163310gGk2 != null) {
            iIJ0 = interfaceC1163310gGk2.iJ0();
        } else {
            iIJ0 = 0;
        }
        int[] iArr = new int[2];
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(view, iArr);
        int i = iArr[1];
        StringBuilder sb = StringBuilderCache.get();
        sb.append("keyboardHeight: ");
        sb.append(iIJ0);
        sb.append(", cardHeight: ");
        sb.append(i);
        C1230240i0h.LJ(StringBuilderCache.release(sb));
        if (i <= iIJ0) {
            return false;
        }
        return true;
    }
}
