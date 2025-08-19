package com.bytedance.android.blender.base.core.render;

import X.AbstractC618110O6c;
import X.C2282721EGl;
import X.InterfaceC1899420zQ1;
import android.content.Context;
import android.view.View;
import com.bytedance.android.ecom.arch.slice.render.SlcElement;
import com.bytedance.android.ecom.arch.slice.render.context.SlcTemplateContext;
import java.util.Map;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.ALambdaS845S0100000_14;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes7.dex */
public final class BlenderLynxViewVM extends AbstractC618110O6c<C2282721EGl> {
    @Override // X.AbstractC618110O6c
    public final void LJIJ() {
        LJIJJLI(new ALambdaS845S0100000_14(this, 0));
    }

    @Override // X.AbstractC618110O6c
    public final void LJIJI() {
        LJIJJLI(new ALambdaS845S0100000_14(this, 1));
    }

    @Override // X.AbstractC618110O6c
    public final void LJIJJ() {
        LJIJJLI(new ALambdaS845S0100000_14(this, 2));
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BlenderLynxViewVM(SlcTemplateContext slcTemplateContext) {
        super(slcTemplateContext, BlenderBlockType.LYNX_VIEW);
        Intrinsics.checkNotNullParameter(slcTemplateContext, "slcTemplateContext");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LJIJJLI(Function0<Unit> function0) {
        C2282721EGl c2282721EGl = (C2282721EGl) getContentView();
        if (c2282721EGl != null && c2282721EGl.d != null) {
            function0.invoke();
        }
    }

    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcContentViewManager
    public final View onCreateContentView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        return new C2282721EGl(context, LJIIZILJ());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC618110O6c
    public final void LJIILLIIL(Map<String, ? extends Object> dataCtx) {
        C2282721EGl c2282721EGl;
        Intrinsics.checkNotNullParameter(dataCtx, "dataCtx");
        Set<String> setKeySet = dataCtx.keySet();
        if (setKeySet != null && setKeySet.contains("globalInfo") && (c2282721EGl = (C2282721EGl) getContentView()) != null) {
            c2282721EGl.LIZJ();
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.bytedance.android.ecom.arch.slice.render.elements.BaseSlcViewManager
    public final void onAfterInitView(SlcElement slcElement) {
        Object obj;
        if (slcElement == null) {
            return;
        }
        C2282721EGl c2282721EGl = (C2282721EGl) getContentView();
        if (c2282721EGl != null) {
            c2282721EGl.LIZIZ(slcElement);
        }
        Map<String, Object> attr = slcElement.getAttr();
        if (attr != null) {
            obj = attr.get("slice_key");
        } else {
            obj = null;
        }
        Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type kotlin.String");
        String str = (String) obj;
        InterfaceC1899420zQ1 interfaceC1899420zQ1 = (InterfaceC1899420zQ1) LJIIZILJ().getService(InterfaceC1899420zQ1.class);
        if (interfaceC1899420zQ1 != null) {
            interfaceC1899420zQ1.LJJL(str, getView());
        }
    }
}
