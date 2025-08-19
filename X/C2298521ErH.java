package X;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import io.noties.markwon.ext.onetex.LatexAsyncDrawable;
import io.noties.markwon.image.AsyncDrawable;
import io.noties.markwon.image.AsyncDrawableLoader;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.concurrent.Future;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1ErH, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes46.dex */
public class C2298521ErH extends AsyncDrawableLoader {
    public final TransmitHandler LIZ;
    public final Map<AsyncDrawable, Future<?>> LIZIZ;
    public final C2298611ErQ LIZJ;
    public final Context LIZLLL;

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final Drawable placeholder(AsyncDrawable asyncDrawable) {
        return null;
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final void cancel(AsyncDrawable asyncDrawable) {
        Future<?> futureRemove = this.LIZIZ.remove(asyncDrawable);
        if (futureRemove != null) {
            futureRemove.cancel(true);
        }
    }

    @Override // io.noties.markwon.image.AsyncDrawableLoader
    public final void load(AsyncDrawable asyncDrawable) {
        AsyncDrawable asyncDrawable2;
        if (!(asyncDrawable instanceof LatexAsyncDrawable)) {
            asyncDrawable2 = null;
        } else {
            asyncDrawable2 = asyncDrawable;
        }
        LatexAsyncDrawable latexAsyncDrawable = (LatexAsyncDrawable) asyncDrawable2;
        boolean z = true;
        if (latexAsyncDrawable != null && latexAsyncDrawable.LJI) {
            z = false;
        }
        Future<?> task = this.LIZJ.LJ.submit(new RunnableC2298541ErJ(this, z, asyncDrawable));
        Map<AsyncDrawable, Future<?>> map = this.LIZIZ;
        Intrinsics.checkExpressionValueIsNotNull(task, "task");
        map.put(asyncDrawable, task);
    }

    public C2298521ErH(Context context, C2298611ErQ c2298611ErQ) {
        this.LIZJ = c2298611ErQ;
        this.LIZLLL = context;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "LatexMathPlugin$LatexLoader_<init>_handler");
        this.LIZ = transmitHandler;
        this.LIZIZ = new LinkedHashMap();
    }
}
