package X;

import android.text.TextUtils;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.exp.model.CommonCondition;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.13MM, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13MM extends C13MY {
    public C13MM(int i) {
        super(i);
    }

    @Override // X.C13MY
    public C13MZ LIZIZ(C20038913Ma request, C13MZ result) {
        CommonCondition commonCondition;
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(result, "result");
        String str = request.LIZ;
        int i = this.LIZ;
        if (i != 1) {
            if (i == 2) {
                commonCondition = PlayerSettingCenter.getSharpenStrategyConfig().getCommonCondition();
            }
            result.LIZ(this.LIZ, 12);
            return result;
        }
        commonCondition = PlayerSettingCenter.getSrStrategyConfig().getCommonCondition();
        if (commonCondition != null && !TextUtils.isEmpty(str)) {
            Iterable iterableFilterNotNull = CollectionsKt___CollectionsKt.filterNotNull(C1232350i46.LIZ.LJ(str));
            if (iterableFilterNotNull == null) {
                iterableFilterNotNull = new ArrayList();
            }
            int i2 = C13KI.LIZJ.LIZ().LIZIZ;
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableFilterNotNull, 10));
            Iterator it = iterableFilterNotNull.iterator();
            while (it.hasNext()) {
                arrayList.add(((SimVideoUrlModel) it.next()).getSourceId());
            }
            int iMax = Math.max(i2, arrayList.indexOf(str) + 1);
            C13KI.LIZJ.LIZ();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(iterableFilterNotNull, 10));
            Iterator it2 = iterableFilterNotNull.iterator();
            while (it2.hasNext()) {
                arrayList2.add(((SimVideoUrlModel) it2.next()).getSourceId());
            }
            if (commonCondition.getForbidFirstNVV() > 0 && iMax <= commonCondition.getForbidFirstNVV()) {
                result.LIZ(this.LIZ, 2);
                return result;
            }
            result.LIZ(this.LIZ, C13KI.LIZJ.LIZ().LIZ(commonCondition));
            return result;
        }
        result.LIZ(this.LIZ, 12);
        return result;
    }
}
