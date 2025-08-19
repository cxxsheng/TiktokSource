package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.text.SpannableString;
import android.text.TextUtils;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.bytedance.android.btm.api.BtmSDK;
import com.bytedance.android.btm.api.model.PageFinder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.UIUtils;
import com.bytedance.dux.toast.DuxToast;
import com.bytedance.ies.im.core.send.MessageTask;
import com.bytedance.im.core.client.callback.IRequestListener;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.IMError;
import com.bytedance.im.core.model.Message;
import com.bytedance.im.core.proto.ReferenceInfo;
import com.bytedance.im.core.utils.MsgExtKt;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.emoji.interfaces.ISmallEmojiAdapter;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.im.abtest.ABIMDetailMsgReplyFixSetting;
import com.ss.android.ugc.aweme.im.business.chat.feature.petai.PetAIMsgAtUtil;
import com.ss.android.ugc.aweme.im.sdk.abtest.ABIMBtmLogSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.LightInteractiveReplyContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.RefContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ShareAwemeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.TextContent;
import com.ss.android.ugc.aweme.im.sdk.utils.Constants;
import com.ss.android.ugc.aweme.im.service.experiment.ABIMEmojiMobOpt;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMExtensionsKt;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.profile.model.User;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0uyU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1728590uyU {
    public final Context LIZ;
    public final Fragment LIZIZ;
    public final IMUser LIZJ;
    public final IMUser LIZLLL;
    public final String LJ;
    public final Aweme LJFF;
    public final Message LJI;
    public final String LJII;
    public final String LJIIIIZZ;
    public final boolean LJIIIZ;
    public final boolean LJIIJ;
    public final boolean LJIIJJI;
    public final boolean LJIIL;
    public final boolean LJIILIIL;
    public final boolean LJIILJJIL;
    public final Function1<? super BaseContent, Unit> LJIILL;
    public final Function0<Unit> LJIILLIIL;

    public final boolean LIZ(String str) {
        int i;
        boolean z;
        if (TextUtils.isEmpty(str)) {
            UIUtils.displayToast(this.LIZ, R.string.__res_0x7f1144df);
            return true;
        }
        int length = str.length() - 1;
        int i2 = 0;
        boolean z2 = false;
        while (i2 <= length) {
            if (!z2) {
                i = i2;
            } else {
                i = length;
            }
            if (Intrinsics.compare((int) str.charAt(i), 32) <= 0) {
                z = true;
            } else {
                z = false;
            }
            if (!z2) {
                if (!z) {
                    z2 = true;
                } else {
                    i2++;
                }
            } else {
                if (!z) {
                    break;
                }
                length--;
            }
        }
        if (TextUtils.isEmpty(str.subSequence(i2, length + 1).toString())) {
            UIUtils.displayToast(this.LIZ, R.string.__res_0x7f1144e0);
            return true;
        }
        if (str.length() <= Constants.LIZIZ) {
            return false;
        }
        UIUtils.displayToast(this.LIZ, C1740710vI2.LIZJ().getResources().getString(R.string.__res_0x7f11442a));
        return true;
    }

    public final void LIZJ(String str) {
        Aweme aweme;
        IMUser iMUserLIZJ;
        String nickname;
        if (!LIZ(str)) {
            String str2 = this.LJII;
            PlatformAbility.LIZIZ.getDetailFeed().LJIIIZ();
            if (Intrinsics.areEqual(str2, "unread_video") && (iMUserLIZJ = C1733320v67.LIZJ((aweme = this.LJFF))) != null && C1733320v67.LIZIZ(iMUserLIZJ, aweme, str, null)) {
                Context context = this.LIZ;
                Context contextLIZJ = C1740710vI2.LIZJ();
                Object[] objArr = new Object[1];
                User author = this.LJFF.getAuthor();
                if (author == null || (nickname = author.getNickname()) == null) {
                    nickname = "";
                }
                objArr[0] = nickname;
                UIUtils.displayToast(context, contextLIZJ.getString(R.string.__res_0x7f11489b, objArr));
                Function0<Unit> function0 = this.LJIILLIIL;
                if (function0 != null) {
                    function0.invoke();
                }
            }
        }
    }

    public final void LIZIZ(boolean z, String str, C1728650uya c1728650uya, List<C1717130ug0> list) {
        String str2;
        String str3;
        String str4;
        String str5;
        ISmallEmojiAdapter smartAdapter = EmojiServiceProxy.get().getSmartAdapter();
        if (z) {
            str2 = "quick_reply";
        } else {
            str2 = "input_field";
        }
        LinkedHashMap<String, Integer> linkedHashMapLJ = EmojiServiceProxy.get().LJ(str);
        boolean zLIZIZ = C1717510ugc.LIZIZ(this.LIZ, str, list);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Message message = this.LJI;
        if (message != null && message.isSelf()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        linkedHashMap.put("is_sender", str3);
        if (c1728650uya != null) {
            linkedHashMap.put("rank", String.valueOf(c1728650uya.LIZIZ));
        }
        if (this.LJIIIZ) {
            str4 = "group";
        } else if (this.LJIIJ) {
            str4 = "private";
        } else {
            str4 = "";
        }
        String str6 = C1848800y6N.LIZ;
        String str7 = this.LJ;
        String emojiResourceMd5 = smartAdapter.getEmojiResourceMd5();
        if (c1728650uya != null) {
            str5 = c1728650uya.LIZ;
        } else {
            str5 = null;
        }
        C1848800y6N.LLIIZ(str7, emojiResourceMd5, linkedHashMapLJ, zLIZIZ, "chat_video_detail", str2, str4, str5, linkedHashMap);
    }

    public final void LIZLLL(String emojiText, boolean z, boolean z2, boolean z3, List list) {
        Intrinsics.checkNotNullParameter(emojiText, "emojiText");
        Message message = this.LJI;
        if (message == null) {
            LIZJ(emojiText);
            return;
        }
        if (list == null) {
            String uid = null;
            IMLog2.LJIIJ(IMModuleTag.FEED, "send msg no mentionSpans", null);
            String string = new SpannableString("").toString();
            IMUser iMUser = this.LIZJ;
            if (iMUser != null) {
                uid = iMUser.getUid();
            }
            LJ(emojiText, CollectionsKt__CollectionsJVMKt.listOf(new C1717130ug0(string, uid, 0)), this.LJI, z, z2, z3, emojiText, null);
            return;
        }
        LJ(emojiText, list, message, z, z2, z3, emojiText, null);
    }

    public final void LJ(final String str, final List<C1717130ug0> list, final Message message, final boolean z, final boolean z2, final boolean z3, final String str2, final C1728650uya c1728650uya) {
        Long lValueOf;
        IMModuleTag iMModuleTag = IMModuleTag.FEED;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("send msg  currentMsg ");
        if (message != null) {
            lValueOf = Long.valueOf(message.getMsgId());
        } else {
            lValueOf = null;
        }
        sb.append(lValueOf);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        if (message == null || MsgExtKt.LIZIZ(message) || LIZ(str)) {
            return;
        }
        if (Intrinsics.areEqual(message.getLocalExt().get("check_quote_pfp_message"), ProfileManager.VERSION)) {
            IMLog2.LJIIJ(iMModuleTag, "KEY_CHECK_QUOTE_PFP_MESSAGE 1", null);
            C1745320vPT.LIZ().LJFF(message.getMsgId(), C1723450uqC.LIZ().LJII(this.LJ), new IRequestListener<Message>() { // from class: X.0uyW
                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onFailure(IMError iMError) {
                    this.a.LJFF(str, list, message, z, z2, z3, str2, c1728650uya);
                }

                @Override // com.bytedance.im.core.client.callback.IRequestListener
                public final void onSuccess(Message message2) {
                    Message message3 = message2;
                    IMLog2.LJIIJ(IMModuleTag.FEED, "KEY_CHECK_QUOTE_PFP_MESSAGE onSuccess ", null);
                    C1728590uyU c1728590uyU = this.a;
                    String str3 = str;
                    List<C1717130ug0> list2 = list;
                    if (message3 == null) {
                        message3 = message;
                    }
                    c1728590uyU.LJFF(str3, list2, message3, z, z2, z3, str2, c1728650uya);
                }
            });
            return;
        }
        LJFF(str, list, message, z, z2, z3, str2, c1728650uya);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJFF(String text, List<C1717130ug0> editText, Message message, boolean z, boolean z2, boolean z3, String originText, C1728650uya c1728650uya) {
        TextContent textContent;
        IMUser iMUser;
        String uid;
        ReferenceInfo referenceInfoLIZ;
        String strLIZIZ;
        String str;
        String str2;
        String str3;
        String str4;
        Map<String, String> map;
        Map<String, String> map2;
        Map<String, String> map3;
        IMUser iMUser2;
        String str5 = "text";
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(editText, "editText");
        Intrinsics.checkNotNullParameter(originText, "originText");
        if (message == null || MsgExtKt.LIZIZ(message)) {
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("sendMsg() text = ");
        sb.append(text);
        IMLog.i("ReplyInputManager", StringBuilderCache.release(sb));
        if (LIZ(text)) {
            return;
        }
        LIZIZ(z, text, c1728650uya, editText);
        ArrayList arrayListLIZ = C1717520ugd.LIZ(this.LJ, editText);
        BaseContent baseContentLIZ = C576640Mcl.LIZ(message);
        if (baseContentLIZ == null) {
            TextContent textContentObtain = TextContent.obtain(text, 700, arrayListLIZ);
            Intrinsics.checkNotNullExpressionValue(textContentObtain, "obtain(...)");
            textContent = textContentObtain;
        } else if (baseContentLIZ instanceof ShareAwemeContent) {
            TextContent textContentObtain2 = TextContent.obtain(text, 700, arrayListLIZ);
            Intrinsics.checkNotNullExpressionValue(textContentObtain2, "obtain(...)");
            textContent = textContentObtain2;
        } else if (baseContentLIZ instanceof RefContent) {
            RefContent refContent = (RefContent) baseContentLIZ;
            if (refContent.getSceneType() == 8301) {
                RefContent refContentCopy = RefContent.Companion.copy(refContent, text, 6, arrayListLIZ);
                refContentCopy.setRefUid(refContent.getUser());
                textContent = refContentCopy;
            } else {
                RefContent refContentCopy2 = RefContent.Companion.copy(refContent, text, 6, arrayListLIZ);
                refContentCopy2.setRefUid(String.valueOf(message.getSender()));
                textContent = refContentCopy2;
            }
        } else if (baseContentLIZ instanceof LightInteractiveReplyContent) {
            RefContent refContentGenerateRefContent = LightInteractiveReplyContent.Companion.generateRefContent((LightInteractiveReplyContent) baseContentLIZ, text, 6, arrayListLIZ);
            refContentGenerateRefContent.setRefUid(String.valueOf(message.getSender()));
            textContent = refContentGenerateRefContent;
        } else {
            TextContent textContentObtain3 = TextContent.obtain(text, 700, arrayListLIZ);
            Intrinsics.checkNotNullExpressionValue(textContentObtain3, "obtain(...)");
            textContent = textContentObtain3;
        }
        C532230KnK.LIZIZ(textContent, message.getConversationId());
        C1724620us5 c1724620us5 = new C1724620us5();
        c1724620us5.LJIL = false;
        c1724620us5.LJJIFFI = MapsKt__MapsKt.mutableMapOf(TuplesKt.to("send_from_share", ProfileManager.VERSION));
        c1724620us5.LJIILLIIL = this.LJIIJJI;
        c1724620us5.LIZJ = this.LJIIIIZZ;
        if (message.getMsgType() != 8 && message.getMsgType() != 168 && message.getMsgType() != 77 && message.getMsgType() != 105 && message.getMsgType() != 17) {
            if (message.getMsgType() == 111) {
                c1724620us5.LIZIZ = "exchange_photo_reply_bar";
            } else if (message.getMsgType() == 116) {
                c1724620us5.LIZIZ = "exchange_video_reply_bar";
            } else {
                c1724620us5.LIZIZ = "im_message_bottom_reply_bar";
            }
        } else {
            c1724620us5.LIZIZ = "im_feed_bottom_reply_bar";
        }
        String str6 = "chat_video_detail";
        if (ABIMEmojiMobOpt.LIZ()) {
            if (this.LJIILIIL) {
                str6 = "im_item_play_page";
            }
            c1724620us5.LIZ = str6;
        } else if (this.LJIILIIL || C1708780uSX.LIZ()) {
            c1724620us5.LIZ = "chat_video_detail";
        }
        String conversationId = "";
        if (this.LJIIIZ || this.LJIIL ? (iMUser = this.LIZJ) == null || (uid = iMUser.getUid()) == null : (iMUser2 = this.LIZLLL) == null || (uid = iMUser2.getUid()) == null) {
            uid = "";
        }
        c1724620us5.LJIJJ = uid;
        if (c1724620us5.LJIJI == null) {
            c1724620us5.LJIJI = new HashMap();
        }
        if (ABIMBtmLogSetting.LIZ()) {
            if (c1724620us5.LJJII == null) {
                c1724620us5.LJJII = new LinkedHashMap();
            }
            BtmSDK btmSDK = BtmSDK.INSTANCE;
            PageFinder pageFinderVia = PageFinder.via(this.LIZIZ);
            Intrinsics.checkNotNullExpressionValue(pageFinderVia, "via(...)");
            Map<String, Object> mapCreateReportParams = btmSDK.createReportParams("a1128.b7947.c0.d0", pageFinderVia);
            Object obj = mapCreateReportParams.get("btm");
            if (obj instanceof String) {
                str2 = (String) obj;
            } else {
                str2 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str2) && (map3 = c1724620us5.LJJII) != null) {
                Intrinsics.checkNotNull(str2);
                map3.put("btm", str2);
            }
            Object obj2 = mapCreateReportParams.get("btm_pre");
            if (obj2 instanceof String) {
                str3 = (String) obj2;
            } else {
                str3 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str3) && (map2 = c1724620us5.LJJII) != null) {
                Intrinsics.checkNotNull(str3);
                map2.put("btm_pre", str3);
            }
            Object obj3 = mapCreateReportParams.get("btm_ppre");
            if (obj3 instanceof String) {
                str4 = (String) obj3;
            } else {
                str4 = null;
            }
            if (StringExtKt.isNotNullOrEmpty(str4) && (map = c1724620us5.LJJII) != null) {
                Intrinsics.checkNotNull(str4);
                map.put("btm_ppre", str4);
            }
        }
        Map<String, String> map4 = c1724620us5.LJIJI;
        Intrinsics.checkNotNull(map4);
        if (z) {
            str5 = z2 ? "outer_emoji" : "inner_emoji";
        } else if (this.LJIILIIL) {
            if (EmojiServiceProxy.get().LIZJ(originText, EmojiServiceProxy.get().LJ(originText))) {
                str5 = "emoji";
            } else if (z3) {
                str5 = "quick_text";
            }
        }
        map4.put("fast_reply_type", str5);
        if (c1728650uya != null && (str = c1728650uya.LIZ) != null) {
            Map<String, String> map5 = c1724620us5.LJIJI;
            Intrinsics.checkNotNull(map5);
            map5.put("emoji_log_id", str);
        }
        C1743650vMm c1743650vMmLIZIZ = C1743660vMn.LIZIZ(null);
        if (message.getMsgStatus() == 2 || message.getMsgStatus() == 5) {
            if (textContent instanceof TextContent) {
                referenceInfoLIZ = C576740Mcv.LIZ(message, this.LJIIIZ);
                if (referenceInfoLIZ != null) {
                    c1743650vMmLIZIZ.LIZ.LJIIJJI = referenceInfoLIZ;
                    textContent.setType(703);
                } else {
                    IMLog.i("ReplyInputManager", "getRefMsgInfo is null");
                }
            } else if (textContent instanceof RefContent) {
                ((RefContent) textContent).setRefMegId(message.getMsgId());
            }
            referenceInfoLIZ = null;
        } else {
            referenceInfoLIZ = null;
        }
        HashMap map6 = new HashMap();
        final Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        if (this.LJIIIZ || this.LJIIL || PetAIMsgAtUtil.LJI(message, z2)) {
            ArrayList arrayList = new ArrayList();
            for (C1717130ug0 c1717130ug0 : editText) {
                if (c1717130ug0.LJ() == 0 && (strLIZIZ = c1717130ug0.LIZIZ()) != null) {
                    arrayList.add(strLIZIZ);
                }
            }
            map6.put("s:mentioned_users", C0MS0.LIZ(com.xiaomi.mipush.sdk.Constants.ACCEPT_TIME_SEPARATOR_SP, arrayList));
            if ((!arrayList.isEmpty()) && C1709040uSx.LJIILL(message)) {
                PetAIMsgAtUtil.LIZJ(C1723450uqC.LIZ().LJII(message.getConversationId()), c1724620us5, map6, null, z2);
                booleanRef.element = true;
            }
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("message_enter_from", "im_item_play_page");
        C1744080vNT.LJII(c1724620us5);
        Function1<? super BaseContent, Unit> function1 = this.LJIILL;
        if (function1 != null) {
            function1.invoke(textContent);
        }
        C1731680v3T.LIZ(message);
        if (IMExtensionsKt.isNonNullOrEmpty(this.LJ)) {
            conversationId = this.LJ;
        } else if (!this.LJIIL) {
            conversationId = message.getConversationId();
        } else {
            IMLog.e("replyModel", "conversationId is null");
        }
        Long l = null;
        IMLog2.LJIIJ(IMModuleTag.FEED, "real send msg", null);
        c1743650vMmLIZIZ.LIZ.LIZIZ = conversationId;
        c1743650vMmLIZIZ.LJIIJ(textContent);
        MessageTask messageTask = c1743650vMmLIZIZ.LIZ;
        messageTask.LJFF = map6;
        messageTask.LJII = linkedHashMap;
        c1743650vMmLIZIZ.LJI(c1724620us5);
        c1743650vMmLIZIZ.LJFF(new InterfaceC1709990uUU() { // from class: X.0uyV
            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZJ(Conversation conversation, List list) {
            }

            @Override // X.InterfaceC1754480veF
            public final /* synthetic */ void LIZLLL(Conversation conversation, Message message2) {
            }

            @Override // X.InterfaceC1709990uUU
            public final /* synthetic */ void LJ(Conversation conversation, List list, Map map7) {
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZ(Conversation conversation, Message msg) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                IMLog2.LJIIJ(IMModuleTag.FEED, "reply send msg onSuccess ", null);
                String string = this.LIZ.LIZ.getString(R.string.__res_0x7f114897);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                DuxToast.showToast(this.LIZ.LIZ, string, (Drawable) null);
                Function0<Unit> function0 = this.LIZ.LJIILLIIL;
                if (function0 != null) {
                    function0.invoke();
                }
                if (booleanRef.element) {
                    PetAIMsgAtUtil.LJFF(conversation, msg, null);
                }
            }

            @Override // X.InterfaceC1709990uUU
            public final void LIZIZ(Conversation conversation, Message msg, IMError error) {
                Intrinsics.checkNotNullParameter(conversation, "conversation");
                Intrinsics.checkNotNullParameter(msg, "msg");
                Intrinsics.checkNotNullParameter(error, "error");
                IMLog.i("ReplyInputManager", "Message Send Fail!");
            }
        });
        if (ABIMDetailMsgReplyFixSetting.LIZ()) {
            if (referenceInfoLIZ != null) {
                l = referenceInfoLIZ.referenced_message_id;
            }
            EventBusWrapper.post(new C1708790uSY(l));
        }
    }

    public C1728590uyU(FragmentActivity fragmentActivity, Fragment fragment, IMUser iMUser, IMUser iMUser2, String str, Aweme aweme, Message message, String str2, String str3, boolean z, boolean z2, boolean z3, boolean z4, boolean z5, boolean z6, Function1 function1, Function0 function0) {
        this.LIZ = fragmentActivity;
        this.LIZIZ = fragment;
        this.LIZJ = iMUser;
        this.LIZLLL = iMUser2;
        this.LJ = str;
        this.LJFF = aweme;
        this.LJI = message;
        this.LJII = str2;
        this.LJIIIIZZ = str3;
        this.LJIIIZ = z;
        this.LJIIJ = z2;
        this.LJIIJJI = z3;
        this.LJIIL = z4;
        this.LJIILIIL = z5;
        this.LJIILJJIL = z6;
        this.LJIILL = function1;
        this.LJIILLIIL = function0;
    }
}
