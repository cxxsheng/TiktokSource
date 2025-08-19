package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.payment.trackevent.FeedPaymentTrackUtil;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.0tzW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes28.dex */
public final class C1690790tzW {
    public static Pair<String, Boolean> LIZ = new Pair<>("", Boolean.FALSE);
    public static final List<C01YB> LIZIZ = new ArrayList();

    public static void LIZ(String awemeId) {
        Intrinsics.checkNotNullParameter(awemeId, "awemeId");
        if (Intrinsics.areEqual(LIZ.getFirst(), awemeId)) {
            return;
        }
        LIZ = new Pair<>(awemeId, Boolean.FALSE);
    }

    public static void LIZLLL(String str, String str2, String str3) {
        Map<String, List<String>> map;
        String str4;
        if (str2 == null) {
            if (str3 == null) {
                return;
            }
            List<C01YB> list = LIZIZ;
            C01YB c01yb = (C01YB) CollectionsKt___CollectionsKt.lastOrNull((List) list);
            if (c01yb != null) {
                str4 = c01yb.LIZIZ;
            } else {
                str4 = null;
            }
            if (!Intrinsics.areEqual(str3, str4)) {
                C01YB c01yb2 = (C01YB) CollectionsKt___CollectionsKt.lastOrNull((List) list);
                if (c01yb2 != null) {
                    c01yb2.LIZIZ = str3;
                    return;
                }
                return;
            }
        } else {
            List<C01YB> list2 = LIZIZ;
            if ((list2 instanceof Collection) && ((ArrayList) list2).isEmpty()) {
                ((ArrayList) LIZIZ).add(new C01YB(str2));
            } else {
                Iterator it = ((ArrayList) list2).iterator();
                while (it.hasNext()) {
                    if (Intrinsics.areEqual(((C01YB) it.next()).LIZ, str2)) {
                        C01YB c01yb3 = (C01YB) CollectionsKt___CollectionsKt.lastOrNull((List) LIZIZ);
                        while (c01yb3 != null && !Intrinsics.areEqual(c01yb3.LIZ, str2)) {
                            List<C01YB> list3 = LIZIZ;
                            CollectionsKt__MutableCollectionsKt.removeLast(list3);
                            c01yb3 = (C01YB) CollectionsKt___CollectionsKt.lastOrNull((List) list3);
                        }
                    }
                }
                ((ArrayList) LIZIZ).add(new C01YB(str2));
            }
        }
        C01YB c01yb4 = (C01YB) CollectionsKt___CollectionsKt.lastOrNull((List) LIZIZ);
        if (c01yb4 != null && (map = c01yb4.LIZJ) != null) {
            TypeIntrinsics.asMutableMap(map).remove(str);
        }
    }

    public static void LIZIZ(Aweme aweme, String str, String eventName, String str2, Map param) {
        String aid;
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(param, "param");
        if (aweme != null && (aid = aweme.getAid()) != null && aid.length() != 0) {
            if (str2 != null) {
                List<C01YB> list = LIZIZ;
                if ((list instanceof Collection) && ((ArrayList) list).isEmpty()) {
                    ((ArrayList) LIZIZ).add(new C01YB(str2));
                } else {
                    Iterator it = ((ArrayList) list).iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.areEqual(((C01YB) it.next()).LIZ, str2)) {
                            C01YB c01yb = (C01YB) CollectionsKt___CollectionsKt.lastOrNull((List) LIZIZ);
                            while (c01yb != null && !Intrinsics.areEqual(c01yb.LIZ, str2)) {
                                List<C01YB> list2 = LIZIZ;
                                CollectionsKt__MutableCollectionsKt.removeLast(list2);
                                c01yb = (C01YB) CollectionsKt___CollectionsKt.lastOrNull((List) list2);
                            }
                        }
                    }
                    ((ArrayList) LIZIZ).add(new C01YB(str2));
                }
            }
            C01YB c01yb2 = (C01YB) CollectionsKt___CollectionsKt.lastOrNull((List) LIZIZ);
            if (c01yb2 != null) {
                if (c01yb2.LIZJ.get(aid) != null) {
                    List<String> list3 = c01yb2.LIZJ.get(aid);
                    Intrinsics.checkNotNull(list3);
                    if (list3.contains(eventName)) {
                        return;
                    }
                }
                Map<String, List<String>> map = c01yb2.LIZJ;
                ArrayList arrayList = new ArrayList();
                List<String> listEmptyList = c01yb2.LIZJ.get(aid);
                if (listEmptyList == null) {
                    listEmptyList = CollectionsKt__CollectionsKt.emptyList();
                }
                arrayList.addAll(listEmptyList);
                arrayList.add(eventName);
                map.put(aid, arrayList);
                C1697090u9g.LJIILJJIL(str, eventName, param, aweme, null);
            }
        }
    }

    public static void LIZJ(Aweme aweme, String enterFrom, String previousPage, String str, boolean z) {
        Map<? extends String, ? extends String> mapLIZ;
        String str2;
        Intrinsics.checkNotNullParameter(aweme, "aweme");
        Intrinsics.checkNotNullParameter(enterFrom, "enterFrom");
        Intrinsics.checkNotNullParameter(previousPage, "previousPage");
        if (Intrinsics.areEqual(aweme.getAid(), LIZ.getFirst()) && !LIZ.getSecond().booleanValue()) {
            LIZ = new Pair<>(LIZ.getFirst(), Boolean.TRUE);
            EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
            if (C1693080u3D.LIZLLL(aweme)) {
                mapLIZ = FeedPaymentTrackUtil.Companion.LJIILL(aweme, enterFrom);
            } else {
                mapLIZ = C1692950u30.LIZ(aweme, enterFrom);
            }
            eventMapBuilderNewBuilder.appendParam(mapLIZ);
            eventMapBuilderNewBuilder.appendParam("enter_from", enterFrom);
            eventMapBuilderNewBuilder.appendParam("previous_page", previousPage);
            eventMapBuilderNewBuilder.appendParam("from_group_id", str);
            String str3 = ProfileManager.VERSION;
            if (!z) {
                str2 = "0";
            } else {
                str2 = ProfileManager.VERSION;
            }
            eventMapBuilderNewBuilder.appendParam("is_landscape_status", str2);
            if (aweme.getMixInfo() == null || !C1699130uCy.LJIJ(aweme.getMixInfo())) {
                str3 = "0";
            }
            eventMapBuilderNewBuilder.appendParam("is_playlet_compilation", str3);
            C1697090u9g.LJIILJJIL(enterFrom, "ce_video_play_notry", eventMapBuilderNewBuilder.builder(), aweme, null);
        }
    }
}
