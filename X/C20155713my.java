package X;

import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.keva.Keva;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.scene.Scene;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.aweme.lego.experiment.PageSessionHandleDelay;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* renamed from: X.13my, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public class C20155713my {
    public boolean LIZ;
    public String LIZIZ;
    public String LIZJ;
    public boolean LIZLLL;
    public boolean LJ;
    public long LJFF;
    public long LJI;
    public float LJII;
    public int LJIIIIZZ;
    public int LJIIJJI;
    public C20155813mz LJIILIIL;
    public final /* synthetic */ C20038013Lr LJIILLIIL;
    public long LJIIIZ = -1;
    public int LJIIJ = -1;
    public long LJIIL = -1;
    public final List<C20155813mz> LJIILJJIL = new ArrayList();
    public final RunnableC20156513n6 LJIILL = new Runnable() { // from class: X.13n6
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            this.a.LIZLLL();
        }
    };

    public final void LJFF() {
        if (this.LIZ) {
            LIZJ();
            this.LJIIIIZZ = 0;
            this.LJIIJ = -1;
            this.LJIIJJI = 0;
            this.LJIIL = -1L;
            LIZIZ();
            ((ArrayList) this.LJIILJJIL).clear();
            this.LIZ = false;
        }
    }

    public final void LIZJ() {
        QmiHandler.removeMessages2(this.LJIILLIIL.LJIIIZ, 1);
        QmiHandler.removeCallbacks2(this.LJIILLIIL.LJIIIZ, this.LJIILL);
        QmiHandler.removeMessages2(this.LJIILLIIL.LJIIIZ, 2);
        this.LJI = 0L;
        this.LJII = 0.0f;
        this.LJIILIIL = null;
    }

    public final void LIZLLL() {
        this.LJIILLIIL.getClass();
        if (!this.LIZ) {
            return;
        }
        boolean zLIZIZ = C20151413mH.LIZIZ(this.LJIILLIIL.LJIIJJI);
        if (!C20153713me.LIZIZ()) {
            if (zLIZIZ) {
                LJFF();
                return;
            }
            try {
                this.LJII += C20161313ns.LIZJ(this.LJIILLIIL.LJIIJJI);
                this.LJI++;
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.s.a.u.aw.pow.app1.pow1", "stcusta5", "java/lang/Exception", ProfileManager.VERSION);
            }
        } else if (zLIZIZ) {
            this.LJII = -1.0f;
        } else {
            float f = this.LJII;
            if (f != -1.0f) {
                try {
                    this.LJII = f + C20161313ns.LIZJ(this.LJIILLIIL.LJIIJJI);
                    this.LJI++;
                } catch (Exception e2) {
                    CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.pow.app1.pow1", "stcusta5", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
        this.LJIILLIIL.LJIIIZ.postDelayed(this.LJIILL, PageSessionHandleDelay.DEFAULT);
    }

    public final void LIZIZ() {
        if (((ArrayList) this.LJIILJJIL).size() == 0) {
            return;
        }
        Iterator it = ((ArrayList) this.LJIILJJIL).iterator();
        while (it.hasNext()) {
            C20155813mz c20155813mz = (C20155813mz) it.next();
            this.LJIILLIIL.getClass();
            C1289540jYL c1289540jYL = new C1289540jYL();
            c1289540jYL.LIZIZ(Scene.SCENE_SERVICE, c20155813mz.LIZ);
            String strSubstring = c20155813mz.LIZJ;
            if (strSubstring.lastIndexOf(".") > 0) {
                strSubstring = strSubstring.substring(strSubstring.lastIndexOf(".") + 1);
            }
            c1289540jYL.LIZIZ("activity", strSubstring);
            c1289540jYL.LIZ(Float.valueOf(c20155813mz.LIZLLL), "current");
            c1289540jYL.LIZ(Float.valueOf(c20155813mz.LJ), "battery_temperature");
            c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJFF), "thermal_status");
            c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJI), "extra_thermal_status");
            c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJII), "cpu_usage");
            c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJIIIIZZ), "cpu_speed");
            c1289540jYL.LIZIZ("sub_scene", c20155813mz.LIZIZ);
            c1289540jYL.LIZIZ("extra_info", c20155813mz.LJIILL);
            c1289540jYL.LIZ(Float.valueOf(c20155813mz.LJIILLIIL), "power_anxiety");
            if (C20153713me.LIZIZ()) {
                c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJIIIZ), "is_charging");
                c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJIIJ), "is_first_charging");
                c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJIIJJI), "battery_level");
                c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJIIL), "session_time");
                c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJIILIIL), "battery_level_delta");
                c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJIILJJIL), "power_save_mode");
                c1289540jYL.LIZIZ("power_save_mode_reason", c20155813mz.LJIIZILJ);
            }
            if (C20153713me.LIZJ()) {
                c1289540jYL.LIZ(Long.valueOf(c20155813mz.LJIJ), "power_detail_duration");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJIJI), "power_detail_total");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJIJJ), "power_detail_audio");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJIJJLI), "power_detail_ble");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJIL), "power_detail_camera");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJJ), "power_detail_cpu");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJJI), "power_detail_display");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJJIFFI), "power_detail_gps");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJJII), "power_detail_modem");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJJIII), "power_detail_sensor");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJJIIJ), "power_detail_wifi");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJJIIJZLJL), "power_detail_gpu");
                c1289540jYL.LIZ(Double.valueOf(c20155813mz.LJJIIZ), "power_detail_others");
            }
            c1289540jYL.LIZ(Integer.valueOf(c20155813mz.LJJIIZI), "report_source");
            for (Map.Entry<String, Object> entry : c20155813mz.LJJIJ.entrySet()) {
                c1289540jYL.LIZ(entry.getValue(), entry.getKey());
            }
            TrackerAttributionWrapper.mobClickHelperOnEventV3("prf_power_sample_report", c1289540jYL.LIZJ(), "com.ss.android.ugc.aweme.power.applog.PowerLogger", "com.ss.android.ugc.aweme.power.applog.PowerLogger", "sendAppLog", "(Lcom/ss/android/ugc/aweme/power/applog/PowerLogger$PowerCollectionInfo;)V", "0");
        }
        ((ArrayList) this.LJIILJJIL).clear();
    }

    /* JADX WARN: Type inference failed for: r0v2, types: [X.13n6] */
    public C20155713my(C20038013Lr c20038013Lr) {
        this.LJIILLIIL = c20038013Lr;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:9:0x0023  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LIZ(X.C20155813mz r8) {
        /*
            r7 = this;
            boolean r0 = X.C20153713me.LIZLLL()
            if (r0 == 0) goto L39
            X.13Lr r0 = r7.LJIILLIIL
            X.136d r0 = r0.LJIIIIZZ
            X.136g r6 = r0.getResult()
            if (r6 == 0) goto L41
            float r0 = r6.LIZLLL
            double r0 = (double) r0
        L13:
            r4 = 4652007308841189376(0x408f400000000000, double:1000.0)
            double r0 = r0 * r4
            long r2 = java.lang.Math.round(r0)
            double r0 = (double) r2
            double r0 = r0 / r4
            r8.LJIIIIZZ = r0
            if (r6 != 0) goto L35
            X.13Lr r0 = r7.LJIILLIIL
            X.0jM6 r0 = r0.LJII
            double r0 = r0.LJIIL()
        L2b:
            double r0 = r0 * r4
            long r2 = java.lang.Math.round(r0)
            double r0 = (double) r2
            double r0 = r0 / r4
            r8.LJII = r0
            return
        L35:
            float r0 = r6.LIZJ
            double r0 = (double) r0
            goto L2b
        L39:
            X.13Lr r0 = r7.LJIILLIIL
            X.0jM6 r0 = r0.LJII
            r0.LJIIJJI()
            r6 = 0
        L41:
            X.13Lr r0 = r7.LJIILLIIL
            X.0jM6 r0 = r0.LJII
            double r0 = r0.LJIIIZ()
            goto L13
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C20155713my.LIZ(X.13mz):void");
    }

    public final void LJ(long j, String str, String str2, boolean z, boolean z2) {
        if (str != null && str2 != null && j > 0) {
            if (C20151413mH.LIZIZ(this.LJIILLIIL.LJIIJJI) && !C20153713me.LIZIZ()) {
                return;
            }
            if (this.LIZ) {
                if (str.equals(this.LIZIZ) && str2.equals(this.LIZJ)) {
                    return;
                }
                if (C20153713me.LIZIZ()) {
                    if ("background".equals(str)) {
                        this.LJIIL = System.currentTimeMillis();
                    } else if ("background".equals(this.LIZIZ) && this.LJIIL > 0 && System.currentTimeMillis() - this.LJIIL > 30000) {
                        this.LJIIIIZZ = 0;
                        this.LJIIJ = -1;
                        this.LJIIJJI = 0;
                        this.LJIIL = -1L;
                    }
                }
                LIZJ();
            }
            if (!"background".equals(str) && this.LJIIJ == -1) {
                this.LJIIJ = this.LJIILLIIL.LJII.getBatteryLevel();
            }
            if (C20153713me.LIZJ() && !"background".equals(str) && this.LJIIIZ == -1) {
                Keva keva = this.LJIILLIIL.LJIILL;
                if (keva != null) {
                    keva.getLong("power_stat_time", 0L);
                }
                this.LJIIIZ = 0L;
            }
            this.LIZIZ = str;
            this.LIZJ = str2;
            this.LIZLLL = z;
            this.LJ = z2;
            this.LJFF = j;
            this.LIZ = true;
            this.LJIILIIL = new C20155813mz(str, str2);
            if (!"background".equals(this.LIZIZ)) {
                synchronized (C1095130eUm.class) {
                    Iterator it = ((ArrayList) C1095130eUm.LIZ).iterator();
                    while (it.hasNext()) {
                        ((InterfaceC1095140eUn) it.next()).onStart();
                    }
                }
            }
            if (this.LIZLLL) {
                LIZLLL();
            }
            if (this.LJ) {
                if (C20153713me.LIZLLL()) {
                    this.LJIILLIIL.LJIIIIZZ.getResult();
                } else {
                    this.LJIILLIIL.LJII.LJIIJJI();
                }
            }
            long j2 = this.LJFF;
            if (j2 > 0) {
                this.LJIILLIIL.LJIIIZ.sendEmptyMessageDelayed(1, j2);
            }
            C20038013Lr c20038013Lr = this.LJIILLIIL;
            long j3 = c20038013Lr.LJFF;
            if (j3 > 0) {
                c20038013Lr.LJIIIZ.sendEmptyMessageDelayed(2, j3);
            }
        }
    }
}
