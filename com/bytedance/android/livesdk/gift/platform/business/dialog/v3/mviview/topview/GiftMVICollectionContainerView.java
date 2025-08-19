package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.topview;

import X.C17MI;
import X.C21108817cJ;
import X.C21108917cK;
import X.C21111217ch;
import X.C21201417rF;
import X.InterfaceC21118517ds;
import android.content.Context;
import android.view.ViewGroup;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.MVIState;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopCollectionViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTopViewState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ShowCollectionData;
import com.ss.android.ugc.aweme.R;
import java.util.ArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.AFLambdaS458S0000000_43;
import kotlin.jvm.internal.ALambdaS557S0200000_32;
import kotlin.jvm.internal.ALambdaS863S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftMVICollectionContainerView extends BaseGiftMVIViewChildNode<GiftTopViewState, GiftTopCollectionViewState, GiftAction> {
    public C17MI LJIIL;
    public final Lazy LJIILIIL;

    @Override // com.bytedance.android.livesdk.gift.framework.base.BaseGiftMVIViewChildNode
    public final int LJIJ() {
        return R.layout.__res_0x7f0d41bd;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        Object value = this.LJIILIIL.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeAllViews((ViewGroup) value);
        C17MI c17mi = this.LJIIL;
        if (c17mi != null) {
            c17mi.dispose();
        }
    }

    @Override // X.InterfaceC21107417c5
    public final void LIZ(C21108917cK<GiftTopViewState> c21108917cK) {
        Intrinsics.checkNotNullParameter(c21108917cK, "<this>");
        AFLambdaS458S0000000_43 aFLambdaS458S0000000_43 = AFLambdaS458S0000000_43.get$arr$(59);
        ((ArrayList) c21108917cK.LIZ).add(new C21108817cJ(this, aFLambdaS458S0000000_43));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftMVICollectionContainerView(Context context, ViewGroup containerView) {
        super(context, containerView);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(containerView, "containerView");
        this.LJIILIIL = LazyKt__LazyJVMKt.lazy(new ALambdaS863S0100000_32(this, 149));
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LIZIZ(C21111217ch c21111217ch, MVIState mVIState) {
        GiftTopCollectionViewState state = (GiftTopCollectionViewState) mVIState;
        Intrinsics.checkNotNullParameter(c21111217ch, "<this>");
        Intrinsics.checkNotNullParameter(state, "state");
        InterfaceC21118517ds<GiftTopCollectionViewState, ShowCollectionData> showCollection = state.getShowCollection();
        Object objLIZ = c21111217ch.LIZJ.LIZ(showCollection);
        if (objLIZ != null) {
            c21111217ch.LIZIZ.LIZ.invoke(showCollection);
            C21201417rF.LIZ.getClass();
            UtilityKotlinExtentionsKt.LJIIZILJ(0L, false, ((Boolean) C21201417rF.LJJIIJ.getValue()).booleanValue(), new ALambdaS557S0200000_32(this, (ShowCollectionData) objLIZ, 24));
        }
    }
}
