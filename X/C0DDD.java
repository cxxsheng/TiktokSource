package X;

import android.view.View;
import com.bytedance.android.bst.api.ext.ExtKt;
import com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow;
import com.bytedance.ies.ugc.appcontext.ApplicationHolder;
import com.ss.android.ugc.aweme.preinstall.PreinstallUtils;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DDD, reason: invalid class name */
/* loaded from: classes53.dex */
public final class C0DDD extends BubblePopupWindow {
    public final View LJIJI;
    public boolean LJIJJ;

    public final void LJFF() {
        if (this.LJIJI.isAttachedToWindow() && isShowing()) {
            LJ(this);
        } else {
            if (!isShowing()) {
                return;
            }
            LJ(this);
        }
    }

    @Override // com.bytedance.android.ui.ec.widget.popup.BubblePopupWindow, android.widget.PopupWindow
    public final void dismiss() {
        StackTraceElement[] stackTrace = new Exception().getStackTrace();
        if (stackTrace.length >= 2 && Intrinsics.areEqual("dispatchKeyEvent", stackTrace[1].getMethodName())) {
            LJFF();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C0DDD(C323860Cg1 view) {
        super(ExtKt.getActivity(view), false, true);
        Intrinsics.checkNotNullParameter(view, "view");
        this.LJIJI = view;
    }

    public static void LJ(BubblePopupWindow bubblePopupWindow) {
        if (PreinstallUtils.LIZIZ(ApplicationHolder.getApplication())) {
            super.dismiss();
            return;
        }
        if (C1261570ipE.LIZIZ()) {
            C851540XLx.LIZ(bubblePopupWindow);
        }
        super.dismiss();
    }
}
