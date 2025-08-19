package com.bytedance.android.livehostapi.platform.depend;

import X.InterfaceC1448290ngO;
import com.bytedance.android.livehostapi.platform.depend.IPropertyCache;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'GIFT_LIST' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* loaded from: classes25.dex */
public final class Properties implements InterfaceC1448290ngO {
    public static final /* synthetic */ Properties[] $VALUES;
    public static final Properties CLICK_RECORD_BUTTON_IN_END_LIVE;
    public static final Properties DECORATION_ANCHOR_ID;
    public static final Properties DECORATION_CUSTOMIZE_TEXT;
    public static final Properties DECORATION_LIST;
    public static final Properties DECORATION_TEXT_PASS_LEVEL;
    public static final Properties FAST_GIFT_HIDE_CONFIRM_GIFT;
    public static final Properties FIRST_ENTER_LIVE_START;
    public static final Properties GIFT_LIST;
    public static final Properties HAS_SHOW_FILTER_GUIDE;
    public static final Properties LAST_SHARE_CHANNEL;
    public static final Properties LIVE_INTERACT_BEAUTY_LEVEL;
    public static final Properties LIVE_INTERACT_PK_AUTO_MATCH;
    public static final Properties LIVE_INTERACT_PK_AUTO_START_MATCH;
    public static final Properties LIVE_INTERACT_PK_SETTING_RED_POINT;
    public static final Properties LIVE_INTERACT_PK_THEME;
    public static final Properties LIVE_INTERACT_PK_TIME_INDEX;
    public static final Properties LIVE_INTERACT_SETTING_RED_POINT;
    public static final Properties LIVE_LAST_SHOW_RED_POINT_TIME;
    public static final Properties LOCATION_HINT_SHOWN_COUNT;
    public static final Properties NEED_FAST_GIFT_HINT;
    public static final Properties SEND_DELAY_RED_ENVELOPE;
    public static final Properties SHOW_INTERACT_GUIDE;
    public static final Properties SHOW_LIVE_LANDSCAPE_GUIDE;
    public static final Properties SHOW_LIVE_PORTRAIT_GUIDE;
    public static final Properties SHOW_ROOM_DECORATION_TOAST;
    public final Object defVal;
    public final String key;
    public final boolean supportPersist = true;
    public final IPropertyCache.PropertyType type;

    @Override // X.InterfaceC1448290ngO
    public Object defValue() {
        return this.defVal;
    }

    @Override // X.InterfaceC1448290ngO
    public String key() {
        return this.key;
    }

    @Override // X.InterfaceC1448290ngO
    public boolean supportPersist() {
        return this.supportPersist;
    }

    @Override // X.InterfaceC1448290ngO
    public IPropertyCache.PropertyType type() {
        return this.type;
    }

    public static Properties[] values() {
        return (Properties[]) $VALUES.clone();
    }

