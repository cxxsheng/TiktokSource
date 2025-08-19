package com.bytedance.android.livesdk.feed;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

/* loaded from: classes52.dex */
public interface IFeedActionCallback {
    void eo(FeedAction feedAction, Object obj);

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class FeedAction {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ FeedAction[] $VALUES;
        public static final FeedAction DISLIKE_ROOM;
        public static final FeedAction FIRST_CARD_SHOWN;
        public static final FeedAction SET_SWITCH_TAB_LISTENER;
        public static final FeedAction TAB_CLICK;

        public static EnumEntries<FeedAction> getEntries() {
            return $ENTRIES;
        }

        public static FeedAction[] values() {
            return (FeedAction[]) $VALUES.clone();
        }

        static {
            FeedAction feedAction = new FeedAction("TAB_CLICK", 0);
            TAB_CLICK = feedAction;
            FeedAction feedAction2 = new FeedAction("SET_SWITCH_TAB_LISTENER", 1);
            SET_SWITCH_TAB_LISTENER = feedAction2;
            FeedAction feedAction3 = new FeedAction("FIRST_CARD_SHOWN", 2);
            FIRST_CARD_SHOWN = feedAction3;
            FeedAction feedAction4 = new FeedAction("DISLIKE_ROOM", 3);
            DISLIKE_ROOM = feedAction4;
            FeedAction[] feedActionArr = {feedAction, feedAction2, feedAction3, feedAction4};
            $VALUES = feedActionArr;
            $ENTRIES = EnumEntriesKt.enumEntries(feedActionArr);
        }

        public static FeedAction valueOf(String str) {
            return (FeedAction) Enum.valueOf(FeedAction.class, str);
        }

        public FeedAction(String str, int i) {
        }
    }
}
