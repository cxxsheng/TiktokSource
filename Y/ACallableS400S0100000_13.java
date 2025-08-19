package Y;

import X.C0FF8;
import X.C0MEF;
import X.C0MPA;
import X.C1723450uqC;
import X.C1724700usD;
import X.C1729600v07;
import X.C1754050vdY;
import X.C1754270vdu;
import X.C1754620veT;
import X.C1847130y3g;
import X.C1849320y7D;
import X.C1866710yZG;
import X.C20437114rG;
import X.C20437514rK;
import X.C20741515zG;
import X.C2262451DaC;
import X.C2262601DaR;
import X.C560910LsU;
import X.C560950LsY;
import X.C5620020x;
import X.C562570LvA;
import X.C565360Lzf;
import X.C565370Lzg;
import X.C570140MHp;
import X.C571090MLg;
import X.C964080b5P;
import X.InterfaceC1721870une;
import X.InterfaceC557060LmH;
import X.InterfaceC559030LpS;
import X.InterfaceC576910MdC;
import android.content.Intent;
import android.graphics.drawable.NinePatchDrawable;
import android.text.TextPaint;
import android.text.TextUtils;
import androidx.core.view.MotionEventCompat;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.dmt.ui.dialog.DmtDialog;
import com.bytedance.ies.im.core.api.exp.IMDBReconstructSetting;
import com.bytedance.im.core.client.IMEnum;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.c2feed.helper.DataUtils;
import com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.AbsHotStartRefreshComponent;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.FeedItemList;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.im.abtest.ImAddCardShowAndClickMobSettings;
import com.ss.android.ugc.aweme.im.business.chat.msgcell.vh.card.model.StrangerLabelInfoContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareUserContent;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.sdk.group.GroupMemberManager;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper;
import com.ss.android.ugc.aweme.im.sdk.media.utils.MediaLegalityCheckHelper;
import com.ss.android.ugc.aweme.im.sdk.share.helper.IMShareVideoIdsHelper;
import com.ss.android.ugc.aweme.im.sdk.utils.GsonUtil;
import com.ss.android.ugc.aweme.im.sdk.utils.LongPictureLoadUtil;
import com.ss.android.ugc.aweme.im.service.model.IMContact;
import com.ss.android.ugc.aweme.im.service.model.IMConversation;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.model.MediaModel;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.o.c2feed.core.utils.C2VariableStore;
import com.ss.android.ugc.aweme.setting.ui.IMDBRepairActivity;
import com.ss.android.ugc.aweme.watchlater.network.api.WatchLaterApi;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.Callable;
import kotlin.Lazy;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes6.dex */
public class ACallableS400S0100000_13 implements Callable {
    public final int $t;
    public Object l0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            case 6:
                return call$6(this);
            case 7:
                return call$7(this);
            case 8:
                return call$8(this);
            case 9:
                return call$9(this);
            case 10:
                return call$10(this);
            case 11:
                return call$11(this);
            case 12:
                return call$12(this);
            case 13:
                return call$13(this);
            case 14:
                return call$14(this);
            case 15:
                return call$15(this);
            case 16:
                return call$16(this);
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                return call$17(this);
            case 18:
                return call$18(this);
            case 19:
                return call$19(this);
            case 20:
                return call$20(this);
            case 21:
                return call$21(this);
            case MotionEventCompat.AXIS_GAS /* 22 */:
                return call$22(this);
            case MotionEventCompat.AXIS_BRAKE /* 23 */:
                return call$23(this);
            case 24:
                return call$24(this);
            case MotionEventCompat.AXIS_TILT /* 25 */:
                return call$25(this);
            case 26:
                return call$26(this);
            default:
                return null;
        }
    }

    public static final Object call$11(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        return (NinePatchDrawable) aCallableS400S0100000_13.l0;
    }

    public static final Object call$0(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        ((DmtDialog) aCallableS400S0100000_13.l0).showDmtDialog();
        return null;
    }

    public static final Object call$1(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        TextPaint textPaint = C20741515zG.LIZ;
        C20741515zG.LIZ((List) aCallableS400S0100000_13.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$15(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        GroupMemberManager groupMemberManager = GroupMemberManager.LIZ;
        return GroupMemberManager.LJIJ((List) aCallableS400S0100000_13.l0);
    }

    public static final Object call$18(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        MediaLegalityCheckHelper.LIZJ((MediaModel) aCallableS400S0100000_13.l0);
        return Unit.INSTANCE;
    }

    public static final Object call$26(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        ((C570140MHp) aCallableS400S0100000_13.l0).LIZJ();
        return Unit.INSTANCE;
    }

    public static final Object call$13(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        IMLog2.LJIIJ(IMModuleTag.LONG_PICTURE_COVER, "长图封面预裁剪", null);
        String str = LongPictureLoadUtil.LIZ;
        LongPictureLoadUtil.LJIIJ(MediaModel.convertToPhotoParam$default((MediaModel) aCallableS400S0100000_13.l0, false, 1, null), "");
        return Unit.INSTANCE;
    }

    public static final Object call$21(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        TrackerAttributionWrapper.LJII("enter_notification_setting", (Map) aCallableS400S0100000_13.l0, null, "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerActivity", "com.ss.android.ugc.aweme.setting.serverpush.ui.PushSettingManagerActivity", "lambda$addFragment$0", "(Ljava/util/Map;)Ljava/lang/Object;", ProfileManager.VERSION);
        return null;
    }

    public static final Object call$23(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        return Boolean.valueOf(((IMDBRepairActivity) aCallableS400S0100000_13.l0).getRepairModel().LJII(((IMDBRepairActivity) aCallableS400S0100000_13.l0).getNeedContinueRepair()));
    }

    public static final Object call$12(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        InterfaceC1721870une camera = PlatformAbility.LIZIZ.getCamera();
        MediaHelper mediaHelper = MediaHelper.INSTANCE;
        MediaModel mediaModel = (MediaModel) aCallableS400S0100000_13.l0;
        mediaHelper.getClass();
        ((MediaModel) aCallableS400S0100000_13.l0).setEffectId(camera.getMediaPropList(MediaHelper.LJ(mediaModel)));
        return Unit.INSTANCE;
    }

    public static final Object call$16(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        Conversation conversationLJIILL;
        for (IMUser iMUser : (List) aCallableS400S0100000_13.l0) {
            C560910LsU c560910LsU = C560950LsY.LIZ;
            if (iMUser != null) {
                String uid = iMUser.getUid();
                if (!TextUtils.isEmpty(uid)) {
                    String strLIZJ = C1754620veT.LIZJ(uid);
                    if (!TextUtils.isEmpty(strLIZJ) && (conversationLJIILL = C1723450uqC.LIZ().LJIILL(strLIZJ, false)) != null) {
                        C560950LsY.LIZIZ(conversationLJIILL, iMUser);
                    }
                }
            }
        }
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        FeedItemList feedItemList;
        List<Aweme> items;
        C0MEF c0mef = (C0MEF) aCallableS400S0100000_13.l0;
        if (c0mef != null && (feedItemList = c0mef.LIZIZ) != null && (items = feedItemList.getItems()) != null) {
            int i = 0;
            for (Object obj : items) {
                int i2 = i + 1;
                if (i < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                DataUtils.LJFF((Aweme) obj);
                i = i2;
            }
            return Unit.INSTANCE;
        }
        return null;
    }

    public static final Object call$20(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        C2262601DaR c2262601DaR = (C2262601DaR) aCallableS400S0100000_13.l0;
        if (c2262601DaR != null) {
            FeedItemList feedItemListLIZIZ = C2262451DaC.LIZIZ(c2262601DaR);
            if (feedItemListLIZIZ != null) {
                feedItemListLIZIZ.setFetchType(c2262601DaR.LIZ);
                List<Aweme> items = feedItemListLIZIZ.getItems();
                if (items != null) {
                    for (Aweme aweme : items) {
                        LogPbBean logPb = feedItemListLIZIZ.getLogPb();
                        Intrinsics.checkNotNull(logPb);
                        aweme.setRequestId(logPb.getImprId());
                    }
                    return feedItemListLIZIZ;
                }
                return feedItemListLIZIZ;
            }
            return feedItemListLIZIZ;
        }
        return null;
    }

    public static final Object call$4(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        IMUserRepository.LJJIII((IMUser) aCallableS400S0100000_13.l0);
        C1754270vdu.LJFF().LJIJJLI((IMUser) aCallableS400S0100000_13.l0);
        C0FF8 c0ff8 = new C0FF8();
        c0ff8.LIZ.LIZ = ((IMUser) aCallableS400S0100000_13.l0).getUid();
        c0ff8.LIZ.LIZIZ = ((IMUser) aCallableS400S0100000_13.l0).getSecUid();
        UserRequestParam userRequestParam = c0ff8.LIZ;
        userRequestParam.LJ = "PushEnterChatStrategy-preloadUser";
        return IMUserRepository.LJIILJJIL(userRequestParam, null);
    }

    public static final Object call$6(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        String source;
        String str;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        ShareUserContent shareUserContent = (ShareUserContent) aCallableS400S0100000_13.l0;
        if (shareUserContent != null) {
            source = shareUserContent.getSource();
        } else {
            source = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("card_type", source);
        ShareUserContent shareUserContent2 = (ShareUserContent) aCallableS400S0100000_13.l0;
        if (shareUserContent2 != null && shareUserContent2.getType() == 2502) {
            str = "ai_role";
        } else {
            str = "page";
        }
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, str);
        C1866710yZG.LJFF("im_share_card_click", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public static final Object call$7(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        List<Message> list = (List) aCallableS400S0100000_13.l0;
        if (list != null) {
            for (Message message : list) {
                if (!ImAddCardShowAndClickMobSettings.LIZ()) {
                    C1724700usD.LJIILIIL(message);
                }
            }
            return null;
        }
        return null;
    }

    public static final Object call$9(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        String source;
        String str;
        InterfaceC559030LpS interfaceC559030LpSLIZLLL = C1866710yZG.LIZLLL();
        ShareUserContent shareUserContent = (ShareUserContent) aCallableS400S0100000_13.l0;
        if (shareUserContent != null) {
            source = shareUserContent.getSource();
        } else {
            source = null;
        }
        C1849320y7D c1849320y7D = (C1849320y7D) interfaceC559030LpSLIZLLL;
        c1849320y7D.LJJIFFI("card_type", source);
        ShareUserContent shareUserContent2 = (ShareUserContent) aCallableS400S0100000_13.l0;
        if (shareUserContent2 != null && shareUserContent2.getType() == 2502) {
            str = "ai_role";
        } else {
            str = "page";
        }
        c1849320y7D.LJJIFFI(PushMessageHelper.MESSAGE_TYPE, str);
        C1866710yZG.LJFF("im_share_card_click", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0079  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$17(Y.ACallableS400S0100000_13 r6) {
        /*
            java.lang.Object r0 = r6.l0
            java.util.List r0 = (java.util.List) r0
            java.util.Iterator r6 = r0.iterator()
        L8:
            boolean r0 = r6.hasNext()
            if (r0 == 0) goto L7c
            java.lang.Object r3 = r6.next()
            X.0Elt r3 = (X.C378460Elt) r3
            X.0LsU r0 = X.C560950LsY.LIZ
            if (r3 == 0) goto L8
            java.lang.String r1 = r3.LIZ
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 != 0) goto L8
            java.lang.String r2 = X.C1754620veT.LIZJ(r1)
            boolean r0 = android.text.TextUtils.isEmpty(r2)
            if (r0 != 0) goto L8
            X.14qf r1 = X.C1723450uqC.LIZ()
            r0 = 0
            com.bytedance.im.core.model.Conversation r5 = r1.LJIILL(r2, r0)
            if (r5 == 0) goto L8
            int r4 = r3.LIZIZ
            int r3 = r3.LIZJ
            java.util.HashSet<X.0LsW> r0 = X.C560950LsY.LIZJ
            X.0LsU r2 = X.C560950LsY.LIZ
            boolean r0 = r0.contains(r2)
            if (r0 == 0) goto L8
            r2.getClass()
            r1 = 2
            r0 = 1
            if (r4 != r1) goto L6b
            java.lang.String r1 = "1-互关"
        L4c:
            java.util.HashSet r0 = r5.getLabelSet()
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L8
            r2.LIZ(r5, r1)
            X.14qf r2 = X.C1723450uqC.LIZ()
            java.util.ArrayList r1 = new java.util.ArrayList
            r1.<init>()
            r1.add(r5)
            java.lang.String r0 = "updateRelationLabel"
            r2.LIZIZ(r0, r1)
            goto L8
        L6b:
            if (r4 != r0) goto L72
            if (r3 != 0) goto L79
            java.lang.String r1 = "1-仅我关注对方"
            goto L4c
        L72:
            if (r4 != 0) goto L79
            if (r3 != r0) goto L79
            java.lang.String r1 = "1-仅对方关注我"
            goto L4c
        L79:
            java.lang.String r1 = "1-无关注"
            goto L4c
        L7c:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS400S0100000_13.call$17(Y.ACallableS400S0100000_13):java.lang.Object");
    }

    public static final Object call$24(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        String string;
        int iIntValue;
        Integer num;
        Object obj = ((Map) aCallableS400S0100000_13.l0).get("aid");
        if (obj == null || (string = obj.toString()) == null) {
            string = "";
        }
        Object obj2 = ((Map) aCallableS400S0100000_13.l0).get("action_type");
        if ((obj2 instanceof Integer) && (num = (Integer) obj2) != null) {
            iIntValue = num.intValue();
        } else {
            iIntValue = 1;
        }
        C565360Lzf c565360LzfLIZ = C565370Lzg.LIZ((Map) aCallableS400S0100000_13.l0);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put(string, c565360LzfLIZ);
        C5620020x c5620020x = new C5620020x(linkedHashMap, iIntValue);
        WatchLaterApi.LIZ.getClass();
        return WatchLaterApi.Companion.LIZJ.upsertWatchLaterDataTask(c5620020x).getResult();
    }

    public static final Object call$25(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        Set<Integer> set = C571090MLg.LIZ;
        String content = ((Message) aCallableS400S0100000_13.l0).getContent();
        Intrinsics.checkNotNullExpressionValue(content, "getContent(...)");
        JSONObject jSONObjectLJIIIIZZ = C571090MLg.LJIIIIZZ(content);
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("from_uid", String.valueOf(((Message) aCallableS400S0100000_13.l0).getSender()));
        c1849320y7D.LJJIFFI("to_uid", String.valueOf(C1754620veT.LJ(((Message) aCallableS400S0100000_13.l0).getConversationId())));
        c1849320y7D.LJJIFFI("component_type", C571090MLg.LIZJ(jSONObjectLJIIIIZZ, (Message) aCallableS400S0100000_13.l0));
        c1849320y7D.LJJIFFI("component_id", C571090MLg.LIZIZ(jSONObjectLJIIIIZZ, (Message) aCallableS400S0100000_13.l0));
        C1866710yZG.LJFF("show_company_message", c1849320y7D.builder());
        return Unit.INSTANCE;
    }

    public static final Object call$3(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        AbsHotStartRefreshComponent absHotStartRefreshComponent = (AbsHotStartRefreshComponent) aCallableS400S0100000_13.l0;
        eventMapBuilderNewBuilder.appendParam("enter_from", "homepage_square");
        eventMapBuilderNewBuilder.appendParam("refresh_method", "auto");
        eventMapBuilderNewBuilder.appendParam("from_scene", absHotStartRefreshComponent.LJJIIJZLJL());
        eventMapBuilderNewBuilder.appendParam("process_id", C2VariableStore.INSTANCE.getProcessId("homepage_square"));
        eventMapBuilderNewBuilder.appendParam("dual_scene_enter_method", C2VariableStore.LJIIJJI("homepage_square"));
        TrackerAttributionWrapper.mobClickHelperOnEventV3("refresh_homepage_hot", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.AbsHotStartRefreshComponent", "com.ss.android.ugc.aweme.c2recommend.newarchitecture.component.business.AbsHotStartRefreshComponent$mobRefresh$1", "call", "()V", "0");
        return Unit.INSTANCE;
    }

    public static final Object call$5(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        String str;
        String str2;
        Message message = (Message) aCallableS400S0100000_13.l0;
        Pair[] pairArr = new Pair[3];
        if (message.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
            str = "group";
        } else {
            str = "private";
        }
        pairArr[0] = TuplesKt.to("chat_type", str);
        if (message.isSelf()) {
            str2 = "sender";
        } else {
            str2 = "receiver";
        }
        pairArr[1] = TuplesKt.to("warning_user_type", str2);
        String strLJIIL = C1729600v07.LJIIL(message);
        if (strLJIIL == null) {
            strLJIIL = "";
        }
        pairArr[2] = TuplesKt.to("message_risk_type", strLJIIL);
        C1866710yZG.LJFF("risk_message_warning_show", MapsKt__MapsKt.mutableMapOf(pairArr));
        return null;
    }

    public static final Object call$8(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        Map<String, String> mapLJ;
        List<Message> list = (List) aCallableS400S0100000_13.l0;
        if (list != null) {
            for (Message message : list) {
                if (ImAddCardShowAndClickMobSettings.LIZ()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("yyyyyyyyyyy track ");
                    sb.append(message.getMsgId());
                    IMLog.LIZ(StringBuilderCache.release(sb));
                    if (ImAddCardShowAndClickMobSettings.LIZ() && message.getMsgType() != 110 && !message.isRecalled() && (mapLJ = C1724700usD.LJ(message, "show", null)) != null) {
                        C1866710yZG.LJFF("im_card_show_native", mapLJ);
                    }
                }
            }
        }
        return null;
    }

    public static final Object call$10(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        String strLJFF;
        int iIntValue;
        StrangerLabelInfoContent strangerLabelInfoContent = new StrangerLabelInfoContent();
        try {
            C964080b5P c964080b5P = (C964080b5P) C20437514rK.LIZ(C964080b5P.class, ((IMUser) aCallableS400S0100000_13.l0).getUserLabelInfo());
            if (c964080b5P != null) {
                Integer numLJ = c964080b5P.LJ();
                String str = "";
                if ((numLJ == null || numLJ.intValue() != 5) && (strLJFF = c964080b5P.LJFF()) != null && strLJFF.length() > 0) {
                    String strLJFF2 = c964080b5P.LJFF();
                    if (strLJFF2 == null) {
                        strLJFF2 = "";
                    }
                    strangerLabelInfoContent.setRelationTag(strLJFF2);
                }
                Integer numLIZJ = c964080b5P.LIZJ();
                if (numLIZJ != null && numLIZJ.intValue() > 0) {
                    Integer numLIZJ2 = c964080b5P.LIZJ();
                    if (numLIZJ2 != null) {
                        iIntValue = numLIZJ2.intValue();
                    } else {
                        iIntValue = -1;
                    }
                    strangerLabelInfoContent.setGender(iIntValue);
                }
                String strLIZ = c964080b5P.LIZ();
                if (strLIZ != null && strLIZ.length() > 0) {
                    InterfaceC576910MdC socialCommon = PlatformAbility.LIZIZ.getSocialCommon();
                    String strLIZ2 = c964080b5P.LIZ();
                    if (strLIZ2 == null) {
                        strLIZ2 = "";
                    }
                    strangerLabelInfoContent.setAge(socialCommon.LIZJ(strLIZ2));
                }
                String strLIZIZ = c964080b5P.LIZIZ();
                if (strLIZIZ != null && strLIZIZ.length() > 0) {
                    String strLIZIZ2 = c964080b5P.LIZIZ();
                    if (strLIZIZ2 != null) {
                        str = strLIZIZ2;
                    }
                    strangerLabelInfoContent.setCity(str);
                }
                strangerLabelInfoContent.setAvatar(((IMUser) aCallableS400S0100000_13.l0).getAvatarThumb());
                strangerLabelInfoContent.setNickname(((IMUser) aCallableS400S0100000_13.l0).getNickName());
                InterfaceC557060LmH.LIZ.getClass();
                C0MPA.LIZ();
                Message.Builder builderLIZ = C20437114rG.LIZIZ.LIZ();
                builderLIZ.msgType(9986);
                builderLIZ.content(C20437514rK.LIZIZ(strangerLabelInfoContent));
                Message messageBuild = builderLIZ.build();
                messageBuild.setMsgStatus(2);
                return messageBuild;
            }
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.bu.cha.roo.vie1.UserLabelInfoViewModel$getLabelCardMessage$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            IMLog.LIZJ("the exception is " + e);
            return null;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x00c7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$14(Y.ACallableS400S0100000_13 r16) throws java.lang.Throwable {
        /*
            long r13 = java.lang.System.currentTimeMillis()
            com.ss.android.ugc.aweme.im.service.utils.IMModuleTag r5 = com.ss.android.ugc.aweme.im.service.utils.IMModuleTag.IM_MEDIA
            java.lang.String r0 = "videoPreHandle start"
            r4 = 0
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r5, r0, r4)
            r1 = r16
            java.lang.Object r2 = r1.l0
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.service.model.MediaModel
            if (r0 == 0) goto Ldb
            com.ss.android.ugc.aweme.im.service.model.MediaModel r2 = (com.ss.android.ugc.aweme.im.service.model.MediaModel) r2
            boolean r0 = r2.isVideo()
            if (r0 == 0) goto L9a
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.im.service.model.MediaModel r0 = (com.ss.android.ugc.aweme.im.service.model.MediaModel) r0
            int r3 = r0.getWidth()
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.im.service.model.MediaModel r0 = (com.ss.android.ugc.aweme.im.service.model.MediaModel) r0
            int r2 = r0.getHeight()
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.im.service.model.MediaModel r0 = (com.ss.android.ugc.aweme.im.service.model.MediaModel) r0
            java.lang.String r6 = r0.getFilePath()
        L34:
            if (r6 == 0) goto L9a
            int r0 = r6.length()
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper r7 = com.ss.android.ugc.aweme.im.sdk.media.utils.MediaHelper.INSTANCE
            java.lang.Object r1 = r1.l0
            r0 = 8
            java.lang.String r7 = r7.getAvailableUploadPath(r1, r0)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "videoPreHandle availableUploadPath "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r5, r0, r4)
            java.lang.String r1 = X.C0IF4.LIZIZ(r7)
            if (r1 == 0) goto Lc7
            int r0 = r1.length()
            if (r0 == 0) goto Lc7
            java.lang.String r8 = com.ss.android.ugc.aweme.im.business.mediaselectpage.sender.ImMediaPreHandleManager.LIZ(r1)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "videoPreHandle videoPath "
            r1.append(r0)
            r1.append(r6)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r5, r0, r4)
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "videoPreHandle filePathName "
            r1.append(r0)
            r1.append(r8)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r5, r0, r4)
            boolean r0 = X.C1900090zR6.LIZ(r8)
            if (r0 == 0) goto L9d
            java.lang.String r0 = "videoPreHandle checkFileExists"
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r5, r0, r4)
        L9a:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE
            return r0
        L9d:
            kotlin.jvm.internal.Ref$IntRef r15 = new kotlin.jvm.internal.Ref$IntRef
            r15.<init>()
            r10 = 1280(0x500, float:1.794E-42)
            r0 = 720(0x2d0, float:1.009E-42)
            if (r3 <= r2) goto Lc4
            r15.element = r10
            r10 = 720(0x2d0, float:1.009E-42)
        Lac:
            com.im.platform.PlatformAbility r0 = com.im.platform.PlatformAbility.LIZIZ
            X.0vPD r6 = r0.getAvTools()
            if (r7 != 0) goto Lb6
            java.lang.String r7 = ""
        Lb6:
            int r9 = r15.element
            kotlin.jvm.internal.ALambdaS14S1100100_12 r11 = new kotlin.jvm.internal.ALambdaS14S1100100_12
            r16 = 2
            r12 = r8
            r11.<init>(r12, r13, r15, r16)
            r6.getImVideoFirstFramePath(r7, r8, r9, r10, r11)
            goto L9a
        Lc4:
            r15.element = r0
            goto Lac
        Lc7:
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "videoPreHandle fileFastMD5 isNullOrEmpty "
            r1.append(r0)
            r1.append(r7)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.ss.android.ugc.aweme.im.service.utils.IMLog2.LJIIJ(r5, r0, r4)
            goto L9a
        Ldb:
            boolean r0 = r2 instanceof com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam
            if (r0 == 0) goto L9a
            com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam r2 = (com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam) r2
            int r3 = r2.getWidth()
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam r0 = (com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam) r0
            int r2 = r0.getHeight()
            java.lang.Object r0 = r1.l0
            com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam r0 = (com.ss.android.ugc.aweme.im.sdk.chat.media.video.VideoParam) r0
            java.lang.String r6 = r0.getVideoPath()
            goto L34
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS400S0100000_13.call$14(Y.ACallableS400S0100000_13):java.lang.Object");
    }

    public static final Object call$19(ACallableS400S0100000_13 aCallableS400S0100000_13) {
        Lazy lazy = IMShareVideoIdsHelper.LIZ;
        List<IMContact> contacts = ((C1847130y3g) aCallableS400S0100000_13.l0).LJ;
        Intrinsics.checkNotNullParameter(contacts, "contacts");
        for (IMContact iMContact : contacts) {
            boolean z = iMContact instanceof IMUser;
            Lazy lazy2 = IMShareVideoIdsHelper.LIZ;
            if (z) {
                IMUser iMUser = (IMUser) iMContact;
                if (iMUser.getFollowStatus() == 2) {
                    if (IMShareVideoIdsHelper.LIZ().containsKey(iMUser.getUid())) {
                        IMShareVideoIdsHelper.LIZ().remove(iMUser.getUid());
                    }
                    IMShareVideoIdsHelper.LIZ().put(iMUser.getUid(), 0);
                }
            } else if (iMContact instanceof IMConversation) {
                IMConversation iMConversation = (IMConversation) iMContact;
                if (iMConversation.getConversationType() == IMEnum.ConversationType.GROUP_CHAT) {
                    if (IMShareVideoIdsHelper.LIZ().containsKey(iMConversation.getConversationId())) {
                        IMShareVideoIdsHelper.LIZ().remove(iMConversation.getConversationId());
                    }
                    IMShareVideoIdsHelper.LIZ().put(iMConversation.getConversationId(), 1);
                }
            }
        }
        C1754050vdY c1754050vdYLJ = C1754050vdY.LJ();
        LinkedHashMap linkedHashMapLIZ = IMShareVideoIdsHelper.LIZ();
        c1754050vdYLJ.getClass();
        try {
            c1754050vdYLJ.LIZ.storeString("shareVideoFriendsIds", GsonUtil.LJIIJJI(linkedHashMapLIZ));
            return null;
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.i.sd.ut.ims", "seshviids", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return null;
        }
    }

    public static final Object call$22(ACallableS400S0100000_13 aCallableS400S0100000_13) throws JSONException {
        boolean z;
        final boolean z2;
        ((IMDBRepairActivity) aCallableS400S0100000_13.l0).setNeedContinueRepair(false);
        IMDBRepairActivity iMDBRepairActivity = (IMDBRepairActivity) aCallableS400S0100000_13.l0;
        iMDBRepairActivity.setNeedRepair(iMDBRepairActivity.getRepairModel().LJIIIIZZ(false));
        int i = 1;
        if (!((IMDBRepairActivity) aCallableS400S0100000_13.l0).getNeedRepair()) {
            IMDBRepairActivity iMDBRepairActivity2 = (IMDBRepairActivity) aCallableS400S0100000_13.l0;
            iMDBRepairActivity2.setNeedRepair(iMDBRepairActivity2.getRepairModel().LJIIIIZZ(true));
            IMDBRepairActivity iMDBRepairActivity3 = (IMDBRepairActivity) aCallableS400S0100000_13.l0;
            iMDBRepairActivity3.setNeedContinueRepair(iMDBRepairActivity3.getNeedRepair());
            z = true;
        } else {
            z = false;
        }
        IMDBRepairActivity iMDBRepairActivity4 = (IMDBRepairActivity) aCallableS400S0100000_13.l0;
        iMDBRepairActivity4.setStatus(iMDBRepairActivity4.getRepairModel().LIZJ());
        ((IMDBRepairActivity) aCallableS400S0100000_13.l0).getStatus().put("need_repair", ((IMDBRepairActivity) aCallableS400S0100000_13.l0).getNeedRepair());
        ((IMDBRepairActivity) aCallableS400S0100000_13.l0).getStatus().put("continue_repair", z);
        final boolean zLJJIII = ((IMDBRepairActivity) aCallableS400S0100000_13.l0).getRepairModel().LJJIII();
        android.util.Pair<Long, Long> pairLJJJJZ = ((IMDBRepairActivity) aCallableS400S0100000_13.l0).getRepairModel().LJJJJZ(IMDBReconstructSetting.getReconstructMinFreeSpace());
        if (((Number) pairLJJJJZ.first).longValue() >= ((Number) pairLJJJJZ.second).longValue()) {
            z2 = true;
        } else {
            z2 = false;
        }
        Intent intent = ((IMDBRepairActivity) aCallableS400S0100000_13.l0).getIntent();
        if (intent != null) {
            i = 1 ^ (intent.hasExtra("from") ? 1 : 0);
        }
        IMDBRepairActivity iMDBRepairActivity5 = (IMDBRepairActivity) aCallableS400S0100000_13.l0;
        try {
            IMModuleTag iMModuleTag = IMModuleTag.DBRepair;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("enterRepairPageV1 needRepair=");
            sb.append(iMDBRepairActivity5.getNeedRepair());
            sb.append(" isContinueRepair=");
            sb.append(z);
            sb.append(" enterFrom=");
            sb.append(i);
            IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.set.ui.IMDBRepairActivity$onResume$1", "cal", "java/lang/Throwable", ProfileManager.VERSION);
        }
        C562570LvA c562570LvA = IMDBRepairActivity.Companion;
        JSONObject status = ((IMDBRepairActivity) aCallableS400S0100000_13.l0).getStatus();
        c562570LvA.getClass();
        C562570LvA.LIZ(0, i, 0, status);
        final IMDBRepairActivity iMDBRepairActivity6 = (IMDBRepairActivity) aCallableS400S0100000_13.l0;
        return Boolean.valueOf(iMDBRepairActivity6.refreshHandler.post(new Runnable() { // from class: X.0Lv4
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                iMDBRepairActivity6.initPage(zLJJIII, z2);
            }
        }));
    }

    public ACallableS400S0100000_13(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public ACallableS400S0100000_13(Map map, int i) {
        this.$t = i;
        if (21 - i != 0) {
            this.l0 = map;
        } else {
            this.l0 = map;
        }
    }
}
