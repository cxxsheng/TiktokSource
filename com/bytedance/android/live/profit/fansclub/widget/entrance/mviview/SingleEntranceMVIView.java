package com.bytedance.android.live.profit.fansclub.widget.entrance.mviview;

import X.AbstractC21084817Wh;
import X.AbstractC21106817bz;
import X.AbstractC21106917c0;
import X.C17ZE;
import X.C17ZI;
import X.C21068617Qb;
import X.C21086317Ww;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC21107417c5;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.profit.fansclub.widget.entrance.data.EntranceDataSource;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import java.util.Collection;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class SingleEntranceMVIView extends AbstractC21106917c0<C17ZI, C17ZE, AbstractC21084817Wh> {
    public final ViewGroup LJIIJ;
    public final View LJIIJJI;
    public final ViewGroup LJIIL;
    public final ViewGroup LJIILIIL;
    public final ViewGroup LJIILJJIL;
    public final Collection<InterfaceC21107417c5<C17ZE, ?, ?>> LJIILL;

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final Collection<InterfaceC21107417c5<C17ZE, ?, ?>> LJIILL() {
        return this.LJIILL;
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<C17ZI> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(9);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final boolean LJIIZILJ(InterfaceC1479650oUy e, Function1<? super InterfaceC1479650oUy, Boolean> dispatchEffect) {
        Intrinsics.checkNotNullParameter(e, "e");
        Intrinsics.checkNotNullParameter(dispatchEffect, "dispatchEffect");
        if (this.LJIIJ.getVisibility() == 0) {
            return dispatchEffect.invoke(e).booleanValue();
        }
        return false;
    }

    public SingleEntranceMVIView(Context context, ViewGroup containerView, boolean z) throws Throwable {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIIJ = containerView;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate(LayoutInflater.from(context), R.layout.__res_0x7f0d41d3, containerView, true);
        this.LJIIJJI = viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yfa);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById, "findViewById(...)");
        ViewGroup viewGroup = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById;
        this.LJIIL = viewGroup;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yen);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2, "findViewById(...)");
        ViewGroup viewGroup2 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById2;
        this.LJIILIIL = viewGroup2;
        View viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3 = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_inflate, R.id.yf8);
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3, "findViewById(...)");
        ViewGroup viewGroup3 = (ViewGroup) viewCom_ss_android_ugc_aweme_lancet_ViewInflateLancet_findViewById3;
        this.LJIILJJIL = viewGroup3;
        this.LJIILL = CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC21106817bz[]{new SingleLiveFansClubMVIView(context, viewGroup, z), new SingleEcomFansClubMVIView(context, viewGroup2, z), new SingleVipMVIView(context, viewGroup3), new SingleCommonVipMVIView(context, viewGroup3)});
    }

    @Override // com.bytedance.android.anya.BaseMVIComposableView
    public final void LJIILLIIL(C21111217ch c21111217ch, MVIState mVIState, Function1 dispatchDiff) {
        C17ZE state = (C17ZE) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(dispatchDiff, "dispatchDiff");
        InterfaceC21118517ds<C17ZE, Boolean> show = state.getShow();
        Object objLIZ = c21111217ch.LIZJ.LIZ(show);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(show);
            if (((Boolean) objLIZ).booleanValue()) {
                this.LJIIJ.setVisibility(0);
            } else {
                this.LJIIJ.setVisibility(8);
            }
        }
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) state.LIZIZ.getValue(state, C17ZE.LJI[1]);
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd);
            if (((Boolean) objLIZ2).booleanValue()) {
                C21068617Qb.LIZ();
                EntranceDataSource entranceDataSourceLIZ = C21068617Qb.LIZ();
                if (entranceDataSourceLIZ != null && entranceDataSourceLIZ.LJJI()) {
                    C21086317Ww.LJIILIIL();
                } else {
                    EntranceDataSource entranceDataSourceLIZ2 = C21068617Qb.LIZ();
                    if (entranceDataSourceLIZ2 != null && entranceDataSourceLIZ2.LJIJI()) {
                        C21086317Ww.LJFF();
                    } else {
                        EntranceDataSource entranceDataSourceLIZ3 = C21068617Qb.LIZ();
                        if (entranceDataSourceLIZ3 != null && entranceDataSourceLIZ3.LJIJJ()) {
                            C21086317Ww.LJII();
                        } else {
                            C21086317Ww.LJIIJJI();
                        }
                    }
                }
            }
        }
        dispatchDiff.invoke(c21111217ch);
    }
}
