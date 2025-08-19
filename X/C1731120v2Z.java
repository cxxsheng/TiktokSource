package X;

import X.C1734760v8R;
import android.content.Context;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.im.core.model.Conversation;
import com.bytedance.im.core.model.Message;
import com.bytedance.scene.Scene;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.RipsScene;
import com.ss.android.ugc.aweme.base.model.UrlModel;
import com.ss.android.ugc.aweme.emoji.base.BaseEmoji;
import com.ss.android.ugc.aweme.emoji.mob.EmojiBusinessMobHelper;
import com.ss.android.ugc.aweme.emoji.model.Emoji;
import com.ss.android.ugc.aweme.emoji.service.EmojiServiceProxy;
import com.ss.android.ugc.aweme.emoji.shop.Author;
import com.ss.android.ugc.aweme.emoji.similaremoji.EmojiDetailParams;
import com.ss.android.ugc.aweme.im.business.chat.feature.input.panel.PanelApi;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.IMEmojiCollectBlockSetting;
import com.ss.android.ugc.aweme.im.sdk.chat.SessionInfo;
import com.ss.android.ugc.aweme.im.sdk.chat.model.AudioEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.CloneXEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.EmojiContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.StickerEmojiContent;
import com.ss.android.ugc.aweme.im.sdk.core.ConversationExtKt;
import com.ss.android.ugc.aweme.im.sdk.core.IMUserRepository;
import com.ss.android.ugc.aweme.im.sdk.core.UserRequestParam;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.sub.emoji.IXEmojiBiz$LongClickOption;
import com.ss.android.ugc.aweme.im.service.sub.emoji.XEmojiBiz;
import com.ss.android.ugc.aweme.rips.RipsDslKt;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function5;
import kotlin.jvm.internal.ALambdaS918S0100000_34;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;

