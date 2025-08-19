package X;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Sub, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes10.dex */
public final class C740580Sub {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public final ArrayList<InterfaceC740750Sus> LIZLLL;
    public final ViewTreeObserverOnGlobalLayoutListenerC740590Suc LJ;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0Suc] */
    public C740580Sub(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        this.LIZLLL = new ArrayList<>();
        this.LJ = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0Suc
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.a.LIZ, rect);
                int iHeight = rect.height();
                if (iHeight == 0) {
                    return;
                }
                C740580Sub c740580Sub = this.a;
                if (iHeight > c740580Sub.LIZJ) {
                    c740580Sub.LIZJ = iHeight;
                }
                int i = c740580Sub.LIZIZ;
                if (i == 0) {
                    if (c740580Sub.LIZJ - iHeight > 500) {
                        c740580Sub.getClass();
                        C740580Sub c740580Sub2 = this.a;
                        Iterator<InterfaceC740750Sus> it = c740580Sub2.LIZLLL.iterator();
                        while (it.hasNext()) {
                            it.next().keyBoardShow(c740580Sub2.LIZJ - iHeight);
                        }
                    }
                    this.a.LIZIZ = iHeight;
                    return;
                }
                if (i == iHeight) {
                    return;
                }
                if (!c740580Sub.LIZLLL.isEmpty()) {
                    if (Math.abs(this.a.LIZIZ - iHeight) > 500) {
                        C740580Sub c740580Sub3 = this.a;
                        int i2 = c740580Sub3.LIZIZ;
                        if (i2 > iHeight) {
                            c740580Sub3.getClass();
                            C740580Sub c740580Sub4 = this.a;
                            Iterator<InterfaceC740750Sus> it2 = c740580Sub4.LIZLLL.iterator();
                            while (it2.hasNext()) {
                                it2.next().keyBoardShow(c740580Sub4.LIZIZ - iHeight);
                            }
                        } else if (i2 < iHeight) {
                            c740580Sub3.getClass();
                            C740580Sub c740580Sub5 = this.a;
                            Iterator<InterfaceC740750Sus> it3 = c740580Sub5.LIZLLL.iterator();
                            while (it3.hasNext()) {
                                it3.next().keyBoardHide(iHeight - c740580Sub5.LIZIZ);
                            }
                        }
                    } else {
                        C740580Sub c740580Sub6 = this.a;
                        Iterator<InterfaceC740750Sus> it4 = c740580Sub6.LIZLLL.iterator();
                        while (it4.hasNext()) {
                            it4.next().keyBoardModify(c740580Sub6.LIZIZ - iHeight);
                        }
                    }
                }
                this.a.LIZIZ = iHeight;
            }
        };
    }
}
