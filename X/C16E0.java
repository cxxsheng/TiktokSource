package X;

import com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.CheckRuleConfig;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.ParamConfig;
import com.bytedance.ies.ugc.aweme.poi.toolkit.mobcheck.entity.Type;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.16E0, reason: invalid class name */
/* loaded from: classes38.dex */
public final class C16E0 {
    public static final Map<String, C16E4> LIZ;

    static {
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        LIZ = linkedHashMap;
        linkedHashMap.put("ParamConditionRule", new C16E4() { // from class: X.16E1
            @Override // X.C16E4
            public final C20782316Dy LIZ(String event, Params params, CheckRuleConfig checkRuleConfig) {
                ArrayList arrayList;
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(checkRuleConfig, "checkRuleConfig");
                List<ParamConfig> paramConfigs = checkRuleConfig.getParamConfigs();
                if (paramConfigs != null && paramConfigs.size() == 2) {
                    Pair pairLIZIZ = C16E2.LIZIZ(params, paramConfigs.get(0));
                    Pair pairLIZIZ2 = C16E2.LIZIZ(params, paramConfigs.get(1));
                    if (((Number) pairLIZIZ.getFirst()).intValue() > 2) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append(event);
                        sb.append("的ParamConditionRule规则格式错误, ");
                        sb.append(C16E2.LIZ(((Number) pairLIZIZ.getFirst()).intValue()));
                        String strRelease = StringBuilderCache.release(sb);
                        return new C20782316Dy(false, new C20299414Of(strRelease, strRelease), checkRuleConfig.getAndroidOwner(), Type.CONFIG);
                    }
                    if (((Number) pairLIZIZ2.getFirst()).intValue() > 2) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append(event);
                        sb2.append("的ParamConditionRule规则格式错误, ");
                        sb2.append(C16E2.LIZ(((Number) pairLIZIZ2.getFirst()).intValue()));
                        String strRelease2 = StringBuilderCache.release(sb2);
                        return new C20782316Dy(false, new C20299414Of(strRelease2, strRelease2), checkRuleConfig.getAndroidOwner(), Type.CONFIG);
                    }
                    ArrayList arrayList2 = null;
                    if (((Number) pairLIZIZ.getFirst()).intValue() == 1 && ((Number) pairLIZIZ2.getFirst()).intValue() == 2) {
                        String errorMsg = checkRuleConfig.getErrorMsg();
                        if (errorMsg == null) {
                            StringBuilder sb3 = new StringBuilder();
                            sb3.append(event);
                            sb3.append("的ParamConditionRule规则校验失败，当");
                            Map map = (Map) pairLIZIZ.getSecond();
                            if (map != null) {
                                ArrayList arrayList3 = new ArrayList(map.size());
                                for (Map.Entry entry : map.entrySet()) {
                                    StringBuilder sb4 = StringBuilderCache.get();
                                    sb4.append((String) entry.getKey());
                                    sb4.append('=');
                                    sb4.append((String) entry.getValue());
                                    arrayList3.add(StringBuilderCache.release(sb4));
                                }
                                arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList3, 10));
                                Iterator it = arrayList3.iterator();
                                while (it.hasNext()) {
                                    arrayList.add(String.valueOf(it.next()));
                                }
                            } else {
                                arrayList = null;
                            }
                            sb3.append(arrayList);
                            sb3.append("时，");
                            Map map2 = (Map) pairLIZIZ2.getSecond();
                            if (map2 != null) {
                                ArrayList arrayList4 = new ArrayList(map2.size());
                                for (Map.Entry entry2 : map2.entrySet()) {
                                    StringBuilder sb5 = StringBuilderCache.get();
                                    sb5.append((String) entry2.getKey());
                                    sb5.append("校验失败，参数值为:");
                                    String str = (String) entry2.getValue();
                                    if (str == null) {
                                        str = "null";
                                    }
                                    sb5.append(str);
                                    arrayList4.add(StringBuilderCache.release(sb5));
                                }
                                arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList4, 10));
                                Iterator it2 = arrayList4.iterator();
                                while (it2.hasNext()) {
                                    arrayList2.add(String.valueOf(it2.next()));
                                }
                            }
                            sb3.append(arrayList2);
                            errorMsg = sb3.toString();
                        }
                        return new C20782316Dy(false, new C20299414Of(errorMsg, errorMsg), checkRuleConfig.getAndroidOwner(), Type.VERIFY);
                    }
                    return new C20782316Dy(true, new C20299414Of("", ""), (Type) null, 12);
                }
                StringBuilder sb6 = StringBuilderCache.get();
                sb6.append(event);
                sb6.append("的ParamConditionRule的param_configs配置错误, 须配置2个子项!");
                String strRelease3 = StringBuilderCache.release(sb6);
                return new C20782316Dy(false, new C20299414Of(strRelease3, strRelease3), checkRuleConfig.getAndroidOwner(), Type.CONFIG);
            }
        });
        linkedHashMap.put("ParamExclusionRule", new C16E4() { // from class: X.16E3
            @Override // X.C16E4
            public final C20782316Dy LIZ(String event, Params params, CheckRuleConfig checkRuleConfig) {
                Intrinsics.checkNotNullParameter(event, "event");
                Intrinsics.checkNotNullParameter(params, "params");
                Intrinsics.checkNotNullParameter(checkRuleConfig, "checkRuleConfig");
                List<ParamConfig> paramConfigs = checkRuleConfig.getParamConfigs();
                if (paramConfigs != null && paramConfigs.size() >= 2) {
                    Iterator<ParamConfig> it = paramConfigs.iterator();
                    int i = 0;
                    while (it.hasNext()) {
                        Pair pairLIZIZ = C16E2.LIZIZ(params, it.next());
                        if (((Number) pairLIZIZ.getFirst()).intValue() > 2) {
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append(event);
                            sb.append("的ParamExclusionRule规则格式错误, ");
                            sb.append(C16E2.LIZ(((Number) pairLIZIZ.getFirst()).intValue()));
                            sb.append('!');
                            String strRelease = StringBuilderCache.release(sb);
                            return new C20782316Dy(false, new C20299414Of(strRelease, strRelease), checkRuleConfig.getAndroidOwner(), Type.CONFIG);
                        }
                        if (((Number) pairLIZIZ.getFirst()).intValue() == 1 && (i = i + 1) > 1) {
                            String errorMsg = checkRuleConfig.getErrorMsg();
                            if (errorMsg == null) {
                                StringBuilder sb2 = StringBuilderCache.get();
                                sb2.append(event);
                                sb2.append("的ParamExclusionRule规则校验失败!");
                                errorMsg = StringBuilderCache.release(sb2);
                            }
                            return new C20782316Dy(false, new C20299414Of(errorMsg, errorMsg), checkRuleConfig.getAndroidOwner(), Type.VERIFY);
                        }
                    }
                    return new C20782316Dy(true, new C20299414Of("", ""), (Type) null, 12);
                }
                StringBuilder sb3 = StringBuilderCache.get();
                sb3.append(event);
                sb3.append("的ParamExclusionRule的param_configs配置错误, 至少配置2个子项!");
                String strRelease2 = StringBuilderCache.release(sb3);
                return new C20782316Dy(false, new C20299414Of(strRelease2, strRelease2), checkRuleConfig.getAndroidOwner(), Type.CONFIG);
            }
        });
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x00fd, code lost:
    
        if (r3 == null) goto L30;
     */
    /* JADX WARN: Code restructure failed: missing block: B:34:0x0116, code lost:
    
        return r3;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static X.C20782316Dy LIZ(java.lang.String r8, com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params r9, java.util.Map r10) {
        /*
            Method dump skipped, instructions count: 279
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C16E0.LIZ(java.lang.String, com.bytedance.ies.ugc.aweme.poi.toolkit.mob.event.Params, java.util.Map):X.16Dy");
    }
}
