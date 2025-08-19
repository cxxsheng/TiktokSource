package X;

import android.animation.ValueAnimator;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.dux.tools.ViewExtensionsKt;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.closefriends.moment3.container.floor.MomentPageFloorFloorType;
import com.ss.android.ugc.aweme.closefriends.moment3.page.view.SyncRecyclerView;
import com.ss.android.ugc.aweme.feed.model.VideoItemParams;
import kotlin.jvm.internal.ALambdaS913S0100000_29;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0mX3, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1404060mX3 extends AbstractC1403370mVw {
    public SyncRecyclerView e;
    public InterfaceC1404090mX6<VideoItemParams> f;
    public ValueAnimator g;

    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onDestroyView() {
        InterfaceC1404090mX6<VideoItemParams> interfaceC1404090mX6 = this.f;
        if (interfaceC1404090mX6 != null) {
            interfaceC1404090mX6.reset();
        }
    }

    public final void LLII() {
        if (LJIILIIL().d41().getValue() == MomentPageFloorFloorType.FEED) {
            SyncRecyclerView syncRecyclerView = this.e;
            if (syncRecyclerView != null) {
                ViewExtensionsKt.LJIIIIZZ(syncRecyclerView);
                return;
            }
            return;
        }
        SyncRecyclerView syncRecyclerView2 = this.e;
        if (syncRecyclerView2 == null) {
            return;
        }
        ViewExtensionsKt.makeGone(syncRecyclerView2);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LLIFFJFJJ() {
        int iIntValue;
        float fMin;
        Float f;
        Integer num = (Integer) LJIILIIL().P30().getValue();
        if (num != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 0;
        }
        Integer num2 = (Integer) LJIILIIL().N8().getValue();
        if (num2 != null) {
            int iIntValue2 = num2.intValue();
            float f2 = iIntValue;
            float f3 = C1403260mVl.j;
            float fFloatValue = 1.0f;
            if (f2 > f3) {
                fMin = Math.min(Math.max(iIntValue2 - (f2 * 1.0f), 0.0f), f3);
            } else {
                fMin = f3;
            }
            float f4 = 1.0f - (fMin / f3);
            ValueAnimator valueAnimator = this.g;
            Object animatedValue = null;
            if (valueAnimator != null) {
                animatedValue = valueAnimator.getAnimatedValue();
            }
            if ((animatedValue instanceof Float) && (f = (Float) animatedValue) != null) {
                fFloatValue = f.floatValue();
            }
            SyncRecyclerView syncRecyclerView = this.e;
            if (syncRecyclerView != null) {
                syncRecyclerView.setAlpha(f4 * fFloatValue);
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C1404060mX3(C1405340mZ7 mExtHelper) {
        super(mExtHelper);
        Intrinsics.checkNotNullParameter(mExtHelper, "mExtHelper");
    }

    @Override // X.AbstractC1403370mVw
    public final void LLI(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        LJIILIIL().P30().observe(lifecycleOwner, new C508260Jpl(new ALambdaS913S0100000_29(this, 259)));
        LJIILIIL().ds().observe(lifecycleOwner, new C508260Jpl(new ALambdaS913S0100000_29(this, 260)));
        LJIILIIL().d41().observe(lifecycleOwner, new C508260Jpl(new ALambdaS913S0100000_29(this, 266)));
        LJIILIIL().gE0().observe(lifecycleOwner, new C508260Jpl(new ALambdaS913S0100000_29(this, 267)));
        LJJLI().CX().LIZJ().observeForever(new C508260Jpl(new ALambdaS913S0100000_29(this, 261)), true);
        LJJLI().CX().LJ().observeForever(new C508260Jpl(new ALambdaS913S0100000_29(this, 262)));
        LJJLI().CX().LIZ().observeForever(new C508260Jpl(new ALambdaS913S0100000_29(this, 263)));
        LJJLI().CX().LIZIZ().observeForever(new C508260Jpl(new ALambdaS913S0100000_29(this, 264)));
        LJJLI().CX().LIZLLL().observeForever(new C508260Jpl(new ALambdaS913S0100000_29(this, 265)));
    }

    /* JADX WARN: Type inference failed for: r1v0, types: [X.0mX4] */
    @Override // X.AbstractC1403370mVw, X.AbstractC1970207gv, X.InterfaceC1403770mWa
    public final void onViewCreated(View view, Bundle bundle) {
        InterfaceC1404090mX6<VideoItemParams> controller;
        Intrinsics.checkNotNullParameter(view, "view");
        SyncRecyclerView syncRecyclerView = (SyncRecyclerView) GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(view, R.id.rh8);
        this.e = syncRecyclerView;
        if (syncRecyclerView != null) {
            controller = syncRecyclerView.getController();
        } else {
            controller = null;
        }
        this.f = controller;
        if (controller != null) {
            final InterfaceC1403230mVi interfaceC1403230mVi = this.c;
            controller.LIZJ(new InterfaceC1404160mXD<VideoItemParams>(interfaceC1403230mVi) { // from class: X.0mX4
                public final InterfaceC1403230mVi LIZ;

                {
                    Intrinsics.checkNotNullParameter(interfaceC1403230mVi, "unionContext");
                    this.LIZ = interfaceC1403230mVi;
                }

                @Override // X.InterfaceC1404160mXD
                public final C1401470mSs LIZ(SyncRecyclerView parentView, LayoutInflater inflater, Object obj) throws Throwable {
                    Intrinsics.checkNotNullParameter(parentView, "parentView");
                    Intrinsics.checkNotNullParameter(inflater, "inflater");
                    if (obj == null) {
                        return null;
                    }
                    InterfaceC1403230mVi interfaceC1403230mVi2 = this.LIZ;
                    View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(inflater, R.layout.__res_0x7f0d2625, parentView, false);
                    Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, "inflate(...)");
                    return new C1401470mSs(interfaceC1403230mVi2, viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate);
                }
            });
        }
        super.onViewCreated(view, bundle);
    }
}
