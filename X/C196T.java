package X;

import android.content.res.Resources;
import android.graphics.Rect;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;
import com.GlobalProxyLancet;
import com.bytedance.ies.ugc.aweme.commercialize.splash.service.SplashAdServices;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.commercialize.utils.CommonAdDataBaseUtils;
import com.ss.android.ugc.aweme.feed.model.AwemeSplashInfo;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.196T, reason: invalid class name */
/* loaded from: classes40.dex */
public final class C196T extends AbstractC215261196a implements InterfaceC21376618eP {
    @Override // X.InterfaceC21376618eP
    public final void LJJIIJ() {
    }

    @Override // X.InterfaceC21376618eP
    public final Map LJIL() {
        return MapsKt__MapsKt.emptyMap();
    }

    @Override // X.AbstractC215261196a
    public final void LIZLLL() {
        LJI();
        SplashAdServices.getSplashServiceV2().LJIJ(this, 1);
    }

    @Override // X.AbstractC215261196a
    public final void LJFF() {
        SplashAdServices.getSplashServiceV2().LJIIZILJ(1);
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJLI() {
        if (C21376718eQ.LIZ(this) && this.e.getVisibility() == 0 && this.b.LJI) {
            return true;
        }
        return false;
    }

    @Override // X.AbstractC215261196a
    public final void LIZJ() {
        AwemeSplashInfo.NewStyleInfo newStyleInfo;
        C196U c196u = this.b;
        long j = c196u.LJFF;
        AwemeSplashInfo awemeSplashInfoLJIILLIIL = CommonAdDataBaseUtils.LJIILLIIL(this.d);
        if (awemeSplashInfoLJIILLIIL != null && !awemeSplashInfoLJIILLIIL.isShown() && ((newStyleInfo = awemeSplashInfoLJIILLIIL.getNewStyleInfo()) == null || !newStyleInfo.isEcommerceCircleStyle())) {
            j = 0;
        }
        c196u.LJFF = j;
    }

    @Override // X.AbstractC215261196a
    public final void LJII() throws Resources.NotFoundException {
        if (CommonAdDataBaseUtils.LJJZ(this.d)) {
            String string = this.a.getContext().getResources().getString(R.string.__res_0x7f118cfe);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            this.c.setText(string);
        } else {
            if (!CommonAdDataBaseUtils.LJJLJ(this.d)) {
                return;
            }
            this.c.setText(this.b.LIZIZ);
        }
    }

    @Override // X.InterfaceC21376618eP
    public final boolean LJIJJ() {
        ViewModelProvider viewModelProviderLIZ;
        C1673720tXz c1673720tXz;
        C1673830tYA<Boolean> c1673830tYA;
        Boolean value;
        Fragment fragment = this.a.getFragment();
        if (fragment == null || (viewModelProviderLIZ = C951690alQ.LIZ(fragment, null, true)) == null || (c1673720tXz = (C1673720tXz) viewModelProviderLIZ.get(C1673720tXz.class)) == null || (c1673830tYA = c1673720tXz.e) == null || (value = c1673830tYA.getValue()) == null) {
            return false;
        }
        return value.booleanValue();
    }

    @Override // X.InterfaceC21376618eP
    public final void LJJIII() {
        if ((CommonAdDataBaseUtils.LJJZZI(this.d) && CommonAdDataBaseUtils.LJLJJLL(this.d)) || SplashAdServices.getSplashAdService().LJIILL(this.d)) {
            this.a.LJIIIIZZ(2, null).postDelayed(new Runnable() { // from class: X.196s
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.c.LJIIJJI();
                }
            }, 430L);
        }
    }

    @Override // X.AbstractC215261196a
    public final void LJI() {
        if (CommonAdDataBaseUtils.LJJZ(this.d) && !CommonAdDataBaseUtils.LJJJJZI(this.d)) {
            this.c.LJIIIIZZ(1.0f, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ActivityLancet_getColor2(this.b.LIZIZ(), R.color.__res_0x7f061c3d), 0);
        }
        if (CommonAdDataBaseUtils.LJJLJ(this.d)) {
            this.c.LJIIIIZZ(1.0f, this.b.LIZJ, 0);
        }
        int iLJ = SplashAdServices.LIZIZ().LJ(this.b.LIZ());
        if (iLJ != -1) {
            this.c.LJIIIIZZ(1.0f, iLJ, 0);
        }
    }

    @Override // X.InterfaceC21376618eP
    public final Rect LJIJ(C2234208iP c2234208iP) {
        Rect rect = new Rect();
        this.e.getGlobalVisibleRect(rect);
        return rect;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C196T(C146D provider, C196U buttonData, InterfaceC215275196o nativeButtonComponentView) {
        super(provider, buttonData, nativeButtonComponentView);
        Intrinsics.checkNotNullParameter(provider, "provider");
        Intrinsics.checkNotNullParameter(buttonData, "buttonData");
        Intrinsics.checkNotNullParameter(nativeButtonComponentView, "nativeButtonComponentView");
    }
}