    static {
        IPropertyCache.PropertyType propertyType = IPropertyCache.PropertyType.String;
        Properties properties = new Properties("GIFT_LIST", 0, "gift_list", propertyType, "");
        GIFT_LIST = properties;
        Properties properties2 = new Properties("LAST_SHARE_CHANNEL", 1, "last_share_channel", propertyType, "");
        LAST_SHARE_CHANNEL = properties2;
        IPropertyCache.PropertyType propertyType2 = IPropertyCache.PropertyType.Boolean;
        Boolean bool = Boolean.FALSE;
        Properties properties3 = new Properties("SHOW_LIVE_PORTRAIT_GUIDE", 2, "show_live_portrait_guide", propertyType2, bool);
        SHOW_LIVE_PORTRAIT_GUIDE = properties3;
        Properties properties4 = new Properties("SHOW_LIVE_LANDSCAPE_GUIDE", 3, "show_live_landscape_guide", propertyType2, bool);
        SHOW_LIVE_LANDSCAPE_GUIDE = properties4;
        Boolean bool2 = Boolean.TRUE;
        Properties properties5 = new Properties("FIRST_ENTER_LIVE_START", 4, "first_enter_live_start", propertyType2, bool2);
        FIRST_ENTER_LIVE_START = properties5;
        Properties properties6 = new Properties("CLICK_RECORD_BUTTON_IN_END_LIVE", 5, "click_record_button_in_end_live", propertyType2, bool);
        CLICK_RECORD_BUTTON_IN_END_LIVE = properties6;
        Properties properties7 = new Properties("HAS_SHOW_FILTER_GUIDE", 6, "has_show_filter_guide", propertyType2, bool);
        HAS_SHOW_FILTER_GUIDE = properties7;
        IPropertyCache.PropertyType propertyType3 = IPropertyCache.PropertyType.Long;
        Properties properties8 = new Properties("FAST_GIFT_HIDE_CONFIRM_GIFT", 7, "fast_gift_hide_confirm_gift", propertyType3, 0L);
        FAST_GIFT_HIDE_CONFIRM_GIFT = properties8;
        Properties properties9 = new Properties("DECORATION_ANCHOR_ID", 8, "room_decoration_anchor_id", propertyType3, 0L);
        DECORATION_ANCHOR_ID = properties9;
        IPropertyCache.PropertyType propertyType4 = IPropertyCache.PropertyType.Integer;
        Properties properties10 = new Properties("DECORATION_TEXT_PASS_LEVEL", 9, "room_decoration_text_pass_level", propertyType4, 31);
        DECORATION_TEXT_PASS_LEVEL = properties10;
        Properties properties11 = new Properties("DECORATION_CUSTOMIZE_TEXT", 10, "room_decoration_customize_text", propertyType, "");
        DECORATION_CUSTOMIZE_TEXT = properties11;
        Properties properties12 = new Properties("DECORATION_LIST", 11, "room_decoration_list", propertyType, "");
        DECORATION_LIST = properties12;
        Properties properties13 = new Properties("SHOW_INTERACT_GUIDE", 12, "has_shown_interact_guide", propertyType3, 0L);
        SHOW_INTERACT_GUIDE = properties13;
        Properties properties14 = new Properties("SEND_DELAY_RED_ENVELOPE", 13, "send_delay_red_envelope", propertyType2, bool2);
        SEND_DELAY_RED_ENVELOPE = properties14;
        Properties properties15 = new Properties("NEED_FAST_GIFT_HINT", 14, "need_fast_gift_hint", propertyType2, bool2);
        NEED_FAST_GIFT_HINT = properties15;
        Properties properties16 = new Properties("SHOW_ROOM_DECORATION_TOAST", 15, "show_room_decoration_toast", propertyType2, bool2);
        SHOW_ROOM_DECORATION_TOAST = properties16;
        Properties properties17 = new Properties("LOCATION_HINT_SHOWN_COUNT", 16, "location_hint_shown_count", propertyType4, 0);
        LOCATION_HINT_SHOWN_COUNT = properties17;
        Properties properties18 = new Properties("LIVE_INTERACT_SETTING_RED_POINT", 17, "live_interact_red_point", propertyType2, bool2);
        LIVE_INTERACT_SETTING_RED_POINT = properties18;
        Properties properties19 = new Properties("LIVE_INTERACT_PK_SETTING_RED_POINT", 18, "live_interact_pk_red_point", propertyType2, bool2);
        LIVE_INTERACT_PK_SETTING_RED_POINT = properties19;
        Properties properties20 = new Properties("LIVE_INTERACT_PK_AUTO_MATCH", 19, "live_interact_pk_auto_match", propertyType2, bool2);
        LIVE_INTERACT_PK_AUTO_MATCH = properties20;
        Properties properties21 = new Properties("LIVE_INTERACT_PK_AUTO_START_MATCH", 20, "live_interact_pk_auto_start_match", propertyType2, bool);
        LIVE_INTERACT_PK_AUTO_START_MATCH = properties21;
        Properties properties22 = new Properties("LIVE_INTERACT_PK_THEME", 21, "live_interact_pk_theme", propertyType, "");
        LIVE_INTERACT_PK_THEME = properties22;
        Properties properties23 = new Properties("LIVE_INTERACT_PK_TIME_INDEX", 22, "live_interact_pk_time_index", propertyType4, 1);
        LIVE_INTERACT_PK_TIME_INDEX = properties23;
        Properties properties24 = new Properties("LIVE_LAST_SHOW_RED_POINT_TIME", 23, "live_last_show_red_point_time", propertyType3, 0);
        LIVE_LAST_SHOW_RED_POINT_TIME = properties24;
        Properties properties25 = new Properties("LIVE_INTERACT_BEAUTY_LEVEL", 24, "live_interact_beauty_level", propertyType4, 2);
        LIVE_INTERACT_BEAUTY_LEVEL = properties25;
        $VALUES = new Properties[]{properties, properties2, properties3, properties4, properties5, properties6, properties7, properties8, properties9, properties10, properties11, properties12, properties13, properties14, properties15, properties16, properties17, properties18, properties19, properties20, properties21, properties22, properties23, properties24, properties25};
    }

    public static Properties valueOf(String str) {
        return (Properties) Enum.valueOf(Properties.class, str);
    }

    public Properties(String str, int i, String str2, IPropertyCache.PropertyType propertyType, Object obj) {
        this.key = str2;
        this.type = propertyType;
        this.defVal = obj;
    }
}
