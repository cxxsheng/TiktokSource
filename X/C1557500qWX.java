package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.geckox.AppSettingsManager;
import com.bytedance.geckox.listener.GeckoUpdateListener;
import com.bytedance.geckox.logger.GeckoLogger;
import com.bytedance.geckox.utils.GeckoExecutors;
import com.bytedance.iesgurd.IESGurdKit;
import com.bytedance.iesgurd.IESGurdUpdatePriority;
import com.bytedance.iesgurd.core.ReqType;
import com.bytedance.iesgurd.meta.PrepareMeta;
import com.bytedance.iesgurd.meta.PrepareMetaManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArraySet;
import java.util.concurrent.Executor;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0qWX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1557500qWX {
    public static final C1557500qWX LIZ = new C1557500qWX();

    public static void LIZIZ(final Long l, final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        ((Executor) GeckoExecutors.LIZLLL.getValue()).execute(new Runnable() { // from class: X.0qWU
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException, IOException {
                long jLongValue;
                Long l2 = l;
                if (l2 != null) {
                    jLongValue = l2.longValue();
                } else {
                    jLongValue = 0;
                }
                C1557500qWX c1557500qWX = C1557500qWX.LIZ;
                String str4 = str;
                String str5 = str2;
                long j = jCurrentTimeMillis;
                c1557500qWX.getClass();
                JSONObject jSONObjectLIZ = C1557500qWX.LIZ(str, str2, l, str3, C1557500qWX.LIZJ(jLongValue, jLongValue, j, str4, str5));
                if (jSONObjectLIZ != null) {
                    C1559850qaK.LIZJ("geckosdk_resource_access_stats", jSONObjectLIZ);
                }
            }
        });
    }

    public static JSONObject LIZ(String str, String str2, Long l, String str3, Pair pair) {
        String strValueOf;
        int i;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("access_key", str);
            jSONObject.put("channel", str2);
            if (l == null) {
                strValueOf = "0";
            } else {
                strValueOf = String.valueOf(l.longValue());
            }
            jSONObject.put("id", strValueOf);
            jSONObject.put("type", str3);
            if (((Boolean) pair.getFirst()).booleanValue()) {
                i = 1;
            } else {
                i = 0;
            }
            jSONObject.put("is_blacklist", i);
            if (((Number) pair.getSecond()).longValue() > 0) {
                jSONObject.put("dur_expire_clean_to_access", String.valueOf(((Number) pair.getSecond()).longValue()));
            }
            jSONObject.put("cold_start_finish", C1559830qaI.LIZIZ.get());
            PrepareMeta prepareMetaLIZIZ = PrepareMetaManager.LIZIZ(str, str2);
            if (prepareMetaLIZIZ != null) {
                jSONObject.put("prepare_id", prepareMetaLIZIZ.getVersion());
                jSONObject.put("prepare_block_type", prepareMetaLIZIZ.getBlockType());
                jSONObject.put("prepare_updating", C1560060qaf.LIZIZ(str, str2));
            }
            return jSONObject;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.iesgurd.loa.AccessManager", "getUploadData", "java/lang/Throwable", ProfileManager.VERSION);
            Object objCreateFailure = ResultKt.createFailure(th);
            Result.m1866constructorimpl(objCreateFailure);
            Throwable thM1869exceptionOrNullimpl = Result.m1869exceptionOrNullimpl(objCreateFailure);
            thM1869exceptionOrNullimpl.getClass();
            GeckoLogger.LJ("resource access occurs exception", thM1869exceptionOrNullimpl);
            return null;
        }
    }

    public static Pair LIZJ(long j, long j2, long j3, String str, String str2) throws IOException {
        InterfaceC1557520qWZ config;
        PrepareMeta prepareMetaLIZIZ;
        InterfaceC1557520qWZ config2;
        Map<String, List<String>> mapLIZ;
        Map<String, String> mapLIZJ;
        if (j2 == 0) {
            ConcurrentHashMap concurrentHashMap = (ConcurrentHashMap) C1557510qWY.LIZ;
            List arrayList = (List) concurrentHashMap.get(str);
            if (arrayList == null) {
                arrayList = new ArrayList();
                concurrentHashMap.put(str, arrayList);
            }
            if (!arrayList.contains(str2)) {
                arrayList.add(str2);
            }
        } else {
            C1557510qWY.LIZJ(str, str2);
        }
        Pair pairLJIIIIZZ = C1560330qb6.LJIIIIZZ(j3, str, str2);
        try {
            Iterator it = ((CopyOnWriteArraySet) C1531890prE.LIZ).iterator();
            while (it.hasNext()) {
                ((GeckoUpdateListener) it.next()).onChannelAccess(new GeckoUpdateListener.GeckoParams(str, str2, j));
            }
            Result.m1866constructorimpl(Unit.INSTANCE);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.iesgurd.loa.AccessManager", "runAccessActions", "java/lang/Throwable", ProfileManager.VERSION);
            Result.m1866constructorimpl(ResultKt.createFailure(th));
        }
        PrepareMetaManager.LIZLLL(str, str2);
        AppSettingsManager appSettingsManagerInst = AppSettingsManager.inst();
        Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst, "AppSettingsManager.inst()");
        AppSettingsManager.IGeckoAppSettings geckoAppSettings = appSettingsManagerInst.getGeckoAppSettings();
        if (geckoAppSettings != null && (config = geckoAppSettings.getConfig()) != null && config.LIZIZ()) {
            if (C01QS.LIZIZ == null) {
                AppSettingsManager appSettingsManagerInst2 = AppSettingsManager.inst();
                Intrinsics.checkExpressionValueIsNotNull(appSettingsManagerInst2, "AppSettingsManager.inst()");
                AppSettingsManager.IGeckoAppSettings geckoAppSettings2 = appSettingsManagerInst2.getGeckoAppSettings();
                if (geckoAppSettings2 != null && (config2 = geckoAppSettings2.getConfig()) != null && (mapLIZ = config2.LIZ()) != null && (mapLIZJ = config2.LIZJ()) != null) {
                    C01QS.LIZ = mapLIZJ;
                    C01QS.LIZIZ = new LinkedHashMap();
                    for (Map.Entry<String, List<String>> entry : mapLIZ.entrySet()) {
                        if (entry.getKey() != null) {
                            String key = entry.getKey();
                            Intrinsics.checkExpressionValueIsNotNull(key, "it.key");
                            String strLIZ = C01QS.LIZ(key);
                            if (strLIZ != null) {
                                List<String> value = entry.getValue();
                                Intrinsics.checkExpressionValueIsNotNull(value, "it.value");
                                for (String parent : value) {
                                    Intrinsics.checkExpressionValueIsNotNull(parent, "parent");
                                    String strLIZ2 = C01QS.LIZ(parent);
                                    if (strLIZ2 != null) {
                                        Map<String, Set<String>> map = C01QS.LIZIZ;
                                        if (map == null) {
                                            Intrinsics.throwNpe();
                                        }
                                        Set<String> linkedHashSet = (Set) ((LinkedHashMap) map).get(strLIZ2);
                                        if (linkedHashSet == null) {
                                            linkedHashSet = new LinkedHashSet<>();
                                            Map<String, Set<String>> map2 = C01QS.LIZIZ;
                                            if (map2 == null) {
                                                Intrinsics.throwNpe();
                                            }
                                            map2.put(strLIZ2, linkedHashSet);
                                        }
                                        linkedHashSet.add(strLIZ);
                                    }
                                }
                            }
                        }
                    }
                }
            }
            Map<String, Set<String>> map3 = C01QS.LIZIZ;
            if (map3 != null && !map3.isEmpty()) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append(str);
                sb.append('@');
                sb.append(str2);
                String strRelease = StringBuilderCache.release(sb);
                ArrayList arrayList2 = new ArrayList();
                Map<String, Set<String>> map4 = C01QS.LIZIZ;
                if (map4 == null) {
                    Intrinsics.throwNpe();
                }
                Set set = (Set) ((LinkedHashMap) map4).get(strRelease);
                if (set != null) {
                    Iterator it2 = set.iterator();
                    while (it2.hasNext()) {
                        List listSplit$default = StringsKt__StringsKt.split$default((CharSequence) it2.next(), new String[]{"@"}, false, 0, 6, (Object) null);
                        if (listSplit$default.size() == 2 && (prepareMetaLIZIZ = PrepareMetaManager.LIZIZ((String) listSplit$default.get(0), (String) listSplit$default.get(1))) != null && !prepareMetaLIZIZ.getInQueue()) {
                            prepareMetaLIZIZ.setInQueue(true);
                            prepareMetaLIZIZ.setReqType(ReqType.UPDATE_BY_PRE_ACCESS);
                            prepareMetaLIZIZ.ignoreBlocks();
                            prepareMetaLIZIZ.setPreTriggerChannel(strRelease);
                            arrayList2.add(prepareMetaLIZIZ);
                        }
                    }
                }
                if (!arrayList2.isEmpty()) {
                    C1560060qaf.LIZ(arrayList2, new C1559740qa9("", null, null, null, false, IESGurdUpdatePriority.HIGH, null, false, 990));
                }
            }
        }
        Iterator it3 = ((ConcurrentHashMap) IESGurdKit.LIZ).entrySet().iterator();
        while (it3.hasNext()) {
            ((InterfaceC1557390qWM) ((Map.Entry) it3.next()).getValue()).LIZ();
        }
        return pairLJIIIIZZ;
    }
}
