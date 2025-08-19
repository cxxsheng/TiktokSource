package X;

import android.content.Context;
import android.graphics.Outline;
import android.view.View;
import android.view.ViewOutlineProvider;
import com.bytedance.android.anniex.utils.UnitExtKt;
import com.bytedance.dux.window.DuxWindowAdaptManager;
import com.bytedance.dux.window.bean.BreakPointClass;
import com.bytedance.dux.window.bean.BreakPointConfig;
import com.ss.android.ugc.aweme.lvideo.theater.newui.factory.block.banner.LVTBannerViewHolderV2;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1BL4, reason: invalid class name */
/* loaded from: classes42.dex */
public final class C1BL4 implements InterfaceC2203841B7b {
    public final /* synthetic */ LVTBannerViewHolderV2 LIZ;

    @Override // X.InterfaceC2203841B7b
    public final void LIZJ() {
    }

    @Override // X.InterfaceC2203841B7b
    public final int LIZLLL() {
        return (int) (LJ() * 0.5625f);
    }

    @Override // X.InterfaceC2203841B7b
    public final int LIZ() {
        Context context = this.LIZ.e.getContext();
        if (context == null) {
            return UnitExtKt.LIZIZ(16);
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(context);
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII)) {
            return C09LG.LJ.LIZJ;
        }
        return UnitExtKt.LIZIZ(16);
    }

    @Override // X.InterfaceC2203841B7b
    public final int getPadding() {
        Context context = this.LIZ.e.getContext();
        if (context == null) {
            return UnitExtKt.LIZIZ(16);
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(context);
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII)) {
            return (DuxWindowAdaptManager.LJI(null).LIZJ - LJ()) >> 1;
        }
        return UnitExtKt.LIZIZ(16);
    }

    @Override // X.InterfaceC2203841B7b
    public final int LJ() {
        Context context = this.LIZ.e.getContext();
        if (context == null) {
            DuxWindowAdaptManager.INSTANCE.getClass();
            return DuxWindowAdaptManager.LJI(null).LIZJ - (UnitExtKt.LIZIZ(16) * 2);
        }
        DuxWindowAdaptManager duxWindowAdaptManager = DuxWindowAdaptManager.INSTANCE;
        BreakPointConfig breakPointConfig = new BreakPointConfig(context);
        duxWindowAdaptManager.getClass();
        BreakPointClass breakPointClassLJIILIIL = DuxWindowAdaptManager.LJIILIIL(breakPointConfig);
        if (!Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LIZLLL) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJ) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJFF) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJI) && !Intrinsics.areEqual(breakPointClassLJIILIIL, BreakPointClass.LJII)) {
            int i = DuxWindowAdaptManager.LJI(null).LIZJ;
            C09LG c09lg = C09LG.LJ;
            int i2 = c09lg.LIZIZ;
            int i3 = c09lg.LIZJ;
            return (int) ((10 * (((i - (i2 * 2)) - ((r1 - 1) * i3)) / c09lg.LIZ)) + (i3 * 9));
        }
        return DuxWindowAdaptManager.LJI(null).LIZJ - (UnitExtKt.LIZIZ(16) * 2);
    }

    public C1BL4(LVTBannerViewHolderV2 lVTBannerViewHolderV2) {
        this.LIZ = lVTBannerViewHolderV2;
    }

    @Override // X.InterfaceC2203841B7b
    public final void LIZIZ(View view) {
        Intrinsics.checkNotNullParameter(view, "view");
        view.setOutlineProvider(new ViewOutlineProvider() { // from class: X.0WpL
            @Override // android.view.ViewOutlineProvider
            public final void getOutline(View view2, Outline outline) {
                if (view2 != null && outline != null) {
                    outline.setRoundRect(0, 0, view2.getWidth(), view2.getHeight(), UnitExtKt.LIZIZ(8));
                }
            }
        });
        view.setClipToOutline(true);
    }
}
