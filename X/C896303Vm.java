package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.services.apm.api.EnsureManager;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.plato.business.experience.sequence.utils.FeedUnreadIndexHolder;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.03Vm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes12.dex */
public final class C896303Vm {
    public static final HashMap<String, HashSet<String>> LIZ = new HashMap<>();

    public static boolean LIZ(Aweme aweme) {
        if (!C1BCM.LIZ(aweme) || aweme.isAd()) {
            return false;
        }
        if (!C21629519e6.LJJLIIJ(aweme) && !C21629519e6.LJJJIL(aweme)) {
            return false;
        }
        return true;
    }

    public static HashSet LIZIZ(String eventType) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        HashMap<String, HashSet<String>> map = LIZ;
        HashSet<String> hashSet = map.get(eventType);
        if (hashSet == null) {
            HashSet<String> hashSet2 = new HashSet<>();
            map.put(eventType, hashSet2);
            return hashSet2;
        }
        return hashSet;
    }

    public static List LIZJ(String eventType, boolean z) {
        List listLIZIZ;
        int iLIZLLL;
        boolean z2;
        int size;
        List listSubList;
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        try {
            FeedUnreadIndexHolder.LIZ.getClass();
            listLIZIZ = FeedUnreadIndexHolder.LIZIZ("homepage_hot");
            iLIZLLL = FeedUnreadIndexHolder.LIZLLL("homepage_hot");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.c2r.h.c2u", "gunc2feli", "java/lang/Exception", ProfileManager.VERSION);
            EnsureManager.ensureNotReachHere(e, "C2UnconsumedFeedCache");
        }
        if (iLIZLLL >= 0) {
            boolean z3 = true;
            int i = 0;
            if (listLIZIZ != null && !listLIZIZ.isEmpty()) {
                z2 = false;
            } else {
                z2 = true;
            }
            if (!z2 && iLIZLLL < listLIZIZ.size()) {
                int size2 = listLIZIZ.size();
                int i2 = iLIZLLL;
                while (true) {
                    if (i2 < size2) {
                        if (!LIZ((Aweme) listLIZIZ.get(i2))) {
                            i2++;
                        } else {
                            iLIZLLL = i2;
                            break;
                        }
                    } else {
                        i2 = -1;
                        break;
                    }
                }
                listLIZIZ.size();
                ArrayList arrayList = new ArrayList();
                for (Object obj : listLIZIZ) {
                    if (LIZ((Aweme) obj)) {
                        arrayList.add(obj);
                    }
                }
                if (arrayList.size() < 6) {
                    z3 = false;
                }
                if (!z3) {
                    arrayList = null;
                }
                if (arrayList != null) {
                    if (arrayList.size() < listLIZIZ.size()) {
                        if (i2 != -1) {
                            iLIZLLL = arrayList.indexOf(listLIZIZ.get(iLIZLLL));
                        } else {
                            iLIZLLL = arrayList.size();
                        }
                    }
                    int i3 = iLIZLLL + 6;
                    if (arrayList.size() >= i3) {
                        listSubList = arrayList.subList(iLIZLLL, i3);
                        size = 6;
                    } else {
                        int size3 = iLIZLLL - (i3 - arrayList.size());
                        size = 6 - (i3 - arrayList.size());
                        listSubList = arrayList.subList(size3, arrayList.size());
                    }
                    if (listSubList.size() == 6) {
                        if (!z) {
                            for (Object obj2 : listSubList) {
                                int i4 = i + 1;
                                if (i < 0) {
                                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                                }
                                Aweme aweme = (Aweme) obj2;
                                Intrinsics.checkNotNullParameter(aweme, "<this>");
                                aweme.putOtherParams("IS_FROM_C1_CACHE", Boolean.TRUE);
                                if (i >= 6 - size) {
                                    HashSet hashSetLIZIZ = LIZIZ(eventType);
                                    String aid = aweme.getAid();
                                    if (aid == null) {
                                        aid = "";
                                    }
                                    hashSetLIZIZ.add(aid);
                                }
                                i = i4;
                            }
                        }
                        return CollectionsKt___CollectionsKt.toMutableList((Collection) listSubList);
                    }
                }
                return new ArrayList();
            }
        }
        return new ArrayList();
    }
}
