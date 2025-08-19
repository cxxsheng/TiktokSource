package com.bytedance.android.livesdk.interactivity.api.message;

import X.AbstractC2572609vt;
import X.C1480100oVh;
import X.C1579130r5Q;
import X.C1579140r5R;
import X.C1579150r5S;
import X.C1579160r5T;
import X.C1579170r5U;
import X.C1579370r5o;
import X.C1579460r5x;
import X.C1579470r5y;
import X.C1579520r63;
import X.C1579530r64;
import X.C1579710r6M;
import X.C1580040r6t;
import X.C1580100r6z;
import X.C1580160r75;
import X.C1580190r78;
import X.C2560909u0;
import com.bytedance.android.livesdk.interactivity.api.chatchannel.message.RoomChannelInteractivityEmojiChatMessage;
import com.bytedance.android.livesdk.interactivity.api.message.model.AnswerReviewMessage;
import com.bytedance.android.livesdk.interactivity.api.message.model.PlatformAdviseMessage;
import com.bytedance.android.livesdkapi.message.ExternalMessageType;
import java.util.ArrayList;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* loaded from: classes27.dex */
public final class InteractivityMessageType {
    public static final /* synthetic */ EnumEntries $ENTRIES;
    public static final /* synthetic */ InteractivityMessageType[] $VALUES;
    public static final InteractivityMessageType AnswerReview;
    public static final C1579460r5x Companion;
    public static final InteractivityMessageType PlatformAdvise;
    public static final InteractivityMessageType RoomChannelAccess;
    public static final InteractivityMessageType RoomChannelAccessReply;
    public static final InteractivityMessageType RoomChannelAsset;
    public static final InteractivityMessageType RoomChannelChat;
    public static final InteractivityMessageType RoomChannelDisband;
    public static final InteractivityMessageType RoomChannelEmojiChat;
    public static final InteractivityMessageType RoomChannelGift;
    public static final InteractivityMessageType RoomChannelInteractivityEmojiChat;
    public static final InteractivityMessageType RoomChannelKickOut;
    public static final InteractivityMessageType RoomChannelRole;
    public static final InteractivityMessageType RoomChannelSecretChatCreate;
    public static final InteractivityMessageType RoomChannelSecretChatStatus;
    public static final InteractivityMessageType RoomChannelSocialGroup;
    public static final InteractivityMessageType RoomChannelState;
    public static final InteractivityMessageType RoomChannelSystem;
    public static final ArrayList<C1480100oVh> injectInfoList;
    public final ExternalMessageType externalMessageType = ExternalMessageType.EXTERNAL_LIVE_INTERACTIVITY;
    public final int messageIntType;
    public final String messageMethod;
    public final Class<? extends AbstractC2572609vt> messageType;

    public static EnumEntries<InteractivityMessageType> getEntries() {
        return $ENTRIES;
    }

    public final ExternalMessageType getExternalMessageType() {
        return this.externalMessageType;
    }

    public final int getMessageIntType() {
        return this.messageIntType;
    }

    public final String getMessageMethod() {
        return this.messageMethod;
    }

    public final Class<? extends AbstractC2572609vt> getMessageType() {
        return this.messageType;
    }

    public static final ArrayList<C1480100oVh> getInjectInfoList() {
        Companion.getClass();
        return injectInfoList;
    }

    public static InteractivityMessageType[] values() {
        return (InteractivityMessageType[]) $VALUES.clone();
    }

    public final C1480100oVh toInjectInfo() {
        return new C1480100oVh(this.messageMethod, this.messageType);
    }

