package com.bytedance.android.gamecp.business.gamedetail.component.titlebar;

import X.C19625611jf;
import X.C19634211l3;
import X.InterfaceC673990QPa;
import com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent;
import com.bytedance.ies.sve_core.PureWidget;
import kotlin.jvm.internal.ALambdaS645S0200000_39;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes35.dex */
public abstract class TitleRightBtnComponent<P extends InterfaceC673990QPa> extends GameDetailComponent<P> {
    public float LJIIJ;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TitleRightBtnComponent(String componentClass) {
        super(componentClass);
        Intrinsics.checkNotNullParameter(componentClass, "componentClass");
        this.LJIIJ = -1.0f;
    }

    @Override // com.bytedance.android.gamecp.base.gamedetail.GameDetailComponent
    public final void LJFF(PureWidget<P> pureWidget, JSONObject jSONObject) {
        if (pureWidget != null) {
            pureWidget.Jg(C19625611jf.LIZ(), C19634211l3.LIZIZ, null, new ALambdaS645S0200000_39(this, pureWidget, 0));
        }
    }
}
