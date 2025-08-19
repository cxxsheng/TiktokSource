package X;

import com.bytedance.lynx.webview.TTWebSdk;
import com.ss.android.ugc.aweme.account.log.AccountLog;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import java.util.HashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.ranges.RangesKt___RangesKt;

/* renamed from: X.0VDd, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes13.dex */
public final class C798300VDd {
    public static boolean LJIILJJIL = true;
    public long LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public C798320VDf LIZLLL;
    public C798060VCf LJ;
    public C798330VDg LJFF;
    public C798340VDh LJI;
    public boolean LJII;
    public boolean LJIIIIZZ;
    public String LJIIIZ;
    public String LJIIJ;
    public C793650Uy0 LJIIJJI;
    public long LJIIL;
    public long LJIILIIL;

    public final void LIZIZ() {
        this.LIZ = 0L;
        this.LIZLLL = null;
        this.LJ = null;
        this.LJFF = null;
        this.LJI = null;
        this.LIZIZ = false;
        this.LIZJ = false;
        this.LJII = false;
        this.LJIIIIZZ = false;
        this.LJIIJJI = null;
        this.LJIIL = 0L;
        this.LJIILIIL = 0L;
        this.LJIIJ = null;
    }

    public final void LIZJ() {
        long jCurrentTimeMillis;
        if (this.LIZIZ) {
            this.LJII = true;
            if (this.LIZJ) {
                jCurrentTimeMillis = -1;
            } else {
                jCurrentTimeMillis = System.currentTimeMillis() - this.LIZ;
            }
            this.LJIILIIL = jCurrentTimeMillis;
            if (this.LJIIIIZZ) {
                LJI();
            }
        }
    }

    public final void LIZLLL() {
        C798330VDg c798330VDg;
        if (this.LIZIZ && (c798330VDg = this.LJFF) != null) {
            c798330VDg.LIZJ = ((System.currentTimeMillis() - this.LIZ) - c798330VDg.LIZIZ) - c798330VDg.LIZ;
        }
    }

    public final void LJFF() {
        C798340VDh c798340VDh;
        if (this.LIZIZ && (c798340VDh = this.LJI) != null) {
            c798340VDh.LIZIZ = (System.currentTimeMillis() - this.LIZ) - c798340VDh.LIZ;
        }
    }

    public final void LIZ() {
        LIZIZ();
        this.LIZ = System.currentTimeMillis();
        this.LIZLLL = new C798320VDf(0);
        this.LJ = new C798060VCf(0);
        this.LJFF = new C798330VDg(0);
        this.LJI = new C798340VDh(0);
        this.LIZIZ = true;
    }

