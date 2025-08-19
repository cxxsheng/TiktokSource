package X;

import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.drawable.Drawable;
import android.os.Trace;
import android.view.View;
import android.view.ViewTreeObserver;
import androidx.recyclerview.widget.RecyclerView;
import com.GlobalProxyLancet;
import com.bytedance.crash.Ensure;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.agilelogger.ALog;
import com.ss.android.ugc.aweme.feed.utils.FeedCommonLogger;
import com.ss.android.ugc.aweme.lancet.OnPreDrawLancet;
import com.ss.android.ugc.aweme.lego.experiment.ReportExperiment;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0e1n, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes18.dex */
public final class C1077160e1n extends Drawable {
    public final View LIZ;
    public final Function1<Canvas, Unit> LIZIZ;
    public boolean LIZJ;

    @Override // android.graphics.drawable.Drawable
    public final int getOpacity() {
        return -1;
    }

    @Override // android.graphics.drawable.Drawable
    public final void setAlpha(int i) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void setColorFilter(ColorFilter colorFilter) {
    }

    @Override // android.graphics.drawable.Drawable
    public final void draw(Canvas canvas) {
        Intrinsics.checkNotNullParameter(canvas, "canvas");
        this.LIZIZ.invoke(canvas);
        Drawable background = this.LIZ.getBackground();
        if (background != null) {
            background.draw(canvas);
        }
        this.LIZJ = false;
    }

    public C1077160e1n(RecyclerView followView, Function1 beforeDraw) {
        Intrinsics.checkNotNullParameter(followView, "followView");
        Intrinsics.checkNotNullParameter(beforeDraw, "beforeDraw");
        this.LIZ = followView;
        this.LIZIZ = beforeDraw;
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewObserverLancet_addOnPreDrawListener(followView.getViewTreeObserver(), new ViewTreeObserver.OnPreDrawListener() { // from class: X.0e1m
            @Override // android.view.ViewTreeObserver.OnPreDrawListener
            public final boolean onPreDraw() {
                C1077160e1n c1077160e1n = this.a;
                if (c1077160e1n.LIZJ) {
                    OnPreDrawLancet.cancelCount = 0;
                    return true;
                }
                c1077160e1n.invalidateSelf();
                this.a.LIZJ = true;
                String strCheckClassName = OnPreDrawLancet.checkClassName(ViewTreeObserverOnPreDrawListenerC1077150e1m.class.getName());
                StringBuilder sb = StringBuilderCache.get();
                sb.append("predraw false ");
                sb.append(strCheckClassName);
                Trace.beginSection(StringBuilderCache.release(sb));
                OnPreDrawLancet.cancelCount++;
                C0XNK.LJII.LJIILIIL("onPreDraw", false, "false");
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("predraw false ");
                sb2.append(strCheckClassName);
                ALog.e("OnPreDrawLancet", StringBuilderCache.release(sb2));
                if (C1077710e2g.LIZ() && OnPreDrawLancet.cancelCount >= C1077710e2g.LIZ) {
                    OnPreDrawLancet.cancelCount = 0;
                    int i = OnPreDrawLancet.reportCount;
                    OnPreDrawLancet.reportCount = i + 1;
                    if (i % ReportExperiment.MASK_REPORT == 0) {
                        StringBuilder sb3 = StringBuilderCache.get();
                        sb3.append("OnPreDrawLancet ");
                        sb3.append(strCheckClassName);
                        Ensure.ensureNotReachHere(StringBuilderCache.release(sb3));
                        FeedCommonLogger.LIZ.e("OnPreDrawLancet", strCheckClassName, new Throwable());
                    }
                }
                Trace.endSection();
                return false;
            }
        });
    }
}
