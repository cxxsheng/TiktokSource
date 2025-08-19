package X;

import Y.AComparatorS78S0000000_25;
import android.view.Choreographer;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.ss.android.ugc.aweme.feed.model.LogPbBean;
import com.ss.android.ugc.aweme.search.ai.AiConversationSearchInfo;
import com.ss.android.ugc.aweme.search.ai.data.AiStatusRecordInfo;
import com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo;
import com.ss.ugc.android.cachalot.core.model.BusinessDataItem;
import com.ss.ugc.android.cachalot.core.model.FeedStructModel;
import com.xiaomi.mipush.sdk.Constants;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Comparator;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0hMs, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes20.dex */
public final class C1205550hMs {
    public static final boolean LIZJ(Long l) {
        if (l != null && l.longValue() > 0) {
            return true;
        }
        return false;
    }

    public static final void LJ(final Runnable action) {
        Intrinsics.checkNotNullParameter(action, "action");
        Choreographer.getInstance().postFrameCallback(new Choreographer.FrameCallback() { // from class: X.0hNC
            public boolean a = true;

            @Override // android.view.Choreographer.FrameCallback
            public final void doFrame(long j) {
                if (this.a) {
                    action.run();
                    this.a = false;
                }
            }
        });
    }

    public static final long LJI(Long l) {
        if (l != null && l.longValue() > 0) {
            return l.longValue();
        }
        return System.currentTimeMillis();
    }

    public static final String LIZIZ(FeedStructModel feedStructModel) {
        InterfaceC1204960hLv interfaceC1204960hLv;
        AiConversationSearchInfo conversationInfo;
        String searchId;
        String imprId;
        JsonElement jsonElement;
        String asString;
        JsonElement jsonElement2;
        String asString2;
        Intrinsics.checkNotNullParameter(feedStructModel, "<this>");
        JsonObject log = feedStructModel.getLog();
        if (log == null || (jsonElement2 = log.get("search_id")) == null || (asString2 = jsonElement2.getAsString()) == null) {
            JsonObject log2 = feedStructModel.getLog();
            Object data = null;
            if (log2 == null || (jsonElement = log2.get("impr_id")) == null || (asString = jsonElement.getAsString()) == null) {
                LogPbBean logPbBean = feedStructModel.getLogPbBean();
                if (logPbBean == null || (imprId = logPbBean.getImprId()) == null) {
                    BusinessDataItem businessDataItem = feedStructModel.getBusinessDataItem();
                    if (businessDataItem != null) {
                        data = businessDataItem.getData();
                    }
                    if (!(data instanceof InterfaceC1204960hLv) || (interfaceC1204960hLv = (InterfaceC1204960hLv) data) == null || (conversationInfo = interfaceC1204960hLv.getConversationInfo()) == null || (searchId = conversationInfo.getSearchId()) == null) {
                        return "";
                    }
                    return searchId;
                }
                return imprId;
            }
            return asString;
        }
        return asString2;
    }

