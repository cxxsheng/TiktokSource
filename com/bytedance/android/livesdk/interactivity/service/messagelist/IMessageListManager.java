package com.bytedance.android.livesdk.interactivity.service.messagelist;

import X.InterfaceC1579480r5z;
import X.InterfaceC1579640r6F;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import io.reactivex.subjects.PublishSubject;
import java.util.List;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes27.dex */
public interface IMessageListManager {
    PublishSubject LIZ();

    PropertyOwner LIZIZ();

    int LIZJ();

    InterfaceC1579480r5z getConfig();

    List<InterfaceC1579640r6F> getMessageList();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class MessageChangeType {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ MessageChangeType[] $VALUES;
        public static final MessageChangeType INIT_LIST;
        public static final MessageChangeType INSERT_BOTTOM;
        public static final MessageChangeType INSERT_ITEM;
        public static final MessageChangeType RELOAD_ALL;
        public static final MessageChangeType REMOVE_ITEM;
        public static final MessageChangeType REMOVE_RANGE;
        public static final MessageChangeType UPDATE_BOTTOM;
        public static final MessageChangeType UPDATE_ITEM;

        public static EnumEntries<MessageChangeType> getEntries() {
            return $ENTRIES;
        }

        public static MessageChangeType[] values() {
            return (MessageChangeType[]) $VALUES.clone();
        }

        static {
            MessageChangeType messageChangeType = new MessageChangeType("INSERT_BOTTOM", 0);
            INSERT_BOTTOM = messageChangeType;
            MessageChangeType messageChangeType2 = new MessageChangeType("UPDATE_BOTTOM", 1);
            UPDATE_BOTTOM = messageChangeType2;
            MessageChangeType messageChangeType3 = new MessageChangeType("REMOVE_ITEM", 2);
            REMOVE_ITEM = messageChangeType3;
            MessageChangeType messageChangeType4 = new MessageChangeType("UPDATE_ITEM", 3);
            UPDATE_ITEM = messageChangeType4;
            MessageChangeType messageChangeType5 = new MessageChangeType("INSERT_ITEM", 4);
            INSERT_ITEM = messageChangeType5;
            MessageChangeType messageChangeType6 = new MessageChangeType("REMOVE_RANGE", 5);
            REMOVE_RANGE = messageChangeType6;
            MessageChangeType messageChangeType7 = new MessageChangeType("INIT_LIST", 6);
            INIT_LIST = messageChangeType7;
            MessageChangeType messageChangeType8 = new MessageChangeType("RELOAD_ALL", 7);
            RELOAD_ALL = messageChangeType8;
            MessageChangeType[] messageChangeTypeArr = {messageChangeType, messageChangeType2, messageChangeType3, messageChangeType4, messageChangeType5, messageChangeType6, messageChangeType7, messageChangeType8};
            $VALUES = messageChangeTypeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(messageChangeTypeArr);
        }

        public static MessageChangeType valueOf(String str) {
            return (MessageChangeType) Enum.valueOf(MessageChangeType.class, str);
        }

        public MessageChangeType(String str, int i) {
        }
    }
}
