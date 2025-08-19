package X;

import android.content.Context;
import android.view.ViewGroup;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.GlobalProxyLancet;
import com.ss.android.ad.splash.utils.ResourceCropDistanceHelper;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.18Yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public final class ViewTreeObserverOnPreDrawListenerC21345718Yq implements ViewTreeObserver.OnPreDrawListener {
    public final Context a;
    public final C18YD b;
    public float c;
    public float d;
    public float e;
    public float f;
    public List<ImageView> g;
    public ResourceCropDistanceHelper h;
    public List<InterfaceC21344318Yc> i;
    public final FrameLayout j;
    public C21342818Xn k;
    public float l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f4463m;
    public float n;

    public final void LIZJ() {
        List<InterfaceC21344318Yc> list = this.i;
        if (list != null) {
            Iterator it = ((ArrayList) list).iterator();
            while (it.hasNext()) {
                ((InterfaceC21344318Yc) it.next()).release();
            }
        }
        List<ImageView> list2 = this.g;
        if (list2 != null) {
            list2.clear();
        }
    }

    public final ViewGroup LIZ() {
        C21342818Xn c21342818Xn = this.b.q;
        this.k = c21342818Xn;
        if (c21342818Xn == null) {
            return null;
        }
        if (c21342818Xn.LIZLLL.size() == c21342818Xn.LJ.size()) {
            Iterator<C21342218Xh> it = c21342818Xn.LIZLLL.iterator();
            int i = 0;
            while (true) {
                if (it.hasNext()) {
                    int i2 = i + 1;
                    C21342218Xh next = it.next();
                    if (i >= c21342818Xn.LJ.size() || !(c21342818Xn.LJ.get(i).LIZLLL || C21342318Xi.LJJI(next, C18WR.LJII()))) {
                        break;
                    }
                    i = i2;
                } else if (c21342818Xn.LIZIZ.size() == c21342818Xn.LIZJ.size()) {
                    Iterator<C21342518Xk> it2 = c21342818Xn.LIZIZ.iterator();
                    int i3 = 0;
                    while (true) {
                        if (it2.hasNext()) {
                            int i4 = i3 + 1;
                            C21342518Xk next2 = it2.next();
                            if (i3 >= c21342818Xn.LIZJ.size() || !(c21342818Xn.LIZJ.get(i3).LIZLLL || C21342318Xi.LJJIFFI(next2, C18WR.LJII()))) {
                                break;
                            }
                            i3 = i4;
                        } else {
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewInflateLancet_setLayoutParams(this.j, new ViewGroup.LayoutParams(-1, -1));
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(this.j.getViewTreeObserver(), this);
                            break;
                        }
                    }
                }
            }
        }
        return this.j;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x01c6  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x01d1  */
    /* JADX WARN: Type inference failed for: r8v7, types: [X.0O5q, X.0ZRH, android.view.View] */
    @Override // android.view.ViewTreeObserver.OnPreDrawListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean onPreDraw() {
        /*
            Method dump skipped, instructions count: 907
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.ViewTreeObserverOnPreDrawListenerC21345718Yq.onPreDraw():boolean");
    }

    public static void LIZLLL(C18YD c18yd) {
        HashMap<String, Object> map = new HashMap<>();
        map.put("fail_reason", 11);
        C18XO.LIZ().LIZLLL(c18yd, 0L, "show_failed", new HashMap<>(), map);
    }

    public final ViewGroup LIZIZ(float f, float f2) {
        this.f4463m = true;
        this.n = 40.0f;
        this.f = f;
        this.e = f2;
        return LIZ();
    }

    public ViewTreeObserverOnPreDrawListenerC21345718Yq(Context context, C18YD splashAd) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(splashAd, "splashAd");
        this.a = context;
        this.b = splashAd;
        this.j = new FrameLayout(context);
    }
}
