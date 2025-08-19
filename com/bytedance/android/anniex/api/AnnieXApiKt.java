package com.bytedance.android.anniex.api;

import X.C0AR9;
import android.content.Context;
import com.bytedance.android.anniex.assemble.AnnieX;
import com.bytedance.android.anniex.base.service.AnnieXLynxOptimizeService;
import com.bytedance.android.anniex.model.AnnieXLynxModel;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.monitorV2.lynx.LynxViewMonitor;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewDataManager;
import com.bytedance.android.monitorV2.lynx.impl.LynxViewNavigationDataManager;
import com.lynx.tasm.LynxView;
import java.util.HashMap;
import java.util.List;
import kotlin.Lazy;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;

/* loaded from: classes47.dex */
public final class AnnieXApiKt {
    public static final void reportNavigationStart(AnnieX annieX, LynxView lynxView) {
        Intrinsics.checkNotNullParameter(annieX, "<this>");
        Intrinsics.checkNotNullParameter(lynxView, "lynxView");
        LynxViewMonitor.Companion.getINSTANCE().getClass();
        LynxViewDataManager lynxViewDataManagerLIZ = LynxViewDataManager.j.LIZ(lynxView, null);
        if (!lynxViewDataManagerLIZ.LIZIZ().LIZLLL) {
            lynxViewDataManagerLIZ.LIZIZ().LIZLLL = true;
            return;
        }
        lynxViewDataManagerLIZ.LIZIZ().containerReuse = Boolean.TRUE;
        lynxViewDataManagerLIZ.LIZIZ().navigationId = C0AR9.LIZ();
        LynxViewNavigationDataManager lynxViewNavigationDataManager = lynxViewDataManagerLIZ.d;
        if (lynxViewNavigationDataManager == null) {
            return;
        }
        lynxViewNavigationDataManager.LJI(lynxViewDataManagerLIZ.LIZIZ().url);
    }

    public static final AnnieXLynxView createLynxView(AnnieX annieX, Context context, AnnieXLynxModel lynxModel) {
        Intrinsics.checkNotNullParameter(annieX, "<this>");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(lynxModel, "lynxModel");
        return AnnieXApi.INSTANCE.createLynxView(context, lynxModel);
    }

    public static final AnnieXLynxView LIZ(AnnieX annieX, String bid, String key) {
        AnnieXLynxView annieXLynxView;
        List list;
        boolean z;
        Intrinsics.checkNotNullParameter(annieX, "<this>");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(key, "key");
        Lazy lazy = AnnieXLynxOptimizeService.LIZ;
        new Ref.ObjectRef();
        synchronized (AnnieXLynxOptimizeService.LIZIZ()) {
            HashMap map = (HashMap) AnnieXLynxOptimizeService.LIZIZ().get(bid);
            annieXLynxView = null;
            if (map != null && (list = (List) map.get(key)) != null) {
                if (!list.isEmpty()) {
                    z = true;
                } else {
                    z = false;
                }
                if (Boolean.valueOf(z).booleanValue()) {
                    annieXLynxView = (AnnieXLynxView) list.remove(0);
                }
            }
        }
        return annieXLynxView;
    }

    public static final void LIZIZ(AnnieX annieX, String bid, String key, AnnieXLynxView value) {
        Intrinsics.checkNotNullParameter(annieX, "<this>");
        Intrinsics.checkNotNullParameter(bid, "bid");
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        Lazy lazy = AnnieXLynxOptimizeService.LIZ;
        value.r |= 1;
        synchronized (AnnieXLynxOptimizeService.LIZIZ()) {
            if (AnnieXLynxOptimizeService.LIZIZ().containsKey(bid)) {
                HashMap map = (HashMap) AnnieXLynxOptimizeService.LIZIZ().get(bid);
                if (map != null) {
                    if (map.containsKey(key)) {
                        List list = (List) map.get(key);
                        if (list != null) {
                            list.add(value);
                        }
                    } else {
                        map.put(key, CollectionsKt__CollectionsKt.mutableListOf(value));
                    }
                }
            } else {
                AnnieXLynxOptimizeService.LIZIZ().put(bid, MapsKt__MapsKt.hashMapOf(TuplesKt.to(key, CollectionsKt__CollectionsKt.mutableListOf(value))));
            }
        }
    }
}
