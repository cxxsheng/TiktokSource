package X;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.os.Looper;
import android.os.Message;
import android.text.TextUtils;
import android.view.View;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.bytex.async.stack.StackCarrier;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

/* renamed from: X.0GwE, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class C435830GwE {
    public static final Object LJFF = new Object();
    public final Context LIZ;
    public final String LIZIZ;
    public final Map<String, C1900200zRH> LIZJ;
    public final Set<String> LIZLLL = new HashSet();
    public final HandlerC435820GwD LJ;

    public final void LIZIZ() {
        QmiHandler.removeMessages2(this.LJ, 1);
        synchronized (LJFF) {
            Iterator<Map.Entry<String, C1900200zRH>> it = this.LIZJ.entrySet().iterator();
            while (it.hasNext()) {
                C1900200zRH value = it.next().getValue();
                Bitmap bitmap = value.LIZIZ;
                if (bitmap != null) {
                    bitmap.recycle();
                    value.LIZIZ = null;
                }
            }
        }
    }

    public final void LIZ(Bitmap bitmap, String str) {
        synchronized (LJFF) {
            if (!((HashSet) this.LIZLLL).contains(str)) {
                this.LIZJ.get(str).LIZIZ = bitmap;
            }
        }
    }

    public C435830GwE(Drawable.Callback callback, String str, Map map) {
        this.LIZIZ = str;
        if (!TextUtils.isEmpty(str) && str.charAt(str.length() - 1) != '/') {
            StringBuilder sb = StringBuilderCache.get();
            sb.append(str);
            sb.append('/');
            this.LIZIZ = StringBuilderCache.release(sb);
        }
        if (!(callback instanceof View)) {
            this.LIZJ = new HashMap();
            this.LIZ = null;
            return;
        }
        this.LIZ = ((View) callback).getContext();
        this.LIZJ = map;
        final Looper looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper();
        TransmitHandler transmitHandler = new TransmitHandler(this, looperCom_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper) { // from class: X.0GwD
            public final WeakReference<C435830GwE> r;

            @Override // android.os.Handler
            public final void handleMessage(Message message) {
                C435830GwE c435830GwE;
                try {
                    StackCarrier.replay(message);
                    super.handleMessage(message);
                    if (message.what == 1 && (c435830GwE = this.r.get()) != null) {
                        c435830GwE.LIZIZ();
                    }
                } finally {
                    StackCarrier.restore();
                }
            }

            {
                this.r = new WeakReference<>(this);
            }
        };
        QmiHandler.setName2(transmitHandler, "ImageAssetManager_<init>_mHandler");
        this.LJ = (HandlerC435820GwD) transmitHandler;
    }
}
