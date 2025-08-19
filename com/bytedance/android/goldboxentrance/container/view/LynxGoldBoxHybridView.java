package com.bytedance.android.goldboxentrance.container.view;

import X.C1621630sBy;
import X.C1635900sYz;
import X.C17R5;
import android.content.Context;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.lynx.tasm.behavior.LynxContext;
import com.lynx.tasm.behavior.ui.LynxUI;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes39.dex */
public final class LynxGoldBoxHybridView extends LynxUI<View> {
    public ViewGroup a;
    public View b;
    public ConstraintLayout c;

    @Override // com.lynx.tasm.behavior.ui.LynxUI, com.lynx.tasm.behavior.ui.LynxBaseUI
    public final void destroy() {
        super.destroy();
        View view = this.b;
        if (view != null) {
            ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(view);
            if (viewGroupLJIILLIIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, this.b);
            }
            ViewGroup viewGroup = this.a;
            if (viewGroup != null) {
                viewGroup.addView(view);
            }
        }
        this.b = null;
        this.a = null;
        this.c = null;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LynxGoldBoxHybridView(LynxContext context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
    }

    @Override // com.lynx.tasm.behavior.ui.LynxUI
    public final View createView(Context context) {
        View viewTf0;
        Intrinsics.checkNotNullParameter(context, "context");
        ConstraintLayout constraintLayout = new ConstraintLayout(context);
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(constraintLayout, new ConstraintLayout.LayoutParams(C1621630sBy.LIZJ(182.0f), C1621630sBy.LIZJ(90.0f)));
        constraintLayout.setClickable(false);
        constraintLayout.setFocusable(false);
        this.c = constraintLayout;
        GlobalProxyLancet.com_bytedance_timon_scenecontext_lancet_SceneContextLancet$ViewLancet_setOnTouchListener(constraintLayout, new View.OnTouchListener() { // from class: X.17pR
            @Override // android.view.View.OnTouchListener
            public final boolean onTouch(View view, MotionEvent motionEvent) {
                return false;
            }
        });
        C17R5 c17r5LIZLLL = C1635900sYz.LIZLLL();
        if (c17r5LIZLLL != null && (viewTf0 = c17r5LIZLLL.tf0()) != null) {
            ViewGroup viewGroupLJIILLIIL = UtilityKotlinExtentionsKt.LJIILLIIL(viewTf0);
            this.a = viewGroupLJIILLIIL;
            if (viewGroupLJIILLIIL != null) {
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_RemoveViewLancet_removeView(viewGroupLJIILLIIL, viewTf0);
            }
            ConstraintLayout.LayoutParams layoutParams = new ConstraintLayout.LayoutParams(-2, -2);
            layoutParams.topToTop = 0;
            layoutParams.bottomToBottom = 0;
            layoutParams.rightToRight = 0;
            viewTf0.setClickable(true);
            viewTf0.setFocusable(true);
            ConstraintLayout constraintLayout2 = this.c;
            if (constraintLayout2 != null) {
                constraintLayout2.addView(viewTf0, layoutParams);
            }
        } else {
            viewTf0 = null;
        }
        this.b = viewTf0;
        ConstraintLayout constraintLayout3 = this.c;
        Intrinsics.checkNotNull(constraintLayout3, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout");
        return constraintLayout3;
    }
}
