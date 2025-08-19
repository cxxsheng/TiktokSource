package com.bytedance.android.live.profile.ui.base;

import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes16.dex */
public class ComponentType {
    public final String description;
    public final String key;

    public final String getDescription() {
        return this.description;
    }

    public final String getKey() {
        return this.key;
    }

    public static final class BasicButtonArea extends ComponentType {
        public static final BasicButtonArea INSTANCE = new BasicButtonArea();

        public BasicButtonArea() {
            super("BasicButtonArea", "基础操作区");
        }
    }

    public static class BusinessOpenArea extends ComponentType {
        public BusinessOpenArea() {
            this("BusinessOpenArea", "底部业务开放区");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public BusinessOpenArea(String key, String description) {
            super(key, description);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(description, "description");
        }
    }

    public static final class CommentComponent extends ComponentType {
        public static final CommentComponent INSTANCE = new CommentComponent();

        public CommentComponent() {
            super("CommentComponent", "评论");
        }
    }

    public static final class CommonComponent extends ComponentType {
        public static final CommonComponent INSTANCE = new CommonComponent();

        public CommonComponent() {
            super("CommonComponent", "基础信息");
        }
    }

    public static final class DSLShopComponent extends BusinessOpenArea {
        public static final DSLShopComponent INSTANCE = new DSLShopComponent();

        public DSLShopComponent() {
            super("DSLShopComponent", "DSL店铺区");
        }
    }

    public static final class DressPreview extends DressSuspension {
        public static final DressPreview INSTANCE = new DressPreview();

        public DressPreview() {
            super("DressPreview", "装扮预览");
        }
    }

    public static final class DressPreviewDefault extends DressSuspension {
        public static final DressPreviewDefault INSTANCE = new DressPreviewDefault();

        public DressPreviewDefault() {
            super("DressPreviewDefault", "装扮预览默认");
        }
    }

    public static class DressSuspension extends ComponentType {
        public DressSuspension() {
            this("DressSuspension", "装扮悬浮模块");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public DressSuspension(String key, String description) {
            super(key, description);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(description, "description");
        }
    }

    public static final class DynamicOperate extends ComponentType {
        public static final DynamicOperate INSTANCE = new DynamicOperate();

        public DynamicOperate() {
            super("DynamicOperate", "动态操作区");
        }
    }

    public static final class EmptyComponent extends ComponentType {
        public static final EmptyComponent INSTANCE = new EmptyComponent();

        public EmptyComponent() {
            super("EmptyComponent", "空组件");
        }
    }

    public static final class EnterEffect extends ComponentType {
        public static final EnterEffect INSTANCE = new EnterEffect();

        public EnterEffect() {
            super("EnterEffect", "进场动效");
        }
    }

    public static class Exhibition extends ComponentType {
        public Exhibition() {
            this("Exhibition", "礼物展馆");
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Exhibition(String key, String description) {
            super(key, description);
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(description, "description");
        }
    }

    public static final class ExitEffect extends ComponentType {
        public static final ExitEffect INSTANCE = new ExitEffect();

        public ExitEffect() {
            super("ExitEffect", "出场动效");
        }
    }

    public static final class FansClubVip extends ComponentType {
        public static final FansClubVip INSTANCE = new FansClubVip();

        public FansClubVip() {
            super("FansClubVip", "单行的粉丝团和会员");
        }
    }

    public static final class GiftExhibition extends Exhibition {
        public static final GiftExhibition INSTANCE = new GiftExhibition();

        public GiftExhibition() {
            super("GiftExhibition", "新礼物展馆");
        }
    }

    public static final class GroupAnchorGiftExhibition extends Exhibition {
        public static final GroupAnchorGiftExhibition INSTANCE = new GroupAnchorGiftExhibition();

        public GroupAnchorGiftExhibition() {
            super("GroupAnchorGiftExhibition", "团播主播礼物展馆");
        }
    }

    public static final class GroupLiveMember extends ComponentType {
        public static final GroupLiveMember INSTANCE = new GroupLiveMember();

