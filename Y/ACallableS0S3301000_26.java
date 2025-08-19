package Y;

import X.C1014600cOt;
import X.C1141020fgn;
import X.C1196330h80;
import X.C1196360h83;
import X.C1196370h84;
import X.C1196380h85;
import X.C1196550h8M;
import X.C1196620h8T;
import X.InterfaceC970420bFd;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.search.common.result.ribbon.ECSearchResultFeedbackPresenter$preHandleFeelGood$1;
import com.ss.android.ugc.aweme.util.CountDownTimer;
import java.util.concurrent.Callable;
import kotlin.Unit;

/* loaded from: classes20.dex */
public class ACallableS0S3301000_26 implements Callable {
    public final int $t;
    public int i6;
    public Object l3;
    public Object l4;
    public Object l5;
    public String s0;
    public String s1;
    public String s2;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            default:
                return null;
        }
    }

    public static final Object call$1(ACallableS0S3301000_26 aCallableS0S3301000_26) throws Throwable {
        String str;
        try {
            C1014600cOt c1014600cOt = C1196550h8M.f.get(aCallableS0S3301000_26.s0);
            if (c1014600cOt != null) {
                final String str2 = c1014600cOt.LIZIZ;
                String str3 = aCallableS0S3301000_26.s1;
                if (str3 != null && (str = aCallableS0S3301000_26.s2) != null) {
                    C1196550h8M.g.put(str2, new C1196620h8T(str3, str));
                }
                int i = aCallableS0S3301000_26.i6;
                if (i != 0) {
                    if (i == 1) {
                        C1196550h8M c1196550h8M = C1196550h8M.a;
                        final LifecycleOwner lifecycleOwner = (LifecycleOwner) aCallableS0S3301000_26.l4;
                        final String str4 = aCallableS0S3301000_26.s0;
                        final InterfaceC970420bFd interfaceC970420bFd = (InterfaceC970420bFd) aCallableS0S3301000_26.l3;
                        c1196550h8M.getClass();
                        lifecycleOwner.getLifecycle().addObserver(c1196550h8M);
                        CountDownTimer countDownTimer = C1196550h8M.b;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        C1196550h8M.b = new CountDownTimer(2000L, 1000L, new C1141020fgn() { // from class: X.0h8V
                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                            public final void onFinish() throws Throwable {
                                InterfaceC970420bFd interfaceC970420bFd2 = interfaceC970420bFd;
                                C1196550h8M.a.LJIIJ(str4, str2, interfaceC970420bFd2, lifecycleOwner, null);
                            }
                        });
                        CountDownTimer countDownTimer2 = C1196550h8M.b;
                        if (countDownTimer2 != null) {
                            countDownTimer2.start();
                        }
                    }
                } else {
                    C1196550h8M.a.LJIIJ(aCallableS0S3301000_26.s0, str2, (InterfaceC970420bFd) aCallableS0S3301000_26.l3, (LifecycleOwner) aCallableS0S3301000_26.l4, (C1196380h85) aCallableS0S3301000_26.l5);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.ut.SearchFeelGoodUtils$callInBackGround$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
        }
        return Unit.INSTANCE;
    }

    public static final Object call$0(ACallableS0S3301000_26 aCallableS0S3301000_26) throws Throwable {
        String str;
        try {
            C1196330h80 c1196330h80 = C1196370h84.d.get(aCallableS0S3301000_26.s0);
            if (c1196330h80 != null) {
                final String str2 = c1196330h80.LIZIZ;
                String str3 = aCallableS0S3301000_26.s1;
                if (str3 != null && (str = aCallableS0S3301000_26.s2) != null) {
                    C1196370h84.e.put(str2, new C1196360h83(str3, str));
                }
                int i = aCallableS0S3301000_26.i6;
                if (i != 0) {
                    if (i == 1) {
                        C1196370h84 c1196370h84 = C1196370h84.a;
                        final LifecycleOwner lifecycleOwner = (LifecycleOwner) aCallableS0S3301000_26.l4;
                        final String str4 = aCallableS0S3301000_26.s0;
                        final InterfaceC970420bFd interfaceC970420bFd = (InterfaceC970420bFd) aCallableS0S3301000_26.l3;
                        c1196370h84.getClass();
                        lifecycleOwner.getLifecycle().addObserver(c1196370h84);
                        CountDownTimer countDownTimer = C1196370h84.f;
                        if (countDownTimer != null) {
                            countDownTimer.cancel();
                        }
                        C1196370h84.f = new CountDownTimer(2000L, 1000L, new C1141020fgn() { // from class: X.0h82
                            @Override // com.ss.android.ugc.aweme.util.CountDownTimer.CountDownTimerListener
                            public final void onFinish() throws Throwable {
                                InterfaceC970420bFd interfaceC970420bFd2 = interfaceC970420bFd;
                                C1196370h84.a.LIZ(str4, str2, interfaceC970420bFd2, lifecycleOwner, null);
                            }
                        });
                        CountDownTimer countDownTimer2 = C1196370h84.f;
                        if (countDownTimer2 != null) {
                            countDownTimer2.start();
                        }
                    }
                } else {
                    C1196370h84.a.LIZ(aCallableS0S3301000_26.s0, str2, (InterfaceC970420bFd) aCallableS0S3301000_26.l3, (LifecycleOwner) aCallableS0S3301000_26.l4, (C1196380h85) aCallableS0S3301000_26.l5);
                }
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.sea.com.res.rib.ECSearchFeelGoodUtils$callInBackGround$1", "cal", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
        return Unit.INSTANCE;
    }

    public ACallableS0S3301000_26(int i, Fragment fragment, ECSearchResultFeedbackPresenter$preHandleFeelGood$1 eCSearchResultFeedbackPresenter$preHandleFeelGood$1, C1196380h85 c1196380h85, String str, String str2, int i2) {
        this.$t = i2;
        this.s0 = "search_goods";
        this.s1 = str;
        this.s2 = str2;
        this.i6 = i;
        this.l3 = eCSearchResultFeedbackPresenter$preHandleFeelGood$1;
        this.l4 = fragment;
        this.l5 = c1196380h85;
    }

    public ACallableS0S3301000_26(int i, LifecycleOwner lifecycleOwner, InterfaceC970420bFd interfaceC970420bFd, C1196380h85 c1196380h85, String str, String str2, String str3, int i2) {
        this.$t = i2;
        this.s0 = str;
        this.s1 = str2;
        this.s2 = str3;
        this.i6 = i;
        this.l3 = interfaceC970420bFd;
        this.l4 = lifecycleOwner;
        this.l5 = c1196380h85;
    }
}
