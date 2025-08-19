package com.bytedance.android.ec.yata.view.render.screenmanager.popup.event;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C0E6Y;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import X.C363730E7s;
import X.InterfaceC363490E6u;
import com.bytedance.android.ec.common.impl.sku.repository.dto.SkuCheckPayNotificationResponse;
import com.bytedance.android.ec.yata.YaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.ec.yata.store.core.RenderTreeStruct;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class PushPopupEventSubscribe extends AbsASyncHandleFunction {
    public final YaTaInstance LIZ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public PushPopupEventSubscribe(YaTaInstance yaTaInstance) {
        this.LIZ = yaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        Object obj;
        boolean z;
        Object next;
        InterfaceC363490E6u interfaceC363490E6u;
        C0E6Y c0e6yLIZ;
        String strLJIJJ;
        Object obj2;
        Map<String, Object> mapLJIILLIIL;
        Map<String, Object> mapLJJII = c0e62.LJJII();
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
            z = false;
        } else {
            z = true;
        }
        if (z) {
            YataErrorManager yataErrorManagerLIZLLL = this.LIZ.LIZLLL();
            C363660E7l c363660E7lLJFF = C363640E7j.LJFF();
            c363660E7lLJFF.LIZ("pushPopup_popup_code_empty");
            C363340E6f.LIZ(c363660E7lLJFF, c0e62);
            c363660E7lLJFF.LJIIIZ = true;
            c363660E7lLJFF.LJIIJ = "pushPopup 没有配置popup_code";
            c363660E7lLJFF.LIZJ();
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLJFF);
            function1.invoke(C0E67.LIZIZ(false, false, "pushPopup_popup_code_empty", null, 59));
            return;
        }
        List<RenderTreeStruct> list = this.LIZ.LJIJJ().LIZJ;
        if (list != null) {
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C0E6Y c0e6yLIZ2 = ((RenderTreeStruct) next).LIZIZ.LIZ();
                    if (c0e6yLIZ2 != null && (mapLJIILLIIL = c0e6yLIZ2.LJIILLIIL()) != null) {
                        obj2 = mapLJIILLIIL.get("popup_code");
                    } else {
                        obj2 = null;
                    }
                    if (Intrinsics.areEqual(obj2, str)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            RenderTreeStruct renderTreeStruct = (RenderTreeStruct) next;
            if (renderTreeStruct != null && (interfaceC363490E6u = renderTreeStruct.LIZIZ) != null && (c0e6yLIZ = interfaceC363490E6u.LIZ()) != null && (strLJIJJ = c0e6yLIZ.LJIJJ()) != null && !StringsKt__StringsKt.isBlank(strLJIJJ)) {
                PopupModifyHandler.LIZIZ(this.LIZ, strLJIJJ, "open", c0e62, new ALambdaS838S0100000_7((Function1) function1, 116), new ALambdaS891S0100000_7(function1, (Function1<? super SkuCheckPayNotificationResponse, Unit>) 48));
                return;
            }
        }
        YataErrorManager yataErrorManagerLIZLLL2 = this.LIZ.LIZLLL();
        C363660E7l c363660E7lLJFF2 = C363640E7j.LJFF();
        c363660E7lLJFF2.LIZ("openPopup_can_not_find_popupTreeRootKey");
        C363340E6f.LIZ(c363660E7lLJFF2, c0e62);
        c363660E7lLJFF2.LJIIIIZZ("popupCode", str);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("pushPopup 对应的popup:");
        sb.append(str);
        sb.append("不存在");
        String strRelease = StringBuilderCache.release(sb);
        c363660E7lLJFF2.LJIIIZ = true;
        c363660E7lLJFF2.LJIIJ = strRelease;
        c363660E7lLJFF2.LIZJ();
        yataErrorManagerLIZLLL2.LIZIZ(c363660E7lLJFF2);
        function1.invoke(C0E67.LIZIZ(false, false, "openPopup_popupTreeRootKey_is_empty", null, 59));
    }
}
