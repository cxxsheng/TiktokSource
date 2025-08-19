package X;

import com.bytedance.android.gamecp.download.event.AdEventHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import org.json.JSONException;

/* renamed from: X.11Yq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes35.dex */
public final class C19562111Yq implements InterfaceC19563511Ze {
    public final /* synthetic */ InterfaceC19563511Ze LIZ;
    public final /* synthetic */ C11YZ LIZIZ;

    @Override // X.InterfaceC19563511Ze
    public final void onGranted() {
        this.LIZ.onGranted();
    }

    @Override // X.InterfaceC19563511Ze
    public final void onDenied(final String str) {
        C19567811aL c19567811aL = C19565611Zz.LIZ;
        final InterfaceC19564511Zo interfaceC19564511Zo = (InterfaceC19564511Zo) C19565611Zz.LIZIZ(InterfaceC19564511Zo.class);
        C19550011Tz.LJIIIIZZ().LIZ.post(new Runnable() { // from class: X.11Yp
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() throws JSONException {
                InterfaceC19564511Zo interfaceC19564511Zo2 = interfaceC19564511Zo;
                if (interfaceC19564511Zo2 != null) {
                    interfaceC19564511Zo2.LIZ(1, C11XO.LIZ(), this.c.LIZIZ.LIZIZ.LIZ, "您已禁止使用存储权限，请授权后再下载", 1);
                }
                AdEventHandler adEventHandler = C19531211Mt.LIZ;
                long j = this.c.LIZIZ.LIZ;
                adEventHandler.getClass();
                AdEventHandler.LJIIIIZZ(j, 1, null, false);
                this.c.LIZ.onDenied(str);
            }
        });
    }

    public C19562111Yq(C11YZ c11yz, C19563011Yz c19563011Yz) {
        this.LIZIZ = c11yz;
        this.LIZ = c19563011Yz;
    }
}
