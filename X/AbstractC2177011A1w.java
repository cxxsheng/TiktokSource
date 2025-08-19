package X;

import Y.ARunnableS176S0200000_45;
import android.graphics.Typeface;
import android.os.Handler;
import com.GlobalProxyLancet;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;

/* renamed from: X.1A1w, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes41.dex */
public abstract class AbstractC2177011A1w {
    public final void callbackFailAsync(int i, Handler handler) {
        androidx_core_content_res_ResourcesCompat$FontCallback_com_ss_android_ugc_aweme_lancet_view_AppCompatLancet_callbackFailAsync(this, i, handler);
    }

    /* renamed from: onFontRetrievalFailed, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$callbackFailAsync$1(int i);

    /* renamed from: onFontRetrieved, reason: merged with bridge method [inline-methods] */
    public abstract void lambda$callbackSuccessAsync$0(Typeface typeface);

    public static Handler getHandler(Handler handler) {
        if (handler == null) {
            TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
            QmiHandler.setName2(transmitHandler, "ResourcesCompat$FontCallback_getHandler");
            return transmitHandler;
        }
        return handler;
    }

    public final void androidx_core_content_res_ResourcesCompat$FontCallback__callbackFailAsync$___twin___(final int i, Handler handler) {
        getHandler(handler).post(new Runnable() { // from class: X.1A1x
            @Override // java.lang.Runnable
            public final void run() {
                this.a.lambda$callbackFailAsync$1(i);
            }
        });
    }

    public final void callbackSuccessAsync(Typeface typeface, Handler handler) {
        getHandler(handler).post(new ARunnableS176S0200000_45(this, typeface, 3));
    }

    public static void androidx_core_content_res_ResourcesCompat$FontCallback_com_ss_android_ugc_aweme_lancet_view_AppCompatLancet_callbackFailAsync(AbstractC2177011A1w abstractC2177011A1w, int i, Handler handler) {
        if (!C1289090jXc.LIZ()) {
            abstractC2177011A1w.androidx_core_content_res_ResourcesCompat$FontCallback__callbackFailAsync$___twin___(i, handler);
        }
    }
}
