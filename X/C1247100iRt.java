package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.helios.api.consumer.AnchorExtra;
import com.bytedance.helios.api.consumer.PrivacyEventLegacy;
import com.bytedance.helios.sdk.HeliosEnvImpl;
import com.bytedance.helios.sdk.region.FixSizeLinkedList;
import com.bytedance.helios.sdk.utils.GsonUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TypeCastException;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.comparisons.ComparisonsKt__ComparisonsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.text.StringsKt__StringsKt;

/* renamed from: X.0iRt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes21.dex */
public final class C1247100iRt {
    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue
    java.lang.NullPointerException
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0065  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZIZ(com.bytedance.helios.api.consumer.PrivacyEventLegacy r5) {
        /*
            java.lang.String r0 = r5.C1
            java.lang.String r1 = "jsb"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r0, r1)
            if (r0 == 0) goto Lf
            java.util.Set<java.lang.String> r0 = r5.P0
            r0.add(r1)
        Lf:
            java.lang.String r4 = r5.f7556X
            java.lang.String r3 = "AppOpsException_"
            r2 = 0
            r1 = 2
            r0 = 0
            boolean r0 = kotlin.text.StringsKt.startsWith$default(r4, r3, r2, r1, r0)
            if (r0 == 0) goto L2c
            java.util.Set<java.lang.String> r1 = r5.P0
            java.lang.String r0 = "app_ops"
            r1.add(r0)
            java.lang.String r1 = r5.M
            int r0 = r1.hashCode()
            switch(r0) {
                case -1671423430: goto L3e;
                case -1220541694: goto L47;
                case -517868421: goto L50;
                case -210165041: goto L5d;
                case 1191287187: goto L6a;
                case 1528082064: goto L77;
                default: goto L2c;
            }
        L2c:
            java.lang.String r1 = r5.f7554J
            java.lang.String r0 = "as"
            boolean r0 = kotlin.jvm.internal.Intrinsics.areEqual(r1, r0)
            if (r0 == 0) goto L3d
            java.util.Set<java.lang.String> r1 = r5.P0
            java.lang.String r0 = "service"
            r1.add(r0)
        L3d:
            return
        L3e:
            java.lang.String r0 = "android:coarse_location"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            goto L65
        L47:
            java.lang.String r0 = "android:read_phone_state"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            goto L58
        L50:
            java.lang.String r0 = "android:read_phone_numbers"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
        L58:
            java.lang.String r0 = "PhoneState"
            r5.L1 = r0
            goto L2c
        L5d:
            java.lang.String r0 = "android:fine_location"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
        L65:
            java.lang.String r0 = "Location"
            r5.L1 = r0
            goto L2c
        L6a:
            java.lang.String r0 = "android:record_audio"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            java.lang.String r0 = "AudioRecord"
            r5.L1 = r0
            goto L2c
        L77:
            java.lang.String r0 = "android:camera"
            boolean r0 = r1.equals(r0)
            if (r0 == 0) goto L2c
            java.lang.String r0 = "Camera"
            r5.L1 = r0
            goto L2c
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1247100iRt.LIZIZ(com.bytedance.helios.api.consumer.PrivacyEventLegacy):void");
    }

    public static void LIZ(PrivacyEventLegacy privacyEventLegacy) {
        Object objSortedWith;
        List list;
        int anchorCheckCount;
        AnchorExtra anchorExtra;
        Set<Object> historyFloatingViewEvents;
        Set<Object> hitControlConfigs = privacyEventLegacy.u1.getHitControlConfigs();
        if (hitControlConfigs != null) {
            Set<C1247140iRx> setAsMutableSet = TypeIntrinsics.asMutableSet(hitControlConfigs);
            Set<Object> ruleModels = privacyEventLegacy.u1.getRuleModels();
            if (ruleModels != null) {
                Set setAsMutableSet2 = TypeIntrinsics.asMutableSet(ruleModels);
                for (C1247140iRx c1247140iRx : setAsMutableSet) {
                    String strLJI = c1247140iRx.LJI();
                    if (strLJI != null && !StringsKt__StringsKt.isBlank(strLJI)) {
                        Set<String> set = privacyEventLegacy.P0;
                        String strLJI2 = c1247140iRx.LJI();
                        if (strLJI2 == null) {
                            Intrinsics.throwNpe();
                        }
                        set.add(strLJI2);
                    }
                    Boolean boolLJFF = c1247140iRx.LJFF();
                    if (boolLJFF != null) {
                        privacyEventLegacy.g1 = boolLJFF.booleanValue();
                    }
                    Boolean boolLIZLLL = c1247140iRx.LIZLLL();
                    if (boolLIZLLL != null) {
                        privacyEventLegacy.p1 = boolLIZLLL.booleanValue();
                    }
                }
                if (!setAsMutableSet.isEmpty()) {
                    privacyEventLegacy.V.put("hit_control_configs", GsonUtils.LIZJ(setAsMutableSet));
                }
                if (!setAsMutableSet2.isEmpty()) {
                    privacyEventLegacy.V.put("ruleModes", GsonUtils.LIZJ(setAsMutableSet2));
                }
                Set<Object> historyFloatingViewEvents2 = null;
                if (privacyEventLegacy.P0.contains("cross_region") || privacyEventLegacy.P0.contains("location_region_limit")) {
                    Map<String, Object> map = privacyEventLegacy.V;
                    try {
                        FixSizeLinkedList<Map<String, Object>> fixSizeLinkedList = C1247840iT5.LIZ;
                        if (fixSizeLinkedList != null && (list = CollectionsKt___CollectionsKt.toList(fixSizeLinkedList)) != null) {
                            objSortedWith = CollectionsKt___CollectionsKt.sortedWith(list, new Comparator<T>() { // from class: X.02DI
                                @Override // java.util.Comparator
                                public final int compare(T t2, T t3) {
                                    Object obj = ((Map) t2).get("event_time_stamp");
                                    Object obj2 = null;
                                    if (!(obj instanceof String)) {
                                        obj = null;
                                    }
                                    String str = (String) obj;
                                    Object obj3 = ((Map) t3).get("event_time_stamp");
                                    if (obj3 instanceof String) {
                                        obj2 = obj3;
                                    }
                                    return ComparisonsKt__ComparisonsKt.compareValues(str, (String) obj2);
                                }
                            });
                        } else {
                            objSortedWith = null;
                        }
                    } catch (Exception e) {
                        CatcherTrace.reportThrowable(e, "c.b.hel2.sd.region.RegionManager", "getTimeline", "java/lang/Exception", ProfileManager.VERSION);
                        objSortedWith = C1247840iT5.LIZ;
                    }
                    map.put("location_timeline", GsonUtils.LIZJ(objSortedWith));
                }
                Map<String, Object> map2 = privacyEventLegacy.V;
                HeliosEnvImpl heliosEnvImpl = HeliosEnvImpl.get();
                Intrinsics.checkExpressionValueIsNotNull(heliosEnvImpl, "HeliosEnvImpl.get()");
                map2.put("milestone_events", heliosEnvImpl.LJIILIIL);
                AnchorExtra anchorExtra2 = privacyEventLegacy.x1;
                if (anchorExtra2 != null) {
                    anchorCheckCount = anchorExtra2.getAnchorCheckCount();
                } else {
                    anchorCheckCount = 0;
                }
                if (privacyEventLegacy.L0 == 1 && anchorCheckCount > 0 && (anchorExtra = privacyEventLegacy.x1) != null && (historyFloatingViewEvents = anchorExtra.getHistoryFloatingViewEvents()) != null && !historyFloatingViewEvents.isEmpty()) {
                    Map<String, Object> map3 = privacyEventLegacy.V;
                    AnchorExtra anchorExtra3 = privacyEventLegacy.x1;
                    if (anchorExtra3 != null) {
                        historyFloatingViewEvents2 = anchorExtra3.getHistoryFloatingViewEvents();
                    }
                    map3.put("floating_views", historyFloatingViewEvents2);
                    return;
                }
                return;
            }
            throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableSet<com.bytedance.ruler.base.models.RuleModel>");
        }
        throw new TypeCastException("null cannot be cast to non-null type kotlin.collections.MutableSet<com.bytedance.helios.api.config.ControlConfig>");
    }
}