    /* JADX WARN: Type inference failed for: r0v20, types: [X.0r5x] */
    static {
        int i = C2560909u0.LIZ;
        C2560909u0.LIZ = i + 1;
        InteractivityMessageType interactivityMessageType = new InteractivityMessageType(0, C1579370r5o.class, "RoomChannelAccess", "WebcastRoomChannelAccessMessage", i);
        RoomChannelAccess = interactivityMessageType;
        int i2 = C2560909u0.LIZ;
        C2560909u0.LIZ = i2 + 1;
        InteractivityMessageType interactivityMessageType2 = new InteractivityMessageType(1, C1579150r5S.class, "RoomChannelAccessReply", "WebcastReplyRoomChannelMessage", i2);
        RoomChannelAccessReply = interactivityMessageType2;
        int i3 = C2560909u0.LIZ;
        C2560909u0.LIZ = i3 + 1;
        InteractivityMessageType interactivityMessageType3 = new InteractivityMessageType(2, C1579520r63.class, "RoomChannelRole", "WebcastRoomChannelRoleMessage", i3);
        RoomChannelRole = interactivityMessageType3;
        int i4 = C2560909u0.LIZ;
        C2560909u0.LIZ = i4 + 1;
        InteractivityMessageType interactivityMessageType4 = new InteractivityMessageType(3, C1580190r78.class, "RoomChannelChat", "WebcastRoomChannelChatMessage", i4);
        RoomChannelChat = interactivityMessageType4;
        int i5 = C2560909u0.LIZ;
        C2560909u0.LIZ = i5 + 1;
        InteractivityMessageType interactivityMessageType5 = new InteractivityMessageType(4, C1580160r75.class, "RoomChannelEmojiChat", "WebcastRoomChannelEmojiChatMessage", i5);
        RoomChannelEmojiChat = interactivityMessageType5;
        int i6 = C2560909u0.LIZ;
        C2560909u0.LIZ = i6 + 1;
        InteractivityMessageType interactivityMessageType6 = new InteractivityMessageType(5, C1579470r5y.class, "RoomChannelGift", "WebcastRoomChannelGiftMessage", i6);
        RoomChannelGift = interactivityMessageType6;
        int i7 = C2560909u0.LIZ;
        C2560909u0.LIZ = i7 + 1;
        InteractivityMessageType interactivityMessageType7 = new InteractivityMessageType(6, C1579140r5R.class, "RoomChannelDisband", "WebcastRoomChannelDisbandMessage", i7);
        RoomChannelDisband = interactivityMessageType7;
        int i8 = C2560909u0.LIZ;
        C2560909u0.LIZ = i8 + 1;
        InteractivityMessageType interactivityMessageType8 = new InteractivityMessageType(7, C1579170r5U.class, "RoomChannelKickOut", "WebcastRoomChannelKickOutMessage", i8);
        RoomChannelKickOut = interactivityMessageType8;
        int i9 = C2560909u0.LIZ;
        C2560909u0.LIZ = i9 + 1;
        InteractivityMessageType interactivityMessageType9 = new InteractivityMessageType(8, C1579710r6M.class, "RoomChannelState", "WebcastRoomChannelStateMessage", i9);
        RoomChannelState = interactivityMessageType9;
        int i10 = C2560909u0.LIZ;
        C2560909u0.LIZ = i10 + 1;
        InteractivityMessageType interactivityMessageType10 = new InteractivityMessageType(9, C1579130r5Q.class, "RoomChannelSystem", "WebcastRoomChannelSystemMessage", i10);
        RoomChannelSystem = interactivityMessageType10;
        int i11 = C2560909u0.LIZ;
        C2560909u0.LIZ = i11 + 1;
        InteractivityMessageType interactivityMessageType11 = new InteractivityMessageType(10, C1580100r6z.class, "RoomChannelAsset", "WebcastRoomChannelAssetMessage", i11);
        RoomChannelAsset = interactivityMessageType11;
        int i12 = C2560909u0.LIZ;
        C2560909u0.LIZ = i12 + 1;
        InteractivityMessageType interactivityMessageType12 = new InteractivityMessageType(11, C1580040r6t.class, "RoomChannelSocialGroup", "WebcastRoomChannelSaveGroupMessage", i12);
        RoomChannelSocialGroup = interactivityMessageType12;
        int i13 = C2560909u0.LIZ;
        C2560909u0.LIZ = i13 + 1;
        InteractivityMessageType interactivityMessageType13 = new InteractivityMessageType(12, AnswerReviewMessage.class, "AnswerReview", "WebcastAnswerReviewMessage", i13);
        AnswerReview = interactivityMessageType13;
        int i14 = C2560909u0.LIZ;
        C2560909u0.LIZ = i14 + 1;
        InteractivityMessageType interactivityMessageType14 = new InteractivityMessageType(13, PlatformAdviseMessage.class, "PlatformAdvise", "WebcastPlatformAdviseMessage", i14);
        PlatformAdvise = interactivityMessageType14;
        int i15 = C2560909u0.LIZ;
        C2560909u0.LIZ = i15 + 1;
        InteractivityMessageType interactivityMessageType15 = new InteractivityMessageType(14, RoomChannelInteractivityEmojiChatMessage.class, "RoomChannelInteractivityEmojiChat", "WebcastRoomChannelInteractiveEmojiChatMessage", i15);
        RoomChannelInteractivityEmojiChat = interactivityMessageType15;
        int i16 = C2560909u0.LIZ;
        C2560909u0.LIZ = i16 + 1;
        InteractivityMessageType interactivityMessageType16 = new InteractivityMessageType(15, C1579160r5T.class, "RoomChannelSecretChatCreate", "WebcastRoomSecretCreateMessage", i16);
        RoomChannelSecretChatCreate = interactivityMessageType16;
        int i17 = C2560909u0.LIZ;
        C2560909u0.LIZ = i17 + 1;
        InteractivityMessageType interactivityMessageType17 = new InteractivityMessageType(16, C1579530r64.class, "RoomChannelSecretChatStatus", "WebcastRoomChannelSecretStatusMessage", i17);
        RoomChannelSecretChatStatus = interactivityMessageType17;
        InteractivityMessageType[] interactivityMessageTypeArr = {interactivityMessageType, interactivityMessageType2, interactivityMessageType3, interactivityMessageType4, interactivityMessageType5, interactivityMessageType6, interactivityMessageType7, interactivityMessageType8, interactivityMessageType9, interactivityMessageType10, interactivityMessageType11, interactivityMessageType12, interactivityMessageType13, interactivityMessageType14, interactivityMessageType15, interactivityMessageType16, interactivityMessageType17};
        $VALUES = interactivityMessageTypeArr;
        $ENTRIES = EnumEntriesKt.enumEntries(interactivityMessageTypeArr);
        Companion = new Object() { // from class: X.0r5x
        };
        injectInfoList = new ArrayList<>();
        for (InteractivityMessageType interactivityMessageType18 : values()) {
            injectInfoList.add(interactivityMessageType18.toInjectInfo());
        }
    }

    public static InteractivityMessageType valueOf(String str) {
        return (InteractivityMessageType) Enum.valueOf(InteractivityMessageType.class, str);
    }

    public InteractivityMessageType(int i, Class cls, String str, String str2, int i2) {
        this.messageIntType = i2;
        this.messageMethod = str2;
        this.messageType = cls;
    }
}
