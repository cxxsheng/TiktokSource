package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.forest.chain.fetchers.GeckoXAdapter;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.unicom.online.account.shield.ResultListener;
import com.unicom.online.account.shield.UniAccountHelper;

/* renamed from: X.0Vb5, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C804920Vb5 extends AbstractC804890Vb2 {
    public final C0VYL LIZIZ;
    public boolean LIZJ;

    @Override // X.AbstractC804890Vb2
    public final String LJIILL() {
        return "cu_config";
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // X.AbstractC804890Vb2
    public final void LJIIIZ(C805000VbD<?> c805000VbD) {
        C0VIV c0viv;
        String str;
        C0V1B c0v1b;
        String str2;
        String str3;
        this.LIZJ = true;
        if (c805000VbD != null && (c0viv = c805000VbD.LIZ) != null) {
            T t2 = c805000VbD.LIZIZ;
            if (t2 instanceof C805020VbF) {
                C805020VbF c805020VbF = (C805020VbF) t2;
                c0v1b = c805020VbF.LIZ;
                str = c805020VbF.LIZIZ;
                str2 = c805020VbF.LIZJ;
            } else {
                str = null;
                if (!(t2 instanceof C0V1B)) {
                    return;
                }
                c0v1b = (C0V1B) t2;
                str2 = null;
            }
            if (c0v1b != null) {
                c0viv.LJ(c0v1b);
                if (c0v1b.LJIIIIZZ == 1) {
                    str3 = "one_click_number_request_response";
                } else {
                    str3 = "one_click_login_token_response";
                }
                LJIIJ(str3, C0V1G.LIZIZ(LIZLLL(), false, c0v1b.LIZJ, c0v1b.LIZLLL, LJFF(str), null, "china_unicom", str, str2, c0v1b.LJII, c805000VbD.LIZ));
            }
        }
    }

    public C804920Vb5(InterfaceC804880Vb1 interfaceC804880Vb1, C0VYL c0vyl) {
        super(interfaceC804880Vb1);
        this.LIZIZ = c0vyl;
        UniAccountHelper.getInstance().init(LIZLLL(), c0vyl.LIZ);
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZ(int i, C0VIV c0viv) {
        TransmitHandler handler;
        this.LIZJ = false;
        if (!LJI()) {
            LJIIJJI("unicom", null, null, i, "one_click_login_token_response", 2, c0viv);
            return;
        }
        if (this.LIZIZ == null) {
            if (c0viv != null) {
                c0viv.LJ(C0V1G.LIZLLL(i, 2, "-3", "sdk_init_error", null));
            }
            LJIIJ("one_click_login_token_response", C0V1G.LIZIZ(LIZLLL(), false, "-3", "sdk_init_error", 0L, null, "china_unicom", null, null, i, c0viv));
            return;
        }
        long jLJFF = LJFF(null);
        C805000VbD c805000VbD = new C805000VbD(c0viv, C0V1G.LIZLLL(i, 3, "-4", "cu_request_time_out", null));
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 != null && (handler = interfaceC804880Vb1.getHandler()) != null) {
            handler.postDelayed(new RunnableC805010VbE(this, c805000VbD), jLJFF);
        }
        LJIIJ("one_click_login_token_send", C0V1G.LJ(LIZLLL(), "china_unicom", null, null, i, c0viv));
        LJIILLIIL((int) jLJFF, i, c0viv, "one_click_login_token_response", null, null);
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZIZ(int i, C0VIV c0viv) {
        TransmitHandler handler;
        this.LIZJ = false;
        if (!LJI()) {
            LJIIJJI("unicom", null, null, i, "one_click_validate_token_response", 2, c0viv);
            return;
        }
        System.currentTimeMillis();
        if (this.LIZIZ == null) {
            c0viv.LJ(C0V1G.LIZLLL(i, 2, "-3", "sdk_init_error", null));
            LJIIJ("one_click_login_token_response", C0V1G.LIZIZ(LIZLLL(), false, "-3", "sdk_init_error", 0L, null, "china_unicom", null, null, i, c0viv));
            return;
        }
        LJIIJ("one_click_validate_token_send", C0V1G.LJ(LIZLLL(), "china_unicom", null, null, i, c0viv));
        long jLJFF = LJFF(null);
        C805000VbD c805000VbD = new C805000VbD(c0viv, C0V1G.LIZLLL(i, 3, "-4", "cu_request_time_out", null));
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 != null && (handler = interfaceC804880Vb1.getHandler()) != null) {
            handler.postDelayed(new RunnableC805010VbE(this, c805000VbD), jLJFF);
        }
        LJIIJ("one_click_validate_token_response", C0V1G.LJ(LIZLLL(), "china_unicom", null, null, i, c0viv));
        LJIILLIIL((int) jLJFF, i, c0viv, "one_click_validate_token_response", null, null);
    }

    @Override // X.InterfaceC804870Vb0
    public final void LIZJ(String str, String str2, int i, C0VIV c0viv) {
        TransmitHandler handler;
        boolean z = false;
        this.LIZJ = false;
        if (this.LIZIZ == null) {
            if (c0viv != null) {
                c0viv.LJ(C0V1G.LIZLLL(i, 1, "-3", "sdk_init_error", null));
            }
            LJIIJ("one_click_number_request_response", C0V1G.LIZIZ(LIZLLL(), false, "-3", "sdk_init_error", 0L, null, "china_unicom", str, str2, i, c0viv));
            return;
        }
        if (!LJI()) {
            LJIIJJI("unicom", str, str2, i, "one_click_number_request_response", 1, c0viv);
            return;
        }
        if (i == 1 || i == 3) {
            z = true;
        }
        if (LJII(true) && !z) {
            LJIIL("unicom", str, str2, i, c0viv);
            return;
        }
        long jLJFF = LJFF(str);
        C805020VbF c805020VbF = new C805020VbF();
        c805020VbF.LIZIZ = str;
        c805020VbF.LIZJ = str2;
        c805020VbF.LIZ = C0V1G.LIZLLL(i, 3, "-4", "cu_request_time_out", null);
        C805000VbD c805000VbD = new C805000VbD(c0viv, c805020VbF);
        InterfaceC804880Vb1 interfaceC804880Vb1 = this.LIZ;
        if (interfaceC804880Vb1 != null && (handler = interfaceC804880Vb1.getHandler()) != null) {
            handler.postDelayed(new RunnableC805010VbE(this, c805000VbD), jLJFF);
        }
        LJIIJ("one_click_number_request_send", C0V1G.LJ(LIZLLL(), "china_unicom", str, str2, i, c0viv));
        LJIILLIIL((int) jLJFF, i, c0viv, "one_click_number_request_response", str, str2);
    }

    public final void LJIILLIIL(int i, final int i2, final C0VIV c0viv, final String str, final String str2, final String str3) {
        final long jCurrentTimeMillis = System.currentTimeMillis();
        try {
            UniAccountHelper.getInstance().cuGetToken(i, new ResultListener() { // from class: X.0Vb3
                /* JADX WARN: Removed duplicated region for block: B:45:0x0104  */
                /* JADX WARN: Removed duplicated region for block: B:47:0x011e  */
                @Override // com.unicom.online.account.shield.ResultListener
                /*
                    Code decompiled incorrectly, please refer to instructions dump.
                    To view partially-correct add '--show-bad-code' argument
                */
                public final void onResult(java.lang.String r28) {
                    /*
                        Method dump skipped, instructions count: 312
                        To view this dump add '--comments-level debug' option
                    */
                    throw new UnsupportedOperationException("Method not decompiled: X.C804900Vb3.onResult(java.lang.String):void");
                }
            });
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.sd.ac.pla.onekey.carrier.ChinaUnionService", "getCuPhoneAndAccessCode", "java/lang/Exception", ProfileManager.VERSION);
            if ("one_click_number_request_response".equals(str)) {
                LJIILIIL(GeckoXAdapter.INVALID_BUCKET_ID, e.getMessage(), null, "unicom", str2, str3, i2, 1, System.currentTimeMillis() - jCurrentTimeMillis, null, c0viv);
            } else {
                LJIILIIL(GeckoXAdapter.INVALID_BUCKET_ID, e.getMessage(), null, "unicom", str2, str3, i2, 2, System.currentTimeMillis() - jCurrentTimeMillis, null, c0viv);
            }
        }
    }
}
