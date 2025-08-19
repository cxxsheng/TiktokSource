package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.aweme.notice.api.bean.NoticeCount;
import com.ss.android.ugc.aweme.notification.sidebar.SceneNoticeCount;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;

/* renamed from: X.1584, reason: invalid class name */
/* loaded from: classes37.dex */
public final class AnonymousClass1584 {
    public static long LIZLLL;
    public static final AnonymousClass1584 LIZ = new AnonymousClass1584();
    public static final Map<String, List<NoticeCount>> LIZIZ = new LinkedHashMap();
    public static List<SceneNoticeCount> LIZJ = new ArrayList();
    public static final Map<String, List<Integer>> LJ = new LinkedHashMap();
    public static volatile boolean LJFF = true;

    public static List LIZLLL() {
        List list = (List) ((LinkedHashMap) LIZIZ).get("2");
        if (list == null) {
            return new ArrayList();
        }
        return list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v7, types: [X.1585] */
    static {
        PlatformAbility platformAbility = PlatformAbility.LIZIZ;
        if (platformAbility.getAwemeMain().Y()) {
            platformAbility.getAwemeMain().q0(new InterfaceC2248611Csy() { // from class: X.1585
                @Override // X.InterfaceC2248611Csy
                public final void onComponentHide() {
                }

                @Override // X.InterfaceC2248611Csy
                public final void LIZ(Long l) {
                    Integer num;
                    int iIntValue;
                    IMModuleTag iMModuleTag = IMModuleTag.UNREAD;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("IMsgReachComponentChangeListener onComponentChange, originUpdateTime=");
                    sb.append(l);
                    sb.append(", newUpdateTime=");
                    sb.append(AnonymousClass1584.LIZLLL);
                    Integer num2 = null;
                    IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
                    AnonymousClass1584 anonymousClass1584 = AnonymousClass1584.LIZ;
                    List<SceneNoticeCount> list = AnonymousClass1584.LIZJ;
                    ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
                    Iterator<T> it = list.iterator();
                    while (it.hasNext()) {
                        arrayList.add(((SceneNoticeCount) it.next()).clone());
                    }
                    AnonymousClass1584.LJII(CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList));
                    AnonymousClass1584.LJFF = true;
                    PlatformAbility platformAbility2 = PlatformAbility.LIZIZ;
                    C961160b0h c961160b0hD0 = platformAbility2.getAwemeMain().d0();
                    AnonymousClass1584 anonymousClass15842 = AnonymousClass1584.LIZ;
                    IMModuleTag iMModuleTag2 = IMModuleTag.UNREAD;
                    Pair[] pairArr = new Pair[3];
                    int iIntValue2 = 0;
                    pairArr[0] = TuplesKt.to("hashCode", Integer.toHexString(anonymousClass15842.hashCode()));
                    if (c961160b0hD0 != null) {
                        num = c961160b0hD0.LIZ;
                    } else {
                        num = null;
                    }
                    pairArr[1] = TuplesKt.to("sideBarEntranceBadgeInfo.badgeType", String.valueOf(num));
                    if (c961160b0hD0 != null) {
                        num2 = c961160b0hD0.LIZIZ;
                    }
                    pairArr[2] = TuplesKt.to("sideBarEntranceBadgeInfo.badgeCount", String.valueOf(num2));
                    IMLog2.LJIIJ(iMModuleTag2, "SceneNoticeRedPointProcessor_updateUnreadCount", MapsKt__MapsKt.mapOf(pairArr));
                    NoticeCount noticeCountLJFF = AnonymousClass1584.LJFF(AnonymousClass0356.LIZIZ);
                    if (c961160b0hD0 != null) {
                        if (platformAbility2.getAwemeMain().Y0(c961160b0hD0.LIZ)) {
                            if (noticeCountLJFF != null) {
                                noticeCountLJFF.setShowType(1);
                                Integer num3 = c961160b0hD0.LIZIZ;
                                if (num3 != null) {
                                    iIntValue = num3.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                noticeCountLJFF.setDotCount(iIntValue);
                                Integer num4 = c961160b0hD0.LIZIZ;
                                if (num4 != null) {
                                    iIntValue2 = num4.intValue();
                                }
                                noticeCountLJFF.setCount(iIntValue2);
                            }
                        } else if (platformAbility2.getAwemeMain().e1(c961160b0hD0.LIZ) && noticeCountLJFF != null) {
                            noticeCountLJFF.setShowType(2);
                            noticeCountLJFF.setDotCount(0);
                            Integer num5 = c961160b0hD0.LIZIZ;
                            if (num5 != null) {
                                iIntValue2 = num5.intValue();
                            }
                            noticeCountLJFF.setCount(iIntValue2);
                        }
                    } else if (noticeCountLJFF != null) {
                        noticeCountLJFF.setShowType(1);
                        noticeCountLJFF.setDotCount(0);
                        noticeCountLJFF.setCount(0);
                    }
                    EventBusWrapper.post(new AnonymousClass1586());
                }
            });
        }
    }

    public static List LJ() {
        ArrayList arrayList = new ArrayList();
        List list = (List) ((LinkedHashMap) LIZIZ).get("2");
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(Integer.valueOf(((NoticeCount) it.next()).getGroup()));
            }
        }
        return arrayList;
    }

    public static void LIZ() {
        for (List list : ((LinkedHashMap) LIZIZ).values()) {
            if (list != null) {
                list.clear();
            }
        }
        ((LinkedHashMap) LIZIZ).clear();
        Iterator<T> it = LIZJ.iterator();
        while (it.hasNext()) {
            List<NoticeCount> items = ((SceneNoticeCount) it.next()).getItems();
            if (items != null) {
                items.clear();
            }
        }
        LIZJ.clear();
    }

    public static void LIZIZ(NoticeCount noticeCount) {
        if (noticeCount == null) {
            return;
        }
        noticeCount.setCount(0);
        noticeCount.setDotCount(0);
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "SceneNoticeRedPointProcessor_clearUnreadByGroupAndScene", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("noticeCount", String.valueOf(noticeCount))));
    }

    public static List LIZJ(List list) {
        List<NoticeCount> items;
        Intrinsics.checkNotNullParameter(list, "list");
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            SceneNoticeCount sceneNoticeCount = (SceneNoticeCount) it.next();
            if (sceneNoticeCount.getScene() == 2 && (items = sceneNoticeCount.getItems()) != null) {
                arrayList.addAll(items);
            }
        }
        IMLog2.LJIIJ(IMModuleTag.UNREAD, "SceneNoticeRedPointProcessor_getAllEcomNoticeCount", MapsKt__MapsJVMKt.mapOf(TuplesKt.to("result", arrayList)));
        return arrayList;
    }

    public static NoticeCount LJFF(int i) {
        List list = (List) ((LinkedHashMap) LIZIZ).get(ProfileManager.VERSION);
        Object obj = null;
        if (list == null) {
            return null;
        }
        Iterator it = list.iterator();
        while (true) {
            if (!it.hasNext()) {
                break;
            }
            Object next = it.next();
            if (((NoticeCount) next).getGroup() == i) {
                obj = next;
                break;
            }
        }
        return (NoticeCount) obj;
    }

    public static void LJII(List list) {
        if (list != null) {
            Iterator it = list.iterator();
            while (it.hasNext()) {
                SceneNoticeCount sceneNoticeCount = (SceneNoticeCount) it.next();
                String strValueOf = String.valueOf(sceneNoticeCount.getScene());
                Map<String, List<NoticeCount>> map = LIZIZ;
                if (!map.containsKey(String.valueOf(sceneNoticeCount.getScene()))) {
                    map.put(strValueOf, new ArrayList());
                }
                List<NoticeCount> items = sceneNoticeCount.getItems();
                List<Integer> list2 = null;
                if (!TypeIntrinsics.isMutableList(items)) {
                    items = null;
                }
                map.put(strValueOf, items);
                Map<String, List<Integer>> map2 = LJ;
                if (!map2.containsKey(String.valueOf(sceneNoticeCount.getScene()))) {
                    map2.put(strValueOf, new ArrayList());
                }
                List<Integer> tileGroups = sceneNoticeCount.getTileGroups();
                if (TypeIntrinsics.isMutableList(tileGroups)) {
                    list2 = tileGroups;
                }
                map2.put(strValueOf, list2);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:73:0x01e2  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJI(java.util.List r18, X.C037S r19, java.lang.Integer r20) {
        /*
            Method dump skipped, instructions count: 485
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.AnonymousClass1584.LJI(java.util.List, X.037S, java.lang.Integer):void");
    }
}
