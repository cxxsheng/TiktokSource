package X;

import android.text.TextUtils;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.vivo.push.listener.IPushQueryActionListener;
import com.vv.VvPushAdapter;

/* renamed from: X.0HVY, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HVY implements IPushQueryActionListener {
    public final /* synthetic */ C0HVX LIZ;

    public C0HVY(C0HVX c0hvx) {
        this.LIZ = c0hvx;
    }

    @Override // com.vivo.push.listener.IPushQueryActionListener, com.vivo.push.listener.IPushRequestListener
    public final void onFail(Integer num) {
        C447270HZa c447270HZa = C0HZ3.LJIJJLI.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("onFail,error code: ");
        sb.append(num);
        String strRelease = StringBuilderCache.release(sb);
        c447270HZa.getClass();
        C0HZA.LJ("VivoPush", strRelease);
    }

    @Override // com.vivo.push.listener.IPushQueryActionListener, com.vivo.push.listener.IPushRequestListener
    public final void onSuccess(String str) {
        final String str2 = str;
        if (!TextUtils.isEmpty(str2)) {
            C0HZ3 c0hz3 = C0HZ3.LJIJJLI;
            c0hz3.LIZ.getClass();
            C0HZA.LJI("VivoPush", "success get token");
            C447270HZa c447270HZa = c0hz3.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("token = ");
            sb.append(str2);
            String strRelease = StringBuilderCache.release(sb);
            c447270HZa.getClass();
            C0HZA.LIZIZ("VivoPush", strRelease);
            this.LIZ.LIZJ.mHandler.post(new Runnable() { // from class: X.0HVZ
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    VvPushAdapter.sendToken(this.b.LIZ.LIZIZ, str2);
                }
            });
        }
    }
}
