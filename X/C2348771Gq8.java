package X;

import Y.ACListenerS209S0000000_42;
import Y.ACListenerS211S0000000_51;
import Y.ACListenerS569S0100000_51;
import android.content.Context;
import com.bytedance.ies.utility.SharedPrefHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.aweme.im.service.utils.IMLog;

/* renamed from: X.1Gq8, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes48.dex */
public final class C2348771Gq8 implements InterfaceC2348781Gq9 {
    public final InterfaceC2348781Gq9 LIZ;
    public final Context LIZIZ;

    @Override // X.InterfaceC2348781Gq9
    public final void sendMsg() {
        if (this.LIZIZ != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("share context:");
            sb.append(this.LIZIZ.getClass().getName());
            IMLog.i(StringBuilderCache.release(sb));
        }
        int iLIZ = C2246001Col.LIZ();
        if (iLIZ == 10) {
            InterfaceC2348781Gq9 interfaceC2348781Gq9 = this.LIZ;
            if (interfaceC2348781Gq9 != null) {
                interfaceC2348781Gq9.sendMsg();
                return;
            }
            return;
        }
        if (iLIZ == 20) {
            Context context = this.LIZIZ;
            C20782516Ea.LIZIZ(context, context.getResources().getString(R.string.__res_0x7f113bb4), this.LIZIZ.getResources().getString(R.string.__res_0x7f113bb3), new ACListenerS569S0100000_51(this, 4), new ACListenerS209S0000000_42(0));
            return;
        }
        if (iLIZ == 21) {
            SharedPrefHelper sharedPrefHelperLIZIZ = SharedPrefHelper.LIZIZ(this.LIZIZ);
            if (sharedPrefHelperLIZIZ.LJ("im_fake_bind_phone_key", false)) {
                InterfaceC2348781Gq9 interfaceC2348781Gq92 = this.LIZ;
                if (interfaceC2348781Gq92 == null) {
                    return;
                }
                interfaceC2348781Gq92.sendMsg();
                return;
            }
            sharedPrefHelperLIZIZ.LJIIIZ(Boolean.TRUE, "im_fake_bind_phone_key");
            sharedPrefHelperLIZIZ.LIZ();
            Context context2 = this.LIZIZ;
            C20782516Ea.LIZIZ(context2, context2.getResources().getString(R.string.__res_0x7f113bb4), this.LIZIZ.getResources().getString(R.string.__res_0x7f113bb3), new ACListenerS569S0100000_51(this, 5), new ACListenerS209S0000000_42(1));
            return;
        }
        if (iLIZ == 30) {
            Context context3 = this.LIZIZ;
            C20782516Ea.LIZIZ(context3, context3.getResources().getString(R.string.__res_0x7f113bb4), this.LIZIZ.getResources().getString(R.string.__res_0x7f113bb3), new ACListenerS569S0100000_51(this, 6), new ACListenerS209S0000000_42(2));
        } else {
            if (iLIZ != 40) {
                return;
            }
            Context context4 = this.LIZIZ;
            C20782516Ea.LIZIZ(context4, context4.getResources().getString(R.string.__res_0x7f113bb4), this.LIZIZ.getResources().getString(R.string.__res_0x7f113bb2), new ACListenerS211S0000000_51(1), new ACListenerS209S0000000_42(3));
        }
    }

    public C2348771Gq8(Context context, InterfaceC2348781Gq9 interfaceC2348781Gq9) {
        this.LIZIZ = context;
        this.LIZ = interfaceC2348781Gq9;
    }
}
