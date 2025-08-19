package X;

import android.util.SparseArray;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.im.core.client.SortOrderCalculator;
import com.bytedance.im.core.model.IMessageFilter;
import com.bytedance.im.core.model.Message;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.compatible.CommonExtKt;
import com.ss.android.ugc.aweme.im.sdk.abtest.MessageNotFloatAndNotHintExperiment;
import com.ss.android.ugc.aweme.im.sdk.chat.model.BaseContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.GroupNoticeContent;
import com.ss.android.ugc.aweme.im.sdk.chat.model.ImBulletViewContent;
import com.ss.android.ugc.aweme.im.sdk.core.MessageExtKt;
import com.ss.android.ugc.aweme.im.sdk.messagefilter.AutoCreateGroupGuideNoticeFilter;
import com.ss.android.ugc.aweme.im.service.model.IMUser;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0yZJ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes31.dex */
public final class C1866740yZJ {
    public static final SparseArray<HashSet<Integer>> LIZ = new SparseArray<>();
    public static final SparseArray<SparseArray<IMessageFilter>> LIZIZ = new SparseArray<>();
    public static final C1866760yZL LIZJ = C1866760yZL.LIZ;
    public static final C1863120yTT LIZLLL = new SortOrderCalculator() { // from class: X.0yTT
        @Override // com.bytedance.im.core.client.SortOrderCalculator
        public final boolean needCalculate(Message message) {
            return C1866740yZJ.LIZ(message);
        }

        /* JADX WARN: Removed duplicated region for block: B:120:0x02c3  */
        /* JADX WARN: Removed duplicated region for block: B:156:0x043d  */
        @Override // com.bytedance.im.core.client.SortOrderCalculator
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final long calculate(com.bytedance.im.core.model.Conversation r21) throws org.json.JSONException, java.lang.NumberFormatException {
            /*
                Method dump skipped, instructions count: 1138
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: X.C1863120yTT.calculate(com.bytedance.im.core.model.Conversation):long");
        }
    };

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0yTT] */
    static {
        Map map = (Map) MessageNotFloatAndNotHintExperiment.LIZJ.getValue();
        for (String str : map.keySet()) {
            List list = (List) map.get(str);
            if (list != null) {
                int iLIZIZ = C522410KUa.LIZIZ(-1, str);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    int iIntValue = ((Number) it.next()).intValue();
                    SparseArray<HashSet<Integer>> sparseArray = LIZ;
                    if (sparseArray.get(iLIZIZ) == null) {
                        sparseArray.put(iLIZIZ, new HashSet<>());
                    }
                    HashSet<Integer> hashSet = sparseArray.get(iLIZIZ);
                    if (hashSet != null) {
                        hashSet.add(Integer.valueOf(iIntValue));
                    }
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("typeFilterMap=");
        sb.append(LIZ);
        IMLog.i(StringBuilderCache.release(sb));
        SparseArray<SparseArray<IMessageFilter>> customizeFloatFilterMap = LIZIZ;
        Intrinsics.checkNotNullParameter(customizeFloatFilterMap, "customizeFloatFilterMap");
        for (AbstractC1866800yZP abstractC1866800yZP : CollectionsKt__CollectionsKt.listOf((Object[]) new AbstractC1866800yZP[]{new AbstractC1866790yZO() { // from class: X.0yZS
            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return 1001;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return 100110;
            }
        }, new AbstractC1866810yZQ() { // from class: X.0yZX
            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return 1001;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return 100118;
            }
        }, new AbstractC1866810yZQ() { // from class: X.0yZT
            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return 1001;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return 100113;
            }
        }, new AbstractC1866790yZO() { // from class: X.0yZU
            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return 1001;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return 100140;
            }
        }, new AbstractC1866810yZQ() { // from class: X.0yZV
            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return 1001;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return 100101;
            }
        }, new AbstractC1866810yZQ() { // from class: X.0yZW
            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return 1001;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return 100102;
            }
        }, new AutoCreateGroupGuideNoticeFilter(), new AbstractC1866800yZP() { // from class: X.0yZN
            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return 1001;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return 100104;
            }

            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                Integer numValueOf;
                if (message == null || message.getContent() == null) {
                    return false;
                }
                BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
                if (baseContentLJLIL != null) {
                    numValueOf = Integer.valueOf(baseContentLJLIL.getType());
                } else {
                    numValueOf = null;
                }
                if (!(baseContentLJLIL instanceof GroupNoticeContent)) {
                    return false;
                }
                int iIntValue2 = LIZ().intValue();
                if (numValueOf == null || numValueOf.intValue() != iIntValue2 || !((GroupNoticeContent) baseContentLJLIL).isPassive() || !Intrinsics.areEqual(message.getExtValue("a:cell_float_up"), ProfileManager.VERSION)) {
                    return false;
                }
                return true;
            }
        }, new AbstractC1866800yZP() { // from class: X.0yZM
            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return 1001;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return 100124;
            }

            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                Integer numValueOf;
                if (message == null || message.getContent() == null) {
                    return false;
                }
                BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
                if (baseContentLJLIL != null) {
                    numValueOf = Integer.valueOf(baseContentLJLIL.getType());
                } else {
                    numValueOf = null;
                }
                if (!(baseContentLJLIL instanceof GroupNoticeContent)) {
                    return false;
                }
                int iIntValue2 = LIZ().intValue();
                if (numValueOf == null || numValueOf.intValue() != iIntValue2) {
                    return false;
                }
                return Intrinsics.areEqual(message.getExtValue("a:cell_float_up"), ProfileManager.VERSION);
            }
        }, new C1866820yZR(), new AbstractC1866800yZP() { // from class: X.0yZK
            public final int LIZJ = 110;
            public final int LIZLLL = 110186;

            @Override // X.AbstractC1866800yZP
            public final int LIZIZ() {
                return this.LIZJ;
            }

            @Override // X.AbstractC1866800yZP
            public final Integer LIZ() {
                return Integer.valueOf(this.LIZLLL);
            }

            @Override // com.bytedance.im.core.model.IMessageFilter
            public final boolean filter(Message message) {
                if (message == null || message.getMsgType() != this.LIZJ || message.getContent() == null) {
                    return false;
                }
                BaseContent baseContentLJLIL = C1754270vdu.LIZIZ().LJLIL(message, true);
                if (!(baseContentLJLIL instanceof ImBulletViewContent) || baseContentLJLIL.getType() != LIZ().intValue() || IMUser.Companion.fromUser(C0FQE.LIZIZ()).isEnterprise()) {
                    return false;
                }
                return true;
            }
        }})) {
            if (customizeFloatFilterMap.get(abstractC1866800yZP.LIZIZ()) == null) {
                customizeFloatFilterMap.put(abstractC1866800yZP.LIZIZ(), new SparseArray<>());
            }
            SparseArray<IMessageFilter> sparseArray2 = customizeFloatFilterMap.get(abstractC1866800yZP.LIZIZ());
            if (sparseArray2 != null) {
                if (abstractC1866800yZP.LIZ() != null) {
                    Integer numLIZ = abstractC1866800yZP.LIZ();
                    Intrinsics.checkNotNull(numLIZ);
                    sparseArray2.put(numLIZ.intValue(), abstractC1866800yZP);
                } else {
                    List<Integer> list2 = abstractC1866800yZP.LIZ;
                    if (list2 != null) {
                        Iterator<T> it2 = list2.iterator();
                        while (it2.hasNext()) {
                            sparseArray2.put(((Number) it2.next()).intValue(), abstractC1866800yZP);
                        }
                    }
                }
            }
        }
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("customizeFilterMap=");
        sb2.append(LIZIZ);
        IMLog.i(StringBuilderCache.release(sb2));
    }

    public static boolean LIZ(Message message) {
        if (message != null) {
            if (message.isDeleted() || message.isRecalled() || CommonExtKt.LJJJI(message) || message.getMsgType() == 81) {
                return false;
            }
            if (message.isSelf() && message.getMsgType() == 9996) {
                return false;
            }
            C1863130yTU.LIZLLL().getClass();
            if (MessageExtKt.LJII(message)) {
                return false;
            }
            return LIZJ.filter(message);
        }
        IMLog.LIZJ("msg is null, return false");
        return false;
    }
}
