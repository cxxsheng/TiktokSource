package X;

import android.app.NotificationChannel;
import com.bytedance.android.service.manager.push.interfaze.IMultiProcessEventSenderService;
import com.bytedance.android.service.manager.push.monitor.IMultiProcessMonitor;
import com.bytedance.android.service.manager.push.monitor.IPushSdkMonitorService;
import com.bytedance.push.MultiProcessEventSenderService;
import com.bytedance.push.client.intelligence.ClientIntelligenceServiceImpl;
import com.bytedance.push.event.sync.SignalReportServiceImpl;
import com.bytedance.push.interfaze.IClientIntelligenceService;
import com.bytedance.push.monitor.MultiProcessMonitor;
import com.bytedance.push.monitor.PushSdkMonitorServiceImpl;
import com.bytedance.push.notification.PushMsgHandler;
import com.ss.android.message.util.ToolUtils;
import java.util.Map;

/* renamed from: X.0HZ3, reason: invalid class name */
/* loaded from: classes3.dex */
public final class C0HZ3 implements InterfaceC447380HZl {
    public static final C0HZ3 LJIJJLI = new C0HZ3();
    public final C447270HZa LIZ = new InterfaceC450600Hex() { // from class: X.0HZa
        @Override // X.InterfaceC450600Hex
        public final boolean debug() {
            return C0HZA.LIZ;
        }

        @Override // X.InterfaceC450600Hex
        public final void d(String str) {
            C0HZA.LIZIZ("push_proc_stat", str);
        }
    };
    public volatile C447790HaQ LIZIZ;
    public volatile C0HYD LIZJ;
    public volatile C0HZC LIZLLL;
    public volatile C0HZ2 LJ;
    public volatile C447780HaP LJFF;
    public volatile PushMsgHandler LJI;
    public volatile InterfaceC447840HaV LJII;
    public volatile C0HZT LJIIIIZZ;
    public volatile MultiProcessEventSenderService LJIIIZ;
    public volatile ClientIntelligenceServiceImpl LJIIJ;
    public volatile C0HZ1 LJIIJJI;
    public volatile C449670HdS LJIIL;
    public volatile MultiProcessMonitor LJIILIIL;
    public volatile C443820HLt LJIILJJIL;
    public volatile SignalReportServiceImpl LJIILL;
    public volatile PushSdkMonitorServiceImpl LJIILLIIL;
    public volatile C447930Hae LJIIZILJ;
    public volatile C440790HAc LJIJ;
    public volatile C0HZ6 LJIJI;
    public volatile C0HAV LJIJJ;

    public static InterfaceC447840HaV LJIIZILJ() {
        return LJIJJLI.LJI();
    }

    public static InterfaceC440940HAr LJIJ() {
        return LJIJJLI.LJIIJJI();
    }

    public static C0HK3 LJIJI() {
        return LJIJJLI.LIZJ().LJIIL;
    }

    public final IClientIntelligenceService LIZ() {
        if (this.LJIIJ == null) {
            synchronized (this) {
                if (this.LJIIJ == null) {
                    this.LJIIJ = new ClientIntelligenceServiceImpl(LIZJ().LIZ);
                }
            }
        }
        return this.LJIIJ;
    }

    public final Map<String, String> LIZIZ() {
        if (this.LIZJ == null) {
            synchronized (this) {
                if (this.LIZJ == null) {
                    this.LIZJ = new C0HYD(LIZJ());
                }
            }
        }
        return this.LIZJ.LIZ();
    }

    public final C447790HaQ LIZJ() {
        if (this.LIZIZ == null) {
            synchronized (this) {
                if (this.LIZIZ == null) {
                    this.LIZIZ = C447790HaQ.LJJJJIZL;
                }
            }
        }
        return this.LIZIZ;
    }

    public final InterfaceC447350HZi LIZLLL() {
        if (this.LJIJI == null) {
            synchronized (this) {
                if (this.LJIJI == null) {
                    this.LJIJI = new C0HZ6();
                }
            }
        }
        return this.LJIJI;
    }

    public final InterfaceC447330HZg LJ() {
        if (this.LJIIZILJ == null) {
            synchronized (this) {
                if (this.LJIIZILJ == null) {
                    this.LJIIZILJ = new C447930Hae();
                }
            }
        }
        return this.LJIIZILJ;
    }

    public final InterfaceC443840HLv LJFF() {
        if (this.LJIILJJIL == null) {
            synchronized (this) {
                if (this.LJIILJJIL == null) {
                    this.LJIILJJIL = new C443820HLt();
                }
            }
        }
        return this.LJIILJJIL;
    }

