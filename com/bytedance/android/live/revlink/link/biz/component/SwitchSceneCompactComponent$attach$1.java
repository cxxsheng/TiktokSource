package com.bytedance.android.live.revlink.link.biz.component;

import X.C20523015Cf;
import X.C20912916lo;
import X.C21223317um;
import X.InterfaceC20888816hv;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes38.dex */
public /* synthetic */ class SwitchSceneCompactComponent$attach$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public SwitchSceneCompactComponent$attach$1(Object obj) {
        super(1, obj, SwitchSceneCompactComponent.class, "onBizEnd", "onBizEnd(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        SwitchSceneCompactComponent switchSceneCompactComponent = (SwitchSceneCompactComponent) this.receiver;
        InterfaceC20888816hv interfaceC20888816hv = switchSceneCompactComponent.r;
        if (interfaceC20888816hv != null) {
            if (i == 1) {
                boolean z = interfaceC20888816hv instanceof C20912916lo;
            } else if (i == 7) {
            }
            String strLIZ = C20523015Cf.LIZ(switchSceneCompactComponent);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onBizEnd scene=");
            sb.append(i);
            sb.append(", compactComponent=");
            sb.append(interfaceC20888816hv);
            C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
            InterfaceC20888816hv interfaceC20888816hv2 = switchSceneCompactComponent.r;
            if (interfaceC20888816hv2 != null) {
                interfaceC20888816hv2.detach();
            }
            switchSceneCompactComponent.r = null;
        }
    }
}
