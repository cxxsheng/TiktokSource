package com.bytedance.android.live.broadcast.toolbar.item;

import X.C1441520nVT;
import X.C1444010nZU;
import X.C944660aa5;
import com.bytedance.android.live.broadcast.api.IBroadcastService;
import com.bytedance.android.live.broadcast.api.model.RoomCreateInfo;
import com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem;
import com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem;
import com.bytedance.android.live.broadcast.toolbar.PreviewToolbarDataContext;
import com.bytedance.android.live.core.monitor.NewBroadcastMonitor;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdkapi.depend.model.broadcast.CommonDot;
import com.bytedance.android.livesdkapi.depend.model.broadcast.ItemDotInfo;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.ALambdaS861S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes25.dex */
public final class PreviewCurrentOperationToolbarItem extends PreviewSimpleToolbarItem {
    public PreviewToolbarDataContext L;
    public PreviewSimpleToolbarItem M;

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.BasePreviewToolbarItem
    public final String LJI() {
        RoomCreateInfo.ConfigItem configItem;
        PreviewSimpleToolbarItem previewSimpleToolbarItem = this.M;
        if (previewSimpleToolbarItem != null && (configItem = previewSimpleToolbarItem.h) != null) {
            return configItem.c;
        }
        return null;
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJ() throws JSONException {
        if (Intrinsics.areEqual(LJIL().get("operation_name"), "current_operation")) {
            return;
        }
        super.LJJ();
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIJJLI() {
        String lowerCase;
        Map<String, String> mapEmptyMap;
        RoomCreateInfo.ConfigItem configItem;
        String str;
        PreviewSimpleToolbarItem previewSimpleToolbarItem = this.M;
        if (previewSimpleToolbarItem != null && (configItem = previewSimpleToolbarItem.h) != null && (str = configItem.a) != null) {
            lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            lowerCase = "";
        }
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(TuplesKt.to("operation_name", lowerCase));
        PreviewSimpleToolbarItem previewSimpleToolbarItem2 = this.M;
        if (previewSimpleToolbarItem2 == null || (mapEmptyMap = previewSimpleToolbarItem2.LJIJJLI()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapHashMapOf.putAll(mapEmptyMap);
        return mapHashMapOf;
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJIFFI() {
        RoomCreateInfo.ConfigItem configItem;
        ItemDotInfo itemDotInfo;
        CommonDot dot;
        String string;
        super.LJJIFFI();
        PreviewSimpleToolbarItem previewSimpleToolbarItem = this.M;
        if (previewSimpleToolbarItem != null) {
            previewSimpleToolbarItem.LJJIFFI();
        }
        PreviewSimpleToolbarItem previewSimpleToolbarItem2 = this.M;
        if (previewSimpleToolbarItem2 != null && (configItem = previewSimpleToolbarItem2.h) != null && (itemDotInfo = configItem.u) != null && (dot = itemDotInfo.getDot()) != null && (string = Long.valueOf(dot.getId()).toString()) != null) {
            ((IBroadcastService) ServiceManager.LJIIJ(IBroadcastService.class)).getBroadcastDotManager().LJ(string);
        }
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final Map<String, String> LJIL() {
        String lowerCase;
        Map<String, String> mapEmptyMap;
        RoomCreateInfo.ConfigItem configItem;
        String str;
        PreviewSimpleToolbarItem previewSimpleToolbarItem = this.M;
        if (previewSimpleToolbarItem != null && (configItem = previewSimpleToolbarItem.h) != null && (str = configItem.a) != null) {
            lowerCase = str.toLowerCase();
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
        } else {
            String str2 = this.h.a;
            if (str2 != null) {
                lowerCase = str2.toLowerCase();
                Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            } else {
                lowerCase = null;
            }
        }
        Pair[] pairArr = new Pair[1];
        if (lowerCase == null) {
            lowerCase = "";
        }
        pairArr[0] = TuplesKt.to("operation_name", lowerCase);
        HashMap mapHashMapOf = MapsKt__MapsKt.hashMapOf(pairArr);
        PreviewSimpleToolbarItem previewSimpleToolbarItem2 = this.M;
        if (previewSimpleToolbarItem2 == null || (mapEmptyMap = previewSimpleToolbarItem2.LJIL()) == null) {
            mapEmptyMap = MapsKt__MapsKt.emptyMap();
        }
        mapHashMapOf.putAll(mapEmptyMap);
        return mapHashMapOf;
    }

    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    public final void LJJI() throws JSONException {
        PreviewSimpleToolbarItem previewSimpleToolbarItem;
        RoomCreateInfo.ConfigItem configItem;
        String str;
        PreviewToolbarDataContext previewToolbarDataContext;
        RoomCreateInfo.TabConfig tabConfig;
        List<RoomCreateInfo.ConfigItem> list;
        List<RoomCreateInfo.GroupConfig> list2;
        if (!Intrinsics.areEqual(LJIL().get("operation_name"), "current_operation") && (previewSimpleToolbarItem = this.M) != null && (configItem = previewSimpleToolbarItem.h) != null && (str = configItem.a) != null && (previewToolbarDataContext = this.L) != null && (tabConfig = previewToolbarDataContext.r.get(previewToolbarDataContext.LIZLLL())) != null && (list = tabConfig.a) != null) {
            for (RoomCreateInfo.ConfigItem configItem2 : list) {
                if (Intrinsics.areEqual(configItem2.a, "MORE_OPERATION")) {
                    if (configItem2 != null && (list2 = configItem2.n) != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            List<RoomCreateInfo.ConfigItem> list3 = ((RoomCreateInfo.GroupConfig) it.next()).b;
                            if (list3 != null) {
                                Iterator<T> it2 = list3.iterator();
                                while (it2.hasNext()) {
                                    if (Intrinsics.areEqual(((RoomCreateInfo.ConfigItem) it2.next()).a, str)) {
                                        super.LJJI();
                                        return;
                                    }
                                }
                            }
                        }
                        return;
                    }
                    return;
                }
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PreviewCurrentOperationToolbarItem(RoomCreateInfo.ConfigItem config) {
        super(config);
        Intrinsics.checkNotNullParameter(config, "config");
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x0023  */
    /* JADX WARN: Removed duplicated region for block: B:14:0x0029  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x002d A[PHI: r2 r3
      0x002d: PHI (r2v0 java.lang.String) = (r2v2 java.lang.String), (r2v3 java.lang.String) binds: [B:7:0x0012, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]
      0x002d: PHI (r3v1 boolean) = (r3v3 boolean), (r3v4 boolean) binds: [B:7:0x0012, B:5:0x000e] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:18:? A[RETURN, SYNTHETIC] */
    @Override // com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJJIIJ(androidx.recyclerview.widget.RecyclerView.ViewHolder r6) {
        /*
            r5 = this;
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r6, r0)
            com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem r0 = r5.M
            r4 = 0
            if (r0 == 0) goto L30
            boolean r3 = r0.B
            java.lang.String r2 = r0.C
            if (r2 != 0) goto L2d
        L10:
            java.lang.String r2 = ""
            if (r0 != 0) goto L2d
            r0 = 0
        L16:
            r5.B = r3
            r5.C = r2
            r5.D = r0
            super.LJJIIJ(r6)
            com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem r0 = r5.M
            if (r0 == 0) goto L25
            r0.B = r4
        L25:
            com.bytedance.android.live.broadcast.preview.toolbar.PreviewSimpleToolbarItem r0 = r5.M
            if (r0 == 0) goto L2c
            r0.LJJIII(r6)
        L2c:
            return
        L2d:
            long r0 = r0.D
            goto L16
        L30:
            r3 = 0
            goto L10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcast.toolbar.item.PreviewCurrentOperationToolbarItem.LJJIIJ(androidx.recyclerview.widget.RecyclerView$ViewHolder):void");
    }

    public final void LJJIIJZLJL(PreviewSimpleToolbarItem previewSimpleToolbarItem) {
        if (previewSimpleToolbarItem == null) {
            return;
        }
        C1444010nZU c1444010nZU = previewSimpleToolbarItem.n;
        BasePreviewToolbarItem.LJ(this, previewSimpleToolbarItem.x);
        LJIIL(c1444010nZU.LIZ, c1444010nZU.LIZIZ, c1444010nZU.LIZJ, true);
        this.p = previewSimpleToolbarItem.p;
        LJIJ(true);
        this.u = previewSimpleToolbarItem.u;
        LJIJ(true);
        boolean z = previewSimpleToolbarItem.B;
        String str = previewSimpleToolbarItem.C;
        if (str == null) {
            str = "";
        }
        LJIILJJIL(previewSimpleToolbarItem.D, str, z, false);
        LJIILL(previewSimpleToolbarItem.LJII(), false);
        if (C1441520nVT.LJIIIZ(false, false)) {
            LJIJ(false);
        }
    }

    public final void LJJIIZ(PreviewSimpleToolbarItem item) {
        String str;
        String lowerCase;
        RoomCreateInfo.ConfigItem configItem;
        String str2;
        RoomCreateInfo.ConfigItem configItem2;
        Intrinsics.checkNotNullParameter(item, "item");
        String str3 = item.h.a;
        if (str3 != null && str3.length() != 0) {
            String str4 = item.h.a;
            PreviewSimpleToolbarItem previewSimpleToolbarItem = this.M;
            if (previewSimpleToolbarItem != null && (configItem2 = previewSimpleToolbarItem.h) != null) {
                str = configItem2.a;
            } else {
                str = null;
            }
            if (!Intrinsics.areEqual(str4, str)) {
                PreviewSimpleToolbarItem previewSimpleToolbarItem2 = this.M;
                if (previewSimpleToolbarItem2 != null) {
                    previewSimpleToolbarItem2.f5625m = false;
                }
                this.M = item;
                item.k = 3;
                item.f5625m = true;
                item.f5624J = new ALambdaS861S0100000_30(this, 230);
                LJJIIJZLJL(this.M);
                LJJI();
                C944660aa5 c944660aa5LIZJ = NewBroadcastMonitor.LIZJ(NewBroadcastMonitor.SERVICE.SERVICE_ANCHOR_GUIDE_TOOLBAR_EXCLUDE_ITEM, null, this.d, null);
                c944660aa5LIZJ.LJIILIIL(0);
                PreviewSimpleToolbarItem previewSimpleToolbarItem3 = this.M;
                if (previewSimpleToolbarItem3 != null && (configItem = previewSimpleToolbarItem3.h) != null && (str2 = configItem.a) != null) {
                    lowerCase = str2.toLowerCase();
                    Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
                } else {
                    lowerCase = "";
                }
                c944660aa5LIZJ.LIZJ(lowerCase);
                c944660aa5LIZJ.LIZ().LIZ();
            }
        }
    }
}
