package com.bytedance.android.ec.yata.view.render.screenmanager.popup.event;

import X.C0E62;
import X.C0E66;
import X.C1A9A;
import X.C363730E7s;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.popup.IPopupConfig;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.ec.yata.view.render.screenmanager.popup.PopupScreenManager;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class PopPopupEventSubscribe extends AbsASyncHandleFunction {
    public final YaTaInstance LIZ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public PopPopupEventSubscribe(YaTaInstance yaTaInstance) {
        this.LIZ = yaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        Object obj;
        C1A9A c1a9a;
        IPopupConfig config;
        Object next;
        IPopupConfig config2;
        Map<String, Object> mapLJJII = c0e62.LJJII();
        String strLIZJ = null;
        if (mapLJJII != null) {
            obj = mapLJJII.get("popup_code");
        } else {
            obj = null;
        }
        if (!(obj instanceof String)) {
            obj = null;
        }
        String str = (String) obj;
        if (str != null && !StringsKt__StringsKt.isBlank(str)) {
            PopupScreenManager popupScreenManager = this.LIZ.LJIJJ;
            if (popupScreenManager != null) {
                Iterator it = ((ArrayList) popupScreenManager.LIZIZ).iterator();
                while (true) {
                    if (it.hasNext()) {
                        next = it.next();
                        if (Intrinsics.areEqual(((C1A9A) next).getConfig().LIZLLL(), str)) {
                            break;
                        }
                    } else {
                        next = null;
                        break;
                    }
                }
                C1A9A c1a9a2 = (C1A9A) next;
                if (c1a9a2 != null && (config2 = c1a9a2.getConfig()) != null) {
                    strLIZJ = config2.LIZJ();
                }
            }
        } else {
            PopupScreenManager popupScreenManager2 = this.LIZ.LJIJJ;
            if (popupScreenManager2 != null && (c1a9a = (C1A9A) CollectionsKt___CollectionsKt.lastOrNull((List) popupScreenManager2.LIZIZ)) != null && (config = c1a9a.getConfig()) != null) {
                strLIZJ = config.LIZJ();
            }
        }
        PopupModifyHandler.LIZ(this.LIZ, strLIZJ, str, c0e62, "popPopup原子事件", new ALambdaS838S0100000_7((Function1) function1, 114), new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 47));
    }
}
