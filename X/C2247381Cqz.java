package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.abmock.ABManager;
import com.bytedance.ies.abmock.annotations.ABKey;
import com.bytedance.ies.abmock.annotations.Group;
import com.bytedance.ies.abmock.annotations.NoCache;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.TuplesKt;
import kotlin.jvm.JvmStatic;
import kotlin.text.StringsKt__StringNumberConversionsJVMKt;
import kotlin.text.StringsKt__StringNumberConversionsKt;

@NoCache
@ABKey("familiar_feed_im_greet_card")
/* renamed from: X.1Cqz, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes44.dex */
public final class C2247381Cqz extends C13MD<Map<String, ? extends String>> {
    public static final C2247381Cqz LIZJ = new C2247381Cqz();

    @Group(isDefault = true, value = "默认值")
    public static final Map<String, String> LIZLLL;

    @JvmStatic
    public static final int LIZJ() {
        Integer intOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_card_candidate_count");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 4;
    }

    @JvmStatic
    public static final int LIZLLL() {
        Integer intOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_card_strong_feedback_dismiss_count");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 1;
    }

    @JvmStatic
    public static final int LJ() {
        Integer intOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_card_strong_feedback_dismiss_day");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 10;
    }

    @JvmStatic
    public static final int LJFF() {
        Integer intOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_card_weak_feedback_dismiss_count");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 1;
    }

    @JvmStatic
    public static final int LJI() {
        Integer intOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_card_weak_feedback_dismiss_day");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 3;
    }

    @JvmStatic
    public static final double LJII() {
        Double doubleOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_double_6_60");
        if (str != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str)) != null) {
            return doubleOrNull.doubleValue();
        }
        return 0.5d;
    }

    @JvmStatic
    public static final double LJIIIZ() {
        Double doubleOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_double_61");
        if (str != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str)) != null) {
            return doubleOrNull.doubleValue();
        }
        return 0.5d;
    }

    @JvmStatic
    public static final int LJIIJ() {
        Integer intOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_familiar_insert_count_one_day");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 4;
    }

    @JvmStatic
    public static final int LJIIJJI() {
        Integer intOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_familiar_insert_count_one_feed");
        if (str != null && (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) != null) {
            return intOrNull.intValue();
        }
        return 3;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [java.lang.Object, java.util.Map<java.lang.String, ? extends java.lang.String>] */
    @Override // X.C13MD
    public final Map<String, ? extends String> LIZ() {
        ABManager aBManager = ABManager.getInstance();
        Map<String, String> map = LIZLLL;
        ?? valueSafely = aBManager.getValueSafely(false, "familiar_feed_im_greet_card", 31744, Map.class, map);
        if (valueSafely != 0) {
            return valueSafely;
        }
        return map;
    }

    @JvmStatic
    public static final double LJIIIIZZ() {
        Double doubleOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_double_0_5");
        if (str != null && (doubleOrNull = StringsKt__StringNumberConversionsJVMKt.toDoubleOrNull(str)) != null) {
            return doubleOrNull.doubleValue();
        }
        return 0.3d;
    }

    @JvmStatic
    public static final boolean LJIIL() {
        Integer intOrNull;
        String str = LIZJ.LIZIZ().get("im_greet_card_insert_enable");
        if (str == null || (intOrNull = StringsKt__StringNumberConversionsKt.toIntOrNull(str)) == null || intOrNull.intValue() != 1) {
            return false;
        }
        return true;
    }

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        TuplesKt.to("im_greet_card_insert_enable", "0");
        TuplesKt.to("im_greet_card_insert_count_one_day", ProfileManager.VERSION);
        TuplesKt.to("im_greet_card_insert_count_one_feed_in_familiar", ProfileManager.VERSION);
        TuplesKt.to("im_greet_card_insert_count_one_feed_in_recommend", ProfileManager.VERSION);
        TuplesKt.to("im_greet_familiar_insert_count_one_feed", "4");
        TuplesKt.to("im_greet_familiar_insert_count_one_day", "3");
        TuplesKt.to("im_greet_card_strong_feedback_dismiss_count", ProfileManager.VERSION);
        TuplesKt.to("im_greet_card_strong_feedback_dismiss_day", "10");
        TuplesKt.to("im_greet_card_weak_feedback_dismiss_count", ProfileManager.VERSION);
        TuplesKt.to("im_greet_card_weak_feedback_dismiss_day", "3");
        TuplesKt.to("im_greet_card_candidate_count", "4");
        TuplesKt.to("im_greet_double_0_5", "0.3");
        TuplesKt.to("im_greet_double_6_60", "0.5");
        TuplesKt.to("im_greet_double_61", "0.5");
        LIZLLL = linkedHashMap;
    }
}
