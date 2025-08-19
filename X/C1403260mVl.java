package X;

import Y.AObjectS166S0100000_29;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.MutableLiveData;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentFloorScrollViewV3;
import com.ss.android.ugc.aweme.profile.FunctoolsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mVl, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1403260mVl extends AbstractC1403370mVw {
    public static final float j = FunctoolsKt.LIZJ(100);
    public FrameLayout e;
    public MomentFloorScrollViewV3 f;
    public final AObjectS166S0100000_29 g;
    public final AObjectS166S0100000_29 h;
    public final AObjectS166S0100000_29 i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1403260mVl(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
        this.g = new AObjectS166S0100000_29(this, 85);
        this.h = new AObjectS166S0100000_29(this, 86);
        this.i = new AObjectS166S0100000_29(this, 84);
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJJLI().Ek0();
        MutableLiveData mutableLiveDataP30 = LJIILIIL().P30();
        mutableLiveDataP30.observe(lifecycleOwner, this.h);
        mutableLiveDataP30.observe(lifecycleOwner, this.g);
        mutableLiveDataP30.observe(lifecycleOwner, this.i);
    }

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.onViewCreated(view, bundle);
        this.e = (FrameLayout) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.n_o_res_0x7f0a5fb4);
        this.f = (MomentFloorScrollViewV3) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.zkp);
    }
}
