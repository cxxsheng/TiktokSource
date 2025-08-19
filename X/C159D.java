package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.socialnotice.expriment.HighFansOtherTabOpt;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import java.util.List;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.JvmStatic;

/* renamed from: X.159D, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C159D {
    public static final /* synthetic */ int LIZ = 0;

    public static String LIZ(int i) {
        if (i == 0) {
            return "fans";
        }
        if (i == 1) {
            return "like";
        }
        if (i == 2) {
            return "at";
        }
        if (i == 3) {
            return UGCMonitor.EVENT_COMMENT;
        }
        if (i == 5) {
            return "zanshang";
        }
        if (i == 7) {
            return "flame";
        }
        if (i != 8) {
            return null;
        }
        return "zanshang";
    }

    @JvmStatic
    public static final List<Integer> LIZIZ(int i) {
        if (i != 0) {
            if (i != 1) {
                if (i != 2) {
                    if (i != 3) {
                        if (i != 5) {
                            if (i != 7) {
                                if (i != 8) {
                                    return CollectionsKt__CollectionsKt.emptyList();
                                }
                                if (HighFansOtherTabOpt.LIZ()) {
                                    return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(NoticeConstantsHelper.LJIIIZ()));
                                }
                                List<Integer> listMutableListOf = CollectionsKt__CollectionsKt.mutableListOf(Integer.valueOf(NoticeConstantsHelper.LJIIJ()));
                                if (NoticeConstantsHelper.LJIIJJI() == -1) {
                                    return listMutableListOf;
                                }
                                listMutableListOf.add(Integer.valueOf(NoticeConstantsHelper.LJIIJJI()));
                                return listMutableListOf;
                            }
                            return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(NoticeConstantsHelper.LIZIZ()));
                        }
                        return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(NoticeConstantsHelper.LJIIJJI()));
                    }
                    return CollectionsKt__CollectionsKt.listOf((Object[]) new Integer[]{Integer.valueOf(NoticeConstantsHelper.LJFF()), 520});
                }
                return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(NoticeConstantsHelper.LJ()));
            }
            return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(NoticeConstantsHelper.LJIIIIZZ()));
        }
        return CollectionsKt__CollectionsJVMKt.listOf(Integer.valueOf(NoticeConstantsHelper.LJI()));
    }
}
