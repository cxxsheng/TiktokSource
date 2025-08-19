package X;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import com.ss.android.ugc.aweme.settings.KeyBoardHeightThresholdSettings;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.Lazy;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Tjm, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes11.dex */
public final class C759350Tjm {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final ArrayList<InterfaceC759510Tk2> LJ;
    public final ViewTreeObserverOnGlobalLayoutListenerC759360Tjn LJFF;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Tjn] */
    public C759350Tjm(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        this.LJ = new ArrayList<>();
        this.LJFF = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Tjn
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.a.LIZ, rect);
                int iHeight = rect.height();
                C759350Tjm c759350Tjm = this.a;
                if (iHeight > c759350Tjm.LIZJ) {
                    c759350Tjm.LIZJ = iHeight;
                }
                int i = c759350Tjm.LIZIZ;
                if (i == 0) {
                    if (c759350Tjm.LIZJ - iHeight > 500) {
                        c759350Tjm.LIZLLL = true;
                        Iterator<InterfaceC759510Tk2> it = c759350Tjm.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().keyBoardShow(c759350Tjm.LIZJ - iHeight);
                        }
                    }
                    this.a.LIZIZ = iHeight;
                    return;
                }
                if (i == iHeight) {
                    return;
                }
                if (!c759350Tjm.LJ.isEmpty()) {
                    int iAbs = Math.abs(this.a.LIZIZ - iHeight);
                    Lazy lazy = KeyBoardHeightThresholdSettings.LIZ;
                    if (iAbs > ((Number) KeyBoardHeightThresholdSettings.LIZ.getValue()).intValue()) {
                        C759350Tjm c759350Tjm2 = this.a;
                        int i2 = c759350Tjm2.LIZIZ;
                        if (i2 > iHeight) {
                            c759350Tjm2.LIZLLL = true;
                            Iterator<InterfaceC759510Tk2> it2 = c759350Tjm2.LJ.iterator();
                            while (it2.hasNext()) {
                                it2.next().keyBoardShow(c759350Tjm2.LIZIZ - iHeight);
                            }
                        } else if (i2 < iHeight) {
                            c759350Tjm2.LIZLLL = false;
                            Iterator<InterfaceC759510Tk2> it3 = c759350Tjm2.LJ.iterator();
                            while (it3.hasNext()) {
                                it3.next().keyBoardHide(iHeight - c759350Tjm2.LIZIZ);
                            }
                        }
                    } else {
                        C759350Tjm c759350Tjm3 = this.a;
                        Iterator<InterfaceC759510Tk2> it4 = c759350Tjm3.LJ.iterator();
                        while (it4.hasNext()) {
                            it4.next().keyBoardModify(c759350Tjm3.LIZIZ - iHeight);
                        }
                    }
                }
                this.a.LIZIZ = iHeight;
            }
        };
    }
}
