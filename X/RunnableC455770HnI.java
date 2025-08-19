package X;

import android.os.Looper;
import com.GlobalProxyLancet;
import com.bytedance.common.utility.concurrent.ThreadPlus;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0HnI, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public final class RunnableC455770HnI implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ JSONObject a;

    public RunnableC455770HnI(JSONObject jSONObject) {
        this.a = jSONObject;
    }

    @Override // java.lang.Runnable
    public final void run() {
        if (Intrinsics.areEqual(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper(), Looper.myLooper())) {
            final JSONObject jSONObject = this.a;
            ThreadPlus.submitRunnable(new Runnable() { // from class: X.0HnH
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    C455790HnK.LJ.LIZLLL(jSONObject);
                }
            });
        } else {
            C455790HnK.LJ.LIZLLL(this.a);
        }
    }
}
