package X;

import android.graphics.Rect;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.bytedance.android.ecom.arch.slice.render.context.SlcRenderContext;
import com.bytedance.android.shopping.new_cart.utils.CartCommonLog;
import kotlin.Lazy;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.AFLambdaS303S0000000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0DxF, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C360020DxF {
    public final ViewGroup LIZ;
    public final Integer LIZIZ;
    public final SlcRenderContext LIZJ;
    public final Function0<Unit> LIZLLL;
    public final Function0<Unit> LJ;
    public final int LJFF;
    public final ViewTreeObserverOnGlobalLayoutListenerC360030DxG LJI;
    public int LJII;
    public ViewTreeObserver LJIIIIZZ;
    public View LJIIIZ;

    /* JADX WARN: Type inference failed for: r0v3, types: [X.0DxG] */
    public C360020DxF(ViewGroup popUpContainer, Integer num, SlcRenderContext slcRenderContext, Function0<Unit> onPopupKeyBoardShow, Function0<Unit> onPopupKeyBoardHide, int i) {
        Intrinsics.checkNotNullParameter(popUpContainer, "popUpContainer");
        Intrinsics.checkNotNullParameter(onPopupKeyBoardShow, "onPopupKeyBoardShow");
        Intrinsics.checkNotNullParameter(onPopupKeyBoardHide, "onPopupKeyBoardHide");
        this.LIZ = popUpContainer;
        this.LIZIZ = num;
        this.LIZJ = slcRenderContext;
        this.LIZLLL = onPopupKeyBoardShow;
        this.LJ = onPopupKeyBoardHide;
        this.LJFF = i;
        this.LJI = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0DxG
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                int height;
                int height2;
                int iLIZIZ;
                View viewFindViewBySliceKey;
                C360020DxF c360020DxF = this.a;
                if (c360020DxF.LJIIIZ == null) {
                    SlcRenderContext slcRenderContext2 = c360020DxF.LIZJ;
                    if (slcRenderContext2 != null) {
                        viewFindViewBySliceKey = slcRenderContext2.findViewBySliceKey(c360020DxF.LIZ, "search_input");
                    } else {
                        viewFindViewBySliceKey = null;
                    }
                    c360020DxF.LJIIIZ = viewFindViewBySliceKey;
                }
                View view = c360020DxF.LJIIIZ;
                if (view != null && view.hasFocus()) {
                    return;
                }
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(c360020DxF.LIZ, rect);
                int i2 = rect.bottom - rect.top;
                if (i2 == c360020DxF.LJII) {
                    return;
                }
                View rootView = c360020DxF.LIZ.getRootView();
                if (rootView != null) {
                    height = rootView.getHeight();
                } else {
                    height = c360020DxF.LIZ.getHeight();
                }
                int i3 = height - i2;
                View childAt = c360020DxF.LIZ.getChildAt(0);
                if (childAt != null) {
                    height2 = childAt.getHeight();
                } else {
                    height2 = 0;
                }
                if (i3 > height / 4) {
                    Integer num2 = c360020DxF.LIZIZ;
                    if (num2 != null) {
                        iLIZIZ = num2.intValue();
                    } else {
                        iLIZIZ = C357840Dtj.LIZIZ(64);
                    }
                    c360020DxF.LIZ.setPadding(0, 0, 0, Math.max(0, ((i3 - iLIZIZ) - height2) - c360020DxF.LJFF));
                    Lazy lazy = CartCommonLog.LIZ;
                    CartCommonLog.LIZ("NewCartStarter", AFLambdaS303S0000000_7.get$arr$(347));
                    c360020DxF.LIZLLL.invoke();
                } else {
                    c360020DxF.LIZ.setPadding(0, 0, 0, 0);
                    Lazy lazy2 = CartCommonLog.LIZ;
                    CartCommonLog.LIZ("NewCartStarter", AFLambdaS303S0000000_7.get$arr$(348));
                    c360020DxF.LJ.invoke();
                }
                c360020DxF.LIZ.requestLayout();
                c360020DxF.LJII = i2;
            }
        };
    }
}
