package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.exp.PostRollback;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.playlet.mob.MobTrackerChain;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ConcurrentLinkedDeque;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0u7N, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1695660u7N {
    public static final List<InterfaceC1695680u7P> LIZ = CollectionsKt__CollectionsJVMKt.listOf(new InterfaceC1695680u7P() { // from class: X.0u7O
        @Override // X.InterfaceC1695680u7P
        public final C1695610u7I LIZ(Object obj, Map map) {
            if (obj instanceof Aweme) {
                return new C1695610u7I((Aweme) obj, map);
            }
            return null;
        }
    });

    public static void LIZ(Aweme aweme, String str) {
        String str2;
        String seriesId;
        boolean z;
        Map mapLJI;
        String str3;
        String extraParams;
        String str4;
        String seriesId2;
        String params;
        String str5;
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
        if (str == null) {
            str2 = "";
        } else {
            str2 = str;
        }
        if (aweme == null || (seriesId = aweme.getSeriesId()) == null) {
            seriesId = "";
        }
        MobTrackerChain.Companion.LIZ(str2, "__current_playlet_id", seriesId);
        if (interfaceC1697150u9mLJIIIIZZ != null && interfaceC1697150u9mLJIIIIZZ.LJIILLIIL()) {
            z = true;
        } else {
            z = false;
        }
        if (z && aweme != null) {
            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ2 = C1697140u9l.LJIIIIZZ(str);
            if (interfaceC1697150u9mLJIIIIZZ2 != null) {
                params = interfaceC1697150u9mLJIIIIZZ2.getParams("play_video_method");
            } else {
                params = null;
            }
            aweme.setPlaySlideMethod(params);
            if (Intrinsics.areEqual(str, "homepage_hot") || Intrinsics.areEqual(str, "homepage_playlet_stream")) {
                MobTrackerChain.Companion.LIZIZ(str, "ce_outer_vv", String.valueOf(aweme.getCeOuterVV()));
                if (aweme.isOutBlock()) {
                    str5 = ProfileManager.VERSION;
                } else {
                    str5 = "0";
                }
                MobTrackerChain.Companion.LIZIZ(str, "ce_is_out_block", str5);
            }
        }
        if ((interfaceC1697150u9mLJIIIIZZ != null && interfaceC1697150u9mLJIIIIZZ.LJIILLIIL()) || Intrinsics.areEqual(str, "playlet_center_page_stream")) {
            if (str == null) {
                str4 = "";
            } else {
                str4 = str;
            }
            if (aweme == null || (seriesId2 = aweme.getSeriesId()) == null) {
                seriesId2 = "";
            }
            MobTrackerChain.Companion.LIZ(str4, "__temp_from_playlet_id", seriesId2);
        }
        Map mapLJ = MobTrackerChain.Companion.LJ(aweme, str);
        Iterator<T> it = LIZ.iterator();
        while (it.hasNext()) {
            C1695610u7I c1695610u7ILIZ = ((InterfaceC1695680u7P) it.next()).LIZ(aweme, mapLJ);
            if (c1695610u7ILIZ != null && (mapLJI = c1695610u7ILIZ.LJI()) != null) {
                for (Map.Entry entry : mapLJI.entrySet()) {
                    if (str == null) {
                        str3 = "";
                    } else {
                        str3 = str;
                    }
                    if (!c1695610u7ILIZ.LIZ(interfaceC1697150u9mLJIIIIZZ, str3, (String) entry.getKey())) {
                        CharSequence charSequence = (CharSequence) entry.getValue();
                        if (charSequence == null || charSequence.length() == 0) {
                            String str6 = (String) entry.getKey();
                            if (str6 == null) {
                                str6 = "";
                            }
                            ConcurrentHashMap<InterfaceC1697150u9m, ConcurrentLinkedDeque<InterfaceC1697150u9m>> concurrentHashMap = C1697140u9l.LIZ;
                            InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ3 = C1697140u9l.LJIIIIZZ(str);
                            if (interfaceC1697150u9mLJIIIIZZ3 != null) {
                                extraParams = interfaceC1697150u9mLJIIIIZZ3.getExtraParams(str6);
                            } else {
                                extraParams = null;
                            }
                            c1695610u7ILIZ.LJFF((String) entry.getKey(), extraParams);
                        }
                        String str7 = (String) entry.getKey();
                        if (str7 == null) {
                            str7 = "";
                        }
                        MobTrackerChain.Companion.LIZIZ(str, str7, (String) entry.getValue());
                        String str8 = (String) entry.getKey();
                        if (str8 == null) {
                            str8 = "";
                        }
                        MobTrackerChain.Companion.LIZ(str, str8, (String) entry.getValue());
                    }
                }
            }
        }
    }

    public static void LIZIZ(String str, C1695610u7I data, C1695610u7I c1695610u7I) {
        Intrinsics.checkNotNullParameter(data, "data");
        InterfaceC1697150u9m interfaceC1697150u9mLJIIIIZZ = C1697140u9l.LJIIIIZZ(str);
        if (((Boolean) PostRollback.LIZ.getValue()).booleanValue()) {
            Map mapLJI = data.LJI();
            if (mapLJI != null) {
                for (Map.Entry entry : mapLJI.entrySet()) {
                    MobTrackerChain.Companion.LIZIZ(str, (String) entry.getKey(), (String) entry.getValue());
                    MobTrackerChain.Companion.LIZ(str, (String) entry.getKey(), (String) entry.getValue());
                    c1695610u7I.LJFF((String) entry.getKey(), (String) entry.getValue());
                }
                return;
            }
            return;
        }
        Map mapLJI2 = data.LJI();
        if (mapLJI2 != null) {
            for (Map.Entry entry2 : mapLJI2.entrySet()) {
                if ((interfaceC1697150u9mLJIIIIZZ != null && interfaceC1697150u9mLJIIIIZZ.LJIILLIIL()) || !data.LIZ(interfaceC1697150u9mLJIIIIZZ, str, (String) entry2.getKey())) {
                    MobTrackerChain.Companion.LIZIZ(str, (String) entry2.getKey(), (String) entry2.getValue());
                    MobTrackerChain.Companion.LIZ(str, (String) entry2.getKey(), (String) entry2.getValue());
                }
                c1695610u7I.LJFF((String) entry2.getKey(), (String) entry2.getValue());
            }
        }
    }
}
