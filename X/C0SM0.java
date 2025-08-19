package X;

import com.bytedance.ies.nle.editor_jni.NLETrack;
import com.bytedance.ies.nle.editor_jni.NLETrackType;
import com.bytedance.ies.nle.editor_jni.NodeChangeInfo;
import com.bytedance.ies.nle.editor_jni.NodeChangeType;
import com.ss.android.ugc.aweme.tools.infini.base.packeditor.manager.undo.DiffType;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0SM0, reason: invalid class name */
/* loaded from: classes10.dex */
public final class C0SM0 {
    public static final DiffType LIZIZ(NodeChangeType nodeChangeType) {
        Intrinsics.checkNotNullParameter(nodeChangeType, "<this>");
        int i = C0SMI.LIZ[nodeChangeType.ordinal()];
        if (i != 1) {
            if (i != 2) {
                if (i == 3) {
                    return DiffType.ADD;
                }
                throw new NoWhenBranchMatchedException();
            }
            return DiffType.UPDATE;
        }
        return DiffType.DELETE;
    }

    public static final List<C0SM7> LIZ(ArrayList<NodeChangeInfo> arrayList) {
        Intrinsics.checkNotNullParameter(arrayList, "<this>");
        ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
        Iterator<NodeChangeInfo> it = arrayList.iterator();
        while (it.hasNext()) {
            NodeChangeInfo next = it.next();
            NLETrack nLETrackLJJJJLI = NLETrack.LJJJJLI(next.LIZIZ());
            NLETrack nLETrackLJJJJLI2 = NLETrack.LJJJJLI(next.LIZJ());
            NodeChangeType nodeChangeTypeLIZ = next.LIZ();
            Intrinsics.checkNotNullExpressionValue(nodeChangeTypeLIZ, "getChangeType(...)");
            DiffType diffTypeLIZIZ = LIZIZ(nodeChangeTypeLIZ);
            String uuid = nLETrackLJJJJLI.getUUID();
            Intrinsics.checkNotNullExpressionValue(uuid, "getUUID(...)");
            NLETrackType nLETrackTypeLJJLJ = nLETrackLJJJJLI.LJJLJ();
            Intrinsics.checkNotNullExpressionValue(nLETrackTypeLJJLJ, "getTrackType(...)");
            Intrinsics.checkNotNull(nLETrackLJJJJLI);
            Intrinsics.checkNotNull(nLETrackLJJJJLI2);
            arrayList2.add(new C0SM7(diffTypeLIZIZ, uuid, nLETrackTypeLJJLJ, nLETrackLJJJJLI, nLETrackLJJJJLI2, C712020Rpd.LJIIJ(nLETrackLJJJJLI), C712020Rpd.LIZIZ(nLETrackLJJJJLI), C712020Rpd.LJ(nLETrackLJJJJLI)));
        }
        return CollectionsKt___CollectionsKt.toMutableList((Collection) arrayList2);
    }
}
