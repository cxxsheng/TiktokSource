package Y;

import X.AnonymousClass1258;
import X.C126C;
import X.C1758030vjy;
import X.C197347123a;
import X.C197448126x;
import X.C19758012Bz;
import X.C826900WPd;
import androidx.lifecycle.Observer;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.gamecp.cloudgame_impl.helper.CloudGameDialogHelper;
import com.bytedance.gamecp.cloudgame_impl.hybrid.LynxLoadStatus;
import com.bytedance.gamecp.cloudgame_impl.providerv2.CGRuntimeProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.CGEnjoyPlayProvider;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.PlayCardShowEvent;
import com.bytedance.gamecp.cloudgame_impl.providerv2.launch.PlayCardShowStatus;
import com.ss.android.ugc.aweme.R;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* loaded from: classes35.dex */
public class AObserverS269S0100000_39 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
        }
    }

    public static final void onChanged$1(AObserverS269S0100000_39 aObserverS269S0100000_39, Object obj) {
        ((Function1) aObserverS269S0100000_39.l0).invoke(obj);
    }

    public AObserverS269S0100000_39(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$0(AObserverS269S0100000_39 aObserverS269S0100000_39, Object status) {
        LynxLoadStatus loadStatus;
        CGRuntimeProvider cGRuntimeProvider;
        AnonymousClass1258 anonymousClass1258LJJIJL;
        CloudGameDialogHelper cloudGameDialogHelper;
        Intrinsics.checkNotNullParameter(status, "status");
        if (status == PlayCardShowEvent.HIDE) {
            CGEnjoyPlayProvider cGEnjoyPlayProvider = (CGEnjoyPlayProvider) aObserverS269S0100000_39.l0;
            cGEnjoyPlayProvider.getClass();
            C197347123a.LIZLLL("CGEnjoyPlayProvider", "removeCardFromContainer");
            cGEnjoyPlayProvider.k = PlayCardShowStatus.HIDE;
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(cGEnjoyPlayProvider, 346));
            return;
        }
        C126C c126c = ((CGEnjoyPlayProvider) aObserverS269S0100000_39.l0).f;
        if (c126c == null || (loadStatus = c126c.getLoadStatus()) == null) {
            return;
        }
        int i = C197448126x.LIZ[loadStatus.ordinal()];
        if (i != 1) {
            if (i != 2) {
                return;
            }
            ((CGEnjoyPlayProvider) aObserverS269S0100000_39.l0).k = PlayCardShowStatus.HIDE;
            C19758012Bz c19758012Bz = ((CGEnjoyPlayProvider) aObserverS269S0100000_39.l0).a;
            if (c19758012Bz == null || (cGRuntimeProvider = (CGRuntimeProvider) c19758012Bz.LIZIZ(Reflection.getOrCreateKotlinClass(CGRuntimeProvider.class))) == null || (anonymousClass1258LJJIJL = cGRuntimeProvider.LJJIJL()) == null || (cloudGameDialogHelper = anonymousClass1258LJJIJL.LJ) == null) {
                return;
            }
            String strLJIIJ = C826900WPd.LJIIJ(R.string.__res_0x7f11349d);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ, "getString(...)");
            String strLJIIJ2 = C826900WPd.LJIIJ(R.string.__res_0x7f11349e);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ2, "getString(...)");
            String strLJIIJ3 = C826900WPd.LJIIJ(R.string.__res_0x7f11349b);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ3, "getString(...)");
            String strLJIIJ4 = C826900WPd.LJIIJ(R.string.__res_0x7f11349c);
            Intrinsics.checkNotNullExpressionValue(strLJIIJ4, "getString(...)");
            cloudGameDialogHelper.LJIILL(strLJIIJ, strLJIIJ2, strLJIIJ3, "enjoy_lynx_load_fail", new C1758030vjy(strLJIIJ4, new ALambdaS870S0100000_39(anonymousClass1258LJJIJL, 347)));
            return;
        }
        CGEnjoyPlayProvider cGEnjoyPlayProvider2 = (CGEnjoyPlayProvider) aObserverS269S0100000_39.l0;
        cGEnjoyPlayProvider2.getClass();
        C197347123a.LIZLLL("CGEnjoyPlayProvider", "addCardToContainer");
        cGEnjoyPlayProvider2.k = PlayCardShowStatus.SHOW;
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(cGEnjoyPlayProvider2, 343));
    }
}
