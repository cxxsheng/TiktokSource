package com.bytedance.android.gamecp.common.track;

import X.C0IQF;
import X.C19694311uk;
import X.C19695211ut;
import X.C19696011v1;
import X.InterfaceC19696511v6;
import android.text.TextUtils;
import android.view.View;
import com.bytedance.android.gamecp.common.track.filter.GPViewFilter;
import com.bytedance.android.gamecp.common.utils.UtilityKotlinExtentionsKt;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS564S0200000_39;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes35.dex */
public final class PageCommonParamManager implements InterfaceC19696511v6 {
    public final C19696011v1 a;
    public final HashMap<GPCommonFilterName, C0IQF<?>> b;
    public final HashMap<GPCommonFilterName, C0IQF<?>> c;
    public final HashMap<String, String> d;
    public final ArrayList<C19695211ut> e;

    @Override // X.InterfaceC19696511v6
    public final void LIZ(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    @Override // X.InterfaceC19696511v6
    public final void LIZJ(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
    }

    public PageCommonParamManager(C19696011v1 pageMonitor) {
        Intrinsics.checkNotNullParameter(pageMonitor, "pageMonitor");
        this.a = pageMonitor;
        this.b = new HashMap<>();
        HashMap<GPCommonFilterName, C0IQF<?>> map = new HashMap<>();
        this.c = map;
        this.d = new HashMap<>();
        this.e = new ArrayList<>();
        map.put(GPCommonFilterName.VIEW_TRACK_INFO, new GPViewFilter());
    }

    public final int LJ(String str) {
        Iterator it = new ArrayList(this.e).iterator();
        int i = 0;
        while (it.hasNext()) {
            if (!TextUtils.equals(((C19695211ut) it.next()).LIZ, str)) {
                i++;
            } else {
                return i;
            }
        }
        return -1;
    }

    @Override // X.InterfaceC19696511v6
    public final void onPageDestroy(Object page) {
        Intrinsics.checkNotNullParameter(page, "page");
        TrackViewUtils.LIZ.getClass();
        String strLIZ = TrackViewUtils.LIZ(page);
        String str = this.d.get(strLIZ);
        if (!TextUtils.isEmpty(str)) {
            Intrinsics.checkNotNull(str);
            int iLJ = LJ(str);
            C19695211ut c19695211ut = (C19695211ut) CollectionsKt___CollectionsKt.getOrNull(this.e, iLJ);
            if (c19695211ut != null && c19695211ut.LIZIZ.LIZJ) {
                if (iLJ >= 0 && iLJ < this.e.size()) {
                    this.e.remove(iLJ);
                }
                this.d.remove(strLIZ);
                LJI(c19695211ut.LIZJ.get(), null);
            }
        }
    }

    public static void LJI(View view, C19694311uk c19694311uk) {
        UtilityKotlinExtentionsKt.LJI(0L, false, false, new ALambdaS564S0200000_39(view, c19694311uk, 37));
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0033 A[PHI: r3
      0x0033: PHI (r3v2 int) = (r3v1 int), (r3v4 int) binds: [B:13:0x0028, B:16:0x0031] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:20:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:22:0x0058 A[PHI: r0
      0x0058: PHI (r0v5 X.0IQF<?>) = (r0v4 X.0IQF<?>), (r0v12 X.0IQF<?>) binds: [B:21:0x0056, B:19:0x004c] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:26:0x0064 -> B:15:0x0030). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Map<java.lang.String, java.lang.String> LJFF(com.bytedance.android.gamecp.common.track.GPCommonFilterName r5, android.view.View r6) {
        /*
            r4 = this;
            java.util.HashMap r2 = new java.util.HashMap
            r2.<init>()
            if (r5 != 0) goto L8
            return r2
        L8:
            r1 = 0
            if (r6 == 0) goto L14
            com.bytedance.android.gamecp.common.track.TrackViewUtils r0 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZ
            r0.getClass()
            java.lang.String r1 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZ(r6)
        L14:
            java.util.ArrayList<X.11ut> r0 = r4.e
            int r0 = r0.size()
            if (r0 <= 0) goto L4e
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L67
            java.util.ArrayList<X.11ut> r0 = r4.e
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r0)
        L28:
            if (r3 >= 0) goto L33
            java.util.ArrayList<X.11ut> r0 = r4.e
            int r3 = kotlin.collections.CollectionsKt.getLastIndex(r0)
        L30:
            r0 = -1
            if (r0 >= r3) goto L4e
        L33:
            java.util.ArrayList<X.11ut> r0 = r4.e
            java.lang.Object r1 = r0.get(r3)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.11ut r1 = (X.C19695211ut) r1
            X.11uk r0 = r1.LIZIZ
            java.util.HashMap<com.bytedance.android.gamecp.common.track.GPCommonFilterName, X.0IQF<?>> r0 = r0.LIZ
            java.lang.Object r0 = r0.get(r5)
            X.0IQF r0 = (X.C0IQF) r0
            if (r0 == 0) goto L5c
            if (r0 != 0) goto L58
        L4e:
            java.util.HashMap<com.bytedance.android.gamecp.common.track.GPCommonFilterName, X.0IQF<?>> r0 = r4.b
            java.lang.Object r0 = r0.get(r5)
            X.0IQF r0 = (X.C0IQF) r0
            if (r0 == 0) goto L5b
        L58:
            r0.LIZ(r2)
        L5b:
            return r2
        L5c:
            X.11uk r0 = r1.LIZIZ
            X.11gS r0 = r0.LIZIZ
            boolean r0 = r0.LIZ
            if (r0 != 0) goto L4e
            int r3 = r3 + (-1)
            goto L30
        L67:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r3 = r4.LJ(r1)
            goto L28
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.track.PageCommonParamManager.LJFF(com.bytedance.android.gamecp.common.track.GPCommonFilterName, android.view.View):java.util.Map");
    }

    public final void LIZIZ(Object obj, View rootView, C19694311uk paramNode) {
        Intrinsics.checkNotNullParameter(rootView, "rootView");
        Intrinsics.checkNotNullParameter(paramNode, "paramNode");
        TrackViewUtils.LIZ.getClass();
        String strLIZ = TrackViewUtils.LIZ(rootView);
        LJI(rootView, paramNode);
        if (obj != null) {
            this.d.put(TrackViewUtils.LIZ(obj), strLIZ);
        }
        int iLJ = LJ(strLIZ);
        if (iLJ >= 0 && iLJ < this.e.size()) {
            this.e.remove(iLJ);
        }
        this.e.add(new C19695211ut(strLIZ, paramNode, new WeakReference(rootView)));
        if (paramNode.LIZJ && obj != null) {
            C19696011v1 c19696011v1 = this.a;
            c19696011v1.getClass();
            c19696011v1.LJ(obj);
            if (!c19696011v1.a.contains(this)) {
                c19696011v1.a.add(this);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003a A[PHI: r5
      0x003a: PHI (r5v2 int) = (r5v1 int), (r5v4 int) binds: [B:10:0x002f, B:13:0x0038] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:16:0x0056 -> B:12:0x0037). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZLLL(android.view.View r7, java.lang.String r8, java.util.HashMap r9) {
        /*
            r6 = this;
            java.lang.String r0 = "map"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r9, r0)
            if (r7 == 0) goto L61
            com.bytedance.android.gamecp.common.track.TrackViewUtils r0 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZ
            r0.getClass()
            java.lang.String r1 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZ(r7)
        L10:
            java.util.HashMap r3 = new java.util.HashMap
            r3.<init>()
            java.util.ArrayList r4 = new java.util.ArrayList
            r4.<init>()
            java.util.ArrayList<X.11ut> r0 = r6.e
            int r0 = r0.size()
            r2 = 0
            if (r0 <= 0) goto L7d
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L59
            java.util.ArrayList<X.11ut> r0 = r6.e
            int r5 = kotlin.collections.CollectionsKt.getLastIndex(r0)
        L2f:
            if (r5 >= 0) goto L3a
            java.util.ArrayList<X.11ut> r0 = r6.e
            int r5 = kotlin.collections.CollectionsKt.getLastIndex(r0)
        L37:
            r0 = -1
            if (r0 >= r5) goto L7d
        L3a:
            java.util.ArrayList<X.11ut> r0 = r6.e
            java.lang.Object r1 = r0.get(r5)
            java.lang.String r0 = "get(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            X.11ut r1 = (X.C19695211ut) r1
            X.11uk r0 = r1.LIZIZ
            java.util.HashMap<com.bytedance.android.gamecp.common.track.GPCommonFilterName, X.0IQF<?>> r0 = r0.LIZ
            r4.add(r2, r0)
            X.11uk r0 = r1.LIZIZ
            X.11gS r0 = r0.LIZIZ
            boolean r0 = r0.LIZ
            if (r0 != 0) goto L7d
            int r5 = r5 + (-1)
            goto L37
        L59:
            kotlin.jvm.internal.Intrinsics.checkNotNull(r1)
            int r5 = r6.LJ(r1)
            goto L2f
        L61:
            java.lang.Class<com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService> r0 = com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService.class
            X.0PEI r0 = X.C646030PFm.LIZ(r0)
            com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService r0 = (com.bytedance.android.gamecp.base.core.service.IGameCpLiveOuterService) r0
            if (r0 == 0) goto L7b
            android.view.View r1 = r0.getTrackRootView(r8)
            if (r1 == 0) goto L7b
            com.bytedance.android.gamecp.common.track.TrackViewUtils r0 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZ
            r0.getClass()
            java.lang.String r1 = com.bytedance.android.gamecp.common.track.TrackViewUtils.LIZ(r1)
            goto L10
        L7b:
            r1 = 0
            goto L10
        L7d:
            java.util.HashMap<com.bytedance.android.gamecp.common.track.GPCommonFilterName, X.0IQF<?>> r0 = r6.b
            r4.add(r2, r0)
            java.util.Iterator r2 = r4.iterator()
            java.lang.String r0 = "iterator(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r2, r0)
        L8b:
            boolean r0 = r2.hasNext()
            if (r0 == 0) goto La0
            java.lang.Object r1 = r2.next()
            java.lang.String r0 = "next(...)"
            kotlin.jvm.internal.Intrinsics.checkNotNullExpressionValue(r1, r0)
            java.util.HashMap r1 = (java.util.HashMap) r1
            r3.putAll(r1)
            goto L8b
        La0:
            java.util.Set r0 = r3.entrySet()
            java.util.Iterator r1 = r0.iterator()
        La8:
            boolean r0 = r1.hasNext()
            if (r0 == 0) goto Lbe
            java.lang.Object r0 = r1.next()
            java.util.Map$Entry r0 = (java.util.Map.Entry) r0
            java.lang.Object r0 = r0.getValue()
            X.0IQF r0 = (X.C0IQF) r0
            r0.LIZ(r9)
            goto La8
        Lbe:
            com.bytedance.android.gamecp.host_api.service.IHostService r0 = com.bytedance.android.gamecp.host_api.HostProxy.getHostService()
            com.bytedance.android.gamecp.host_api.service.IHostLogService r0 = r0.getLogService()
            r0.LJJL()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.gamecp.common.track.PageCommonParamManager.LIZLLL(android.view.View, java.lang.String, java.util.HashMap):void");
    }
}
