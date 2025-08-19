package com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter;

import X.C1646480sq3;
import Y.ACListenerS67S0100000_30;
import android.animation.ObjectAnimator;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.anya.BaseMVIListItem;
import com.bytedance.android.livesdk.LiveAccessibilityHelper;
import com.bytedance.android.livesdk.gift.platform.business.dialog.ui.GiftTabTextView;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftAction;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.GiftTabItem;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideState;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.ScrollGuideStatus;
import com.bytedance.android.livesdk.gift.platform.business.dialog.v3.stateMachine.TopicLabelStatus;
import com.bytedance.ies.sdk.widgets.DataCenter;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class GiftTabViewHolder extends BaseMVIListItem<GiftTabItem, GiftAction> {
    public final Lazy LJIIJJI;
    public TopicLabelStatus LJIIL;
    public ScrollGuideState LJIILIIL;
    public int LJIILJJIL;
    public boolean LJIILL;
    public boolean LJIILLIIL;

    public final GiftTabTextView LJIILLIIL() {
        Object value = this.LJIIJJI.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (GiftTabTextView) value;
    }

    @Override // com.bytedance.android.anya.BaseMVIView
    public final void LJIIIIZZ() {
        GiftTabTextView giftTabTextViewLJIILLIIL = LJIILLIIL();
        ObjectAnimator objectAnimator = giftTabTextViewLJIILLIIL.f;
        if (objectAnimator != null && objectAnimator.isRunning()) {
            giftTabTextViewLJIILLIIL.f.cancel();
        }
    }

    public final void LJIIZILJ() {
        int i;
        String str;
        StringBuilder sb = new StringBuilder();
        sb.append(LJIILLIIL().getText());
        sb.append("按钮");
        if (this.LJIILLIIL) {
            i = this.LJIILJJIL;
        } else {
            i = 0;
        }
        if (this.LJIILL) {
            sb.append(", ");
            Map<Integer, Integer> map = C1646480sq3.LIZ;
            if (i != 0) {
                if (i != 1) {
                    if (i != 2) {
                        str = "";
                    } else {
                        str = "按价格从高到低排序";
                    }
                } else {
                    str = "按价格从低到高排序";
                }
            } else {
                str = "默认排序";
            }
            sb.append(str);
        }
        String string = sb.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        LiveAccessibilityHelper.LIZJ(this.LJIIIZ, string, this.LJIILLIIL, false);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public GiftTabViewHolder(View inflateView, DataCenter dataCenter) {
        super(inflateView, new GiftTabItem());
        Intrinsics.checkNotNullParameter(inflateView, "inflateView");
        Intrinsics.checkNotNullParameter(dataCenter, "dataCenter");
        this.LJIIJJI = LazyKt__LazyJVMKt.lazy(new ALambdaS874S0100000_43(this, 70));
        this.LJIIL = TopicLabelStatus.ARROW_GONE;
        this.LJIILIIL = new ScrollGuideState(ScrollGuideStatus.IDLE, null, null);
        LJIILLIIL().setGravity(48);
        LJIILLIIL().setTextSize(14.0f);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_jarvis_UserActionLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_ViewClickLancet_setOnClickListener_com_ss_android_ugc_aweme_lancet_AdViewClickLancet_setOnClickListener_com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnClickListener(this.LJIIIZ, new ACListenerS67S0100000_30(this, 53));
    }

    /* JADX WARN: Removed duplicated region for block: B:126:0x039c  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x00a7  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x012b  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:89:0x02b7  */
    @Override // com.bytedance.android.anya.BaseMVIView
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZIZ(X.C21111217ch r13, com.bytedance.android.anya.MVIState r14) {
        /*
            Method dump skipped, instructions count: 974
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.business.dialog.v3.mviview.adapter.GiftTabViewHolder.LIZIZ(X.17ch, com.bytedance.android.anya.MVIState):void");
    }
}