/* renamed from: X.0v2Z, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1731120v2Z {
    public static final /* synthetic */ int LIZ = 0;

    public static boolean LIZ(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(baseContent instanceof EmojiContent)) {
            return false;
        }
        if (message.getMsgType() == 5) {
            int[] iArr = IMEmojiCollectBlockSetting.LIZ;
            if (!(!ArraysKt___ArraysKt.contains((int[]) IMEmojiCollectBlockSetting.LIZIZ.getValue(), baseContent.getType()))) {
                return false;
            }
            if (C1729600v07.LJJI(message)) {
                return message.isSuccessOrNormal();
            }
            return true;
        }
        if (!(baseContent instanceof StickerEmojiContent) || message.getMsgType() != 51 || baseContent.getType() != 5101) {
            return false;
        }
        Lazy lazy = XEmojiBiz.LIZ;
        return XEmojiBiz.LIZIZ(IXEmojiBiz$LongClickOption.COLLECT);
    }

    public static boolean LIZIZ(Message message, BaseContent baseContent) {
        Intrinsics.checkNotNullParameter(message, "message");
        if (!(baseContent instanceof EmojiContent)) {
            return false;
        }
        if (message.getMsgType() == 5) {
            int i = ((EmojiContent) baseContent).stickerType;
            if (i == 19 || i == 23) {
                return true;
            }
            int[] iArr = IMEmojiCollectBlockSetting.LIZ;
            if (!(!ArraysKt___ArraysKt.contains((int[]) IMEmojiCollectBlockSetting.LIZIZ.getValue(), r5.getType()))) {
                return false;
            }
            if (C1729600v07.LJJI(message)) {
                return message.isSuccessOrNormal();
            }
            return true;
        }
        if (!(baseContent instanceof StickerEmojiContent) || message.getMsgType() != 51 || baseContent.getType() != 5101) {
            return false;
        }
        Lazy lazy = XEmojiBiz.LIZ;
        return XEmojiBiz.LIZIZ(IXEmojiBiz$LongClickOption.COLLECT);
    }

    public static EmojiContent LJFF(EmojiContent emojiContent, Message msg) {
        Class cls;
        Intrinsics.checkNotNullParameter(msg, "msg");
        if ((emojiContent != null || (emojiContent = (EmojiContent) CommonExtKt.LJJJZ(msg, EmojiContent.class, true)) != null) && !(emojiContent instanceof AudioEmojiContent) && !(emojiContent instanceof StickerEmojiContent) && !(emojiContent instanceof CloneXEmojiContent)) {
            int type = emojiContent.getType();
            if (type != 511) {
                if (type != 514) {
                    if (type == 5101) {
                        cls = StickerEmojiContent.class;
                    }
                } else {
                    cls = AudioEmojiContent.class;
                }
            } else {
                cls = CloneXEmojiContent.class;
            }
            emojiContent = (EmojiContent) CommonExtKt.LJJJZ(msg, cls, false);
            if (!Intrinsics.areEqual(emojiContent, msg.getContentObj())) {
                msg.setContentObj(emojiContent);
            }
        }
        return emojiContent;
    }

    public static boolean LJ(Integer num, SessionInfo mSessionInfo) {
        Intrinsics.checkNotNullParameter(mSessionInfo, "mSessionInfo");
        if (num == null || (num.intValue() != 15 && num.intValue() != 16 && num.intValue() != 12)) {
            if (mSessionInfo.getEnterFrom() == 2) {
                return true;
            }
            if (mSessionInfo.isGroupChat() || mSessionInfo.isThreadChat() || mSessionInfo.isConsultChat()) {
                return false;
            }
            if (mSessionInfo.isAuthorSupporterChat() && (C1709030uSw.LIZ & 4) == 4) {
                return false;
            }
            long jLJ = C1754620veT.LJ(mSessionInfo.getConversationId());
            C0FF8 c0ff8 = new C0FF8();
            c0ff8.LIZ.LIZ = String.valueOf(jLJ);
            c0ff8.LIZ.LIZIZ = ConversationExtKt.LJIJI(mSessionInfo.getConversationId());
            c0ff8.LIZIZ(UserRequestParam.Scene.CACHE_DB);
            UserRequestParam userRequestParam = c0ff8.LIZ;
            userRequestParam.LJ = "InputViewAb-isDisableSendPhoto";
            IMUser iMUserLJJIFFI = IMUserRepository.LJJIFFI(userRequestParam);
            if (ConversationExtKt.LLJJJIL(iMUserLJJIFFI)) {
                return false;
            }
            if (iMUserLJJIFFI != null) {
                if (iMUserLJJIFFI.getFollowStatus() != 2 && !C568800MCl.LJI(iMUserLJJIFFI)) {
                    return true;
                }
            } else {
                return true;
            }
        }
        return false;
    }

    public static void LIZJ(EmojiContent emojiContent, long j, String str, String enterMethod, Map map) {
        long id;
        Long longOrNull;
        long id2;
        Long longOrNull2;
        Intrinsics.checkNotNullParameter(emojiContent, "emojiContent");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Emoji emojiLIZ = C1734430v7u.LIZ(emojiContent);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Object obj = ((HashMap) map).get("enter_from");
        if (obj == null) {
            obj = "chat";
        }
        linkedHashMap.put("enter_from", obj);
        linkedHashMap.put("enter_method", enterMethod);
        String str2 = emojiContent.emojiType;
        String str3 = "";
        if (str2 == null) {
            str2 = "";
        }
        linkedHashMap.put("emoji_type", str2);
        linkedHashMap.put("chat_type", str);
        String singleHeyCanId = emojiLIZ.getSingleHeyCanId();
        if (singleHeyCanId == null) {
            singleHeyCanId = String.valueOf(emojiLIZ.getId());
        }
        linkedHashMap.put("emoji_id", singleHeyCanId);
        linkedHashMap.put("emoji_set_id", String.valueOf(emojiLIZ.getResourcesId()));
        linkedHashMap.put("to_user_id", String.valueOf(j));
        Object obj2 = ((HashMap) map).get("conversation_id");
        if (obj2 == null) {
            obj2 = "";
        }
        linkedHashMap.put("conversation_id", obj2);
        String str4 = emojiContent.emojiSource;
        if (str4 != null) {
            str3 = str4;
        }
        linkedHashMap.put("emoji_source", str3);
        EmojiServiceProxy.get().LJIILLIIL();
        if (C1741480vJH.LIZ.LJI(emojiLIZ, linkedHashMap, true)) {
            if (j > 0) {
                Lazy lazy = EmojiBusinessMobHelper.LIZ;
                String strValueOf = String.valueOf(j);
                String singleHeyCanId2 = emojiLIZ.getSingleHeyCanId();
                if (singleHeyCanId2 != null && (longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(singleHeyCanId2)) != null) {
                    id2 = longOrNull2.longValue();
                } else {
                    id2 = emojiLIZ.getId();
                }
                EmojiBusinessMobHelper.LJIILIIL(true, "chat", "", "", strValueOf, "private", Long.valueOf(id2), enterMethod, emojiContent.emojiType, enterMethod);
                return;
            }
            Lazy lazy2 = EmojiBusinessMobHelper.LIZ;
            String singleHeyCanId3 = emojiLIZ.getSingleHeyCanId();
            if (singleHeyCanId3 != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(singleHeyCanId3)) != null) {
                id = longOrNull.longValue();
            } else {
                id = emojiLIZ.getId();
            }
            EmojiBusinessMobHelper.LJIILIIL(true, "chat", "", "", "", "group", Long.valueOf(id), enterMethod, emojiContent.emojiType, enterMethod);
        }
    }

    public static void LIZLLL(Context context, String str, EmojiContent emojiContent, final String chatType, String enterMethod, boolean z, long j, long j2, long j3, Function0 function0, LifecycleOwner lifecycleOwner, boolean z2, Long l, String enterFrom, int i) {
        String strLJJJI;
        Integer numValueOf;
        String conversationId;
        long j4;
        long jLongValue;
        Integer numValueOf2;
        int iIntValue;
        boolean z3;
        String str2 = str;
        boolean z4 = z2;
        Function0 function02 = function0;
        long j5 = j3;
        if ((i & 256) != 0) {
            j5 = 0;
        }
        if ((i & 512) != 0) {
            function02 = null;
        }
        if ((i & 2048) != 0) {
            z4 = true;
        }
        if ((i & 4096) != 0) {
            l = null;
        }
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(emojiContent, "emojiContent");
        Intrinsics.checkNotNullParameter(chatType, "chatType");
        Intrinsics.checkNotNullParameter(enterMethod, "enterMethod");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        if (emojiContent.getType() != 507) {
            Conversation conversationLJI = C1723450uqC.LIZ().LJI(Long.valueOf(j2));
            final PanelApi panelApi = (PanelApi) RipsDslKt.getRipsService(context, PanelApi.class, RipsScene.ChatRoom);
            Emoji emoji = C1734430v7u.LIZ(emojiContent);
            Function5<BaseEmoji, Author, Long, Integer, String, Unit> function5 = new Function5<BaseEmoji, Author, Long, Integer, String, Unit>() { // from class: com.ss.android.ugc.aweme.im.business.danmuemojipage.EmojiUtils$goEmojiDetailDialog$sendEmojiCallback$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(5);
                }

                @Override // kotlin.jvm.functions.Function5
                public /* bridge */ /* synthetic */ Unit invoke(BaseEmoji baseEmoji, Author author, Long l2, Integer num, String str3) {
                    PanelApi panelApi2;
                    PanelApi panelApi3;
                    BaseEmoji baseEmoji2 = baseEmoji;
                    Author author2 = author;
                    long jLongValue2 = l2.longValue();
                    int iIntValue2 = num.intValue();
                    String str4 = str3;
                    Intrinsics.checkNotNullParameter(baseEmoji2, "baseEmoji");
                    if (baseEmoji2.LIZ()) {
                        Emoji detailEmoji = baseEmoji2.getDetailEmoji();
                        C1734760v8R c1734760v8R = null;
                        UrlModel urlModel = null;
                        if (detailEmoji != null) {
                            C1734760v8R c1734760v8R2 = new C1734760v8R();
                            c1734760v8R2.LJIILL(detailEmoji.getId());
                            c1734760v8R2.LJIIL = detailEmoji.getSearchKeyword();
                            Author author3 = new Author();
                            author3.setSecUid(detailEmoji.getAuthorId());
                            c1734760v8R2.LJIILIIL(author3);
                            UrlModel staticUrl = detailEmoji.getStaticUrl();
                            if (staticUrl != null) {
                                staticUrl.setHeight(Integer.valueOf(detailEmoji.getHeight()));
                                staticUrl.setWidth(Integer.valueOf(detailEmoji.getWidth()));
                            } else {
                                staticUrl = null;
                            }
                            c1734760v8R2.LJIJI(staticUrl);
                            UrlModel animateUrl = detailEmoji.getAnimateUrl();
                            if (animateUrl != null) {
                                animateUrl.setHeight(Integer.valueOf(detailEmoji.getHeight()));
                                animateUrl.setWidth(Integer.valueOf(detailEmoji.getWidth()));
                                urlModel = animateUrl;
                            }
                            c1734760v8R2.LJIILLIIL(urlModel);
                            int stickerType = detailEmoji.getStickerType();
                            if (stickerType != 13) {
                                if (stickerType != 14) {
                                    String stickerInfoSource = detailEmoji.getStickerInfoSource();
                                    if (stickerInfoSource == null) {
                                        stickerInfoSource = "weshine";
                                    }
                                    c1734760v8R2.LJIJ(stickerInfoSource);
                                } else {
                                    c1734760v8R2.LJIJ("heycan_others");
                                    c1734760v8R2.LJIILJJIL(detailEmoji.getSingleHeyCanId());
                                }
                            } else {
                                c1734760v8R2.LJIJ("heycan_collections");
                                c1734760v8R2.LJIIZILJ(detailEmoji.getResourcesId());
                            }
                            c1734760v8R2.LJIILIIL(author2);
                            c1734760v8R2.LJIILJJIL = jLongValue2;
                            c1734760v8R2.LJIILL = iIntValue2;
                            c1734760v8R2.LJIIZILJ = str4;
                            c1734760v8R = c1734760v8R2;
                        }
                        HashMap map = new HashMap();
                        map.put("enter_from", "chat");
                        map.put("click_enter_method", "click_similar_emoji_panel");
                        if (Intrinsics.areEqual(chatType, "private")) {
                            if (c1734760v8R != null && (panelApi3 = panelApi) != null) {
                                panelApi3.sendSearchGif(c1734760v8R, false, "similar", map);
                            }
                        } else if (Intrinsics.areEqual(chatType, "group") && c1734760v8R != null && (panelApi2 = panelApi) != null) {
                            panelApi2.sendSearchGif(c1734760v8R, false, "similar", map);
                        }
                    }
                    return Unit.INSTANCE;
                }
            };
            ALambdaS918S0100000_34 aLambdaS918S0100000_34 = new ALambdaS918S0100000_34(panelApi, 688);
            HashMap<String, String> map = new HashMap<>();
            if (conversationLJI == null || (strLJJJI = ConversationExtKt.LJJJI(conversationLJI)) == null) {
                strLJJJI = "0";
            }
            map.put("group_category", strLJJJI);
            if (conversationLJI != null) {
                numValueOf = Integer.valueOf(conversationLJI.getMemberCount());
            } else {
                numValueOf = null;
            }
            map.put("group_user_cnt", String.valueOf(numValueOf));
            if (conversationLJI != null) {
                conversationId = conversationLJI.getConversationId();
            } else {
                conversationId = null;
            }
            map.put("conversation_id", String.valueOf(conversationId));
            EmojiDetailParams.Builder builder = new EmojiDetailParams.Builder();
            builder.context(context);
            builder.emoji(emoji);
            builder.callerType(0);
            builder.getClass();
            builder.LIZ.LJIIJ = chatType;
            builder.enterMethod(enterMethod);
            EmojiDetailParams emojiDetailParams = builder.LIZ;
            emojiDetailParams.LJIILJJIL = z;
            if (l != null) {
                jLongValue = l.longValue();
                j4 = 0;
            } else {
                j4 = 0;
                jLongValue = 0;
            }
            emojiDetailParams.LJJIJIIJI = Math.max(jLongValue, j4);
            EmojiDetailParams emojiDetailParams2 = builder.LIZ;
            String str3 = "";
            if (str2 == null) {
                str2 = "";
            }
            emojiDetailParams2.getClass();
            emojiDetailParams2.LJJIJIL = str2;
            if (conversationLJI != null) {
                numValueOf2 = Integer.valueOf(conversationLJI.getConversationType());
            } else {
                numValueOf2 = null;
            }
            EmojiDetailParams emojiDetailParams3 = builder.LIZ;
            if (numValueOf2 != null) {
                iIntValue = numValueOf2.intValue();
            } else {
                iIntValue = 0;
            }
            emojiDetailParams3.LJJIJ = iIntValue;
            EmojiDetailParams emojiDetailParams4 = builder.LIZ;
            emojiDetailParams4.LJIILL = j;
            emojiDetailParams4.LJIJ = j5;
            emojiDetailParams4.LJIILLIIL = j2;
            builder.LIZ.LJJII = function5;
            EmojiDetailParams emojiDetailParams5 = builder.LIZ;
            emojiDetailParams5.LJJIII = aLambdaS918S0100000_34;
            emojiDetailParams5.LJJIIJ = function02;
            if (lifecycleOwner != null) {
                emojiDetailParams5.LJJIIJZLJL = new WeakReference<>(lifecycleOwner);
            }
            builder.LIZ.LJJIIZ = z4;
            String id = String.valueOf(l);
            Intrinsics.checkNotNullParameter(id, "id");
            EmojiDetailParams emojiDetailParams6 = builder.LIZ;
            emojiDetailParams6.getClass();
            emojiDetailParams6.LJJIIZI = id;
            EmojiDetailParams emojiDetailParams7 = builder.LIZ;
            emojiDetailParams7.LJIIL = enterFrom;
            emojiDetailParams7.LJJIJL = map;
            EmojiServiceProxy.get().showEmojiDetailDialog(builder.build());
            Lazy lazy = EmojiBusinessMobHelper.LIZ;
            Intrinsics.checkNotNullParameter(emoji, "emoji");
            PlatformAbility platformAbility = PlatformAbility.LIZIZ;
            C1849320y7D c1849320y7DLJI = platformAbility.getMobEvent().LJI();
            c1849320y7DLJI.LJJIFFI("emoji_type", EmojiBusinessMobHelper.LJJIII(Integer.valueOf(emoji.getStickerType())));
            c1849320y7DLJI.LJJIFFI(Scene.SCENE_SERVICE, "chat");
            String singleHeyCanId = emoji.getSingleHeyCanId();
            if (singleHeyCanId == null) {
                singleHeyCanId = String.valueOf(emoji.getId());
            }
            c1849320y7DLJI.LJJIFFI("emoji_id", singleHeyCanId);
            c1849320y7DLJI.LJIJJLI(emoji.getResourcesId(), "emoji_set_id");
            c1849320y7DLJI.LJJIFFI("emoji_author_id", emoji.getAuthorId());
            c1849320y7DLJI.LJJIFFI("enter_method", enterMethod);
            String searchKeyword = emoji.getSearchKeyword();
            if (searchKeyword != null) {
                str3 = searchKeyword;
            }
            if (str3.length() > 0) {
                c1849320y7DLJI.LJJIFFI("search_query", str3);
            }
            platformAbility.getMobEvent().onEventV3("enter_detail_emoji", c1849320y7DLJI.builder());
            if (panelApi != null) {
                z3 = false;
                panelApi.switchPanel(-1, "goEmojiDetailDialog", false);
            } else {
                z3 = false;
            }
            PanelApi panelApiLIZ = C1710270uUw.LIZ(context);
            if (panelApiLIZ != null) {
                panelApiLIZ.switchPanel(-1, "goEmojiDetailDialog2", z3);
            }
        }
    }
}
