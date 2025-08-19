package X;

import Y.AComparatorS78S0000000_25;
import com.bytedance.memoryx.StringBuilderCache;
import com.im.platform.PlatformAbility;
import com.ss.android.ugc.aweme.im.extension.FunctionExtensionKt;
import com.ss.android.ugc.aweme.im.sdk.chat.strategy.EntryLightInteractionListConf;
import com.ss.android.ugc.aweme.im.sdk.hello.SceneSayHelloInfo;
import com.ss.android.ugc.aweme.im.sdk.utils.IMKevaConfig;
import com.ss.android.ugc.aweme.im.service.experiment.IMMsgTabUseFestivalInteractiveExperiment;
import com.ss.android.ugc.aweme.im.service.service.EntryLightInteractionConf;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;
import com.ss.android.ugc.aweme.utils.StringExtKt;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0v91, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes29.dex */
public final class C1735120v91 {
    public static final C1735120v91 LIZ = new C1735120v91();

    public final EntryLightInteractionConf LIZ(EntryLightInteractionListConf entryLightInteractionListConf, String str) {
        List<EntryLightInteractionConf> listLIZ;
        Object next;
        Integer numValueOf;
        List<EntryLightInteractionConf> listLIZ2;
        List listSortedWith;
        Object next2;
        Long l;
        Integer numValueOf2;
        boolean z;
        List<EntryLightInteractionConf> listLIZ3;
        List listSortedWith2;
        boolean zBooleanValue = ((Boolean) IMMsgTabUseFestivalInteractiveExperiment.LIZ.getValue()).booleanValue();
        C1735120v91 c1735120v91 = LIZ;
        int i = 6;
        String configName = null;
        if (zBooleanValue && str != null) {
            String tag = FunctionExtensionKt.getTAG(this);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("getSortedConfigList(listConf) = ");
            if (entryLightInteractionListConf != null && (listLIZ3 = entryLightInteractionListConf.LIZ()) != null && (listSortedWith2 = CollectionsKt___CollectionsKt.sortedWith(listLIZ3, new AComparatorS78S0000000_25(65))) != null) {
                numValueOf = Integer.valueOf(listSortedWith2.size());
            } else {
                numValueOf = null;
            }
            sb.append(numValueOf);
            IMLog.LIZIZ(tag, StringBuilderCache.release(sb));
            if (entryLightInteractionListConf != null && (listLIZ2 = entryLightInteractionListConf.LIZ()) != null && (listSortedWith = CollectionsKt___CollectionsKt.sortedWith(listLIZ2, new AComparatorS78S0000000_25(65))) != null) {
                Iterator it = listSortedWith.iterator();
                while (true) {
                    if (it.hasNext()) {
                        next2 = it.next();
                        EntryLightInteractionConf entryLightInteractionConf = (EntryLightInteractionConf) next2;
                        if (LIZIZ(entryLightInteractionConf.getName(), false, null, i) != null) {
                            String tag2 = FunctionExtensionKt.getTAG(c1735120v91);
                            StringBuilder sb2 = StringBuilderCache.get();
                            sb2.append("cid=");
                            sb2.append(str);
                            sb2.append(", configname = ");
                            sb2.append(entryLightInteractionConf.getName());
                            IMLog.i(tag2, StringBuilderCache.release(sb2));
                            if (!StringExtKt.isNotNullOrEmpty(entryLightInteractionConf.LJI())) {
                                break;
                            }
                            StringBuilder sb3 = StringBuilderCache.get();
                            sb3.append(entryLightInteractionConf.LJI());
                            sb3.append('_');
                            sb3.append(str);
                            String strRelease = StringBuilderCache.release(sb3);
                            IMKevaConfig.Companion.getClass();
                            Map<String, Long> messageTabInteractiveShowMap = C1750190vXK.LIZ().getMessageTabInteractiveShowMap();
                            if (messageTabInteractiveShowMap != null) {
                                l = messageTabInteractiveShowMap.get(strRelease);
                            } else {
                                l = null;
                            }
                            SceneSayHelloInfo.LIZLLL.getClass();
                            SceneSayHelloInfo sceneSayHelloInfoLIZ = C1737680vD9.LIZ(C1723450uqC.LIZ().LJII(str));
                            if (sceneSayHelloInfoLIZ == null) {
                                break;
                            }
                            if (l == null) {
                                Map<String, Long> messageTabInteractiveShowMap2 = C1750190vXK.LIZ().getMessageTabInteractiveShowMap();
                                if (messageTabInteractiveShowMap2 == null) {
                                    messageTabInteractiveShowMap2 = MapsKt__MapsKt.emptyMap();
                                }
                                Map<String, Long> mutableMap = MapsKt__MapsKt.toMutableMap(messageTabInteractiveShowMap2);
                                mutableMap.put(strRelease, Long.valueOf(sceneSayHelloInfoLIZ.LIZJ));
                                C1750190vXK.LIZ().setMessageTabInteractiveShowMap(mutableMap);
                                String tag3 = FunctionExtensionKt.getTAG(c1735120v91);
                                StringBuilder sb4 = StringBuilderCache.get();
                                sb4.append("cid=");
                                sb4.append(str);
                                sb4.append(", configname = ");
                                sb4.append(entryLightInteractionConf.getName());
                                sb4.append(", can show, because lastshowvalue is null, map.size=");
                                Map<String, Long> messageTabInteractiveShowMap3 = C1750190vXK.LIZ().getMessageTabInteractiveShowMap();
                                if (messageTabInteractiveShowMap3 != null) {
                                    numValueOf2 = Integer.valueOf(messageTabInteractiveShowMap3.size());
                                } else {
                                    numValueOf2 = null;
                                }
                                sb4.append(numValueOf2);
                                IMLog.i(tag3, StringBuilderCache.release(sb4));
                            } else {
                                long serverTime = PlatformAbility.LIZIZ.getSpecAct().getServerTime() * 1000;
                                String tag4 = FunctionExtensionKt.getTAG(c1735120v91);
                                StringBuilder sb5 = StringBuilderCache.get();
                                sb5.append("cid=");
                                sb5.append(str);
                                sb5.append(", configname = ");
                                sb5.append(entryLightInteractionConf.getName());
                                sb5.append(", show=");
                                if (serverTime < sceneSayHelloInfoLIZ.LIZJ) {
                                    z = true;
                                } else {
                                    z = false;
                                }
                                sb5.append(z);
                                sb5.append(", value=");
                                sb5.append(l);
                                sb5.append(", currentTime=");
                                sb5.append(serverTime);
                                sb5.append(", endTime=");
                                sb5.append(sceneSayHelloInfoLIZ.LIZJ);
                                IMLog.i(tag4, StringBuilderCache.release(sb5));
                                if (serverTime < sceneSayHelloInfoLIZ.LIZJ) {
                                    break;
                                }
                            }
                        }
                        i = 6;
                    } else {
                        next2 = null;
                        break;
                    }
                }
                EntryLightInteractionConf entryLightInteractionConf2 = (EntryLightInteractionConf) next2;
                if (entryLightInteractionConf2 != null) {
                    if (entryLightInteractionListConf != null) {
                        configName = entryLightInteractionListConf.getConfigName();
                    }
                    entryLightInteractionConf2.a = configName;
                    return entryLightInteractionConf2;
                }
            }
        } else if (entryLightInteractionListConf != null && (listLIZ = entryLightInteractionListConf.LIZ()) != null) {
            Iterator<T> it2 = listLIZ.iterator();
            while (true) {
                if (it2.hasNext()) {
                    next = it2.next();
                    if (LIZIZ(((EntryLightInteractionConf) next).getName(), false, null, 6) != null) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            EntryLightInteractionConf entryLightInteractionConf3 = (EntryLightInteractionConf) next;
            if (entryLightInteractionConf3 != null) {
                entryLightInteractionConf3.a = entryLightInteractionListConf.getConfigName();
                return entryLightInteractionConf3;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x003a A[PHI: r0
      0x003a: PHI (r0v6 com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig) = 
      (r0v5 com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig)
      (r0v70 com.ss.android.ugc.aweme.im.sdk.resource.ResourceConfig)
     binds: [B:16:0x0022, B:18:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf LIZIZ(java.lang.String r12, boolean r13, java.lang.String r14, int r15) {
        /*
            Method dump skipped, instructions count: 500
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1735120v91.LIZIZ(java.lang.String, boolean, java.lang.String, int):com.ss.android.ugc.aweme.im.sdk.resource.BaseInteractionMessageConf");
    }
}
