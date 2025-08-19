package X;

import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0HeM, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes3.dex */
public class RunnableC450230HeM implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ String a;
    public final /* synthetic */ C450090He8 b;
    public final /* synthetic */ String c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ long e;
    public final /* synthetic */ C450220HeL f;
    public final /* synthetic */ C450180HeH g;

    @Override // java.lang.Runnable
    public final void run() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        this.g.add(jSONObject, "screen_action", this.a);
        InterfaceC449980Hdx iSignalReporter = C0HZ3.LJIJJLI.LJIILL().getISignalReporter();
        C450090He8 c450090He8 = this.b;
        this.g.getClass();
        ((C449950Hdu) iSignalReporter).LJJI(c450090He8, "hw_screen_status", this.c, jSONObject, new C450240HeN(this));
    }

    public RunnableC450230HeM(C450180HeH c450180HeH, String str, C450090He8 c450090He8, String str2, boolean z, long j, C450220HeL c450220HeL) {
        this.g = c450180HeH;
        this.a = str;
        this.b = c450090He8;
        this.c = str2;
        this.d = z;
        this.e = j;
        this.f = c450220HeL;
    }
}