    public final IMultiProcessEventSenderService LJII() {
        if (this.LJIIIZ == null) {
            synchronized (this) {
                if (this.LJIIIZ == null) {
                    this.LJIIIZ = new MultiProcessEventSenderService();
                }
            }
        }
        return this.LJIIIZ;
    }

    public final IMultiProcessMonitor LJIIIIZZ() {
        if (this.LJIILIIL == null) {
            synchronized (this) {
                if (this.LJIILIIL == null) {
                    this.LJIILIIL = new MultiProcessMonitor();
                }
            }
        }
        return this.LJIILIIL;
    }

    public final InterfaceC447340HZh LJIIIZ() {
        if (this.LIZLLL == null) {
            synchronized (this) {
                if (this.LIZLLL == null) {
                    this.LIZLLL = new C0HZC(this);
                }
            }
        }
        return this.LIZLLL;
    }

    public final InterfaceC447160HYp LJIIJ() {
        if (this.LJIIJJI == null) {
            synchronized (this) {
                if (this.LJIIJJI == null) {
                    this.LJIIJJI = new C0HZ1(LIZJ().LIZ);
                }
            }
        }
        return this.LJIIJJI;
    }

    public final InterfaceC440940HAr LJIIJJI() {
        if (this.LJI == null) {
            synchronized (this) {
                if (this.LJI == null) {
                    this.LJI = new PushMsgHandler(LIZJ());
                }
            }
        }
        return this.LJI;
    }

    public final InterfaceC447360HZj LJIIL() {
        if (this.LJIIIIZZ == null) {
            synchronized (this) {
                if (this.LJIIIIZZ == null) {
                    this.LJIIIIZZ = new C0HZT(LIZJ().LIZ);
                }
            }
        }
        return this.LJIIIIZZ;
    }

    public final IPushSdkMonitorService LJIILIIL() {
        if (this.LJIILLIIL == null) {
            synchronized (this) {
                if (this.LJIILLIIL == null) {
                    this.LJIILLIIL = new PushSdkMonitorServiceImpl();
                }
            }
        }
        return this.LJIILLIIL;
    }

    public final C0HZ2 LJIILJJIL() {
        if (this.LJ == null) {
            synchronized (this) {
                if (this.LJ == null) {
                    this.LJ = new C0HZ2();
                }
            }
        }
        return this.LJ;
    }

    public final InterfaceC450070He6 LJIILL() {
        if (this.LJIILL == null) {
            synchronized (this) {
                if (this.LJIILL == null) {
                    this.LJIILL = new SignalReportServiceImpl();
                }
            }
        }
        return this.LJIILL;
    }

    public final C0HAZ LJIILLIIL() {
        if (this.LJIJJ == null) {
            synchronized (this) {
                if (this.LJIJJ == null) {
                    this.LJIJJ = new C0HAV();
                }
            }
        }
        return this.LJIJJ;
    }

    public static C447780HaP LJIJJ() {
        C0HZ3 c0hz3 = LJIJJLI;
        if (c0hz3.LJFF == null) {
            synchronized (c0hz3) {
                if (c0hz3.LJFF == null) {
                    c0hz3.LJFF = new C447780HaP(c0hz3.LJIILJJIL(), c0hz3.LJIIJJI(), c0hz3.LIZJ());
                }
            }
        }
        return c0hz3.LJFF;
    }

    public final InterfaceC447840HaV LJI() {
        if (this.LJII == null) {
            synchronized (this) {
                if (this.LJII == null) {
                    if (ToolUtils.LJJIFFI(LIZJ().LIZ)) {
                        this.LJII = new C0HI7();
                    } else {
                        this.LJII = new InterfaceC447840HaV() { // from class: X.0HZb
                            @Override // X.InterfaceC447840HaV
                            public final void LIZIZ(int i, String str) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LIZJ(int i, boolean z) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJFF(String str, boolean z) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJII() {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIIIIZZ(String str) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIIJJI() {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIILIIL(long j) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIILL(int i) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIILLIIL(NotificationChannel notificationChannel) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIIZILJ(int i) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIJ(int i, int i2, String str, String str2) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIJI(int i, int i2, String str, String str2) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIJJLI() {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void LJIL(int i, int i2) {
                            }

                            @Override // X.InterfaceC447840HaV
                            public final void init() {
                            }
                        };
                    }
                }
            }
        }
        return this.LJII;
    }
}
