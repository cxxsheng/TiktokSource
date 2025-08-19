package X;

import android.app.Activity;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.shopping.buynow.container.BuyNowFragment;
import com.bytedance.android.shopping.buynow.viewmodel.BuyNowViewModel;
import com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataPageCallbackImpl;
import com.bytedance.android.shopping.buynow.yata.abilities.BuyNowYataToastImpl;
import com.bytedance.android.shopping.yata.ability.YataNetworkAbility;
import com.ss.ttm.player.MediaPlayer;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DlN, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C352660DlN extends AbstractC352270Dkk {
    public final Activity LIZ;
    public final BuyNowFragment LIZIZ;
    public final BuyNowViewModel LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;
    public final Lazy LJI;
    public final Lazy LJII;
    public final Lazy LJIIIIZZ;
    public final Lazy LJIIIZ;
    public final Lazy LJIIJ;
    public final Lazy LJIIJJI;

    @Override // X.InterfaceC363200E5r
    public final Context getContext() {
        return this.LIZ;
    }

    @Override // X.InterfaceC363200E5r
    public final AnonymousClass0563 LIZ() {
        return (C990080blL) this.LJIIJJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363520E6x LIZIZ() {
        return (BuyNowYataPageCallbackImpl) this.LJ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363160E5n LIZJ() {
        return (YataNetworkAbility) this.LJI.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC357660DtR LIZLLL() {
        return (C352780DlZ) this.LJFF.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC359680Dwh LJFF() {
        return (C352420Dkz) this.LJII.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363440E6p LJI() {
        return (C352300Dkn) this.LJIIIIZZ.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final C0E61 getErrorHandler() {
        return (C352790Dla) this.LIZLLL.getValue();
    }

    @Override // X.InterfaceC363200E5r
    public final InterfaceC363180E5p LJ() {
        if (this.LIZJ.a.LIZIZ()) {
            return (C352680DlP) this.LJIIJ.getValue();
        }
        return (BuyNowYataToastImpl) this.LJIIIZ.getValue();
    }

    public C352660DlN(FragmentActivity activity, BuyNowFragment fragment, BuyNowViewModel viewModel) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        this.LIZ = activity;
        this.LIZIZ = fragment;
        this.LIZJ = viewModel;
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, MediaPlayer.MEDIA_PLAYER_OPTION_ENABLE_EXPIRED_LICENSE));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 515));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 518));
        this.LJI = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(344));
        this.LJII = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 512));
        this.LJIIIIZZ = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, 517));
        this.LJIIIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(345));
        this.LJIIJ = LazyKt__LazyJVMKt.lazy(AFLambdaS303S0000000_7.get$arr$(346));
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS838S0100000_7(this, MediaPlayer.MEDIA_PLAYER_OPTION_MODULE_ID));
    }
}
