package X;

import android.graphics.Bitmap;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.LinkedHashMap;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.1GUp, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class RunnableC2337361GUp implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ WindowCallbackC2337301GUj a;
    public final /* synthetic */ String b;

    public RunnableC2337361GUp(WindowCallbackC2337301GUj windowCallbackC2337301GUj, String str) {
        this.a = windowCallbackC2337301GUj;
        this.b = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        WindowCallbackC2337301GUj windowCallbackC2337301GUj = this.a;
        String str = this.b;
        Object obj = ((LinkedHashMap) C2335061GLt.LIZ).get(str);
        if (obj == null) {
            Intrinsics.throwNpe();
        }
        windowCallbackC2337301GUj.LIZLLL(str, (Bitmap) obj, new RunnableC2337331GUm(this), "first");
    }
}
