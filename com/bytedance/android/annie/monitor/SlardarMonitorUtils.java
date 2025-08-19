package com.bytedance.android.annie.monitor;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.bytedance.android.annie.monitor.SlardarMonitorUtils;
import com.bytedance.crash.Npth;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.Map;
import java.util.Set;
import kotlin.Pair;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes13.dex */
public final class SlardarMonitorUtils {
    public static final Set<String> LIZ = new LinkedHashSet();
    public static final Map<String, Pair<String, String>> LIZIZ = new LinkedHashMap();
    public static String LIZJ = "";
    public static String LIZLLL = "";

    public static void LIZLLL() {
        String str;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("hybrid_view_url", CollectionsKt___CollectionsKt.joinToString$default(LIZ, null, null, null, 0, null, null, 63, null));
        if (!r3.isEmpty()) {
            str = LIZJ;
        } else {
            str = "";
        }
        linkedHashMap.put("hybrid_view_type", str);
        linkedHashMap.put("hybrid_type", LIZLLL);
        Npth.addTags(linkedHashMap);
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0032  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LIZJ(java.lang.String r7) {
        /*
            java.lang.String r6 = ""
            java.lang.String r0 = "url"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.util.Set<java.lang.String> r2 = com.bytedance.android.annie.monitor.SlardarMonitorUtils.LIZ
            boolean r0 = r2.contains(r7)
            if (r0 == 0) goto L5f
            r2.remove(r7)
            java.util.Map<java.lang.String, kotlin.Pair<java.lang.String, java.lang.String>> r1 = com.bytedance.android.annie.monitor.SlardarMonitorUtils.LIZIZ
            r1.remove(r7)
            boolean r0 = r2.isEmpty()     // Catch: java.lang.Throwable -> L3e
            r0 = r0 ^ 1
            if (r0 == 0) goto L32
            java.lang.Object r0 = kotlin.collections.CollectionsKt.first(r2)     // Catch: java.lang.Throwable -> L3e
            java.util.LinkedHashMap r1 = (java.util.LinkedHashMap) r1     // Catch: java.lang.Throwable -> L3e
            java.lang.Object r0 = r1.get(r0)     // Catch: java.lang.Throwable -> L3e
            kotlin.Pair r0 = (kotlin.Pair) r0     // Catch: java.lang.Throwable -> L3e
            if (r0 == 0) goto L32
            java.lang.Object r5 = r0.getFirst()     // Catch: java.lang.Throwable -> L3e
            goto L34
        L32:
            r5 = r6
            goto L38
        L34:
            java.lang.Object r6 = r0.getSecond()     // Catch: java.lang.Throwable -> L41
        L38:
            kotlin.Unit r0 = kotlin.Unit.INSTANCE     // Catch: java.lang.Throwable -> L41
            kotlin.Result.m1866constructorimpl(r0)     // Catch: java.lang.Throwable -> L41
            goto L54
        L3e:
            r4 = move-exception
            r5 = r6
            goto L42
        L41:
            r4 = move-exception
        L42:
            java.lang.String r3 = "c.b.a.ann.mon.sla"
            java.lang.String r2 = "unregcramo"
            java.lang.String r1 = "java/lang/Throwable"
            java.lang.String r0 = "1"
            com.bytedance.qss.common.catcher.CatcherTrace.reportThrowable(r4, r3, r2, r1, r0)
            java.lang.Object r0 = kotlin.ResultKt.createFailure(r4)
            kotlin.Result.m1866constructorimpl(r0)
        L54:
            java.lang.String r5 = (java.lang.String) r5
            com.bytedance.android.annie.monitor.SlardarMonitorUtils.LIZJ = r5
            java.lang.String r6 = (java.lang.String) r6
            com.bytedance.android.annie.monitor.SlardarMonitorUtils.LIZLLL = r6
            LIZLLL()
        L5f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.annie.monitor.SlardarMonitorUtils.LIZJ(java.lang.String):void");
    }

    public static void LIZ(final String url, LifecycleOwner lifecycleOwner, final String hybridType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        if (lifecycleOwner == null) {
            return;
        }
        LIZIZ.put(url, new Pair<>("fragment", hybridType));
        LIZIZ(url, "fragment", hybridType);
        lifecycleOwner.getLifecycle().addObserver(new ByteXGenericLifecycleObserver() { // from class: X.0Uq1
            public final /* synthetic */ String b = "fragment";

            @Override // androidx.lifecycle.LifecycleEventObserver
            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                if (event == Lifecycle.Event.ON_RESUME) {
                    onResume();
                } else if (event == Lifecycle.Event.ON_PAUSE) {
                    onPause();
                }
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
            public final void onPause() {
                Set<String> set = SlardarMonitorUtils.LIZ;
                SlardarMonitorUtils.LIZJ(url);
            }

            @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
            public final void onResume() {
                Set<String> set = SlardarMonitorUtils.LIZ;
                SlardarMonitorUtils.LIZIZ(url, this.b, hybridType);
            }
        });
    }

    public static void LIZIZ(String url, String type, String hybridType) {
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(hybridType, "hybridType");
        Set<String> set = LIZ;
        if (set.contains(url)) {
            return;
        }
        set.add(url);
        LIZJ = type;
        LIZLLL = hybridType;
        LIZLLL();
    }
}
