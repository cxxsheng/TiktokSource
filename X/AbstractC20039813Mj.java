package X;

import Y.AComparatorS818S0100000_40;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.simapicommon.model.SimBitRate;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13Mj, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public abstract class AbstractC20039813Mj implements InterfaceC20039513Mg {
    public abstract List<Integer> LIZIZ();

    public abstract C13NO LIZJ(C13NO c13no, float f, List<? extends SimBitRate> list);

    @Override // X.InterfaceC20039513Mg
    public final C13NO LIZ(C13NO originBitrate, float f, List<? extends SimBitRate> brList) {
        Intrinsics.checkNotNullParameter(originBitrate, "originBitrate");
        Intrinsics.checkNotNullParameter(brList, "brList");
        int iLIZ = C13NU.LIZ(originBitrate.getQualityType(), originBitrate.getVideoWidth(), originBitrate.getVideoHeight(), originBitrate.getGearName());
        if (iLIZ < PlayerSettingCenter.getReduceBitrateConfig().LIZLLL()) {
            for (SimBitRate simBitRate : brList) {
                if (simBitRate != null && C20039313Me.LIZ(originBitrate, simBitRate)) {
                    return simBitRate;
                }
            }
        }
        ArrayList arrayList = new ArrayList();
        for (SimBitRate simBitRate2 : brList) {
            if (simBitRate2 != null) {
                if (C13NU.LIZ(simBitRate2.getQualityType(), simBitRate2.getVideoWidth(), simBitRate2.getVideoHeight(), simBitRate2.getGearName()) <= iLIZ) {
                    arrayList.add(simBitRate2);
                }
            }
        }
        List<Integer> listLIZIZ = LIZIZ();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            it.next();
        }
        List<? extends SimBitRate> listSortedWith = CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS818S0100000_40(new AComparatorS818S0100000_40(listLIZIZ, 3), 4));
        Iterator<T> it2 = listSortedWith.iterator();
        while (it2.hasNext()) {
            it2.next();
        }
        return LIZJ(originBitrate, f, listSortedWith);
    }
}
