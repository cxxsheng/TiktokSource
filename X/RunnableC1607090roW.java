package X;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.os.Handler;
import android.view.View;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.ugc.live.barrage.util.UtilsKt;
import kotlin.Lazy;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function3;
import kotlin.reflect.KProperty;

/* renamed from: X.0roW, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes27.dex */
public final class RunnableC1607090roW implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ View a;
    public final /* synthetic */ InterfaceC1607100roX b;
    public final /* synthetic */ Function3 c;

    public RunnableC1607090roW(View view, InterfaceC1607100roX interfaceC1607100roX, Function3 function3) {
        this.a = view;
        this.b = interfaceC1607100roX;
        this.c = function3;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object obj;
        Bitmap.Config config;
        final View view = this.a;
        final InterfaceC1607100roX interfaceC1607100roX = this.b;
        Lazy lazy = UtilsKt.LIZIZ;
        KProperty[] kPropertyArr = UtilsKt.LIZ;
        Handler handler = (Handler) lazy.getValue();
        synchronized (view) {
            UtilsKt.LIZIZ(view);
            view.measure(View.MeasureSpec.makeMeasureSpec(0, 0), View.MeasureSpec.makeMeasureSpec(0, 0));
            final int measuredWidth = view.getMeasuredWidth();
            final int measuredHeight = view.getMeasuredHeight();
            view.layout(0, 0, measuredWidth, measuredHeight);
            try {
                if (view.isOpaque()) {
                    config = Bitmap.Config.RGB_565;
                } else {
                    config = Bitmap.Config.ARGB_8888;
                }
                Bitmap bitmapLIZ = interfaceC1607100roX.LIZ(measuredWidth, measuredHeight, config);
                view.draw(new Canvas(bitmapLIZ));
                Result.m1866constructorimpl(bitmapLIZ);
                obj = bitmapLIZ;
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.s.u.l.bar.uti.UtilsKt$convertViewToBitmap$1", "ru", "java/lang/Throwable", ProfileManager.VERSION);
                Object objCreateFailure = ResultKt.createFailure(th);
                Result.m1866constructorimpl(objCreateFailure);
                obj = objCreateFailure;
            }
            boolean zM1872isFailureimpl = Result.m1872isFailureimpl(obj);
            Object obj2 = obj;
            if (zM1872isFailureimpl) {
                obj2 = null;
            }
            final Bitmap bitmap = (Bitmap) obj2;
            if (bitmap != null) {
                final Function3 function3 = this.c;
                handler.post(new Runnable(bitmap, measuredWidth, measuredHeight, view, interfaceC1607100roX, function3) { // from class: X.0roV
                    public CallbackRunnable _d_p;
                    public final /* synthetic */ Bitmap a;
                    public final /* synthetic */ int b;
                    public final /* synthetic */ int c;
                    public final /* synthetic */ View d;
                    public final /* synthetic */ Function3 e;

                    {
                        this.e = function3;
                    }

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.e.invoke(this.a, Integer.valueOf(this.b), Integer.valueOf(this.c));
                    }
                });
            }
        }
    }
}
