package X;

import com.bytedance.bdp.appbase.context.BdpAppContext;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;

/* renamed from: X.0Ip9, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes4.dex */
public final class RunnableC482400Ip9 implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ BdpAppContext a;
    public final /* synthetic */ String b;
    public final /* synthetic */ boolean c;
    public final /* synthetic */ boolean d;
    public final /* synthetic */ boolean e;

    @Override // java.lang.Runnable
    public final void run() {
        String str;
        String str2;
        int i;
        C473260IaP c473260IaPLIZ = C0IZ9.LIZ("mp_jump_ensure", this.a, null, null);
        c473260IaPLIZ.LIZ.kv("dest_mp_id", this.b);
        if (this.c) {
            str = "white_list";
        } else {
            str = "user_access";
        }
        c473260IaPLIZ.LIZ.kv("ensure_way", str);
        if (this.d) {
            str2 = "yes";
        } else {
            str2 = "no";
        }
        c473260IaPLIZ.LIZ.kv("result_type", str2);
        if (this.e) {
            i = 1;
        } else {
            i = 2;
        }
        c473260IaPLIZ.LIZ.kv("is_game_center", Integer.valueOf(i));
        c473260IaPLIZ.LIZ();
    }

    public RunnableC482400Ip9(BdpAppContext bdpAppContext, String str, boolean z, boolean z2, boolean z3) {
        this.a = bdpAppContext;
        this.b = str;
        this.c = z;
        this.d = z2;
        this.e = z3;
    }
}
