package X;

import com.bytedance.ugc.glue.monitor.UGCMonitor;
import com.ss.android.ugc.aweme.notice.api.NoticeManager;
import com.ss.android.ugc.aweme.socialnotice.utils.NoticeConstantsHelper;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsJVMKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.159Q, reason: invalid class name */
/* loaded from: classes37.dex */
public final class C159Q implements InterfaceC1365040lW7 {
    public final String LIZ;
    public final int LIZIZ;
    public final List<Integer> LIZJ;
    public final String LIZLLL;
    public final Map<Integer, Integer> LJ;
    public final int LJFF;

    @Override // X.InterfaceC1365040lW7
    public final int getDetailType() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1365040lW7
    public final int getUnreadCount() {
        return CollectionsKt___CollectionsKt.sumOfInt(this.LJ.values());
    }

    public /* synthetic */ C159Q(String str, int i) {
        this(str, i, C159D.LIZIZ(i));
    }

    public C159Q(String title, int i, List<Integer> groups) {
        String str;
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(groups, "groups");
        this.LIZ = title;
        this.LIZIZ = i;
        this.LIZJ = groups;
        if (i != 1) {
            if (i != 2) {
                if (i != 3) {
                    if (i != 8) {
                        str = "error";
                    } else {
                        str = "other";
                    }
                } else {
                    str = UGCMonitor.EVENT_COMMENT;
                }
            } else {
                str = "at";
            }
        } else {
            str = "like";
        }
        this.LIZLLL = str;
        LinkedHashMap linkedHashMap = new LinkedHashMap(RangesKt___RangesKt.coerceAtLeast(MapsKt__MapsJVMKt.mapCapacity(CollectionsKt__IterablesKt.collectionSizeOrDefault(groups, 10)), 16));
        for (Object obj : groups) {
            int[] iArr = {((Number) obj).intValue()};
            Lazy lazy = NoticeManager.LIZ;
            linkedHashMap.put(obj, Integer.valueOf(NoticeManager.LJI(iArr)));
        }
        this.LJ = MapsKt__MapsKt.toMutableMap(linkedHashMap);
        Lazy lazy2 = NoticeConstantsHelper.LIZ;
        this.LJFF = NoticeConstantsHelper.LIZ(this.LIZIZ);
    }
}
