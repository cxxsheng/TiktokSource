package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.0bH1, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC971280bH1 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;

    public RunnableC971280bH1(String str) {
        this.a = str;
    }

    @Override // java.lang.Runnable
    public final void run() {
        C1866710yZG.LJFF("message_tab_banner_show", MapsKt__MapsKt.hashMapOf(TuplesKt.to("show_reason", this.a)));
    }
}
