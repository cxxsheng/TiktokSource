package X;

import android.graphics.Rect;
import android.view.MotionEvent;
import android.view.TouchDelegate;
import android.view.View;
import androidx.appcompat.widget.AppCompatImageView;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.im.service.utils.IMLog2;
import com.ss.android.ugc.aweme.im.service.utils.IMModuleTag;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0cFO, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC1008710cFO implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ int b;
    public final /* synthetic */ int c;
    public final /* synthetic */ View d;

    public RunnableC1008710cFO(AppCompatImageView appCompatImageView, View view, int i, int i2) {
        this.a = appCompatImageView;
        this.b = i;
        this.c = i2;
        this.d = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        final Rect rect = new Rect();
        GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ViewLancet_getHitRect(this.a, rect);
        int i = this.b;
        int i2 = rect.right;
        int i3 = rect.left;
        int i4 = this.c;
        int i5 = rect.bottom;
        int i6 = rect.top;
        int i7 = (i - (i2 - i3)) / 2;
        rect.left = i3 - i7;
        rect.right = i2 + i7;
        int i8 = (i4 - (i5 - i6)) / 2;
        rect.top = i6 - i8;
        rect.bottom = i5 + i8;
        IMModuleTag iMModuleTag = IMModuleTag.MESSAGE_TAB;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("aging attach touch delegate: ");
        sb.append(rect);
        IMLog2.LJIIJ(iMModuleTag, StringBuilderCache.release(sb), null);
        final View view = this.a;
        final View view2 = this.d;
        this.d.setTouchDelegate(new TouchDelegate(rect, view, view2) { // from class: X.0WlV
            public final /* synthetic */ View LIZ;
            public final /* synthetic */ View LIZIZ;

            @Override // android.view.TouchDelegate
            public final boolean onTouchEvent(MotionEvent event) {
                Intrinsics.checkNotNullParameter(event, "event");
                if (this.LIZ.getVisibility() == 0 && this.LIZIZ.getVisibility() == 0) {
                    return super.onTouchEvent(event);
                }
                return false;
            }

            {
                this.LIZ = view;
                this.LIZIZ = view2;
            }
        });
    }
}
