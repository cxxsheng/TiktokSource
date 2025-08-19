package X;

import android.content.Context;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.im.abtest.IMB2CSuggestedQuestionsSetting;
import com.ss.android.ugc.aweme.im.abtest.IMB2CUrgeReplyOptimizeEnable;
import com.ss.android.ugc.aweme.im.business.chat.feature.b2c.guessUAsk.InputFaqRecommendDialog;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.IChatInputCompatible;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.old.InputApi;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.sdk.chat.GroupSessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.SingleSessionInfo;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0unb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1721840unb {
    public static final /* synthetic */ int LIZ = 0;

    /* JADX WARN: Removed duplicated region for block: B:239:0x0514  */
    /* JADX WARN: Removed duplicated region for block: B:252:0x056b  */
    /* JADX WARN: Removed duplicated region for block: B:275:0x0627  */
    /* JADX WARN: Removed duplicated region for block: B:283:0x066c  */
    /* JADX WARN: Removed duplicated region for block: B:286:0x0679  */
    /* JADX WARN: Removed duplicated region for block: B:287:0x068a  */
    /* JADX WARN: Removed duplicated region for block: B:304:0x06e0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJFF(X.C1721670unK r14, final com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams r15, X.C1721850unc r16, java.util.List r17) {
        /*
            Method dump skipped, instructions count: 2750
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1721840unb.LJFF(X.0unK, com.ss.android.ugc.aweme.im.business.chat.feature.input.InputPanelParams, X.0unc, java.util.List):void");
    }

    public static void LIZJ(C1721670unK c1721670unK, final InputPanelParams inputPanelParams) {
        C1718220uhl c1718220uhl = new C1718220uhl(inputPanelParams) { // from class: X.0uhF
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(inputPanelParams);
                Intrinsics.checkNotNullParameter(inputPanelParams, "params");
            }

            @Override // X.C1718220uhl, X.AbstractC1722200uoB
            public final boolean LJII(Context context, Fragment fragment) {
                IChatInputCompatible iChatInputCompatible;
                Intrinsics.checkNotNullParameter(context, "context");
                if (context instanceof FragmentActivity) {
                    RipsScene ripsScene = RipsScene.ChatRoom;
                    iChatInputCompatible = (IChatInputCompatible) RipsDslKt.getRipsService(context, InputApi.class, ripsScene);
                    if (iChatInputCompatible == null) {
                        PanelApi panelApi = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, ripsScene);
                        if (!(panelApi instanceof IChatInputCompatible)) {
                            panelApi = null;
                        }
                        iChatInputCompatible = (IChatInputCompatible) panelApi;
                    }
                } else {
                    iChatInputCompatible = null;
                }
                if (iChatInputCompatible == null) {
                    return true;
                }
                InterfaceC1718330uhw lightMsgDelegate = iChatInputCompatible.getLightMsgDelegate();
                if (lightMsgDelegate != null && lightMsgDelegate.LIZ()) {
                    C1718230uhm.LIZ(this.LIZ, null);
                } else {
                    InterfaceC1718330uhw lightMsgDelegate2 = iChatInputCompatible.getLightMsgDelegate();
                    if (lightMsgDelegate2 != null) {
                        lightMsgDelegate2.showLightAnimation();
                        return true;
                    }
                }
                return true;
            }
        };
        if (!c1718220uhl.LIZ.LJI) {
            return;
        }
        c1721670unK.LJFF = c1718220uhl.LJIIJJI();
        c1721670unK.LJ = R.drawable.im_ic_solid_heart;
        c1721670unK.LJIIIIZZ = c1718220uhl;
        c1721670unK.LJIILL = "light_emoji";
    }

    public static void LJ(C1721670unK c1721670unK, final InputPanelParams inputPanelParams) {
        if (IMB2CUrgeReplyOptimizeEnable.LIZ()) {
            c1721670unK.LJIIIIZZ = new AbstractC1718440ui7(inputPanelParams) { // from class: X.0uke
                public final int LJIIJ;

                @Override // X.AbstractC1722200uoB
                public final int LIZLLL() {
                    return this.LJIIJ;
                }

                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(inputPanelParams);
                    Intrinsics.checkNotNullParameter(inputPanelParams, "params");
                    this.LJIIJ = 51;
                }

                @Override // X.AbstractC1722200uoB
                public final boolean LJII(Context context, Fragment fragment) {
                    Intrinsics.checkNotNullParameter(context, "context");
                    SessionInfo sessionInfo = this.LIZ.LIZ;
                    if (!(sessionInfo instanceof SingleSessionInfo)) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("sessionInfo=");
                        sb.append(sessionInfo);
                        C559630LqQ.LJI(new IllegalArgumentException(StringBuilderCache.release(sb)), false, false, 14);
                        return false;
                    }
                    EventBusWrapper.post(new C0FXV(1, sessionInfo.getConversationId()));
                    return true;
                }
            };
        }
        c1721670unK.LJIILL = "urge_reply";
    }

    public static void LIZ(C1721670unK c1721670unK, InputPanelParams inputPanelParams) {
        GroupSessionInfo groupSessionInfo;
        SessionInfo sessionInfo = inputPanelParams.LIZ;
        if ((sessionInfo instanceof GroupSessionInfo) && ((GroupSessionInfo) sessionInfo).getShowCommodityShareEntrance()) {
            SessionInfo sessionInfo2 = inputPanelParams.LIZ;
            if ((sessionInfo2 instanceof GroupSessionInfo) && ((GroupSessionInfo) sessionInfo2).getShowWindowShareEntrance()) {
                SessionInfo sessionInfo3 = inputPanelParams.LIZ;
                if ((sessionInfo3 instanceof GroupSessionInfo) && (groupSessionInfo = (GroupSessionInfo) sessionInfo3) != null && groupSessionInfo.getReachCommodityShareFreq()) {
                    return;
                }
                c1721670unK.LJIIIIZZ = new C1721980unp(inputPanelParams);
                c1721670unK.LJ = R.drawable.__res_0x7f08258b;
                c1721670unK.LJIILL = "share_product";
            }
        }
    }

    public static void LIZIZ(C1721670unK c1721670unK, final InputPanelParams inputPanelParams, C1721850unc c1721850unc) {
        if (((Number) IMB2CSuggestedQuestionsSetting.LIZ.getValue()).intValue() == 1) {
            final List<Map<String, String>> listLIZ = c1721850unc.LIZ(1);
            final List<Map<String, String>> listLIZ2 = c1721850unc.LIZ(0);
            if (listLIZ2 != null && (!listLIZ2.isEmpty())) {
                Integer num = c1721850unc.LJFF;
                if (num != null) {
                    num.intValue();
                }
                Integer num2 = c1721850unc.LJI;
                if (num2 != null) {
                    num2.intValue();
                }
                if (listLIZ == null) {
                    listLIZ = CollectionsKt__CollectionsKt.emptyList();
                }
                c1721670unK.LJIIIIZZ = new AbstractC1718440ui7(inputPanelParams, listLIZ2, listLIZ) { // from class: X.0MiV
                    public final List<Map<String, String>> LJIIJ;
                    public final List<Map<String, String>> LJIIJJI;

                    @Override // X.AbstractC1722200uoB
                    public final int LIZLLL() {
                        return 46;
                    }

                    @Override // X.AbstractC1722200uoB
                    public final boolean LJII(Context context, Fragment fragment) {
                        FragmentActivity fragmentActivity;
                        Intrinsics.checkNotNullParameter(context, "context");
                        List<Map<String, String>> list = this.LJIIJ;
                        ArrayList arrayList = new ArrayList();
                        Iterator<T> it = list.iterator();
                        while (it.hasNext()) {
                            Object obj = ((Map) it.next()).get("send_text");
                            if (obj != null) {
                                arrayList.add(obj);
                            }
                        }
                        C1430805c7 c1430805c7 = InputFaqRecommendDialog.Companion;
                        String conversationId = this.LIZ.LIZ.getConversationId();
                        FragmentManager supportFragmentManager = null;
                        if (fragment != null) {
                            supportFragmentManager = fragment.getChildFragmentManager();
                        }
                        c1430805c7.getClass();
                        Intrinsics.checkNotNullParameter(conversationId, "conversationId");
                        if (!arrayList.isEmpty() && conversationId.length() != 0) {
                            if ((context instanceof FragmentActivity) && (fragmentActivity = (FragmentActivity) context) != null && !fragmentActivity.isFinishing()) {
                                InputFaqRecommendDialog inputFaqRecommendDialog = new InputFaqRecommendDialog();
                                inputFaqRecommendDialog.setData(conversationId, arrayList);
                                if (supportFragmentManager == null) {
                                    supportFragmentManager = fragmentActivity.getSupportFragmentManager();
                                    Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                                }
                                inputFaqRecommendDialog.show(supportFragmentManager, "InputFaqRecommendDialog");
                                return true;
                            }
                            IMLog iMLog = IMLog.LIZ;
                            return true;
                        }
                        IMLog iMLog2 = IMLog.LIZ;
                        return true;
                    }

                    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                    {
                        super(inputPanelParams);
                        Intrinsics.checkNotNullParameter(inputPanelParams, "params");
                        Intrinsics.checkNotNullParameter(listLIZ2, "fullList");
                        Intrinsics.checkNotNullParameter(listLIZ, "partialList");
                        this.LJIIJ = listLIZ2;
                        this.LJIIJJI = listLIZ;
                    }
                };
            }
        }
        c1721670unK.LJIILL = "suggested_question";
    }

    public static void LIZLLL(C1721670unK c1721670unK, InputPanelParams inputPanelParams, List list) {
        Conversation conversationLJII;
        String uniqueId;
        C1705440uN9 c1705440uN9LIZ;
        AbstractC1707310uQA abstractC1707310uQA;
        Message message;
        C1721850unc c1721850unc;
        Integer num;
        if (!C1705320uMx.LIZJ || !C1708870uSg.LJ(inputPanelParams.LIZ) || (conversationLJII = C1723450uqC.LIZ().LJII(inputPanelParams.LIZ.getConversationId())) == null) {
            return;
        }
        Message message2 = conversationLJII.getLastMessage();
        SessionInfo sessionInfo = inputPanelParams.LIZ;
        Intrinsics.checkNotNull(message2);
        if (!C1708870uSg.LIZLLL(message2, sessionInfo)) {
            return;
        }
        int i = 0;
        for (int i2 = c1721670unK.LJJIII - 1; -1 < i2 && list != null && (c1721850unc = (C1721850unc) list.get(i2)) != null && (num = c1721850unc.LIZ) != null && num.intValue() == 35; i2--) {
            i++;
        }
        Intrinsics.checkNotNullParameter(message2, "message");
        C1705440uN9 c1705440uN9 = C1708870uSg.LIZIZ;
        UrlModel urlModel = null;
        if (c1705440uN9 != null && (message = c1705440uN9.LIZIZ) != null) {
            uniqueId = message.getUniqueId();
        } else {
            uniqueId = null;
        }
        if (!Intrinsics.areEqual(uniqueId, message2.getUniqueId()) || (c1705440uN9LIZ = C1708870uSg.LIZIZ) == null) {
            c1705440uN9LIZ = C1708870uSg.LIZ(message2);
            if (c1705440uN9LIZ == null) {
                return;
            }
        }
        List<AbstractC1707310uQA> list2 = c1705440uN9LIZ.LIZ;
        if (list2 != null && (abstractC1707310uQA = (AbstractC1707310uQA) CollectionsKt___CollectionsKt.getOrNull(list2, i)) != null) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("emoji_source", "system_provided");
            linkedHashMap.put("is_system_recommend", ProfileManager.VERSION);
            c1721670unK.LJJIIJ = message2.getUniqueId();
            c1721670unK.LIZJ(abstractC1707310uQA.LIZ);
            if (abstractC1707310uQA instanceof C1707320uQB) {
                c1721670unK.LJIILL = "direct_text";
                linkedHashMap.put("emoji_type", "system_emoji");
                BaseEmoji baseEmoji = ((C1707320uQB) abstractC1707310uQA).LIZJ;
                c1721670unK.LJ = baseEmoji.LIZ;
                String localFilePath = baseEmoji.getLocalFilePath();
                if (localFilePath != null) {
                    urlModel = new UrlModel();
                    urlModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(localFilePath));
                }
                c1721670unK.LJFF = urlModel;
            } else if (abstractC1707310uQA instanceof C1707330uQC) {
                c1721670unK.LJIILL = "lite_emoji";
                linkedHashMap.put("emoji_type", "lite_emoji");
                c1721670unK.LJFF = ((C1707330uQC) abstractC1707310uQA).LIZLLL;
            } else {
                throw new NoWhenBranchMatchedException();
            }
            c1721670unK.LJIJJLI = linkedHashMap;
            C1717060uft c1717060uft = new C1717060uft(inputPanelParams);
            c1717060uft.LIZIZ = abstractC1707310uQA;
            c1717060uft.LIZLLL = message2;
            c1721670unK.LJIIIIZZ = c1717060uft;
        }
    }
}
