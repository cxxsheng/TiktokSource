package X;

import com.bytedance.android.livesdk.gift.platform.business.config.DiamondConfig;
import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.bytedance.android.livesdk.padutils.PadConfigUtils;
import com.bytedance.android.livesdk.utils.LiveCoinConfigUtils;
import com.ss.android.ugc.aweme.R;
import kotlin.TuplesKt;

/* renamed from: X.0UH5, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0UH5 implements C0UH7 {
    @Override // X.C0UH7
    public C781420UeH create() {
        C0UDR c0ufi;
        C0UDR c0ufk;
        C781420UeH c781420UeH = new C781420UeH();
        GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_DIAMOND;
        LiveCoinConfigUtils liveCoinConfigUtils = LiveCoinConfigUtils.INSTANCE;
        c781420UeH.LIZIZ(giftConfigKey, new DiamondConfig(liveCoinConfigUtils.getCoinIconImage(), liveCoinConfigUtils.getCurrencyDesc(), liveCoinConfigUtils.getCurrency(), 8));
        GiftConfigKey giftConfigKey2 = GiftConfigKey.KEY_GIFT_DIALOG_SYNC_XG_COIN;
        Boolean bool = Boolean.FALSE;
        c781420UeH.LIZIZ(giftConfigKey2, bool);
        c781420UeH.LIZIZ(giftConfigKey, C774580UJx.LIZ());
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_ITEM_HEIGHT_DIP, 104);
        GiftConfigKey giftConfigKey3 = GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_FIRST_CHARGE;
        Boolean bool2 = Boolean.TRUE;
        c781420UeH.LIZIZ(giftConfigKey3, bool2);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_HONOR_LEVEL, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_DEFAULT_TOP_TEXT, Integer.valueOf(R.string.__res_0x7f11997c));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_GROUP_DESC, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_NEED_PROMOTION_AD, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_NEW_STYLE_VH, bool2);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_SHOW_FIRST_RECHARGE_NOT_LOGIN, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_SEND_GIFT_FANS_CLUB_PRE_CHECK, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_PROP_PANEL_UPDATE_ON_SEND_FINISH, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_NEW_GROUP, bool2);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_TRAY_BG_EFFECT, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_DISPLAY_USER_NAME, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_NORMAL_GIFT_ENABLE_LANDSCAPE_ANIM_IN_MEDIA, bool2);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_NORMAL_GIFT_NEED_RESET_VISIBILITY, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_NORMAL_GIFT_NEED_HAND_SHOW, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_NORMAL_GIFT_COMBO_ANIM_STYLE, 0);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_NORMAL_GIFT_ENABLE_TRAY_GRADIENT, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_SHOW_HONOR_ICON, bool2);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_SHOW_AVATAR_BORDER, bool2);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_TRAY_ADJUST_WITH_DIALOG_IN_LANDSCAPE, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_CORE_DOWNLOAD_RES_MAX_TASK_COUNT, 3);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_CORE_DOWNLOAD_ENSURE_INIT_IN_SDK, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_CORE_EFFECT_MESSAGE_DES_NEED_DETAIL, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_DATA_SOURCE, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_MARGIN, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_CORE_HONOR_VIEW_USE_PIC, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DEFAULT_ICON, Integer.valueOf(R.drawable.__res_0x7f086940));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_SELECTED_IMAGE_BG, Integer.valueOf(R.drawable.__res_0x7f086221));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_PAGER_BOTTOM_SHOWER_ICON, TuplesKt.to(Integer.valueOf(R.drawable.__res_0x7f086216), Integer.valueOf(R.drawable.__res_0x7f086217)));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_PAGER_BOTTOM_SHOWER_MARGIN_TOP, 8);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_PAGER_BOTTOM_SHOWER_MARGIN, 0);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_LANDSCAPE_SINGLE_LIST, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_LIST_EMPTY_ICON, Integer.valueOf(R.drawable.__res_0x7f086780));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_BACKPACK_GIFT_LIST_EMPTY_CHECK_RECORD_TEXT, Integer.valueOf(R.string.__res_0x7f119921));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_BACKPACK_GIFT_LIST_EMPTY_CHECK_RECORD_ICON, Integer.valueOf(R.drawable.__res_0x7f087233));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_TAB_TEXT_COLOR, TuplesKt.to(Integer.valueOf(R.color.__res_0x7f061f94), Integer.valueOf(R.color.__res_0x7f061f93)));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_BOTTOM_RECHARGE_COLOR, Integer.valueOf(R.color.__res_0x7f061f92));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_EMPTY_SEND_VIEW_ICON, Integer.valueOf(R.drawable.__res_0x7f08633c));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_SEND_VIEW_ICON, Integer.valueOf(R.drawable.__res_0x7f08630f));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN_RTL, Integer.valueOf(R.drawable.__res_0x7f086311));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_GRAY_SEND_GROUP_COUNT_BTN, Integer.valueOf(R.drawable.__res_0x7f086310));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GROUP_SELECTOR_BACKGROUND_ICON, Integer.valueOf(R.drawable.__res_0x7f08620e));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GROUP_SELECTOR_SIZE, TuplesKt.to(Integer.valueOf(R.dimen.__res_0x7f070bc8), Integer.valueOf(R.dimen.__res_0x7f070bc6)));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR_RES, TuplesKt.to(Integer.valueOf(R.color.__res_0x7f062058), Integer.valueOf(R.color.__res_0x7f062059)));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_SHOW_SPECIAL_RECHARGE_GUIDE, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_NEED_INIT_RECHARGE_GUIDE, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KET_GIFT_GUIDE_SHOW_BLANK_HINT, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_SEND_GIFT_TIP_STR, Integer.valueOf(R.string.__res_0x7f11af0a));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_PROTECT_UNDERAGE_STR, Integer.valueOf(R.string.__res_0x7f11a3fc));
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_FIRST_CHARGE_GUIDE, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_AUTO_DISMISS, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW, bool2);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_SPECIAL_NICK, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_GIFT_SPLIT_NAME, bool);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_PROP_SHOW_NUM, bool2);
        c781420UeH.LIZIZ(GiftConfigKey.KEY_PROP_FIX_TEXT, bool);
        c781420UeH.LIZ(InterfaceC1651560syF.class, new C1648020ssX());
        c781420UeH.LIZ(InterfaceC1637790sc2.class, new InterfaceC1637790sc2() { // from class: X.0UH6
            @Override // X.InterfaceC1637790sc2
            public final long LIZJ(float f, long j) {
                return 0L;
            }

            @Override // X.InterfaceC1637790sc2
            public final long LJFF(float f, long j) {
                return 0L;
            }

            @Override // X.InterfaceC1637790sc2
            public final int LJI(long j) {
                return j > 1000 ? R.drawable.__res_0x7f0863f0 : j > 500 ? R.drawable.__res_0x7f0863ed : j > 200 ? R.drawable.__res_0x7f0863ea : j > 60 ? R.drawable.__res_0x7f0863e7 : R.drawable.__res_0x7f0863e4;
            }

            @Override // X.InterfaceC1637790sc2
            public final int LJII(long j) {
                return j > 1000 ? R.drawable.__res_0x7f0863f1 : j > 500 ? R.drawable.__res_0x7f0863ee : j > 200 ? R.drawable.__res_0x7f0863eb : j > 60 ? R.drawable.__res_0x7f0863e8 : R.drawable.__res_0x7f0863e5;
            }
        });
        c781420UeH.LIZ(C0UD7.class, new C0UDA());
        c781420UeH.LIZ(C0UD6.class, new C0UD9());
        if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
            c0ufi = new C773170UEm();
        } else {
            c0ufi = new C0UFI();
        }
        c781420UeH.LIZ(C0UDB.class, c0ufi);
        c781420UeH.LIZ(InterfaceC1647860ssH.class, new C0UFO());
        c781420UeH.LIZ(C0UDC.class, new C0UDC() { // from class: X.0UDH
        });
        c781420UeH.LIZ(C0UDD.class, new C0UDD() { // from class: X.0UDI
        });
        if (!PadConfigUtils.LIZJ() && !C1648180ssn.LIZ()) {
            c0ufk = new C773180UEn();
        } else {
            c0ufk = new C0UFK();
        }
        c781420UeH.LIZ(C0UDE.class, c0ufk);
        return c781420UeH;
    }
}
