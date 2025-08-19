package com.bytedance.android.ec.hybrid.element;

import X.C284190AyE;
import X.C284210AyG;
import X.InterfaceC284200AyF;
import android.content.Context;
import android.view.View;
import com.lynx.tasm.behavior.LynxProp;
import com.lynx.tasm.behavior.ui.text.AndroidText;
import com.lynx.tasm.behavior.ui.text.UIText;
import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes52.dex */
public final class MonitorDrawTextElement extends UIText {
    public static final C284210AyG Companion = new Object() { // from class: X.0AyG
    };
    public final InterfaceC284200AyF listener;
    public C284190AyE textView;

    @Override // com.lynx.tasm.behavior.ui.text.UIText, com.lynx.tasm.behavior.ui.LynxBaseUI
    public void updateExtraData(Object obj) {
        super.updateExtraData(obj);
    }

    @Override // com.lynx.tasm.behavior.ui.text.UIText, com.lynx.tasm.behavior.ui.LynxUI
    public /* bridge */ /* synthetic */ View createView(Context context) {
        return createView(context);
    }

    @Override // com.lynx.tasm.behavior.ui.text.UIText, com.lynx.tasm.behavior.ui.LynxUI
    public AndroidText createView(Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        C284190AyE c284190AyE = new C284190AyE(context);
        this.textView = c284190AyE;
        return c284190AyE;
    }

    @LynxProp(name = "monitor-draw")
    public final void monitorDrawEnd(String monitor) {
        InterfaceC284200AyF interfaceC284200AyF;
        C284190AyE c284190AyE;
        Intrinsics.checkNotNullParameter(monitor, "monitor");
        if (Intrinsics.areEqual(monitor, "true") && (interfaceC284200AyF = this.listener) != null && (c284190AyE = this.textView) != null) {
            ((ArrayList) c284190AyE.a).add(interfaceC284200AyF);
        }
    }
}
