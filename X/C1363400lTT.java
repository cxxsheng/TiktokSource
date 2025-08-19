package X;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.Window;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.setting.CameraPositionSearchWaitTime;

/* renamed from: X.0lTT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1363400lTT {
    public final InterfaceC699930RQu LIZ;
    public final View LIZIZ;
    public int LIZJ;
    public InterfaceC1363420lTV LIZLLL;
    public final int LJ;
    public final ViewTreeObserverOnGlobalLayoutListenerC1363410lTU LJFF;

    public final void LIZ() {
        View view = this.LIZIZ;
        if (view != null && this.LJFF != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_removeOnGlobalLayoutListener(view.getViewTreeObserver(), this.LJFF);
        }
        this.LIZLLL = null;
    }

    public final void LIZIZ(InterfaceC1363420lTV interfaceC1363420lTV) {
        this.LIZLLL = interfaceC1363420lTV;
        View view = this.LIZIZ;
        if (view != null && this.LJFF != null) {
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnGlobalLayoutListener(view.getViewTreeObserver(), this.LJFF);
        }
    }

    /* JADX WARN: Type inference failed for: r0v5, types: [X.0lTU] */
    public C1363400lTT(Activity activity, C0RQ1 c0rq1, Window window) {
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        Window window2;
        this.LIZ = c0rq1;
        if (window == null || (viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window)) == null) {
            if (activity != null && (window2 = activity.getWindow()) != null) {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(window2);
            } else {
                viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = null;
            }
        }
        this.LIZIZ = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        this.LJ = CameraPositionSearchWaitTime.DEFAULT;
        this.LJFF = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0lTU
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Rect rect = new Rect();
                View view = this.a.LIZIZ;
                if (view != null) {
                    GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(view, rect);
                }
                int iHeight = rect.height();
                C1363400lTT c1363400lTT = this.a;
                InterfaceC699930RQu interfaceC699930RQu = c1363400lTT.LIZ;
                if (interfaceC699930RQu != null && c1363400lTT.LIZJ != iHeight) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("softKeyBoard old Height:");
                    sb.append(this.a.LIZJ);
                    sb.append(", new Height:");
                    sb.append(iHeight);
                    interfaceC699930RQu.d(StringBuilderCache.release(sb));
                }
                C1363400lTT c1363400lTT2 = this.a;
                int i = c1363400lTT2.LIZJ;
                if (i == 0) {
                    c1363400lTT2.LIZJ = iHeight;
                    return;
                }
                if (i == iHeight) {
                    return;
                }
                InterfaceC1363420lTV interfaceC1363420lTV = c1363400lTT2.LIZLLL;
                if (interfaceC1363420lTV != null) {
                    int i2 = i - iHeight;
                    int i3 = c1363400lTT2.LJ;
                    if (i2 > i3) {
                        interfaceC1363420lTV.keyBoardShow(i - iHeight);
                    } else if (i > iHeight) {
                        interfaceC1363420lTV.keyBoardModify(i - iHeight);
                    } else if (iHeight - i > i3) {
                        interfaceC1363420lTV.keyBoardHide(iHeight - i);
                    } else if (i < iHeight) {
                        interfaceC1363420lTV.keyBoardModify(i - iHeight);
                    }
                }
                this.a.LIZJ = iHeight;
            }
        };
    }
}
