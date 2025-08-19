package X;

import com.bytedance.android.livesdk.config.LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_CUT_SIZE;
import com.bytedance.android.livesdk.config.LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_MAX_SIZE;
import com.bytedance.android.livesdk.config.LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_UPDATE_INTERVAL;
import com.bytedance.android.livesdk.config.LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_UPDATE_SIZE;
import com.bytedance.android.livesdk.config.LIVE_NEW_CHAT_CHANNEL_ENABLE_EGG_ANIM;
import com.bytedance.android.livesdk.config.LIVE_NEW_CHAT_CHANNEL_PRINT_ANIM_PLAYER_LOG;
import com.bytedance.android.livesdk.config.SSettingKey;
import java.util.Collection;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0OrM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes8.dex */
public final class C636650OrM {
    public static final boolean LIZ;
    public static final boolean LIZIZ;
    public static final boolean LIZJ;
    public static final boolean LIZLLL;
    public static final boolean LJ;
    public static final boolean LJFF;
    public static final List<String> LJI;
    public static final int LJII;
    public static final boolean LJIIIIZZ;
    public static final boolean LJIIIZ;
    public static final boolean LJIIJ;
    public static final int LJIIJJI;
    public static final int LJIIL;
    public static final long LJIILIIL;
    public static final int LJIILJJIL;
    public static final float LJIILL;

    static {
        boolean z;
        Boolean value = new SSettingKey<Boolean>() { // from class: X.0OrH
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        LIZ = value.booleanValue();
        Boolean value2 = new SSettingKey<Boolean>() { // from class: X.0OrJ
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value2, "getValue(...)");
        LIZIZ = value2.booleanValue();
        Boolean value3 = new SSettingKey<Boolean>() { // from class: X.0OrN
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value3, "getValue(...)");
        LIZJ = value3.booleanValue();
        Boolean value4 = new SSettingKey<Boolean>() { // from class: X.0OrO
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value4, "getValue(...)");
        LIZLLL = value4.booleanValue();
        Boolean value5 = new SSettingKey<Boolean>() { // from class: X.0OrL
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value5, "getValue(...)");
        boolean zBooleanValue = value5.booleanValue();
        LJ = zBooleanValue;
        if (zBooleanValue && new SSettingKey<Boolean>() { // from class: X.0OrI
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue().booleanValue()) {
            z = true;
        } else {
            z = false;
        }
        LJFF = z;
        Collection value6 = new SSettingKey<List<? extends String>>() { // from class: X.0OrQ
            {
                CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"戳一戳", "比心", "在干嘛", "绝了"});
                CollectionsKt__CollectionsKt.listOf((Object[]) new String[]{"戳一戳", "比心", "在干嘛", "绝了"});
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value6, "getValue(...)");
        LJI = (List) value6;
        Integer value7 = new SSettingKey<Integer>() { // from class: X.04W2
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value7, "getValue(...)");
        LJII = value7.intValue();
        Boolean value8 = LIVE_NEW_CHAT_CHANNEL_ENABLE_EGG_ANIM.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value8, "getValue(...)");
        LJIIIIZZ = value8.booleanValue();
        Boolean value9 = LIVE_NEW_CHAT_CHANNEL_PRINT_ANIM_PLAYER_LOG.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value9, "getValue(...)");
        LJIIIZ = value9.booleanValue();
        Boolean value10 = new SSettingKey<Boolean>() { // from class: X.0OrP
            {
                Boolean bool = Boolean.TRUE;
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value10, "getValue(...)");
        LJIIJ = value10.booleanValue();
        Integer value11 = LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_MAX_SIZE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value11, "getValue(...)");
        LJIIJJI = value11.intValue();
        Integer value12 = LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_CUT_SIZE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value12, "getValue(...)");
        LJIIL = value12.intValue();
        Long value13 = LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_UPDATE_INTERVAL.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value13, "getValue(...)");
        LJIILIIL = value13.longValue();
        Integer value14 = LIVE_CHAT_CHANNEL_CONFIG_MESSAGE_UPDATE_SIZE.INSTANCE.getValue();
        Intrinsics.checkNotNullExpressionValue(value14, "getValue(...)");
        LJIILJJIL = value14.intValue();
        Float value15 = new SSettingKey<Float>() { // from class: X.01je
            {
                Float.valueOf(550.0f);
            }
        }.getValue();
        Intrinsics.checkNotNullExpressionValue(value15, "getValue(...)");
        LJIILL = value15.floatValue();
    }
}
