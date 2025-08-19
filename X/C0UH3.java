package X;

import com.bytedance.android.livesdk.gift.platform.business.config.GiftConfigKey;
import com.ss.android.ugc.aweme.R;

/* renamed from: X.0UH3, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0UH3 extends C0UH5 {
    @Override // X.C0UH5, X.C0UH7
    public C781420UeH create() {
        C781420UeH c781420UeHCreate = super.create();
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_ITEM_HEIGHT_DIP, 110);
        GiftConfigKey giftConfigKey = GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_HONOR_LEVEL;
        Boolean bool = Boolean.TRUE;
        c781420UeHCreate.LIZIZ(giftConfigKey, bool);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_DEFAULT_TOP_TEXT, Integer.valueOf(R.string.__res_0x7f11997b));
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_SEND_GIFT_FANS_CLUB_PRE_CHECK, bool);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_TRAY_BG_EFFECT, bool);
        GiftConfigKey giftConfigKey2 = GiftConfigKey.KEY_VIDEO_GIFT_ENABLE_LANDSCAPE_EFFECT;
        Boolean bool2 = Boolean.FALSE;
        c781420UeHCreate.LIZIZ(giftConfigKey2, bool2);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_DIALOG_ENABLE_NEW_STYLE_VH, bool);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_NORMAL_GIFT_COMBO_ANIM_STYLE, 1);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_SHOW_HONOR_ICON, bool2);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_SHOW_AVATAR_BORDER, bool2);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_CORE_HONOR_WIDGET_USE_NEW_MARGIN, bool);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_CORE_HONOR_WIDGET_NEED_LABEL_COLOR, bool);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_CORE_HONOR_VIEW_USE_PIC, bool);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_FIRST_CHARGE_GUIDE, bool);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_AUTO_DISMISS, bool);
        c781420UeHCreate.LIZIZ(GiftConfigKey.KEY_GIFT_GUIDE_SHOW_SPECIAL_NICK, bool);
        c781420UeHCreate.LIZ(InterfaceC1651560syF.class, new C1648020ssX() { // from class: X.0UH4
            @Override // X.C1648020ssX, X.InterfaceC1651560syF
            public final boolean LIZLLL() {
                return true;
            }

            @Override // X.C1648020ssX, X.InterfaceC1651560syF
            public final boolean LJ(boolean z) {
                return !z;
            }
        });
        c781420UeHCreate.LIZ(InterfaceC1637790sc2.class, new C1638100scX());
        c781420UeHCreate.LIZ(C0UD7.class, new C0UDA() { // from class: X.0UDG
        });
        c781420UeHCreate.LIZ(C0UD6.class, new C0UD9() { // from class: X.0UDF
        });
        c781420UeHCreate.LIZ(InterfaceC1647860ssH.class, new C0UFN());
        return c781420UeHCreate;
    }
}
