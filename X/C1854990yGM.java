package X;

import com.bytedance.im.core.model.Conversation;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.incentive_chat.api.settings.ImIncentiveChatStatusConfig;
import com.ss.android.ugc.aweme.im.incentive_chat.impl.IncentiveChatModelImpl;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.ChatRelation;
import com.ss.android.ugc.aweme.im.service.model.incentivechat.IndicatorInfo;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yGM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1854990yGM implements InterfaceC1854800yG3 {
    public static final C1854990yGM LIZ = new C1854990yGM();

    @Override // X.InterfaceC1854800yG3
    public final int priority() {
        return 1;
    }

    @Override // X.InterfaceC1854800yG3
    public final InterfaceC1854850yG8 LIZ(boolean z) {
        if (z) {
            return new AbstractC1854950yGI() { // from class: X.0yGG
                @Override // X.InterfaceC1854850yG8
                public final String LIZ() {
                    return "to_be_activated";
                }

                @Override // X.InterfaceC1854850yG8
                public final String getText() {
                    return ImIncentiveChatStatusConfig.LIZ("group_nonactivated");
                }

                @Override // X.InterfaceC1854850yG8
                public final Pair<String, Integer> LIZIZ() {
                    String strLJ;
                    C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
                    if (uIConfig != null) {
                        strLJ = uIConfig.LJ();
                    } else {
                        strLJ = null;
                    }
                    return new Pair<>(strLJ, Integer.valueOf(R.drawable.im_ic_incentive_group_chat_name_side_inactive));
                }

                @Override // X.InterfaceC1854850yG8
                public final Pair<String, Integer> LIZJ() {
                    String strLJFF;
                    C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
                    if (uIConfig != null) {
                        strLJFF = uIConfig.LJFF();
                    } else {
                        strLJFF = null;
                    }
                    return new Pair<>(strLJFF, Integer.valueOf(R.drawable.im_ic_incentive_group_chat_share_panel_inactive));
                }
            };
        }
        return new AbstractC1854950yGI() { // from class: X.0yGH
            @Override // X.InterfaceC1854850yG8
            public final String LIZ() {
                return "to_be_activated";
            }

            @Override // X.InterfaceC1854850yG8
            public final String getText() {
                return ImIncentiveChatStatusConfig.LIZ("private_nonactivated");
            }

            @Override // X.InterfaceC1854850yG8
            public final Pair<String, Integer> LIZIZ() {
                String strLJIIJ;
                C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
                if (uIConfig != null) {
                    strLJIIJ = uIConfig.LJIIJ();
                } else {
                    strLJIIJ = null;
                }
                return new Pair<>(strLJIIJ, Integer.valueOf(R.drawable.im_ic_incentive_name_side_inactive));
            }

            @Override // X.InterfaceC1854850yG8
            public final Pair<String, Integer> LIZJ() {
                String strLJIIJJI;
                C1854690yFs uIConfig = C1855070yGU.LIZIZ.LJI().getUIConfig();
                if (uIConfig != null) {
                    strLJIIJJI = uIConfig.LJIIJJI();
                } else {
                    strLJIIJJI = null;
                }
                return new Pair<>(strLJIIJJI, Integer.valueOf(R.drawable.im_ic_incentive_red_packet_inactive_share_pannel));
            }
        };
    }

    @Override // X.InterfaceC1854800yG3
    public final boolean LIZIZ(String str) {
        String localKV;
        C504940JkP c504940JkPLIZIZ;
        boolean z;
        if (str == null) {
            return true;
        }
        IncentiveChatModelImpl incentiveChatModelImpl = C1855400yH1.LIZ;
        C1855820yHh value = incentiveChatModelImpl.LJFF(str, ConversationExtKt.LLIFFJFJJ(str), true).getValue();
        String strLJIIIZ = null;
        if (value == null || (c504940JkPLIZIZ = value.LIZIZ()) == null) {
            ChatRelation chatRelationLJJIJIL = incentiveChatModelImpl.LJJIJIL(str);
            if (chatRelationLJJIJIL == null) {
                return true;
            }
            Conversation conversationLJII = C1723450uqC.LIZ().LJII(str);
            if (conversationLJII != null) {
                localKV = conversationLJII.getLocalKV("incentive_chat_activation_status");
            } else {
                localKV = null;
            }
            c504940JkPLIZIZ = C1855650yHQ.LIZIZ(localKV);
            String relationId = chatRelationLJJIJIL.getRelationId();
            if (value != null) {
                strLJIIIZ = value.LJIIIZ();
            }
            if (!Intrinsics.areEqual(relationId, strLJIIIZ) || c504940JkPLIZIZ == null) {
                return true;
            }
        }
        if (c504940JkPLIZIZ.LIZIZ() && c504940JkPLIZIZ.LIZJ() - PlatformAbility.LIZIZ.getSpecAct().getServerTime() > 0) {
            z = true;
        } else {
            z = false;
        }
        Boolean boolValueOf = Boolean.valueOf(!z);
        if (boolValueOf == null) {
            return true;
        }
        return boolValueOf.booleanValue();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.InterfaceC1854800yG3
    public final boolean LJIILJJIL(String str, boolean z) {
        IndicatorInfo indicatorInfo;
        C1855180yGf c1855180yGf;
        IndicatorInfo indicatorInfoLJ;
        if (str == null) {
            return false;
        }
        if (z) {
            C1750870vYQ c1750870vYQ = (C1750870vYQ) C1855400yH1.LIZ.LJJIIJ.getValue();
            if (c1750870vYQ == null || (c1855180yGf = c1750870vYQ.LJFF) == null || (indicatorInfoLJ = c1855180yGf.LJ()) == null || indicatorInfoLJ.getInactivateStyle() != 1) {
                return false;
            }
        } else {
            ChatRelation chatRelationLJJIJIL = C1855400yH1.LIZ.LJJIJIL(str);
            if (chatRelationLJJIJIL == null || (indicatorInfo = chatRelationLJJIJIL.getIndicatorInfo()) == null || indicatorInfo.getInactivateStyle() != 1) {
                return false;
            }
        }
        return true;
    }
}
