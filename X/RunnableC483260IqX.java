package X;

import android.content.Context;
import com.bytedance.bdp.bdpbase.util.IOUtils;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IqX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC483260IqX implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ Context a;

    @Override // java.lang.Runnable
    public final void run() {
        IOUtils.clearDir(C491500J9d.LJFF(this.a));
    }

    public RunnableC483260IqX(Context context) {
        this.a = context;
    }
}
