package X;

import androidx.fragment.app.FragmentActivity;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.familiar.FamiliarVideoPublishUtil;
import com.ss.android.ugc.aweme.familiar.IFamiliarToolsServiceProxy;
import com.ss.android.ugc.aweme.widget.FamiliarBottomListDialog;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS316S0000000_18;
import kotlin.jvm.internal.ALambdaS491S0200000_18;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Th3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C757660Th3 extends AbstractC757650Th2<C749060TJt> {
    public static final String LIZJ;
    public static final String LIZLLL;
    public final FragmentActivity LIZ;
    public InterfaceC20723815wP LIZIZ;

    static {
        String string = C765500Tth.LIZIZ().getString(R.string.__res_0x7f110d17);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        LIZJ = string;
        String string2 = C765500Tth.LIZIZ().getString(R.string.__res_0x7f1107f8);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        LIZLLL = string2;
    }

    public C757660Th3(FragmentActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        this.LIZ = activity;
    }

    @Override // X.AbstractC757650Th2
    public final void LIZ(C749060TJt event) {
        Intrinsics.checkNotNullParameter(event, "event");
        InterfaceC20723815wP interfaceC20723815wP = this.LIZIZ;
        if (interfaceC20723815wP != null && interfaceC20723815wP.isShow()) {
            return;
        }
        FamiliarVideoPublishUtil.LIZJ.getClass();
        Object value = FamiliarVideoPublishUtil.LIZLLL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        FamiliarBottomListDialog familiarBottomListDialogLJIIIIZZ = ((IFamiliarToolsServiceProxy) value).LJIIIIZZ(this.LIZ, CollectionsKt__CollectionsKt.listOf((Object[]) new AnonymousClass0553[]{new AnonymousClass0553(LIZJ, null, 6), new AnonymousClass0553(LIZLLL, Integer.valueOf(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.LIZ, R.color.__res_0x7f060156)), 4)}), new ALambdaS491S0200000_18(event, this, 11), AFLambdaS316S0000000_18.get$arr$(114));
        this.LIZIZ = familiarBottomListDialogLJIIIIZZ;
        if (familiarBottomListDialogLJIIIIZZ == null) {
            return;
        }
        familiarBottomListDialogLJIIIIZZ.showSheet();
    }
}
