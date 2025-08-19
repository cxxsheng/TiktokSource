package com.bytedance.android.live.profit.fansclub;

import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class FansClubEntranceParams {
    public final Page LIZ;
    public final boolean LIZIZ;
    public final String LIZJ;
    public final String LIZLLL;
    public final String LJ;
    public final Entrance LJFF;
    public final boolean LJI;
    public final String LJII;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* loaded from: classes25.dex */
    public static final class Entrance {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Entrance[] $VALUES;
        public static final Entrance PersonalProfile;
        public static final Entrance PkFullFeedView;
        public static final Entrance SubscribeEmojiPanel;
        public static final Entrance Unspecified;
        public static final Entrance UserInfoEcomFansClubWidget;
        public static final Entrance UserInfoFansClubWidget;

        public static EnumEntries<Entrance> getEntries() {
            return $ENTRIES;
        }

        public static Entrance[] values() {
            return (Entrance[]) $VALUES.clone();
        }

        static {
            Entrance entrance = new Entrance("Unspecified", 0);
            Unspecified = entrance;
            Entrance entrance2 = new Entrance("UserInfoFansClubWidget", 1);
            UserInfoFansClubWidget = entrance2;
            Entrance entrance3 = new Entrance("SubscribeEmojiPanel", 2);
            SubscribeEmojiPanel = entrance3;
            Entrance entrance4 = new Entrance("PersonalProfile", 3);
            PersonalProfile = entrance4;
            Entrance entrance5 = new Entrance("UserInfoEcomFansClubWidget", 4);
            UserInfoEcomFansClubWidget = entrance5;
            Entrance entrance6 = new Entrance("PkFullFeedView", 5);
            PkFullFeedView = entrance6;
            Entrance[] entranceArr = {entrance, entrance2, entrance3, entrance4, entrance5, entrance6};
            $VALUES = entranceArr;
            $ENTRIES = EnumEntriesKt.enumEntries(entranceArr);
        }

        public static Entrance valueOf(String str) {
            return (Entrance) Enum.valueOf(Entrance.class, str);
        }

        public Entrance(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Page {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Page[] $VALUES;
        public static final Page Default;
        public static final Page FansClub;
        public static final Page FansGroup;
        public static final Page VIP;

        public static EnumEntries<Page> getEntries() {
            return $ENTRIES;
        }

        public static Page[] values() {
            return (Page[]) $VALUES.clone();
        }

        static {
            Page page = new Page("Default", 0);
            Default = page;
            Page page2 = new Page("VIP", 1);
            VIP = page2;
            Page page3 = new Page("FansClub", 2);
            FansClub = page3;
            Page page4 = new Page("FansGroup", 3);
            FansGroup = page4;
            Page[] pageArr = {page, page2, page3, page4};
            $VALUES = pageArr;
            $ENTRIES = EnumEntriesKt.enumEntries(pageArr);
        }

        public static Page valueOf(String str) {
            return (Page) Enum.valueOf(Page.class, str);
        }

        public Page(String str, int i) {
        }
    }

    public FansClubEntranceParams(Page page, boolean z, String requestPage, String eventModule, String actionType, Entrance entrance, boolean z2, String joinActionFrom) {
        Intrinsics.checkNotNullParameter(page, "page");
        Intrinsics.checkNotNullParameter(requestPage, "requestPage");
        Intrinsics.checkNotNullParameter(eventModule, "eventModule");
        Intrinsics.checkNotNullParameter(actionType, "actionType");
        Intrinsics.checkNotNullParameter(entrance, "entrance");
        Intrinsics.checkNotNullParameter(joinActionFrom, "joinActionFrom");
        this.LIZ = page;
        this.LIZIZ = z;
        this.LIZJ = requestPage;
        this.LIZLLL = eventModule;
        this.LJ = actionType;
        this.LJFF = entrance;
        this.LJI = z2;
        this.LJII = joinActionFrom;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ FansClubEntranceParams(Page page, boolean z, String str, String str2, Entrance entrance, boolean z2, String str3, int i) {
        String str4;
        boolean z3 = z2;
        Entrance entrance2 = entrance;
        String str5 = str2;
        String str6 = str;
        boolean z4 = (i & 2) != 0 ? false : z;
        str6 = (i & 4) != 0 ? "" : str6;
        str5 = (i & 8) != 0 ? "" : str5;
        if ((i & 16) != 0) {
            str4 = "";
        } else {
            str4 = null;
        }
        this(page, z4, str6, str5, str4, (i & 32) != 0 ? Entrance.Unspecified : entrance2, (i & 64) != 0 ? false : z3, (i & 128) == 0 ? str3 : "");
    }
}