    public final void LJI() {
        C793650Uy0 c793650Uy0;
        String str;
        long j;
        long j2;
        long j3;
        int i;
        long j4;
        long j5;
        long j6;
        long j7;
        long j8;
        long j9;
        int i2;
        long j10;
        int i3;
        C798400VDn c798400VDn;
        if (!this.LIZIZ || (c793650Uy0 = this.LJIIJJI) == null || (str = this.LJIIIZ) == null) {
            return;
        }
        C798370VDk c798370VDk = C798360VDj.LIZJ;
        int i4 = 1;
        long j11 = 0;
        if (c798370VDk.LIZIZ && (c798400VDn = c798370VDk.LIZJ) != null && c798400VDn.LIZ == 0) {
            c798400VDn.LIZ = System.currentTimeMillis() - c798370VDk.LIZ;
            Map<String, String> map = c793650Uy0.LIZ;
            Intrinsics.checkNotNullExpressionValue(map, "builder(...)");
            if (c798370VDk.LIZIZ) {
                C793650Uy0 c793650Uy02 = new C793650Uy0();
                c793650Uy02.LJ(new HashMap(map));
                c798370VDk.LIZLLL = c793650Uy02;
            }
        }
        c793650Uy0.LIZIZ(RangesKt___RangesKt.coerceAtLeast(this.LJIILIIL, this.LJIIL), "total_duration");
        c793650Uy0.LIZLLL("login_type", str);
        c793650Uy0.LIZLLL("pre_panel_type", this.LJIIJ);
        C798320VDf c798320VDf = this.LIZLLL;
        if (c798320VDf != null) {
            j = c798320VDf.LIZ;
        } else {
            j = 0;
        }
        c793650Uy0.LIZIZ(j, "begin_to_trust_begin_duration");
        C798320VDf c798320VDf2 = this.LIZLLL;
        if (c798320VDf2 != null) {
            j2 = c798320VDf2.LIZIZ;
        } else {
            j2 = 0;
        }
        c793650Uy0.LIZIZ(j2, "trust_begin_to_response_duration");
        C798320VDf c798320VDf3 = this.LIZLLL;
        if (c798320VDf3 != null) {
            j3 = c798320VDf3.LIZJ;
        } else {
            j3 = 0;
        }
        c793650Uy0.LIZIZ(j3, "trust_response_to_login_show");
        C798320VDf c798320VDf4 = this.LIZLLL;
        int i5 = -1;
        if (c798320VDf4 != null) {
            i = c798320VDf4.LIZLLL;
        } else {
            i = -1;
        }
        c793650Uy0.LIZ(i, "trust_data_is_cache");
        C798060VCf c798060VCf = this.LJ;
        if (c798060VCf != null) {
            j4 = c798060VCf.LIZ;
        } else {
            j4 = 0;
        }
        c793650Uy0.LIZIZ(j4, "begin_to_group_begin_duration");
        C798060VCf c798060VCf2 = this.LJ;
        if (c798060VCf2 != null) {
            j5 = c798060VCf2.LIZIZ;
        } else {
            j5 = 0;
        }
        c793650Uy0.LIZIZ(j5, "group_begin_to_response_duration");
        C798060VCf c798060VCf3 = this.LJ;
        if (c798060VCf3 != null) {
            j6 = c798060VCf3.LIZJ;
        } else {
            j6 = 0;
        }
        c793650Uy0.LIZIZ(j6, "group_response_to_login_show");
        C798330VDg c798330VDg = this.LJFF;
        if (c798330VDg != null) {
            j7 = c798330VDg.LIZ;
        } else {
            j7 = 0;
        }
        c793650Uy0.LIZIZ(j7, "begin_to_carrier_begin_duration");
        C798330VDg c798330VDg2 = this.LJFF;
        if (c798330VDg2 != null) {
            j8 = c798330VDg2.LIZIZ;
        } else {
            j8 = 0;
        }
        c793650Uy0.LIZIZ(j8, "carrier_begin_to_response_duration");
        C798330VDg c798330VDg3 = this.LJFF;
        if (c798330VDg3 != null) {
            j9 = c798330VDg3.LIZJ;
        } else {
            j9 = 0;
        }
        c793650Uy0.LIZIZ(j9, "carrier_response_to_login_show");
        C798330VDg c798330VDg4 = this.LJFF;
        if (c798330VDg4 != null) {
            i2 = c798330VDg4.LIZLLL;
        } else {
            i2 = -1;
        }
        c793650Uy0.LIZ(i2, "carrier_data_is_cache");
        C798340VDh c798340VDh = this.LJI;
        if (c798340VDh != null) {
            j10 = c798340VDh.LIZ;
        } else {
            j10 = 0;
        }
        c793650Uy0.LIZIZ(j10, "begin_to_phone_begin_duration");
        C798340VDh c798340VDh2 = this.LJI;
        if (c798340VDh2 != null) {
            j11 = c798340VDh2.LIZIZ;
        }
        c793650Uy0.LIZIZ(j11, "phone_begin_to_login_show");
        c793650Uy0.LIZ(this.LIZJ ? 1 : 0, "disable_enter_anim");
        c793650Uy0.LIZIZ(this.LJIILIIL, "begin_to_animation_end");
        c793650Uy0.LIZIZ(this.LJIIL, "begin_to_draw_end");
        C798320VDf c798320VDf5 = this.LIZLLL;
        if (c798320VDf5 != null) {
            i3 = c798320VDf5.LJ;
        } else {
            i3 = -1;
        }
        c793650Uy0.LIZ(i3, "trust_user_is_cache");
        C798060VCf c798060VCf4 = this.LJ;
        if (c798060VCf4 != null) {
            i5 = c798060VCf4.LIZLLL;
        }
        c793650Uy0.LIZ(i5, "group_data_is_cache");
        c793650Uy0.LIZLLL("web_view_version", TTWebSdk.getLoadSoVersionCode());
        C797970VBw.LIZ();
        c793650Uy0.LIZ(C797970VBw.LIZIZ, "boot_cnt");
        if (LJIILJJIL) {
            LJIILJJIL = false;
        } else {
            i4 = 0;
        }
        c793650Uy0.LIZ(i4, "is_cold_start");
        TrackerAttributionWrapper.mobClickHelperOnEventV3("login_show_monitor_v2", c793650Uy0.LIZ, "com.ss.android.ugc.aweme.account.monitor.monitorv2.AccountLoginPageShowMonitorV2", "com.ss.android.ugc.aweme.account.monitor.monitorv2.AccountLoginPageShowMonitorV2", "reportLoginPageShowDuration", "()V", "0");
        AccountLog.LIZJ("login_show_monitor_v2", c793650Uy0.LIZ.toString());
        LIZIZ();
    }

    public final void LJ(String loginType, C793650Uy0 builder) {
        Intrinsics.checkNotNullParameter(loginType, "loginType");
        Intrinsics.checkNotNullParameter(builder, "builder");
        if (this.LIZIZ) {
            this.LJIIIIZZ = true;
            this.LJIIIZ = loginType;
            this.LJIIJJI = builder;
            this.LJIIL = System.currentTimeMillis() - this.LIZ;
            if (this.LJII) {
                LJI();
            }
        }
    }
}
