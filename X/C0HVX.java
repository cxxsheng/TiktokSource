package X;

import android.content.Context;
import com.bytedance.memoryx.StringBuilderCache;
import com.vivo.push.IPushActionListener;
import com.vivo.push.PushClient;
import com.vv.VvPushAdapter;

/* renamed from: X.0HVX, reason: invalid class name */
/* loaded from: classes3.dex */
public class C0HVX implements IPushActionListener {
    public final /* synthetic */ int LIZ;
    public final /* synthetic */ Context LIZIZ;
    public final /* synthetic */ VvPushAdapter LIZJ;

    @Override // com.vivo.push.IPushActionListener
    public final void onStateChanged(int i) {
        if (i != 0) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("open push error [");
            sb.append(i);
            sb.append("] ，please check the official documentation of the vendor");
            String strRelease = StringBuilderCache.release(sb);
            C0HZ3.LJIIZILJ().LJIJ(this.LIZ, 104, String.valueOf(i), "vivo channel register failed");
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJ("VivoPush", strRelease);
        } else {
            C0HZ3.LJIJJLI.LIZ.getClass();
            C0HZA.LJI("VivoPush", "open push success");
        }
        PushClient.getInstance(this.LIZIZ).getRegId(new C0HVY(this));
    }

    public C0HVX(VvPushAdapter vvPushAdapter, int i, Context context) {
        this.LIZJ = vvPushAdapter;
        this.LIZ = i;
        this.LIZIZ = context;
    }
}
