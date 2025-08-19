package X;

import com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog;
import com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyCondition;
import com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult;
import com.bytedance.ies.ugc.nunki.impl.param.v2.NunkiStrategyRuleV2;
import com.bytedance.memoryx.StringBuilderCache;
import com.google.gson.Gson;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.jvm.JvmStatic;

/* renamed from: X.13pS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20171113pS {
    public static final ConcurrentHashMap<String, List<NunkiStrategyCondition>> LIZ = new ConcurrentHashMap<>();
    public static final ConcurrentHashMap<String, NunkiStrategyResult> LIZIZ = new ConcurrentHashMap<>();
    public static final Gson LIZJ = new Gson();

    @JvmStatic
    public static final String LIZIZ(List<NunkiStrategyRuleV2> list) {
        boolean z;
        if (list != null && !list.isEmpty()) {
            String strRelease = "";
            for (NunkiStrategyRuleV2 nunkiStrategyRuleV2 : list) {
                if (strRelease.length() == 0) {
                    z = true;
                } else {
                    z = false;
                }
                if (z) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append(nunkiStrategyRuleV2.getConditions());
                    sb.append('_');
                    sb.append(nunkiStrategyRuleV2.getResult());
                    strRelease = StringBuilderCache.release(sb);
                } else {
                    StringBuilder sb2 = StringBuilderCache.get();
                    sb2.append(strRelease);
                    sb2.append('_');
                    sb2.append(nunkiStrategyRuleV2.getConditions());
                    sb2.append('_');
                    sb2.append(nunkiStrategyRuleV2.getResult());
                    strRelease = StringBuilderCache.release(sb2);
                }
            }
            StringBuilder sb3 = StringBuilderCache.get();
            sb3.append("parse nunki condsid ");
            sb3.append(strRelease);
            NunkiLog.LIZ(StringBuilderCache.release(sb3));
            return strRelease;
        }
        return "cid_0_rid_0";
    }

    /* JADX WARN: Removed duplicated region for block: B:33:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x009c  */
    @kotlin.jvm.JvmStatic
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.util.List<com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule> LIZ(java.util.List<com.bytedance.ies.ugc.nunki.impl.param.v2.NunkiStrategyRuleV2> r11) {
        /*
            r10 = 0
            r5 = 1
            if (r11 == 0) goto L9e
            boolean r0 = r11.isEmpty()
            if (r0 != 0) goto L9e
            r0 = 0
        Lb:
            r9 = 0
            if (r0 != 0) goto Lbb
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.Iterator r8 = r11.iterator()
        L17:
            boolean r0 = r8.hasNext()
            if (r0 == 0) goto La1
            java.lang.Object r7 = r8.next()
            com.bytedance.ies.ugc.nunki.impl.param.v2.NunkiStrategyRuleV2 r7 = (com.bytedance.ies.ugc.nunki.impl.param.v2.NunkiStrategyRuleV2) r7
            java.lang.String r6 = r7.getConditions()
            if (r6 == 0) goto L9c
            int r0 = r6.length()
            if (r0 == 0) goto L9c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, java.util.List<com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyCondition>> r3 = X.C20171113pS.LIZ
            java.lang.Object r0 = r3.get(r6)
            java.util.List r0 = (java.util.List) r0
            if (r0 != 0) goto L5b
            com.bytedance.ies.abmock.ConfigCenter r0 = com.bytedance.ies.abmock.ConfigCenter.getInstance()
            java.lang.Object r0 = r0.getValueByKey(r6)
            if (r0 == 0) goto L9c
            com.google.gson.Gson r2 = X.C20171113pS.LIZJ
            java.lang.String r1 = r0.toString()
            X.0zzh r0 = new X.0zzh
            r0.<init>()
            java.lang.reflect.Type r0 = r0.getType()
            java.lang.Object r0 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r2, r1, r0)
            java.util.List r0 = (java.util.List) r0
            r3.put(r6, r0)
        L5b:
            java.lang.String r7 = r7.getResult()
            if (r7 == 0) goto L9a
            int r1 = r7.length()
            if (r1 == 0) goto L9a
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult> r6 = X.C20171113pS.LIZIZ
            java.lang.Object r1 = r6.get(r7)
            com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult r1 = (com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult) r1
            if (r1 != 0) goto L8c
            com.bytedance.ies.abmock.ConfigCenter r1 = com.bytedance.ies.abmock.ConfigCenter.getInstance()
            java.lang.Object r1 = r1.getValueByKey(r7)
            if (r1 == 0) goto L9a
            com.google.gson.Gson r3 = X.C20171113pS.LIZJ
            java.lang.String r2 = r1.toString()
            java.lang.Class<com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult> r1 = com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult.class
            java.lang.Object r1 = com.bytedance.mt.protector.impl.GsonProtectorUtils.fromJson(r3, r2, r1)
            com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult r1 = (com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult) r1
            r6.put(r7, r1)
        L8c:
            if (r0 == 0) goto L17
            if (r1 == 0) goto L17
            com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule r2 = new com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule
            r2.<init>(r0, r1)
            r4.add(r2)
            goto L17
        L9a:
            r1 = r9
            goto L8c
        L9c:
            r0 = r9
            goto L5b
        L9e:
            r0 = 1
            goto Lb
        La1:
            boolean r0 = r4.isEmpty()
            if (r0 != 0) goto Lbb
            java.lang.StringBuilder r1 = com.bytedance.memoryx.StringBuilderCache.get()
            java.lang.String r0 = "parse nunki rule "
            r1.append(r0)
            r1.append(r4)
            java.lang.String r0 = com.bytedance.memoryx.StringBuilderCache.release(r1)
            com.bytedance.ies.ugc.nunki.impl.monitor.NunkiLog.LIZ(r0)
            return r4
        Lbb:
            com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule[] r7 = new com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule[r5]
            com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule r6 = new com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyRule
            com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyCondition[] r5 = new com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyCondition[r5]
            com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyCondition r4 = new com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyCondition
            java.lang.String r3 = "nunki_default_feature"
            java.lang.String r2 = "="
            java.lang.String r1 = "0"
            java.lang.String r0 = "STRING"
            r4.<init>(r3, r2, r1, r0)
            r5[r10] = r4
            java.util.ArrayList r3 = kotlin.collections.CollectionsKt.arrayListOf(r5)
            com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult r2 = new com.bytedance.ies.ugc.nunki.impl.param.NunkiStrategyResult
            com.bytedance.ies.ugc.nunki.impl.schedule.NunkiScheduleType r0 = com.bytedance.ies.ugc.nunki.impl.schedule.NunkiScheduleType.DEFAULT
            java.lang.String r1 = r0.getType()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r10)
            r2.<init>(r1, r0)
            r6.<init>(r3, r2)
            r7[r10] = r6
            java.util.ArrayList r0 = kotlin.collections.CollectionsKt.arrayListOf(r7)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20171113pS.LIZ(java.util.List):java.util.List");
    }
}
