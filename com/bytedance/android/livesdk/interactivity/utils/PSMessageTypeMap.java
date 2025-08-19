package com.bytedance.android.livesdk.interactivity.utils;

import com.bytedance.android.livesdk.interactivity.api.publicscreen.utils.PublicScreenABHelper;
import com.bytedance.android.livesdk.interactivity.api.publicscreenpanel.enums.PanelItemSymbol;
import com.bytedance.android.livesdkapi.depend.message.MessageType;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class PSMessageTypeMap {
    public static final Boolean LIZ = (Boolean) PublicScreenABHelper.LJJIL.getValue();

    public static List LIZIZ(String messageMethod) {
        Intrinsics.checkNotNullParameter(messageMethod, "messageMethod");
        if (Intrinsics.areEqual(LIZ, Boolean.FALSE) && (Intrinsics.areEqual(messageMethod, MessageType.FANS_CLUB.getWsMethod()) || Intrinsics.areEqual(messageMethod, MessageType.GIFT.getWsMethod()) || Intrinsics.areEqual(messageMethod, MessageType.GIFT_GROUP.getWsMethod()) || Intrinsics.areEqual(messageMethod, MessageType.LIKE_MESSAGE.getWsMethod()) || Intrinsics.areEqual(messageMethod, MessageType.MEMBER.getWsMethod()) || Intrinsics.areEqual(messageMethod, MessageType.SOCIAL.getWsMethod()) || Intrinsics.areEqual(messageMethod, MessageType.LUCKY_BOX.getWsMethod()))) {
            return null;
        }
        if (!Intrinsics.areEqual(messageMethod, MessageType.CHAT.getWsMethod()) && !Intrinsics.areEqual(messageMethod, MessageType.SCREEN.getWsMethod()) && !Intrinsics.areEqual(messageMethod, MessageType.PRIVILEGE_BARRAGE.getWsMethod())) {
            if (Intrinsics.areEqual(messageMethod, MessageType.VIDEO_SHARE_MESSAGE.getWsMethod())) {
                List listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.REPLY, PanelItemSymbol.OPEN_VIDEO_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.LINK_MIC, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.CREATE_CHAT_CHANNEL);
                LIZ(listMutableListOf, PanelItemSymbol.PIN_COMMENT_SYMBOL, AFLambdaS330S0000000_32.get$arr$(373));
                return listMutableListOf;
            }
            if (Intrinsics.areEqual(messageMethod, MessageType.ITEM_SHARE_MESSAGE.getWsMethod())) {
                List listMutableListOf2 = CollectionsKt__CollectionsKt.mutableListOf(PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.REPLY, PanelItemSymbol.OPEN_MICROAPP_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.LINK_MIC, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.CREATE_CHAT_CHANNEL);
                LIZ(listMutableListOf2, PanelItemSymbol.PIN_COMMENT_SYMBOL, AFLambdaS330S0000000_32.get$arr$(374));
                return listMutableListOf2;
            }
            if (Intrinsics.areEqual(messageMethod, MessageType.ROOM.getWsMethod())) {
                List listMutableListOf3 = CollectionsKt__CollectionsKt.mutableListOf(PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.CREATE_CHAT_CHANNEL);
                LIZ(listMutableListOf3, PanelItemSymbol.PIN_ROOMMESSAGE, AFLambdaS330S0000000_32.get$arr$(375));
                return listMutableListOf3;
            }
            if (Intrinsics.areEqual(messageMethod, MessageType.FANS_CLUB.getWsMethod())) {
                return CollectionsKt__CollectionsKt.listOf((Object[]) new PanelItemSymbol[]{PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.CREATE_CHAT_CHANNEL});
            }
            if (!Intrinsics.areEqual(messageMethod, MessageType.GIFT.getWsMethod()) && !Intrinsics.areEqual(messageMethod, MessageType.GIFT_GROUP.getWsMethod())) {
                if (Intrinsics.areEqual(messageMethod, MessageType.LIKE_MESSAGE.getWsMethod())) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new PanelItemSymbol[]{PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.CREATE_CHAT_CHANNEL});
                }
                if (Intrinsics.areEqual(messageMethod, MessageType.MEMBER.getWsMethod())) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new PanelItemSymbol[]{PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.CREATE_CHAT_CHANNEL});
                }
                if (Intrinsics.areEqual(messageMethod, MessageType.SOCIAL.getWsMethod())) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new PanelItemSymbol[]{PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.CREATE_CHAT_CHANNEL});
                }
                if (Intrinsics.areEqual(messageMethod, MessageType.LUCKY_BOX.getWsMethod())) {
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new PanelItemSymbol[]{PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.CREATE_CHAT_CHANNEL});
                }
                if (!Intrinsics.areEqual(messageMethod, MessageType.SECRET_CHAT.getWsMethod())) {
                    return null;
                }
                return CollectionsKt__CollectionsKt.listOf((Object[]) new PanelItemSymbol[]{PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.SECRET_CHAT, PanelItemSymbol.CREATE_CHAT_CHANNEL});
            }
            return CollectionsKt__CollectionsKt.listOf((Object[]) new PanelItemSymbol[]{PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.MARK_USER, PanelItemSymbol.CREATE_CHAT_CHANNEL});
        }
        List listMutableListOf4 = CollectionsKt__CollectionsKt.mutableListOf(PanelItemSymbol.OPEN_PROFILE_SYMBOL, PanelItemSymbol.PIN_COMMENT_SYMBOL, PanelItemSymbol.REPLY, PanelItemSymbol.MARK_USER, PanelItemSymbol.LINK_MIC, PanelItemSymbol.PUBLIC_SCREEN_STYLE_SYMBOL, PanelItemSymbol.SECRET_CHAT, PanelItemSymbol.COMMENT_CONTROL_MODE, PanelItemSymbol.CREATE_CHAT_CHANNEL, PanelItemSymbol.PUBLIC_SCREEN_HELPER);
        LIZ(listMutableListOf4, PanelItemSymbol.REPLY_AND_PIN_SYMBOL, AFLambdaS330S0000000_32.get$arr$(372));
        return listMutableListOf4;
    }

    public static void LIZ(List list, PanelItemSymbol panelItemSymbol, Function0 function0) {
        if (((Boolean) function0.invoke()).booleanValue()) {
            list.add(panelItemSymbol);
        }
    }
}
