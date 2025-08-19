package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.IMEnum;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.abtest.ImSearchColorRing;
import com.ss.android.ugc.aweme.im.search.ui.ImSearchViewModel;
import com.xiaomi.mipush.sdk.PushMessageHelper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yKA, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1857350yKA {
    public static final C1857350yKA LIZ = new C1857350yKA();

    public static boolean LIZIZ(String uid) {
        Intrinsics.checkNotNullParameter(uid, "uid");
        int iLIZ = PlatformAbility.LIZIZ.getMoment().LIZ(uid);
        if ((!ImSearchColorRing.LJ && iLIZ == 1) || iLIZ == 0) {
            return false;
        }
        return true;
    }

    public static String LIZ(AbstractC1857320yK7 abstractC1857320yK7) {
        if (!(abstractC1857320yK7 instanceof C1857240yJz)) {
            if (abstractC1857320yK7 instanceof C559670LqU) {
                C559670LqU c559670LqU = (C559670LqU) abstractC1857320yK7;
                if (c559670LqU.LJIJ) {
                    if (c559670LqU.LJIIJ != null) {
                        return "private";
                    }
                    return "group";
                }
                return "history";
            }
            if (!(abstractC1857320yK7 instanceof C559680LqV)) {
                if (abstractC1857320yK7 instanceof C1857290yK4) {
                    return "function";
                }
                if (abstractC1857320yK7 instanceof C1857310yK6) {
                    return "general";
                }
                return null;
            }
            return "group";
        }
        return "private";
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00ce  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJ(java.lang.Integer r15, final int r16, final int r17, X.AbstractC1857320yK7 r18, final java.lang.String r19, final java.util.Map r20) {
        /*
            Method dump skipped, instructions count: 209
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1857350yKA.LJ(java.lang.Integer, int, int, X.0yK7, java.lang.String, java.util.Map):void");
    }

    public static void LJFF(String str, String str2, String str3, Integer num, Integer num2, String str4, String str5, Integer num3, boolean z, String str6, Map map) {
        String str7;
        C1849320y7D c1849320y7D = (C1849320y7D) C1866710yZG.LIZLLL();
        c1849320y7D.LJJIFFI("chat_type", str);
        c1849320y7D.LJJIFFI("conversation_id", str2);
        if (str3 != null) {
            c1849320y7D.LJJIFFI("to_user_id", str3);
        }
        if (num != null) {
            num.intValue();
            c1849320y7D.LJIL(num.intValue(), "relation_tag");
        }
        c1849320y7D.LJJIFFI("token_type", str5);
        c1849320y7D.LJJIFFI("search_type", str4);
        c1849320y7D.LJI(num2, "rank");
        c1849320y7D.LJI(num3, "search_rank");
        if (z) {
            str7 = ProfileManager.VERSION;
        } else {
            str7 = "0";
        }
        c1849320y7D.LJJIFFI("is_multi_search", str7);
        c1849320y7D.LIZ.appendParam((Map<? extends String, ? extends String>) map);
        C1866710yZG.LJFF(str6, c1849320y7D.builder());
    }

    public static void LIZJ(ImSearchViewModel vm, int i, String str, String str2, Integer num, String str3, Integer num2, String str4, String str5, Integer num3, Integer num4, boolean z) {
        String str6;
        Object obj;
        Intrinsics.checkNotNullParameter(vm, "vm");
        int i2 = vm.a;
        String str7 = "group";
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    str6 = "group";
                } else if (i2 != 3) {
                    if (i2 != 4) {
                        if (i2 != 5) {
                            str6 = null;
                        } else {
                            str6 = "function";
                        }
                    } else {
                        str6 = "history_detail";
                    }
                } else {
                    str6 = "history";
                }
            } else {
                str6 = "person";
            }
        } else {
            str6 = "general";
        }
        HashMap map = new HashMap();
        map.put("search_type", str6);
        map.put("token_type", str);
        map.put("rank", String.valueOf(i));
        map.put("conversation_id", str2);
        int i3 = IMEnum.ConversationType.SINGLE_CHAT;
        if (num != null && num.intValue() == i3) {
            str7 = "private";
        }
        map.put("chat_type", str7);
        if (str3 != null) {
            map.put("to_user_id", str3);
        }
        boolean zPA = vm.pA();
        String str8 = ProfileManager.VERSION;
        if (!zPA) {
            obj = "0";
        } else {
            obj = ProfileManager.VERSION;
        }
        map.put("is_recommended", obj);
        if (num2 != null) {
            map.put("online_status_timediff", String.valueOf(num2.intValue()));
        }
        if (str4 != null) {
            map.put(PushMessageHelper.MESSAGE_TYPE, str4);
        }
        if (str5 != null) {
            map.put("awe_type", str5);
        }
        if (num4 != null) {
            map.put("relation_tag", String.valueOf(num4.intValue()));
        }
        if (num3 != null) {
            map.put("search_rank", String.valueOf(num3.intValue()));
        }
        if (!z) {
            str8 = "0";
        }
        map.put("is_multi_search", str8);
        C1866710yZG.LJFF("im_search_result_click", map);
    }
}
