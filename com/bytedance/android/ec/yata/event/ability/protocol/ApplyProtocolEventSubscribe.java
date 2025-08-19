package com.bytedance.android.ec.yata.event.ability.protocol;

import X.C0E62;
import X.C0E66;
import X.C0E67;
import X.C0E6A;
import X.C363340E6f;
import X.C363640E7j;
import X.C363660E7l;
import X.C363730E7s;
import com.bytedance.android.ec.yata.common.biz.IYaTaInstance;
import com.bytedance.android.ec.yata.common.error.YataErrorManager;
import com.bytedance.android.ec.yata.common.protocol.Strategy;
import com.bytedance.android.ec.yata.common.protocol.YataProtocol;
import com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction;
import com.bytedance.android.ec.yata.store.core.YataStoreData;
import com.bytedance.memoryx.StringBuilderCache;
import java.util.Map;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS838S0100000_7;
import kotlin.text.StringsKt__StringsKt;

/* loaded from: classes53.dex */
public final class ApplyProtocolEventSubscribe extends AbsASyncHandleFunction {
    public final IYaTaInstance LIZ;

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction, X.InterfaceC20318814Vr
    public final C363730E7s LIZ() {
        return new C363730E7s(true, CollectionsKt__CollectionsKt.emptyList());
    }

    public ApplyProtocolEventSubscribe(IYaTaInstance iYaTaInstance) {
        this.LIZ = iYaTaInstance;
    }

    @Override // com.bytedance.android.ec.yata.event.common.AbsASyncHandleFunction
    public final void LIZJ(C0E62 c0e62, Function1<? super C0E66, Unit> function1) {
        Object obj;
        boolean z;
        Map<String, Object> mapLJJII = c0e62.LJJII();
        if (mapLJJII != null) {
            obj = mapLJJII.get("key");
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
            C363660E7l c363660E7lLIZLLL = C363640E7j.LIZLLL();
            c363660E7lLIZLLL.LIZ("apply_protocol_miss_key");
            C363340E6f.LIZ(c363660E7lLIZLLL, c0e62);
            c363660E7lLIZLLL.LJIIIIZZ("key", str);
            c363660E7lLIZLLL.LJIIIZ = true;
            c363660E7lLIZLLL.LJIIJ = "apply_protocol_miss_key";
            yataErrorManagerLIZLLL.LIZIZ(c363660E7lLIZLLL);
            function1.invoke(C0E67.LIZIZ(false, false, "apply_protocol_miss_key", null, 59));
            return;
        }
        YataProtocol yataProtocolRemove = this.LIZ.LJIIJJI().LJFF.remove(str);
        if (yataProtocolRemove == null) {
            YataErrorManager yataErrorManagerLIZLLL2 = this.LIZ.LIZLLL();
            C363660E7l c363660E7l = new C363660E7l(2007, "EVENT_APPLY_PROTOCOL_ERROR");
            c363660E7l.LIZ("protocol_not_exist");
            C363340E6f.LIZ(c363660E7l, c0e62);
            c363660E7l.LJIIIIZZ("key", str);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("applyProtocol找不到之前存储的协议  key=");
            sb.append(str);
            String strRelease = StringBuilderCache.release(sb);
            c363660E7l.LJIIIZ = true;
            c363660E7l.LJIIJ = strRelease;
            yataErrorManagerLIZLLL2.LIZIZ(c363660E7l);
            function1.invoke(C0E67.LIZIZ(false, false, "protocol_not_exist", null, 59));
            return;
        }
        IYaTaInstance iYaTaInstance = this.LIZ;
        iYaTaInstance.LIZJ(new YataStoreData(iYaTaInstance, yataProtocolRemove, Strategy.Adjust.INSTANCE, YataStoreData.StoreType.OVERWRITE, c0e62.LJIJ(), c0e62.LJJIII(), null, new C0E6A(c0e62.LJII(), c0e62.LJFF(), "biz_apply_protocol", "applyProtocol"), new ALambdaS838S0100000_7((Function1) function1, 86), null, 512));
    }
}
