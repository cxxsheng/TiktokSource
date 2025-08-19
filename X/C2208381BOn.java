package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.ss.android.ugc.aweme.app.event.EventMapBuilder;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BOn, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2208381BOn {
    @JvmStatic
    public static final void LIZ(int i, int i2) {
        EventMapBuilder eventMapBuilderNewBuilder = EventMapBuilder.newBuilder();
        eventMapBuilderNewBuilder.appendParam("status", i);
        eventMapBuilderNewBuilder.appendParam("code", i2);
        eventMapBuilderNewBuilder.appendParam("msg", "");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("edit_tab_update_check", eventMapBuilderNewBuilder.builder(), "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabCheckHelper", "com.ss.android.ugc.aweme.homepage.edit.mob.HomepageEditTabCheckHelper", "checkEditTabUpdate", "(IILjava/lang/String;)V", ProfileManager.VERSION);
    }

    @JvmStatic
    public static final int LIZIZ(List<C2208401BOp> data, List<C2208401BOp> compareData) {
        List<C2208391BOo> list;
        Object next;
        List<C2208391BOo> list2;
        Object next2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(compareData, "compareData");
        ArrayList arrayList = (ArrayList) data;
        ArrayList arrayList2 = (ArrayList) compareData;
        if (arrayList.size() != arrayList2.size()) {
            return 1;
        }
        Iterator it = arrayList.iterator();
        int i = 0;
        while (it.hasNext()) {
            Object next3 = it.next();
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            C2208401BOp c2208401BOp = (C2208401BOp) next3;
            if (i >= arrayList2.size()) {
                return 1;
            }
            if (!Intrinsics.areEqual(c2208401BOp.LIZ, ((C2208401BOp) arrayList2.get(i)).LIZ)) {
                return 2;
            }
            i = i2;
        }
        Iterator it2 = arrayList.iterator();
        while (true) {
            list = null;
            if (it2.hasNext()) {
                next = it2.next();
                if (Intrinsics.areEqual(((C2208401BOp) next).LIZ, "homepage_home")) {
                    break;
                }
            } else {
                next = null;
                break;
            }
        }
        C2208401BOp c2208401BOp2 = (C2208401BOp) next;
        if (c2208401BOp2 != null) {
            list2 = c2208401BOp2.LIZLLL;
        } else {
            list2 = null;
        }
        Iterator it3 = arrayList2.iterator();
        while (true) {
            if (it3.hasNext()) {
                next2 = it3.next();
                if (Intrinsics.areEqual(((C2208401BOp) next2).LIZ, "homepage_home")) {
                    break;
                }
            } else {
                next2 = null;
                break;
            }
        }
        C2208401BOp c2208401BOp3 = (C2208401BOp) next2;
        if (c2208401BOp3 != null) {
            list = c2208401BOp3.LIZLLL;
        }
        if (list2 != null && list != null) {
            if (list2.size() != list.size()) {
                return 1;
            }
            int i3 = 0;
            for (Object obj : list2) {
                int i4 = i3 + 1;
                if (i3 < 0) {
                    CollectionsKt__CollectionsKt.throwIndexOverflow();
                }
                C2208391BOo c2208391BOo = (C2208391BOo) obj;
                if (i3 >= list.size()) {
                    return 1;
                }
                C2208391BOo c2208391BOo2 = list.get(i3);
                if (Intrinsics.areEqual(c2208391BOo.LIZ, c2208391BOo2.LIZ) && c2208391BOo.LIZJ == c2208391BOo2.LIZJ && c2208391BOo.LIZLLL == c2208391BOo2.LIZLLL && c2208391BOo.LJ == c2208391BOo2.LJ) {
                    List<C2208391BOo> list3 = c2208391BOo.LJFF;
                    List<C2208391BOo> list4 = c2208391BOo2.LJFF;
                    if (list3 == null) {
                        if (list4 != null) {
                            return 3;
                        }
                    } else if (list4 != null && list3.size() == list4.size()) {
                        int i5 = 0;
                        for (Object obj2 : list3) {
                            int i6 = i5 + 1;
                            if (i5 < 0) {
                                CollectionsKt__CollectionsKt.throwIndexOverflow();
                            }
                            C2208391BOo c2208391BOo3 = (C2208391BOo) obj2;
                            if (i5 < list4.size()) {
                                C2208391BOo c2208391BOo4 = list4.get(i5);
                                if (Intrinsics.areEqual(c2208391BOo3.LIZ, c2208391BOo4.LIZ) && c2208391BOo3.LIZJ == c2208391BOo4.LIZJ && c2208391BOo3.LIZLLL == c2208391BOo4.LIZLLL && c2208391BOo.LJ == c2208391BOo2.LJ) {
                                    i5 = i6;
                                } else {
                                    return 4;
                                }
                            } else {
                                return 3;
                            }
                        }
                    } else {
                        return 3;
                    }
                    i3 = i4;
                } else {
                    return 2;
                }
            }
            return 0;
        }
        return 6;
    }
}
