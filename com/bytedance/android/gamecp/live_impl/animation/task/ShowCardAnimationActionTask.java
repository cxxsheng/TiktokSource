package com.bytedance.android.gamecp.live_impl.animation.task;

import X.AbstractC19701411vt;
import X.C19650311ne;
import X.C19699311vY;
import X.C929920aCJ;
import X.InterfaceC19700111vg;
import X.InterfaceC2344361Gj1;
import android.view.View;
import android.view.animation.AnimationSet;
import com.bytedance.android.gamecp.base.log.GameCPLogger;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.gamecp.host_api.model.introducecard.GameIntroduceCardItem;
import com.bytedance.android.gamecp.host_api.model.introducecard.IntroduceShowType;
import com.bytedance.android.gamecp.live_impl.GamePromoteRoomController;
import com.bytedance.android.gamecp.live_impl.animation.CardAnimationEvent;
import com.bytedance.android.gamecp.live_impl.preview.CardAnimationControllerPreView;
import com.bytedance.android.gamecp.live_impl.utils.GamePromoteCardMonitor;
import com.bytedance.android.livesdkapi.room.controller.ILiveRoomControllerProvider;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.lego.experiment.BalanceExecutionNormalLow;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS262S0300000_39;
import kotlin.jvm.internal.ALambdaS870S0100000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class ShowCardAnimationActionTask extends AbstractC19701411vt {
    public final int LJI;
    public AnimationSet LJII;

    @Override // X.InterfaceC19703611wF
    public final void cancelAnimation() {
        AnimationSet animationSet = this.LJII;
        if (animationSet != null) {
            animationSet.cancel();
        }
    }

    @Override // X.InterfaceC19703611wF
    public final void LIZ() {
        if (C19699311vY.LIZ(this.LJI, this.LJFF)) {
            if (C19650311ne.LIZIZ(this.LIZJ.LIZJ)) {
                CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZJ;
                GamePromoteRoomController gamePromoteRoomControllerLIZ = C19650311ne.LIZ(cardAnimationControllerPreView.LIZ, cardAnimationControllerPreView.LIZIZ, cardAnimationControllerPreView.LIZJ);
                if (gamePromoteRoomControllerLIZ != null && !gamePromoteRoomControllerLIZ.z) {
                    LIZLLL();
                    return;
                }
            }
            UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS870S0100000_39(this, BalanceExecutionNormalLow.ID));
            return;
        }
        LIZLLL();
    }

    public final void LIZLLL() {
        GameIntroduceCardItem gameIntroduceCardItem;
        String strLIZ;
        CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZJ;
        InterfaceC19700111vg interfaceC19700111vgLIZJ = cardAnimationControllerPreView.LIZJ();
        if (interfaceC19700111vgLIZJ == null) {
            CardAnimationEvent cardAnimationEvent = cardAnimationControllerPreView.LJIILJJIL;
            if (cardAnimationEvent != null) {
                cardAnimationEvent.LIZJ(CardAnimationEvent.State.EVENT_END);
            }
            cardAnimationControllerPreView.LJIILIIL(true);
            CardAnimationEvent cardAnimationEvent2 = cardAnimationControllerPreView.LJIILJJIL;
            if (cardAnimationEvent2 != null) {
                strLIZ = cardAnimationEvent2.LIZ();
            } else {
                strLIZ = "enter";
            }
            GamePromoteCardMonitor.LIZ("", 0, strLIZ, "", GamePromoteCardMonitor.Status.CANCEL_V2, "card_widget_is_null", -1, "", "", "", ILiveRoomControllerProvider.ProviderSource.DEFAULT, "", "");
            return;
        }
        CardAnimationEvent cardAnimationEvent3 = cardAnimationControllerPreView.LJIILJJIL;
        if (cardAnimationEvent3 != null && (gameIntroduceCardItem = cardAnimationEvent3.LJI) != null) {
            interfaceC19700111vgLIZJ.LJIIIZ(gameIntroduceCardItem);
        }
        boolean zLIZJ = LIZJ(cardAnimationControllerPreView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("showCardNoAnimation need skip：");
        sb.append(zLIZJ);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
        if (!zLIZJ) {
            cardAnimationControllerPreView.LJ().LIZLLL(Boolean.FALSE);
            InterfaceC2344361Gj1 interfaceC2344361Gj1LIZLLL = cardAnimationControllerPreView.LIZLLL();
            if (interfaceC2344361Gj1LIZLLL != null) {
                interfaceC2344361Gj1LIZLLL.requestShow(interfaceC19700111vgLIZJ);
            }
        }
        LIZIZ();
    }

    public final void LJ() {
        GameIntroduceCardItem gameIntroduceCardItem;
        String strLIZ;
        CardAnimationControllerPreView cardAnimationControllerPreView = this.LIZJ;
        InterfaceC19700111vg interfaceC19700111vgLIZJ = cardAnimationControllerPreView.LIZJ();
        if (interfaceC19700111vgLIZJ == null) {
            CardAnimationEvent cardAnimationEvent = cardAnimationControllerPreView.LJIILJJIL;
            if (cardAnimationEvent != null) {
                strLIZ = cardAnimationEvent.LIZ();
            } else {
                strLIZ = "enter";
            }
            GamePromoteCardMonitor.LIZ("", 0, strLIZ, "", GamePromoteCardMonitor.Status.CANCEL_V2, "card_widget_is_null", -1, "", "", "", ILiveRoomControllerProvider.ProviderSource.DEFAULT, "", "");
            return;
        }
        CardAnimationEvent cardAnimationEvent2 = cardAnimationControllerPreView.LJIILJJIL;
        if (cardAnimationEvent2 != null && (gameIntroduceCardItem = cardAnimationEvent2.LJI) != null) {
            interfaceC19700111vgLIZJ.LJIIIZ(gameIntroduceCardItem);
        }
        View view = interfaceC19700111vgLIZJ.getView();
        boolean zLIZJ = LIZJ(cardAnimationControllerPreView);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("startCardShowAnimation need skip：");
        sb.append(zLIZJ);
        GameCPLogger.LIZJ("CardLoadOpt", StringBuilderCache.release(sb));
        if (!zLIZJ) {
            cardAnimationControllerPreView.LJ().LIZLLL(Boolean.FALSE);
            InterfaceC2344361Gj1 interfaceC2344361Gj1LIZLLL = cardAnimationControllerPreView.LIZLLL();
            if (interfaceC2344361Gj1LIZLLL != null) {
                interfaceC2344361Gj1LIZLLL.requestShow(interfaceC19700111vgLIZJ);
            }
        }
        C19699311vY.LJ(view, this.LIZJ, new ALambdaS262S0300000_39(this, view, cardAnimationControllerPreView, 15));
    }

    public static boolean LIZJ(CardAnimationControllerPreView cardAnimationControllerPreView) {
        CardAnimationEvent cardAnimationEvent;
        GameIntroduceCardItem gameIntroduceCardItem;
        GameIntroduceCardItem gameIntroduceCardItem2;
        if (!C929920aCJ.LIZ.getValue().LIZIZ() || (cardAnimationEvent = cardAnimationControllerPreView.LJIILJJIL) == null || (gameIntroduceCardItem = cardAnimationEvent.LJI) == null || !gameIntroduceCardItem.h || (gameIntroduceCardItem2 = cardAnimationEvent.LJI) == null || gameIntroduceCardItem2.g == IntroduceShowType.RULE) {
            return false;
        }
        return true;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ShowCardAnimationActionTask(int i, Function0 function0, CardAnimationControllerPreView controllerPreView) {
        super(null, function0, controllerPreView);
        Intrinsics.checkNotNullParameter(controllerPreView, "controllerPreView");
        this.LJI = i;
    }
}
