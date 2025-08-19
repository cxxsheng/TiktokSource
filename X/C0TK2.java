package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.property.MLVHighBitrateDurationThreshold;
import com.ss.android.ugc.aweme.property.MLVHighBitrateVideoReencodeConfig;
import com.ss.android.ugc.aweme.shortvideo.infini.CreationData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniClipOriginalData;
import com.ss.android.ugc.aweme.shortvideo.infini.InfiniPackData;
import com.ss.android.ugc.aweme.wavepublish.infini.strategy.InfiniPublishVideoOutputSizeProcessor;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0TK2, reason: invalid class name */
/* loaded from: classes11.dex */
public final class C0TK2 {
    public static boolean LIZ(CreationData creationData, InfiniPackData infiniPackData) {
        int iLJJIIZ;
        Object next;
        int originBitrate;
        if (creationData == null || infiniPackData == null) {
            return false;
        }
        ArrayList arrayList = (ArrayList) MLVHighBitrateVideoReencodeConfig.LIZIZ.getValue();
        if (arrayList.isEmpty()) {
            return false;
        }
        try {
            InterfaceC744920T3v interfaceC744920T3vLi = new C749120TJz(creationData, 0).Li();
            if (interfaceC744920T3vLi == null || (iLJJIIZ = ((C0TK0) interfaceC744920T3vLi).LJJIIZ()) <= 0 || iLJJIIZ < ((Number) MLVHighBitrateDurationThreshold.LIZ.getValue()).intValue()) {
                return false;
            }
            int[] iArrLIZ = new InfiniPublishVideoOutputSizeProcessor(creationData, infiniPackData).LIZ();
            int iMin = Math.min(iArrLIZ[0], iArrLIZ[1]);
            List<InfiniClipOriginalData> originDataList = infiniPackData.getOriginDataList();
            ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(originDataList, 10));
            for (InfiniClipOriginalData infiniClipOriginalData : originDataList) {
                arrayList2.add(TuplesKt.to(Integer.valueOf(infiniClipOriginalData.getRotatedWidth()), Integer.valueOf(infiniClipOriginalData.getRotatedHeight())));
            }
            Iterator it = arrayList2.iterator();
            if (!it.hasNext()) {
                next = null;
            } else {
                next = it.next();
                if (it.hasNext()) {
                    Pair pair = (Pair) next;
                    float fIntValue = ((Number) pair.getFirst()).intValue() / ((Number) pair.getSecond()).intValue();
                    do {
                        Object next2 = it.next();
                        Pair pair2 = (Pair) next2;
                        float fIntValue2 = ((Number) pair2.getFirst()).intValue() / ((Number) pair2.getSecond()).intValue();
                        if (Float.compare(fIntValue, fIntValue2) > 0) {
                            next = next2;
                            fIntValue = fIntValue2;
                        }
                    } while (it.hasNext());
                }
            }
            Pair pair3 = (Pair) next;
            if (pair3 == null) {
                return false;
            }
            int iMin2 = Math.min(((Number) pair3.getFirst()).intValue(), ((Number) pair3.getSecond()).intValue());
            int size = arrayList.size();
            int i = 0;
            while (true) {
                if (i >= size) {
                    break;
                }
                Object obj = arrayList.get(i);
                Intrinsics.checkNotNullExpressionValue(obj, "get(...)");
                List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) obj, new String[]{Constants.ACCEPT_TIME_SEPARATOR_SERVER}, false, 0, 6, (Object) null);
                int i2 = Integer.parseInt((String) listSplit$default.get(0));
                if (i2 <= iMin2) {
                    int i3 = Integer.parseInt((String) listSplit$default.get(1));
                    if (i2 > 0 && i3 > 0 && iMin >= i2 && (originBitrate = ((InfiniClipOriginalData) CollectionsKt___CollectionsKt.first((List) infiniPackData.getOriginDataList())).getOriginBitrate()) > 0 && originBitrate > i3) {
                        return true;
                    }
                } else {
                    i++;
                }
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
            return false;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.s.a.u.aw.wa.inf.com27.InfiniSingleVideoPackCompiler$Companion", "checkMLVHighBitrateForbidSkipReEncode", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
            return false;
        }
    }
}
