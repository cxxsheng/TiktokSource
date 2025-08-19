package X;

import com.bytedance.bpea.basics.BPEALogUtil;
import com.bytedance.bpea.basics.Cert;
import com.bytedance.bpea.basics.CertChecker;
import com.bytedance.bpea.basics.CertContext;
import com.bytedance.bpea.basics.CheckResult;
import com.bytedance.bpea.basics.EntryCategory;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.ruler.strategy.StrategyCenter;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.xiaomi.mipush.sdk.MiPushCommandMessage;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0iMk, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1243910iMk implements CertChecker {
    @Override // com.bytedance.bpea.basics.CertChecker
    public final String name() {
        return "RulerChecker";
    }

    @Override // com.bytedance.bpea.basics.CertChecker
    public final CheckResult check(CertContext certContext) {
        String strCertToken;
        List list;
        String asString;
        JsonElement jsonElement;
        JsonObject asJsonObject;
        JsonElement jsonElement2;
        JsonElement jsonElement3;
        JsonObject asJsonObject2;
        JsonElement jsonElement4;
        Cert cert = certContext.getCert();
        String asString2 = null;
        CheckResult checkResult = new CheckResult(0, "");
        if (cert != null && (strCertToken = cert.certToken()) != null && strCertToken.length() != 0) {
            LinkedHashMap linkedHashMap = new LinkedHashMap();
            linkedHashMap.put("source", "bpea");
            linkedHashMap.put("cert_token", cert.certToken());
            linkedHashMap.put("entry_token", certContext.getEntryToken());
            String[] entryDataTypes = certContext.getEntryDataTypes();
            if (entryDataTypes != null) {
                list = ArraysKt___ArraysKt.toList(entryDataTypes);
            } else {
                list = null;
            }
            linkedHashMap.put("entry_datatypes", list);
            Integer entryCategory = certContext.getEntryCategory();
            if (entryCategory != null && entryCategory.equals(Integer.valueOf(EntryCategory.BPEA_ENTRY.getType()))) {
                linkedHashMap.put("entry_category", "Wrapper");
            } else {
                linkedHashMap.put("entry_category", "SDK");
            }
            linkedHashMap.put("sdk_name", certContext.getExtraInfo("sdkName"));
            linkedHashMap.put("method_name", certContext.getExtraInfo("methodName"));
            Map<String, Object> mapCustomInfo = cert.customInfo();
            if (mapCustomInfo != null) {
                for (Map.Entry<String, Object> entry : mapCustomInfo.entrySet()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("ruler_bpea_");
                    sb.append(entry.getKey());
                    linkedHashMap.put(StringBuilderCache.release(sb), entry.getValue());
                }
            }
            if (C1244220iNF.LIZ) {
                BPEALogUtil bPEALogUtil = BPEALogUtil.INSTANCE;
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("params:");
                sb2.append(linkedHashMap);
                bPEALogUtil.d("RulerChecker", StringBuilderCache.release(sb2));
            }
            long jNanoTime = System.nanoTime();
            C722102l6 c722102l6LJFF = StrategyCenter.LJFF(linkedHashMap);
            long jNanoTime2 = System.nanoTime() - jNanoTime;
            C1244030iMw.LIZIZ(checkResult, "rulerCost", Long.valueOf(jNanoTime2));
            if (C1244220iNF.LIZ) {
                BPEALogUtil bPEALogUtil2 = BPEALogUtil.INSTANCE;
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append("ruler result:");
                sb3.append(c722102l6LJFF);
                sb3.append("  cost:");
                sb3.append(jNanoTime2 / 1000000.0f);
                sb3.append("ms");
                bPEALogUtil2.d("RulerChecker", StringBuilderCache.release(sb3));
            }
            if (c722102l6LJFF.LIZLLL == 0 && !c722102l6LJFF.LJIIIZ.isEmpty()) {
                try {
                    C722402l9 c722402l9 = (C722402l9) CollectionsKt___CollectionsKt.firstOrNull((List) c722102l6LJFF.LJIIIZ);
                    if (c722402l9 != null && (jsonElement3 = c722402l9.LJ) != null && (asJsonObject2 = jsonElement3.getAsJsonObject()) != null && (jsonElement4 = asJsonObject2.get("action")) != null) {
                        asString = jsonElement4.getAsString();
                    } else {
                        asString = null;
                    }
                    C722402l9 c722402l92 = (C722402l9) CollectionsKt___CollectionsKt.firstOrNull((List) c722102l6LJFF.LJIIIZ);
                    if (c722402l92 != null && (jsonElement = c722402l92.LJ) != null && (asJsonObject = jsonElement.getAsJsonObject()) != null && (jsonElement2 = asJsonObject.get(MiPushCommandMessage.KEY_REASON)) != null) {
                        asString2 = jsonElement2.getAsString();
                    }
                    if (!Intrinsics.areEqual(asString, "mark") && !Intrinsics.areEqual(asString, "block")) {
                        return new CheckResult(0, "");
                    }
                    C1244030iMw.LIZIZ(checkResult, "bpea_ruler_input", linkedHashMap);
                    C1244030iMw.LIZIZ(checkResult, "bpea_ruler_error_code", Integer.valueOf(c722102l6LJFF.LIZLLL));
                    C1244030iMw.LIZIZ(checkResult, "bpea_ruler_error_msg", c722102l6LJFF.LJ);
                    C1244030iMw.LIZIZ(checkResult, "bpea_ruler_result", c722102l6LJFF);
                    checkResult.setCode(-3001);
                    if (asString2 == null) {
                        asString2 = "ruler hit";
                    }
                    checkResult.setMsg(asString2);
                    checkResult.setNeedAbnormalHandler(Intrinsics.areEqual(asString, "block"));
                    return checkResult;
                } catch (Throwable th) {
                    CatcherTrace.reportThrowable(th, "c.b.bp.che.advance.rul3.RulerChecker", "ch", "java/lang/Throwable", ProfileManager.VERSION);
                    StringBuilder sb4 = StringBuilderCache.get();
                    sb4.append("parse ruler result fail:");
                    sb4.append(th.getLocalizedMessage());
                    return new CheckResult(-3002, StringBuilderCache.release(sb4));
                }
            }
            return checkResult;
        }
        if (C1244220iNF.LIZ) {
            BPEALogUtil.INSTANCE.d("RulerChecker", "certToken is empty,skip ");
        }
        return new CheckResult(-3004, "empty cert");
    }
}
