package com.bytedance.android.live.profit.fansclub.widget.entrance.mviview;

import X.C1621630sBy;
import X.C17YM;
import X.C17YN;
import X.C17Z7;
import X.C17ZE;
import X.C21089917Yg;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.InterfaceC1479650oUy;
import X.InterfaceC21117017dd;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.ImageLoader;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.profit.fansclub.widget.entrance.mvistate.EntranceAnimState;
import com.facebook.drawee.drawable.ScalingUtils;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;

/* loaded from: classes39.dex */
public final class SingleLiveFansClubMVIView extends FansClubMVIView<C17ZE, C17Z7> {
    @Override // com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.FansClubMVIView
    public final String LJIILLIIL() {
        return "/revenue/entrance/ttlive_user_single_live_fans_club_show_anim.webp";
    }

    @Override // com.bytedance.android.live.profit.fansclub.widget.entrance.mviview.FansClubMVIView
    public final boolean LJIIZILJ() {
        return true;
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<C17ZE> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(10);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final boolean LIZLLL(InterfaceC1479650oUy e) {
        Intrinsics.checkNotNullParameter(e, "e");
        if (e instanceof C17YM) {
            LJIJ("/revenue/entrance/ttlive_user_join_fan_club_guid_animator.webp");
            return true;
        }
        if (e instanceof C17YN) {
            LJIJ("/revenue/entrance/ttlive_user_fansclub_icon_active_guide.webp");
            return true;
        }
        return false;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        int i;
        int i2;
        C17Z7 state = (C17Z7) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<C17Z7, Boolean> show = state.getShow();
        Object objLIZ = c21111217ch.LIZJ.LIZ(show);
        int i3 = 0;
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(show);
            boolean zBooleanValue = ((Boolean) objLIZ).booleanValue();
            ViewGroup viewGroup = this.LJII;
            if (zBooleanValue) {
                i2 = 0;
            } else {
                i2 = 8;
            }
            viewGroup.setVisibility(i2);
        }
        ReadOnlyProperty readOnlyProperty = state.LIZIZ;
        KProperty<?>[] kPropertyArr = C17Z7.LJII;
        InterfaceC21117017dd interfaceC21117017dd = (InterfaceC21117017dd) readOnlyProperty.getValue(state, kPropertyArr[1]);
        Object objLIZ2 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd);
        if (objLIZ2 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd);
            int iIntValue = ((Number) objLIZ2).intValue();
            HSImageView hSImageView = this.LJIILJJIL;
            hSImageView.getHierarchy().setActualImageScaleType(ScalingUtils.ScaleType.CENTER_INSIDE);
            if (iIntValue != 0) {
                ImageLoader.LIZIZ(hSImageView, iIntValue);
            }
        }
        InterfaceC21117017dd interfaceC21117017dd2 = (InterfaceC21117017dd) state.LIZJ.getValue(state, kPropertyArr[2]);
        Object objLIZ3 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd2);
        if (objLIZ3 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd2);
            boolean zBooleanValue2 = ((Boolean) objLIZ3).booleanValue();
            HSImageView hSImageView2 = this.LJIILJJIL;
            if (zBooleanValue2) {
                i = 0;
            } else {
                i = 8;
            }
            hSImageView2.setVisibility(i);
        }
        InterfaceC21117017dd interfaceC21117017dd3 = (InterfaceC21117017dd) state.LIZLLL.getValue(state, kPropertyArr[3]);
        Object objLIZ4 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd3);
        if (objLIZ4 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd3);
            int iIntValue2 = ((Number) objLIZ4).intValue();
            if (iIntValue2 != 0) {
                this.LJIILIIL.setBackground(C1621630sBy.LJIIJJI(iIntValue2));
            }
        }
        InterfaceC21117017dd interfaceC21117017dd4 = (InterfaceC21117017dd) state.LJ.getValue(state, kPropertyArr[4]);
        Object objLIZ5 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd4);
        if (objLIZ5 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd4);
            boolean zBooleanValue3 = ((Boolean) objLIZ5).booleanValue();
            TextView textView = this.LJIILL;
            if (!zBooleanValue3) {
                i3 = 8;
            }
            textView.setVisibility(i3);
        }
        InterfaceC21117017dd interfaceC21117017dd5 = (InterfaceC21117017dd) state.LJFF.getValue(state, kPropertyArr[5]);
        Object objLIZ6 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd5);
        if (objLIZ6 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd5);
            this.LJIILL.setText(String.valueOf(((Number) objLIZ6).intValue()));
        }
        InterfaceC21117017dd interfaceC21117017dd6 = (InterfaceC21117017dd) state.LJI.getValue(state, kPropertyArr[6]);
        Object objLIZ7 = c21111217ch.LIZJ.LIZ(interfaceC21117017dd6);
        if (objLIZ7 != null) {
            c21111217ch.LIZIZ.LIZ.invoke(interfaceC21117017dd6);
            if (C21089917Yg.LIZ[((EntranceAnimState) objLIZ7).ordinal()] == 1) {
                LJIJJ(true);
            } else {
                LJIILL();
            }
        }
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public SingleLiveFansClubMVIView(Context context, ViewGroup containerView, boolean z) {
        int i;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        if (z) {
            i = R.layout.__res_0x7f0d41d5;
        } else {
            i = R.layout.__res_0x7f0d41d4;
        }
        super(context, i, containerView);
    }
}
