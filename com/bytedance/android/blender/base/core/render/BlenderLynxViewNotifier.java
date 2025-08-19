package com.bytedance.android.blender.base.core.render;

import X.C1EGI;
import X.C1EGO;
import X.C1EGP;
import X.C2282551EFu;
import X.C2282731EGm;
import X.InterfaceC2282811EGu;
import X.InterfaceC2282831EGw;
import X.InterfaceC2282851EGy;
import com.bytedance.android.anniex.ui.AnnieXLynxView;
import com.bytedance.android.blender.base.core.util.Logger;
import com.lynx.tasm.TemplateBundle;
import java.lang.ref.WeakReference;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.jvm.internal.ALambdaS880S0100000_49;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes46.dex */
public final class BlenderLynxViewNotifier implements InterfaceC2282851EGy {
    public final WeakReference<C1EGP> LIZ;
    public final Lazy LIZIZ;
    public final Lazy LIZJ;
    public final Lazy LIZLLL;
    public final Lazy LJ;
    public final Lazy LJFF;

    public BlenderLynxViewNotifier(WeakReference<C1EGP> blenderContext) {
        Intrinsics.checkNotNullParameter(blenderContext, "blenderContext");
        this.LIZ = blenderContext;
        this.LIZIZ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 20));
        this.LIZJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 21));
        this.LIZLLL = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 24));
        this.LJ = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 22));
        this.LJFF = LazyKt__LazyJVMKt.lazy(new ALambdaS880S0100000_49(this, 23));
    }

    @Override // X.InterfaceC2282851EGy
    public final void LIZ(C2282731EGm preloadItem) {
        AnnieXLynxView annieXLynxViewLJIJJ;
        String str;
        C1EGI c1egi;
        String str2;
        C1EGP c1egp;
        C2282551EFu c2282551EFuLIZIZ;
        BlenderLynxLoadPattern blenderLynxLoadPattern;
        C1EGP c1egp2;
        C2282551EFu c2282551EFuLIZIZ2;
        BlenderLynxLoadPattern blenderLynxLoadPattern2;
        C1EGP c1egp3;
        C2282551EFu c2282551EFuLIZIZ3;
        BlenderLynxLoadPattern blenderLynxLoadPattern3;
        Intrinsics.checkNotNullParameter(preloadItem, "preloadItem");
        InterfaceC2282831EGw interfaceC2282831EGw = (InterfaceC2282831EGw) this.LJFF.getValue();
        String str3 = null;
        if (interfaceC2282831EGw != null) {
            annieXLynxViewLJIJJ = interfaceC2282831EGw.LJIJJ();
        } else {
            annieXLynxViewLJIJJ = null;
        }
        WeakReference<C1EGP> weakReference = this.LIZ;
        if (weakReference != null && (c1egp3 = weakReference.get()) != null && (c2282551EFuLIZIZ3 = c1egp3.LIZIZ()) != null && (blenderLynxLoadPattern3 = c2282551EFuLIZIZ3.LJ) != null) {
            str = blenderLynxLoadPattern3.LIZIZ;
        } else {
            str = null;
        }
        LoadPattern loadPattern = LoadPattern.LOAD_AFTER_TEMPLATE_BUNDLE;
        if (!Intrinsics.areEqual(str, loadPattern.getValue())) {
            WeakReference<C1EGP> weakReference2 = this.LIZ;
            if (weakReference2 != null && (c1egp2 = weakReference2.get()) != null && (c2282551EFuLIZIZ2 = c1egp2.LIZIZ()) != null && (blenderLynxLoadPattern2 = c2282551EFuLIZIZ2.LJ) != null) {
                str3 = blenderLynxLoadPattern2.LIZIZ;
            }
            if (!Intrinsics.areEqual(str3, LoadPattern.LOAD_AFTER_TEMPLATE_BUNDLE_AND_BOTH_API_COMPLETE.getValue())) {
                C1EGI c1egi2 = (C1EGI) this.LIZLLL.getValue();
                if ((c1egi2 != null && c1egi2.LJJI()) || ((c1egi = (C1EGI) this.LIZLLL.getValue()) != null && c1egi.LJJIZ())) {
                    TemplateBundle templateBundle = preloadItem.LIZJ;
                    if (annieXLynxViewLJIJJ != null) {
                        C1EGO c1ego = (C1EGO) this.LJ.getValue();
                        if (c1ego != null) {
                            WeakReference<C1EGP> weakReference3 = this.LIZ;
                            if (weakReference3 == null || (c1egp = weakReference3.get()) == null || (c2282551EFuLIZIZ = c1egp.LIZIZ()) == null || (blenderLynxLoadPattern = c2282551EFuLIZIZ.LJ) == null || (str2 = blenderLynxLoadPattern.LIZIZ) == null) {
                                str2 = "null";
                            }
                            c1ego.LJIJI("batch_update_global_props", str2);
                        }
                        InterfaceC2282811EGu interfaceC2282811EGu = (InterfaceC2282811EGu) this.LIZJ.getValue();
                        if (interfaceC2282811EGu != null) {
                            interfaceC2282811EGu.LJJJLIIL(annieXLynxViewLJIJJ, templateBundle);
                            return;
                        }
                        return;
                    }
                    return;
                }
                return;
            }
        }
        TemplateBundle templateBundle2 = preloadItem.LIZJ;
        if (annieXLynxViewLJIJJ == null) {
            Logger.LJ("[framework] [template bundle] return by no preload lynx view", "ReturnByNoPreloadLynx");
            return;
        }
        Logger.LJ("[framework] [template bundle] decode success start load", "DecodeSuccessStartLoad");
        C1EGO c1ego2 = (C1EGO) this.LJ.getValue();
        if (c1ego2 != null) {
            c1ego2.LJIJI("batch_update_global_props", loadPattern.getValue());
        }
        InterfaceC2282811EGu interfaceC2282811EGu2 = (InterfaceC2282811EGu) this.LIZJ.getValue();
        if (interfaceC2282811EGu2 != null) {
            interfaceC2282811EGu2.LJJJLIIL(annieXLynxViewLJIJJ, templateBundle2);
        }
    }
}
