package com.bytedance.android.livesdk.chatroom.vsplayer.model;

import kotlin.annotation.AnnotationRetention;
import kotlin.annotation.AnnotationTarget;
import kotlin.annotation.Retention;
import kotlin.annotation.Target;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;

@Target(allowedTargets = {AnnotationTarget.CLASS})
@Retention(AnnotationRetention.RUNTIME)
/* loaded from: classes34.dex */
public @interface PlayerViewControl {
    float attachMarginDp() default 0.0f;

    boolean ignoreLock() default false;

    KEY key();

    boolean needDynamicControl() default false;

    boolean reverse() default false;

    Style style() default Style.HIDE;

    Type type();

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class KEY {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ KEY[] $VALUES;
        public static final KEY ActivityBannerWidget;
        public static final KEY BottomRightBanner;
        public static final KEY BrightnessView;
        public static final KEY CastScreenEntry;
        public static final KEY CastScreenLoading;
        public static final KEY ChatChannel;
        public static final KEY Digg;
        public static final KEY DiggSelf;
        public static final KEY ECProduct;
        public static final KEY FirstShowHint;
        public static final KEY FirstShowHintAlpha;
        public static final KEY GiftTray;
        public static final KEY InteractiveWidget;
        public static final KEY KtvCard;
        public static final KEY LandScapeAnchorInfo;
        public static final KEY LandScapeEpisodeInfo;
        public static final KEY LandscapeAnchorInfo;
        public static final KEY LandscapeBlockComment;
        public static final KEY LandscapeBottomLeftToolBar;
        public static final KEY LandscapeBottomToolBar;
        public static final KEY LandscapeDanmakuSend;
        public static final KEY LandscapeDrawer;
        public static final KEY LandscapeInteractiveWidget;
        public static final KEY LandscapePhoneInfo;
        public static final KEY LandscapeRefresh;
        public static final KEY LandscapeResetPlayerView;
        public static final KEY LandscapeRoomTitle;
        public static final KEY LandscapeTopToolBar;
        public static final KEY LandscapeWatchCountInfo;
        public static final KEY LiveOrientationControl;
        public static final KEY LivePlayControl;
        public static final KEY MatchRoomBack;
        public static final KEY MatchRoomCount;
        public static final KEY MoreLiveEntry;
        public static final KEY MultiDeviceEntry;
        public static final KEY PaidLiveTempWatch;
        public static final KEY PaidTempCardContainer;
        public static final KEY PlayTip;
        public static final KEY PlayerShadow;
        public static final KEY PlayerShadowBottom;
        public static final KEY PlayerShadowTop;
        public static final KEY PlayerViewLock;
        public static final KEY PortraitBottomComment;
        public static final KEY PortraitBottomFollow;
        public static final KEY PortraitBottomToolBar;
        public static final KEY PortraitCamera;
        public static final KEY PortraitLock;
        public static final KEY PortraitRowOne;
        public static final KEY PortraitRowTow;
        public static final KEY PortraitTopAnchor;
        public static final KEY PortraitTopClose;
        public static final KEY PortraitTopContent;
        public static final KEY PortraitVideoDanmakuSend;
        public static final KEY ProgressBar;
        public static final KEY QuickShotRecordControl;
        public static final KEY QuickShotShotControl;
        public static final KEY RightBottomBanner;
        public static final KEY RightCard;
        public static final KEY TextMessage;
        public static final KEY TopLineToolBar;
        public static final KEY TopRightWidget;
        public static final KEY VSLandscapeStatusBar;
        public static final KEY VSPortraitTopToolBar;
        public static final KEY VSShortTermIndicatorWidget;
        public static final KEY VerticalDanmakuInput;
        public static final KEY VerticalPlayerShadow;
        public static final KEY VerticalSelectionEntry;
        public static final KEY VerticalShowPlayInfo;
        public static final KEY VerticalTopFollow;
        public static final KEY VerticalVersion;
        public static final KEY VideoOrientationControl;
        public static final KEY VideoPlayControl;
        public static final KEY VolumeView;
        public static final KEY WatchCount;
        public static final KEY XTab_Test;
        public final String describe;

        public static EnumEntries<KEY> getEntries() {
            return $ENTRIES;
        }

        public final String getDescribe() {
            return this.describe;
        }

        public static KEY[] values() {
            return (KEY[]) $VALUES.clone();
        }

        static {
            KEY key = new KEY("LandScapeEpisodeInfo", 0, "横屏顶部信息");
            LandScapeEpisodeInfo = key;
            KEY key2 = new KEY("LandScapeAnchorInfo", 1, "横屏顶部主播信息");
            LandScapeAnchorInfo = key2;
            KEY key3 = new KEY("CastScreenEntry", 2, "投屏入口");
            CastScreenEntry = key3;
            KEY key4 = new KEY("MultiDeviceEntry", 3, "电脑/Pad打开");
            MultiDeviceEntry = key4;
            KEY key5 = new KEY("ActivityBannerWidget", 4, "活动Banner");
            ActivityBannerWidget = key5;
            KEY key6 = new KEY("VSShortTermIndicatorWidget", 5, "短触区");
            VSShortTermIndicatorWidget = key6;
            KEY key7 = new KEY("TopRightWidget", 6, "心愿单");
            TopRightWidget = key7;
            KEY key8 = new KEY("LandscapeTopToolBar", 7, "横屏顶部ToolBar");
            LandscapeTopToolBar = key8;
            KEY key9 = new KEY("VSLandscapeStatusBar", 8, "横屏顶部自定义状态栏");
            VSLandscapeStatusBar = key9;
            KEY key10 = new KEY("TopLineToolBar", 9, "流区域顶部ToolBar");
            TopLineToolBar = key10;
            KEY key11 = new KEY("VSPortraitTopToolBar", 10, "VS横流竖屏顶部ToolBar");
            VSPortraitTopToolBar = key11;
            KEY key12 = new KEY("BrightnessView", 11, "手势亮度");
            BrightnessView = key12;
            KEY key13 = new KEY("VolumeView", 12, "手势音量");
            VolumeView = key13;
            KEY key14 = new KEY("PlayerShadowTop", 13, "播放器顶部阴影");
            PlayerShadowTop = key14;
            KEY key15 = new KEY("PlayerShadow", 14, "播放器阴影");
            PlayerShadow = key15;
            KEY key16 = new KEY("MatchRoomBack", 15, "赛事直播间横屏返回");
            MatchRoomBack = key16;
            KEY key17 = new KEY("LandscapeRoomTitle", 16, "直播间横屏标题栏");
            LandscapeRoomTitle = key17;
            KEY key18 = new KEY("LandscapeAnchorInfo", 17, "直播间横屏主播信息");
            LandscapeAnchorInfo = key18;
            KEY key19 = new KEY("MatchRoomCount", 18, "赛事直播间横屏在线人数");
            MatchRoomCount = key19;
            KEY key20 = new KEY("PortraitRowOne", 19, "竖屏第一行");
            PortraitRowOne = key20;
            KEY key21 = new KEY("PortraitRowTow", 20, "竖屏第二行");
            PortraitRowTow = key21;
            KEY key22 = new KEY("WatchCount", 21, "观看人数");
            WatchCount = key22;
            KEY key23 = new KEY("FirstShowHint", 22, "首播非实时内容提示");
            FirstShowHint = key23;
            KEY key24 = new KEY("FirstShowHintAlpha", 23, "首播非实时内容提示 竖版");
            FirstShowHintAlpha = key24;
            KEY key25 = new KEY("VideoPlayControl", 24, "录播播放控制");
            VideoPlayControl = key25;
            KEY key26 = new KEY("LivePlayControl", 25, "首播播放控制");
            LivePlayControl = key26;
            KEY key27 = new KEY("PlayTip", 26, "播放提示");
            PlayTip = key27;
            KEY key28 = new KEY("ProgressBar", 27, "进度条");
            ProgressBar = key28;
            KEY key29 = new KEY("LandscapeBottomToolBar", 28, "横屏底部ToolBar");
            LandscapeBottomToolBar = key29;
            KEY key30 = new KEY("LandscapeBottomLeftToolBar", 29, "横屏底部左侧Toolbar");
            LandscapeBottomLeftToolBar = key30;
            KEY key31 = new KEY("PortraitVideoDanmakuSend", 30, "竖屏录播弹幕发送");
            PortraitVideoDanmakuSend = key31;
            KEY key32 = new KEY("LandscapeDanmakuSend", 31, "横屏弹幕发送");
            LandscapeDanmakuSend = key32;
            KEY key33 = new KEY("PlayerShadowBottom", 32, "播放器底部阴影");
            PlayerShadowBottom = key33;
            KEY key34 = new KEY("VerticalPlayerShadow", 33, "竖屏流播放器阴影");
            VerticalPlayerShadow = key34;
            KEY key35 = new KEY("PortraitBottomToolBar", 34, "竖屏底部ToolBar");
            PortraitBottomToolBar = key35;
            KEY key36 = new KEY("PortraitBottomFollow", 35, "竖屏底部关注");
            PortraitBottomFollow = key36;
            KEY key37 = new KEY("PortraitBottomComment", 36, "竖屏底部评论框");
            PortraitBottomComment = key37;
            KEY key38 = new KEY("PortraitTopClose", 37, "竖屏顶部关闭");
            PortraitTopClose = key38;
            KEY key39 = new KEY("PortraitCamera", 38, "竖屏多机位");
            PortraitCamera = key39;
            KEY key40 = new KEY("VerticalVersion", 39, "竖屏视频多机位");
            VerticalVersion = key40;
            KEY key41 = new KEY("PortraitTopContent", 40, "竖屏顶部信息区");
            PortraitTopContent = key41;
            KEY key42 = new KEY("VerticalShowPlayInfo", 41, "综艺观看信息");
            VerticalShowPlayInfo = key42;
            KEY key43 = new KEY("VerticalTopFollow", 42, "竖屏顶部关注按钮");
            VerticalTopFollow = key43;
            KEY key44 = new KEY("VerticalSelectionEntry", 43, "选集入口");
            VerticalSelectionEntry = key44;
            KEY key45 = new KEY("VerticalDanmakuInput", 44, "竖屏输入框");
            VerticalDanmakuInput = key45;
            KEY key46 = new KEY("PortraitTopAnchor", 45, "竖屏顶部主播信息");
            PortraitTopAnchor = key46;
            KEY key47 = new KEY("PortraitLock", 46, "竖屏时的锁屏");
            PortraitLock = key47;
            KEY key48 = new KEY("TextMessage", 47, "公屏区");
            TextMessage = key48;
            KEY key49 = new KEY("ChatChannel", 48, "边看边聊");
            ChatChannel = key49;
            KEY key50 = new KEY("RightBottomBanner", 49, "右下角banner");
            RightBottomBanner = key50;
            KEY key51 = new KEY("KtvCard", 50, "ktv卡片");
            KtvCard = key51;
            KEY key52 = new KEY("RightCard", 51, "电商卡片");
            RightCard = key52;
            KEY key53 = new KEY("GiftTray", 52, "礼物托盘");
            GiftTray = key53;
            KEY key54 = new KEY("MoreLiveEntry", 53, "锁链多机位入口");
            MoreLiveEntry = key54;
            KEY key55 = new KEY("Digg", 54, "点赞");
            Digg = key55;
            KEY key56 = new KEY("DiggSelf", 55, "自己点赞");
            DiggSelf = key56;
            KEY key57 = new KEY("ECProduct", 56, "电商商品卡");
            ECProduct = key57;
            KEY key58 = new KEY("PaidLiveTempWatch", 57, "付费直播试看组件");
            PaidLiveTempWatch = key58;
            KEY key59 = new KEY("PaidTempCardContainer", 58, "付费直播试看组件-新");
            PaidTempCardContainer = key59;
            KEY key60 = new KEY("LandscapeDrawer", 59, "横屏抽屉");
            LandscapeDrawer = key60;
            KEY key61 = new KEY("LandscapeResetPlayerView", 60, "横屏重置播放器画面按钮");
            LandscapeResetPlayerView = key61;
            KEY key62 = new KEY("LandscapeBlockComment", 61, "媒体节目融合直播间屏蔽按钮");
            LandscapeBlockComment = key62;
            KEY key63 = new KEY("InteractiveWidget", 62, "互动组件");
            InteractiveWidget = key63;
            KEY key64 = new KEY("LandscapeInteractiveWidget", 63, "横屏互动组件");
            LandscapeInteractiveWidget = key64;
            KEY key65 = new KEY("BottomRightBanner", 64, "右下角banner");
            BottomRightBanner = key65;
            KEY key66 = new KEY("CastScreenLoading", 65, "投屏loading");
            CastScreenLoading = key66;
            KEY key67 = new KEY("PlayerViewLock", 66, "播放器锁屏");
            PlayerViewLock = key67;
            KEY key68 = new KEY("LiveOrientationControl", 67, "直播横竖屏控制");
            LiveOrientationControl = key68;
            KEY key69 = new KEY("VideoOrientationControl", 68, "录播横竖屏控制");
            VideoOrientationControl = key69;
            KEY key70 = new KEY("XTab_Test", 69, "横屏Xtab测试入口");
            XTab_Test = key70;
            KEY key71 = new KEY("LandscapeWatchCountInfo", 70, "回放横屏观看人次");
            LandscapeWatchCountInfo = key71;
            KEY key72 = new KEY("QuickShotRecordControl", 71, "赛事直播录屏");
            QuickShotRecordControl = key72;
            KEY key73 = new KEY("QuickShotShotControl", 72, "赛事直播截屏");
            QuickShotShotControl = key73;
            KEY key74 = new KEY("LandscapeRefresh", 73, "横屏刷新组件");
            LandscapeRefresh = key74;
            KEY key75 = new KEY("LandscapePhoneInfo", 74, "横屏顶部设备信息栏");
            LandscapePhoneInfo = key75;
            KEY[] keyArr = {key, key2, key3, key4, key5, key6, key7, key8, key9, key10, key11, key12, key13, key14, key15, key16, key17, key18, key19, key20, key21, key22, key23, key24, key25, key26, key27, key28, key29, key30, key31, key32, key33, key34, key35, key36, key37, key38, key39, key40, key41, key42, key43, key44, key45, key46, key47, key48, key49, key50, key51, key52, key53, key54, key55, key56, key57, key58, key59, key60, key61, key62, key63, key64, key65, key66, key67, key68, key69, key70, key71, key72, key73, key74, key75};
            $VALUES = keyArr;
            $ENTRIES = EnumEntriesKt.enumEntries(keyArr);
        }

        public static KEY valueOf(String str) {
            return (KEY) Enum.valueOf(KEY.class, str);
        }

        public KEY(String str, int i, String str2) {
            this.describe = str2;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Style {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Style[] $VALUES;
        public static final Style ATTACH;
        public static final Style HIDE;

        public static EnumEntries<Style> getEntries() {
            return $ENTRIES;
        }

        public static Style[] values() {
            return (Style[]) $VALUES.clone();
        }

        static {
            Style style = new Style("HIDE", 0);
            HIDE = style;
            Style style2 = new Style("ATTACH", 1);
            ATTACH = style2;
            Style[] styleArr = {style, style2};
            $VALUES = styleArr;
            $ENTRIES = EnumEntriesKt.enumEntries(styleArr);
        }

        public static Style valueOf(String str) {
            return (Style) Enum.valueOf(Style.class, str);
        }

        public Style(String str, int i) {
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    public static final class Type {
        public static final /* synthetic */ EnumEntries $ENTRIES;
        public static final /* synthetic */ Type[] $VALUES;
        public static final Type ALPHA;
        public static final Type BOTTOM;
        public static final Type LEFT;
        public static final Type NONE;
        public static final Type RIGHT;
        public static final Type TOP;

        public static EnumEntries<Type> getEntries() {
            return $ENTRIES;
        }

        public static Type[] values() {
            return (Type[]) $VALUES.clone();
        }

        static {
            Type type = new Type("TOP", 0);
            TOP = type;
            Type type2 = new Type("BOTTOM", 1);
            BOTTOM = type2;
            Type type3 = new Type("LEFT", 2);
            LEFT = type3;
            Type type4 = new Type("RIGHT", 3);
            RIGHT = type4;
            Type type5 = new Type("NONE", 4);
            NONE = type5;
            Type type6 = new Type("ALPHA", 5);
            ALPHA = type6;
            Type[] typeArr = {type, type2, type3, type4, type5, type6};
            $VALUES = typeArr;
            $ENTRIES = EnumEntriesKt.enumEntries(typeArr);
        }

        public static Type valueOf(String str) {
            return (Type) Enum.valueOf(Type.class, str);
        }

        public Type(String str, int i) {
        }
    }
}
