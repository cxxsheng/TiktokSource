package X;

import android.media.AudioManager;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0HeQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC450270HeQ implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ C450190HeI d;

    @Override // java.lang.Runnable
    public final void run() {
        C440770HAa.LIZJ().LIZLLL(new RunnableC450210HeK(this, (AudioManager) C0HAY.LIZ.getSystemService("audio")));
    }

    public RunnableC450270HeQ(C450190HeI c450190HeI, String str, String str2, boolean z) {
        this.d = c450190HeI;
        this.a = str;
        this.b = str2;
        this.c = z;
    }
}