        public GroupLiveMember() {
            super("GroupLiveMember", "团播成员列表");
        }
    }

    public static final class LocalLifeGroupShop extends BusinessOpenArea {
        public static final LocalLifeGroupShop INSTANCE = new LocalLifeGroupShop();

        public LocalLifeGroupShop() {
            super("LocalLifeGroupShop", "商达橱窗");
        }
    }

    public static final class MultiLinkPermanentRoom extends ComponentType {
        public static final MultiLinkPermanentRoom INSTANCE = new MultiLinkPermanentRoom();

        public MultiLinkPermanentRoom() {
            super("MultiLinkPermanentRoom", "常驻嘉宾/常驻聊天室");
        }
    }

    public static final class MyLiveAvatarNameComponent extends ComponentType {
        public static final MyLiveAvatarNameComponent INSTANCE = new MyLiveAvatarNameComponent();

        public MyLiveAvatarNameComponent() {
            super("MyLiveAvatarNameComponent", "我的直播头像昵称吸顶");
        }
    }

    public static final class MyLiveTopRightArea extends ComponentType {
        public static final MyLiveTopRightArea INSTANCE = new MyLiveTopRightArea();

        public MyLiveTopRightArea() {
            super("MyLiveTopRightArea", "我的直播右上角轮播消息展示区");
        }
    }

    public static final class OldHonourWall extends ComponentType {
        public static final OldHonourWall INSTANCE = new OldHonourWall();

        public OldHonourWall() {
            super("OldHonourWall", "旧荣誉墙");
        }
    }

    public static final class OldTagList extends ComponentType {
        public static final OldTagList INSTANCE = new OldTagList();

        public OldTagList() {
            super("OldTagList", "旧标签");
        }
    }

    public static final class PanelEffect extends ComponentType {
        public static final PanelEffect INSTANCE = new PanelEffect();

        public PanelEffect() {
            super("PanelEffect", "面板特效");
        }
    }

    public static final class ShopComponent extends BusinessOpenArea {
        public static final ShopComponent INSTANCE = new ShopComponent();

        public ShopComponent() {
            super("ShopComponent", "店铺区");
        }
    }

    public static final class SkinCustom extends ComponentType {
        public static final SkinCustom INSTANCE = new SkinCustom();

        public SkinCustom() {
            super("SkinCustom", "旧皮肤特效");
        }
    }

    public static final class SpreadMore extends ComponentType {
        public static final SpreadMore INSTANCE = new SpreadMore();

        public SpreadMore() {
            super("SpreadMore", "我的直播荣誉墙下面的展开更多");
        }
    }

    public static final class StandardHonourWall extends ComponentType {
        public static final StandardHonourWall INSTANCE = new StandardHonourWall();

        public StandardHonourWall() {
            super("StandardHonourWall", "新荣誉墙");
        }
    }

    public static final class StandardTagList extends ComponentType {
        public static final StandardTagList INSTANCE = new StandardTagList();

        public StandardTagList() {
            super("StandardTagList", "新标签");
        }
    }

    public static final class TabsComponent extends ComponentType {
        public static final TabsComponent INSTANCE = new TabsComponent();

        public TabsComponent() {
            super("TabsComponent", "我的直播多tab");
        }
    }

    public static final class TextDesc extends ComponentType {
        public static final TextDesc INSTANCE = new TextDesc();

        public TextDesc() {
            super("TextDesc", "个人介绍");
        }
    }

    public static final class TextInfo extends ComponentType {
        public static final TextInfo INSTANCE = new TextInfo();

        public TextInfo() {
            super("TextInfo", "关注、粉丝介绍");
        }
    }

    public static final class Unknown extends ComponentType {
        public static final Unknown INSTANCE = new Unknown();

        public Unknown() {
            super("Unknown", "未知组件");
        }
    }

    public static final class VisitorCount extends ComponentType {
        public static final VisitorCount INSTANCE = new VisitorCount();

        public VisitorCount() {
            super("VisitorCount", "访客数量");
        }
    }

    public ComponentType(String key, String description) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(description, "description");
        this.key = key;
        this.description = description;
    }
}
