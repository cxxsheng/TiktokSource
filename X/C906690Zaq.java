package X;

import android.content.Context;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.graphics.Rect;
import android.util.DisplayMetrics;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.android.livesdkapi.view.IRenderView;
import java.lang.ref.WeakReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0Zaq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C906690Zaq {
    public final String LIZ;
    public String LIZIZ;
    public WeakReference<IRenderView> LIZJ;
    public final C906710Zas LIZLLL;
    public C906690Zaq LJ;
    public boolean LJFF;

    public final C906690Zaq LIZIZ() {
        C906690Zaq c906690Zaq = this.LJ;
        if (c906690Zaq != null) {
            return c906690Zaq;
        }
        Intrinsics.throwUninitializedPropertyAccessException("other");
        return null;
    }

    public final void LIZ() {
        C906710Zas c906710Zas = this.LIZLLL;
        c906710Zas.LIZ.setEmpty();
        c906710Zas.LIZIZ.setEmpty();
        c906710Zas.LIZJ.set(0, 0);
        c906710Zas.LIZLLL.set(0.0f, 0.0f);
        c906710Zas.LJ = 1;
        this.LIZIZ = "0";
        this.LJFF = false;
        this.LIZJ = null;
    }

    public final int LIZJ() {
        int iAbs = Math.abs(this.LIZLLL.LIZ.left - LIZIZ().LIZLLL.LIZ.left);
        int iAbs2 = Math.abs(this.LIZLLL.LIZ.top - LIZIZ().LIZLLL.LIZ.top);
        int iAbs3 = Math.abs(this.LIZLLL.LIZ.right - LIZIZ().LIZLLL.LIZ.right);
        return RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(RangesKt___RangesKt.coerceAtLeast(iAbs, iAbs2), iAbs3), Math.abs(this.LIZLLL.LIZ.bottom - LIZIZ().LIZLLL.LIZ.bottom));
    }

    public C906690Zaq(String scene) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        this.LIZ = scene;
        this.LIZIZ = "0";
        this.LIZLLL = new C906710Zas();
    }

    public final void LIZLLL(IRenderView renderView) {
        int i;
        Resources resources;
        Configuration configuration;
        Context context;
        Resources resources2;
        DisplayMetrics displayMetrics;
        Context context2;
        Resources resources3;
        DisplayMetrics displayMetrics2;
        Intrinsics.checkNotNullParameter(renderView, "renderView");
        this.LIZJ = new WeakReference<>(renderView);
        int[] iArr = {0, 0};
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getLocationOnScreen(renderView.getSelfView(), iArr);
        int i2 = iArr[0];
        int i3 = 1;
        int i4 = iArr[1];
        int width = renderView.getWidth();
        int height = renderView.getHeight();
        if (width > 0 && height > 0) {
            Rect rect = new Rect(i2, i4, width + i2, height + i4);
            View selfView = renderView.getSelfView();
            int i5 = -1;
            if (selfView != null && (context2 = selfView.getContext()) != null && (resources3 = context2.getResources()) != null && (displayMetrics2 = resources3.getDisplayMetrics()) != null) {
                i = displayMetrics2.widthPixels;
            } else {
                i = -1;
            }
            View selfView2 = renderView.getSelfView();
            if (selfView2 != null && (context = selfView2.getContext()) != null && (resources2 = context.getResources()) != null && (displayMetrics = resources2.getDisplayMetrics()) != null) {
                i5 = displayMetrics.heightPixels;
            }
            if (!new Rect(0, 0, i, i5).intersect(rect)) {
                return;
            }
            this.LIZLLL.LIZ.set(rect);
            this.LIZLLL.LIZIZ.set(renderView.getSelfView().getLeft(), renderView.getSelfView().getTop(), renderView.getSelfView().getRight(), renderView.getSelfView().getBottom());
            this.LIZLLL.LIZJ.set((int) renderView.getSelfView().getTranslationX(), (int) renderView.getSelfView().getTranslationY());
            this.LIZLLL.LIZLLL.set(renderView.getSelfView().getScaleX(), renderView.getSelfView().getScaleY());
            C906710Zas c906710Zas = this.LIZLLL;
            Context context3 = renderView.getContext();
            if (context3 != null && (resources = context3.getResources()) != null && (configuration = resources.getConfiguration()) != null) {
                i3 = configuration.orientation;
            }
            c906710Zas.LJ = i3;
        }
    }
}
