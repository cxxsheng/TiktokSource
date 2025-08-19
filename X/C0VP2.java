package X;

import Y.ACListenerS41S0100000_3;
import com.bytedance.sdk.account.dialog.AccountButtonStyle;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0VP2, reason: invalid class name */
/* loaded from: classes13.dex */
public class C0VP2 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ String b;
    public final /* synthetic */ String c;
    public final /* synthetic */ C06SW d;
    public final /* synthetic */ String e;
    public final /* synthetic */ C803590VXm f;
    public final /* synthetic */ C803570VXk g;

    @Override // java.lang.Runnable
    public final void run() {
        C06SW c06sw;
        C0VP3 c0vp3 = new C0VP3();
        c0vp3.LIZ = this.a;
        c0vp3.LIZIZ = this.b;
        c0vp3.LIZJ = new C0VP4(this.c, new ACListenerS41S0100000_3(this, 466), 4);
        c0vp3.LIZLLL = new C0VP4(this.e, new ACListenerS41S0100000_3(this, 465), AccountButtonStyle.BOLD);
        c0vp3.LJ = false;
        if (!C0VP7.LIZ.LIZLLL(c0vp3.LIZ()) && (c06sw = this.d) != null) {
            c06sw.onFail();
        }
    }

    public C0VP2(C803570VXk c803570VXk, String str, String str2, String str3, C06SW c06sw, String str4, C803590VXm c803590VXm) {
        this.g = c803570VXk;
        this.a = str;
        this.b = str2;
        this.c = str3;
        this.d = c06sw;
        this.e = str4;
        this.f = c803590VXm;
    }
}
