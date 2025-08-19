package X;

import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfBubble;
import com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfNextAction;
import com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03sQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C1022303sQ extends NetAnimationBusinessOwner implements InterfaceC1030103tg {
    public CoinPendantConf LJ;

    @Override // com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner, X.InterfaceC1033303uC
    public final String LIZ() {
        return "guide_remind_net";
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner, X.InterfaceC1033303uC
    public final int LJ() {
        return 99996;
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner, X.InterfaceC1033303uC
    public final void LJIIJ(CoinPendantConf coinResponseOrigin, boolean z) {
        Intrinsics.checkNotNullParameter(coinResponseOrigin, "coinResponseOrigin");
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner
    public final long LJIIL() {
        return 167L;
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner, X.InterfaceC1033303uC
    public final int priority() {
        return 200000;
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner
    public final CoinPendantConf LJIIJJI() {
        return this.LJ;
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner, X.InterfaceC1033303uC
    public final boolean LJI() {
        if (this.LJ != null) {
            return true;
        }
        return false;
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code restructure failed: missing block: B:14:0x0041, code lost:
    
        if (r2.equals("f_plan_treasure_box") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:17:0x004a, code lost:
    
        if (r2.equals("f_plan_withdraw_30") == false) goto L6;
     */
    /* JADX WARN: Code restructure failed: missing block: B:20:0x0053, code lost:
    
        if (r2.equals("f_plan_sign_in") != false) goto L21;
     */
    /* JADX WARN: Code restructure failed: missing block: B:22:0x0059, code lost:
    
        if (r4.getCenterLottie() == null) goto L33;
     */
    /* JADX WARN: Code restructure failed: missing block: B:23:0x005b, code lost:
    
        r3.LJ = r4;
        ((com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler) r3.LIZIZ.getValue()).LIZIZ = true;
        X.C04CE.LIZIZ.eventHelper().LJIIIIZZ();
        X.C1028103tM.LIZIZ(r3);
     */
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    @Override // X.InterfaceC1030103tg
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJII(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf r4) {
        /*
            r3 = this;
            java.lang.String r0 = "coinPendantConf"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r4, r0)
            java.lang.String r2 = r4.getGuideType()
            r1 = 1
            if (r2 == 0) goto L13
            int r0 = r2.hashCode()
            switch(r0) {
                case -1221466513: goto L32;
                case -321731080: goto L3b;
                case -42658038: goto L4d;
                case 46070357: goto L44;
                case 1121652310: goto L74;
                case 1572210615: goto L7d;
                default: goto L13;
            }
        L13:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie r0 = r4.getCenterLottie()
            if (r0 == 0) goto L31
            r3.LJ = r4
            kotlin.Lazy r0 = r3.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler r0 = (com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler) r0
            r0.LIZIZ = r1
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r0 = r0.eventHelper()
            r0.LJIIIIZZ()
            X.C1028103tM.LIZIZ(r3)
        L31:
            return
        L32:
            java.lang.String r0 = "large_amount_open_task_normal"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L31
            goto L13
        L3b:
            java.lang.String r0 = "f_plan_treasure_box"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L55
            goto L13
        L44:
            java.lang.String r0 = "f_plan_withdraw_30"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L55
            goto L13
        L4d:
            java.lang.String r0 = "f_plan_sign_in"
            boolean r0 = r2.equals(r0)
            if (r0 == 0) goto L13
        L55:
            com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConfCenterLottie r0 = r4.getCenterLottie()
            if (r0 == 0) goto L31
            r3.LJ = r4
            kotlin.Lazy r0 = r3.LIZIZ
            java.lang.Object r0 = r0.getValue()
            com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler r0 = (com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationRemindUIHandler) r0
            r0.LIZIZ = r1
            X.04CE r0 = X.C04CE.LIZIZ
            X.03tT r0 = r0.eventHelper()
            r0.LJIIIIZZ()
            X.C1028103tM.LIZIZ(r3)
            return
        L74:
            java.lang.String r0 = "f_plan_stop_round_remind"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L31
            goto L13
        L7d:
            java.lang.String r0 = "large_amount_open_task"
            boolean r0 = r2.equals(r0)
            if (r0 != 0) goto L31
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1022303sQ.LJII(com.ss.android.ugc.campaign.api.coin.bean.CoinPendantConf):void");
    }

    @Override // com.ss.android.ugc.campaign.coin.alienation.net_animation_remind.NetAnimationBusinessOwner
    public final void LJIIIZ(boolean z, boolean z2) {
        boolean z3;
        Integer actionType;
        String dialogSchema;
        InterfaceC1033303uC interfaceC1033303uCLIZ;
        Map<String, Object> logExtra;
        CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("finishOwner coinConf is null = ");
        if (this.LJ == null) {
            z3 = true;
        } else {
            z3 = false;
        }
        sb.append(z3);
        sb.append(" endSuccess:");
        sb.append(z);
        sb.append(" endFailByEdge:");
        sb.append(z2);
        campaignLogger.i("GuideRemindNetAnimationBusinessOwner", StringBuilderCache.release(sb));
        CoinPendantConf coinPendantConf = this.LJ;
        if (coinPendantConf != null) {
            CoinPendantConfNextAction nextAction = coinPendantConf.getNextAction();
            if (nextAction != null && (actionType = nextAction.getActionType()) != null) {
                if (actionType.intValue() == 1) {
                    if (z && (interfaceC1033303uCLIZ = C1028103tM.LIZ(199998)) != null) {
                        CoinPendantConfBubble bubble = nextAction.getBubble();
                        CoinPendantConf coinPendantConf2 = this.LJ;
                        if (coinPendantConf2 != null) {
                            logExtra = coinPendantConf2.getLogExtra();
                        } else {
                            logExtra = null;
                        }
                        interfaceC1033303uCLIZ.LJIIJ(new CoinPendantConf(99995, null, null, bubble, null, null, null, null, null, null, null, null, null, false, null, null, logExtra, null, null, null, null, false, ""), false);
                    }
                } else if (actionType.intValue() == 2 && ((z || z2) && (dialogSchema = nextAction.getDialogSchema()) != null)) {
                    C0LZ6.LIZ(dialogSchema);
                }
            }
            this.LJ = null;
            C1028103tM.LIZIZ(this);
        }
    }
}
