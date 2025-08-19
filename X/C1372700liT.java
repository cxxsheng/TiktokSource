package X;

import android.app.Activity;
import android.graphics.Rect;
import android.view.View;
import android.view.ViewTreeObserver;
import com.GlobalProxyLancet;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0liT, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes24.dex */
public final class C1372700liT {
    public final View LIZ;
    public int LIZIZ;
    public int LIZJ;
    public boolean LIZLLL;
    public final ArrayList<InterfaceC1372720liV> LJ;
    public final ViewTreeObserverOnGlobalLayoutListenerC1372710liU LJFF;

    /* JADX WARN: Type inference failed for: r0v4, types: [X.0liU] */
    public C1372700liT(Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        View viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView(activity.getWindow());
        Intrinsics.checkNotNullExpressionValue(viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView, "getDecorView(...)");
        this.LIZ = viewCom_ss_android_ugc_aweme_lancet_DecorViewLancet_getDecorView;
        this.LJ = new ArrayList<>();
        this.LJFF = new ViewTreeObserver.OnGlobalLayoutListener() { // from class: X.0liU
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public final void onGlobalLayout() {
                Rect rect = new Rect();
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_IpcLancet_getWindowVisibleDisplayFrame(this.a.LIZ, rect);
                int iHeight = rect.height();
                C1372700liT c1372700liT = this.a;
                if (iHeight > c1372700liT.LIZJ) {
                    c1372700liT.LIZJ = iHeight;
                }
                int i = c1372700liT.LIZIZ;
                if (i == 0) {
                    if (c1372700liT.LIZJ - iHeight > 500) {
                        c1372700liT.LIZLLL = true;
                        Iterator<InterfaceC1372720liV> it = c1372700liT.LJ.iterator();
                        while (it.hasNext()) {
                            it.next().keyBoardShow(c1372700liT.LIZJ - iHeight);
                        }
                    }
                    this.a.LIZIZ = iHeight;
                    return;
                }
                if (i == iHeight) {
                    return;
                }
                if (!c1372700liT.LJ.isEmpty()) {
                    if (Math.abs(this.a.LIZIZ - iHeight) > 500) {
                        C1372700liT c1372700liT2 = this.a;
                        int i2 = c1372700liT2.LIZIZ;
                        if (i2 > iHeight) {
                            c1372700liT2.LIZLLL = true;
                            Iterator<InterfaceC1372720liV> it2 = c1372700liT2.LJ.iterator();
                            while (it2.hasNext()) {
                                it2.next().keyBoardShow(c1372700liT2.LIZIZ - iHeight);
                            }
                        } else if (i2 < iHeight) {
                            c1372700liT2.LIZLLL = false;
                            Iterator<InterfaceC1372720liV> it3 = c1372700liT2.LJ.iterator();
                            while (it3.hasNext()) {
                                it3.next().keyBoardHide(iHeight - c1372700liT2.LIZIZ);
                            }
                        }
                    } else {
                        C1372700liT c1372700liT3 = this.a;
                        Iterator<InterfaceC1372720liV> it4 = c1372700liT3.LJ.iterator();
                        while (it4.hasNext()) {
                            it4.next().keyBoardModify(c1372700liT3.LIZIZ - iHeight);
                        }
                    }
                }
                this.a.LIZIZ = iHeight;
            }
        };
    }
}