    public static final Long LIZ(Long l, Long l2) {
        if (l != null && l2 != null && l.longValue() >= l2.longValue()) {
            return Long.valueOf(l.longValue() - l2.longValue());
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0118  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void LJFF(X.C1205590hMw r7, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo r8) {
        /*
            Method dump skipped, instructions count: 313
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1205550hMs.LJFF(X.0hMw, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo):void");
    }

    public static final void LIZLLL(AiStatusRecordInfo statusRecordInfo, Map<String, AiCardRenderInfo> cardRecordInfoMap) {
        Number number;
        Intrinsics.checkNotNullParameter(statusRecordInfo, "statusRecordInfo");
        Intrinsics.checkNotNullParameter(cardRecordInfoMap, "cardRecordInfoMap");
        C1205580hMv.LIZ.getClass();
        for (Map.Entry<String, String> entry : C1205580hMv.LIZJ.entrySet()) {
            String key = entry.getKey();
            String value = entry.getValue();
            if (Intrinsics.areEqual(value, "add")) {
                Iterator it = ((LinkedHashMap) cardRecordInfoMap).entrySet().iterator();
                long jLongValue = 0;
                String simpleName = "";
                double dDoubleValue = 0.0d;
                int iIntValue = 0;
                float fFloatValue = 0.0f;
                while (it.hasNext()) {
                    Object obj = ((AiCardRenderInfo) ((Map.Entry) it.next()).getValue()).toMap().get(key);
                    if ((obj instanceof Number) && (number = (Number) obj) != null) {
                        if (simpleName.length() == 0) {
                            simpleName = number.getClass().getSimpleName();
                            Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
                        }
                        if (Intrinsics.areEqual(simpleName, "Double")) {
                            dDoubleValue += number.doubleValue();
                        } else if (!Intrinsics.areEqual(simpleName, "Int") && !Intrinsics.areEqual(simpleName, "Integer")) {
                            if (Intrinsics.areEqual(simpleName, "Float")) {
                                fFloatValue += number.floatValue();
                            } else {
                                jLongValue += number.longValue();
                            }
                        } else {
                            iIntValue += number.intValue();
                        }
                    }
                }
                if (Intrinsics.areEqual(simpleName, "Double") && dDoubleValue >= 0.0d) {
                    statusRecordInfo.getExtra().put(key, Double.valueOf(dDoubleValue));
                } else if ((Intrinsics.areEqual(simpleName, "Int") || Intrinsics.areEqual(simpleName, "Integer")) && iIntValue >= 0) {
                    statusRecordInfo.getExtra().put(key, Integer.valueOf(iIntValue));
                } else if (Intrinsics.areEqual(simpleName, "Float") && fFloatValue >= 0.0f) {
                    statusRecordInfo.getExtra().put(key, Float.valueOf(fFloatValue));
                } else if (jLongValue >= 0.0d) {
                    statusRecordInfo.getExtra().put(key, Long.valueOf(jLongValue));
                }
            } else if (Intrinsics.areEqual(value, "max")) {
                Collection collectionValues = ((LinkedHashMap) cardRecordInfoMap).values();
                ArrayList arrayList = new ArrayList();
                Iterator it2 = collectionValues.iterator();
                while (it2.hasNext()) {
                    Object obj2 = ((AiCardRenderInfo) it2.next()).toMap().get(key);
                    if ((obj2 instanceof Number) && obj2 != null) {
                        arrayList.add(obj2);
                    }
                }
                Object objMaxWithOrNull = CollectionsKt___CollectionsKt.maxWithOrNull(arrayList, new Comparator() { // from class: X.03SR
                    @Override // java.util.Comparator
                    public final int compare(Object obj3, Object obj4) {
                        Number number2 = (Number) obj3;
                        Number number3 = (Number) obj4;
                        if (!(number2 instanceof Double) && !(number3 instanceof Double)) {
                            if (!(number2 instanceof Float) && !(number3 instanceof Float)) {
                                if (!(number2 instanceof Integer) && !(number3 instanceof Integer)) {
                                    return Intrinsics.compare(number2.longValue(), number3.longValue());
                                }
                                return Intrinsics.compare(number2.longValue(), number3.longValue());
                            }
                            return Float.compare(number2.floatValue(), number3.floatValue());
                        }
                        return Double.compare(number2.doubleValue(), number3.doubleValue());
                    }
                });
                if (objMaxWithOrNull != null) {
                    statusRecordInfo.getExtra().put(key, objMaxWithOrNull);
                }
            } else if (Intrinsics.areEqual(value, "min")) {
                Collection collectionValues2 = ((LinkedHashMap) cardRecordInfoMap).values();
                ArrayList arrayList2 = new ArrayList();
                Iterator it3 = collectionValues2.iterator();
                while (it3.hasNext()) {
                    Object obj3 = ((AiCardRenderInfo) it3.next()).toMap().get(key);
                    if ((obj3 instanceof Number) && obj3 != null) {
                        arrayList2.add(obj3);
                    }
                }
                Object objMinWithOrNull = CollectionsKt___CollectionsKt.minWithOrNull(arrayList2, new Comparator() { // from class: X.03SQ
                    @Override // java.util.Comparator
                    public final int compare(Object obj4, Object obj5) {
                        Number number2 = (Number) obj4;
                        Number number3 = (Number) obj5;
                        if (!(number2 instanceof Double) && !(number3 instanceof Double)) {
                            if (!(number2 instanceof Float) && !(number3 instanceof Float)) {
                                if (!(number2 instanceof Integer) && !(number3 instanceof Integer)) {
                                    return Intrinsics.compare(number2.longValue(), number3.longValue());
                                }
                                return Intrinsics.compare(number2.intValue(), number3.intValue());
                            }
                            return Float.compare(number2.floatValue(), number3.floatValue());
                        }
                        return Double.compare(number2.doubleValue(), number3.doubleValue());
                    }
                });
                if (objMinWithOrNull != null) {
                    statusRecordInfo.getExtra().put(key, objMinWithOrNull);
                }
            } else if (Intrinsics.areEqual(value, "append")) {
                List listSortedWith = CollectionsKt___CollectionsKt.sortedWith(((LinkedHashMap) cardRecordInfoMap).values(), new AComparatorS78S0000000_25(0));
                ArrayList arrayList3 = new ArrayList();
                Iterator it4 = listSortedWith.iterator();
                while (it4.hasNext()) {
                    Object obj4 = ((AiCardRenderInfo) it4.next()).toMap().get(key);
                    if (obj4 != null) {
                        arrayList3.add(obj4);
                    }
                }
                if (!arrayList3.isEmpty()) {
                    statusRecordInfo.getExtra().put(key, CollectionsKt___CollectionsKt.joinToString$default(arrayList3, Constants.ACCEPT_TIME_SEPARATOR_SP, "[", "]", 0, null, null, 56, null));
                }
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:75:0x010b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJII(X.C1205590hMw r10, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder r11, com.ss.android.ugc.aweme.search.ai.data.AiPerformanceMobTrigger r12, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo r13, int r14) {
        /*
            Method dump skipped, instructions count: 311
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1205550hMs.LJII(X.0hMw, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.AiCardClientDataHolder, com.ss.android.ugc.aweme.search.ai.data.AiPerformanceMobTrigger, com.ss.android.ugc.aweme.search.ai.specificbiz.bizmodule.chat.data.monitor.AiCardRenderInfo, int):void");
    }
}
