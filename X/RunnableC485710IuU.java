package X;

import com.minigame.merge.miniapp.process.bdpipc.host.MainInnerIpcProvider;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0IuU, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC485710IuU implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ long d;
    public final /* synthetic */ long e;
    public final /* synthetic */ String f;

    @Override // java.lang.Runnable
    public final void run() {
        ((MainInnerIpcProvider) C485620IuL.LJFF(MainInnerIpcProvider.class)).logEventV1(this.a, this.b, this.c, this.d, this.e, this.f);
    }

    public RunnableC485710IuU(String str, String str2, String str3, long j, long j2, String str4) {
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = j;
        this.e = j2;
        this.f = str4;
    }
}
