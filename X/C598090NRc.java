package X;

import com.bytedance.android.shopping.store.home.entity.ECStoreHomeTabResponseTabkit;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.Gson;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0NRc, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C598090NRc {
    public static C598100NRd LIZ(ECStoreHomeTabResponseTabkit response) {
        Integer numLIZ;
        ArrayList arrayList;
        String str;
        List<C598120NRf> list;
        List<C603390Neo> listLJIIIZ;
        Integer numLIZ2;
        List<C603390Neo> listLJIIIZ2;
        Object objFromJson;
        C598220NRp c598220NRp;
        Intrinsics.checkNotNullParameter(response, "response");
        C598100NRd c598100NRd = new C598100NRd();
        c598100NRd.LIZ = response;
        C603490Ney tabkitResponse = response.getTabkitResponse();
        if (tabkitResponse != null && (listLJIIIZ2 = tabkitResponse.LJIIIZ()) != null) {
            for (C603390Neo c603390Neo : listLJIIIZ2) {
                String strLIZIZ = c603390Neo.LIZIZ();
                if (strLIZIZ != null) {
                    try {
                        objFromJson = new Gson().fromJson(strLIZIZ, C598220NRp.class);
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.a.sh.sto.hom.ent1.ecs96", "utabres1", "java/lang/Exception", ProfileManager.VERSION);
                        objFromJson = null;
                    }
                    c598220NRp = (C598220NRp) objFromJson;
                } else {
                    c598220NRp = null;
                }
                c603390Neo.LJIL = c598220NRp;
            }
        }
        C603490Ney tabkitResponse2 = response.getTabkitResponse();
        if (tabkitResponse2 != null) {
            numLIZ = tabkitResponse2.LIZ();
        } else {
            numLIZ = null;
        }
        c598100NRd.LIZJ = numLIZ;
        C603490Ney tabkitResponse3 = response.getTabkitResponse();
        if (tabkitResponse3 != null && (listLJIIIZ = tabkitResponse3.LJIIIZ()) != null) {
            arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(listLJIIIZ, 10));
            for (C603390Neo c603390Neo2 : listLJIIIZ) {
                C603490Ney tabkitResponse4 = response.getTabkitResponse();
                if (tabkitResponse4 != null) {
                    numLIZ2 = tabkitResponse4.LIZ();
                } else {
                    numLIZ2 = null;
                }
                arrayList.add(C598210NRo.LIZ(c603390Neo2, numLIZ2));
            }
        } else {
            arrayList = null;
        }
        c598100NRd.LIZIZ = arrayList;
        Map<String, String> logExtra = response.getLogExtra();
        if (logExtra != null) {
            str = logExtra.get("temp_id");
        } else {
            str = null;
        }
        c598100NRd.LIZLLL = str;
        c598100NRd.LJ = response.getPerfLogExtra();
        List<C598120NRf> list2 = c598100NRd.LIZIZ;
        if (list2 != null && !list2.isEmpty() && (list = c598100NRd.LIZIZ) != null) {
            for (C598120NRf c598120NRf : list) {
                c598120NRf.LJJII = null;
                List<C598120NRf> list3 = c598120NRf.LIZIZ;
                if (list3 != null) {
                    for (C598120NRf c598120NRf2 : list3) {
                        c598120NRf2.LIZ = c598120NRf;
                        c598120NRf2.LJJII = null;
                        String strLIZIZ2 = c598120NRf.LIZIZ();
                        String strLIZIZ3 = c598120NRf2.LIZIZ();
                        if ((!StringsKt__StringsKt.isBlank(strLIZIZ2)) && (!StringsKt__StringsKt.isBlank(strLIZIZ3))) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(strLIZIZ2);
                            sb.append('_');
                            sb.append(strLIZIZ3);
                            c598120NRf2.LJJII = StringBuilderCache.release(sb);
                        }
                    }
                }
            }
        }
        return c598100NRd;
    }
}
