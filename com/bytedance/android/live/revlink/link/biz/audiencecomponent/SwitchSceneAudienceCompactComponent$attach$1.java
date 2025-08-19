package com.bytedance.android.live.revlink.link.biz.audiencecomponent;

import X.C20523015Cf;
import X.C20890016i7;
import X.C21223317um;
import X.InterfaceC20883516h4;
import com.bytedance.memoryx.StringBuilderCache;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;

/* loaded from: classes38.dex */
public /* synthetic */ class SwitchSceneAudienceCompactComponent$attach$1 extends FunctionReferenceImpl implements Function1<Integer, Unit> {
    public SwitchSceneAudienceCompactComponent$attach$1(Object obj) {
        super(1, obj, SwitchSceneAudienceCompactComponent.class, "onBizEnd", "onBizEnd(I)V", 0);
    }

    @Override // kotlin.jvm.functions.Function1
    public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
        invoke(num.intValue());
        return Unit.INSTANCE;
    }

    public final void invoke(int i) {
        SwitchSceneAudienceCompactComponent switchSceneAudienceCompactComponent = (SwitchSceneAudienceCompactComponent) this.receiver;
        switchSceneAudienceCompactComponent.getClass();
        String strLIZ = C20523015Cf.LIZ(switchSceneAudienceCompactComponent);
        StringBuilder sb = StringBuilderCache.get();
        sb.append("on Biz end, end scene: ");
        sb.append(i);
        sb.append(", compact component ");
        sb.append(switchSceneAudienceCompactComponent.j);
        C21223317um.LIZJ(4, strLIZ, StringBuilderCache.release(sb), null);
        InterfaceC20883516h4 interfaceC20883516h4 = switchSceneAudienceCompactComponent.j;
        if (interfaceC20883516h4 != null) {
            if (i == 1) {
                boolean z = interfaceC20883516h4 instanceof C20890016i7;
            } else if (i == 7) {
            }
            interfaceC20883516h4.detach();
            switchSceneAudienceCompactComponent.j = null;
        }
    }
}
