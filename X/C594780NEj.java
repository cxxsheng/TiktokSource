package X;

import androidx.fragment.app.Fragment;
import com.bytedance.ies.abmock.ABManager;
import com.ss.android.ugc.aweme.ability.EzHomePage;
import com.ss.android.ugc.aweme.ability.IMFPageAbility;
import com.ss.android.ugc.aweme.commerce.sdk.mall.ShoppingMallEntranceFragment;
import com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.ECMallPitayaSignalCenter;
import com.ss.android.ugc.aweme.commerce.sdk.mall.pitaya.IMallActionRecordMessageHandler;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS311S0000000_14;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0NEj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C594780NEj implements C0NE9 {
    public final InterfaceC594940NEz LIZ;
    public boolean LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public final InterfaceC584220Moz LIZIZ() {
        Fragment fragmentHD = this.LIZ.hD();
        if (fragmentHD == null) {
            C594800NEl.LIZIZ("MallPinTopComponent getECMallPinTopAbility ecMallFragment is null.");
            return null;
        }
        InterfaceC584220Moz interfaceC584220Moz = (InterfaceC584220Moz) C615020NxZ.LIZIZ(InterfaceC584220Moz.class, fragmentHD);
        if (interfaceC584220Moz == null) {
            C594800NEl.LIZIZ("MallPinTopComponent getECMallPinTopAbility IECMallPinTopAbility is null.");
        }
        return interfaceC584220Moz;
    }

    @Override // X.C0NE9
    public final void onCreate() {
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            pinTopAbility.ys0((C1009490cGe) this.LIZLLL.getValue());
        }
    }

    @Override // X.C0NE9
    public final void onDestroy() {
        InterfaceC1009050cFw pinTopAbility = EzHomePage.getPinTopAbility();
        if (pinTopAbility != null) {
            pinTopAbility.bp((C1009490cGe) this.LIZLLL.getValue());
        }
        ECMallPitayaSignalCenter eCMallPitayaSignalCenter = ECMallPitayaSignalCenter.LIZ;
        ECMallPitayaSignalCenter.LIZJ((IMallActionRecordMessageHandler) this.LJ.getValue());
    }

    @Override // X.C0NE9
    public final void LIZ() {
        boolean z = false;
        if (ABManager.getInstance().getBooleanValue(true, "enable_mall_pin_top_complex_snackbar", 31744, false)) {
            z = true;
        }
        if (!z) {
            C594800NEl.LIZ("MallPinTopComponent onCreateView enable_mall_pin_top_complex_snackbar is not true.");
            return;
        }
        IMFPageAbility iMFPageAbility = EzHomePage.INSTANCE.getIMFPageAbility();
        if (iMFPageAbility == null) {
            C594800NEl.LIZIZ("MallPinTopComponent onCreateView IMFPageAbility is null.");
        } else if (Math.abs(iMFPageAbility.vU() - iMFPageAbility.cI0(37, -1)) == 1) {
            C594800NEl.LIZ("MallPinTopComponent onCreateView mall is top 2 tab.");
        } else {
            ECMallPitayaSignalCenter eCMallPitayaSignalCenter = ECMallPitayaSignalCenter.LIZ;
            ECMallPitayaSignalCenter.LIZ((IMallActionRecordMessageHandler) this.LJ.getValue());
        }
    }

    public C594780NEj(ShoppingMallEntranceFragment holder) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        this.LIZ = holder;
        this.LIZJ = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(554));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(AFLambdaS311S0000000_14.get$arr$(555));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 904));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS845S0100000_14(this, 903));
    }
}
