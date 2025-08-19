package X;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.webx.seclink.SecLinkFacade;
import com.bytedance.webx.seclink.setting.DefaultSettings;
import com.bytedance.webx.seclink.util.ReportUtil;
import com.ss.android.ugc.aweme.keva.KevaSpAopHook;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.reflect.KProperty;
import org.json.JSONException;

/* renamed from: X.0qt7, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes26.dex */
public final class C1571500qt7 {
    public static volatile C1571500qt7 LJIIL;
    public int LIZ;
    public final Set<String> LIZIZ;
    public int LIZJ;
    public int LIZLLL;
    public int LJ;
    public SharedPreferences LJFF;
    public C1557320qWF LJI;
    public C1557320qWF LJII;
    public final C1557320qWF LJIIIIZZ;
    public final Map<String, C1571600qtH> LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;

    public static C1571500qt7 LIZJ() {
        if (LJIIL == null) {
            synchronized (C1571500qt7.class) {
                if (LJIIL == null) {
                    LJIIL = new C1571500qt7();
                }
            }
        }
        return LJIIL;
    }

    public final C1557320qWF LIZIZ() {
        C1557320qWF c1557320qWF = this.LJI;
        if (c1557320qWF != null && c1557320qWF.LIZ != null) {
            return c1557320qWF;
        }
        C1557320qWF c1557320qWF2 = this.LJII;
        if (c1557320qWF2 != null && c1557320qWF2.LIZ != null) {
            return c1557320qWF2;
        }
        return this.LJIIIIZZ;
    }

    public C1571500qt7() {
        DefaultSettings.LIZLLL.getClass();
        Lazy lazy = DefaultSettings.LIZJ;
        KProperty[] kPropertyArr = DefaultSettings.LIZ;
        C1557320qWF c1557320qWF = (C1557320qWF) lazy.getValue();
        this.LJIIIIZZ = c1557320qWF;
        this.LJIIIZ = new HashMap();
        this.LJIIJ = false;
        this.LJIIJJI = false;
        HashSet hashSet = new HashSet();
        this.LIZIZ = hashSet;
        hashSet.add("http");
        hashSet.add("https");
        LJI(c1557320qWF);
    }

    public final long LJ() {
        long j;
        C1571620qtJ c1571620qtJ;
        C1557320qWF c1557320qWFLIZIZ;
        C1571620qtJ c1571620qtJ2;
        if (SecLinkFacade.LIZIZ != null && (c1557320qWFLIZIZ = LIZIZ()) != null && (c1571620qtJ2 = c1557320qWFLIZIZ.LIZ) != null && c1571620qtJ2.LJFF) {
            j = SecLinkFacade.LIZIZ.LJII;
        } else {
            C1557320qWF c1557320qWFLIZIZ2 = LIZIZ();
            if (c1557320qWFLIZIZ2 != null && (c1571620qtJ = c1557320qWFLIZIZ2.LIZ) != null) {
                j = (long) (c1571620qtJ.LJI * 1000.0d);
            } else {
                j = 500;
            }
        }
        return Math.min(Math.max(0L, j), 1500L);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0030  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.String LJFF() {
        /*
            r3 = this;
            X.0qWF r0 = r3.LIZIZ()
            if (r0 == 0) goto L30
            X.0qtJ r0 = r0.LIZ
            if (r0 == 0) goto L30
            java.util.List<java.lang.String> r2 = r0.LJIIIIZZ
            if (r2 == 0) goto L30
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L30
            int r1 = r3.LIZLLL
            int r0 = r2.size()
            int r1 = r1 % r0
            java.lang.Object r1 = r2.get(r1)
            java.lang.String r1 = (java.lang.String) r1
        L23:
            boolean r0 = android.text.TextUtils.isEmpty(r1)
            if (r0 == 0) goto L2f
            X.0qW1 r0 = com.bytedance.webx.seclink.SecLinkFacade.LIZIZ
            if (r0 == 0) goto L32
            java.lang.String r1 = r0.LJFF
        L2f:
            return r1
        L30:
            r1 = 0
            goto L23
        L32:
            java.lang.String r1 = ""
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1571500qt7.LJFF():java.lang.String");
    }

    public final void LJIIJ() throws JSONException {
        C1571620qtJ c1571620qtJ;
        List<String> list;
        int i;
        C1557320qWF c1557320qWFLIZIZ = LIZIZ();
        if (c1557320qWFLIZIZ != null && (c1571620qtJ = c1557320qWFLIZIZ.LIZ) != null && (list = c1571620qtJ.LJIIIIZZ) != null) {
            ArrayList arrayList = (ArrayList) list;
            if (arrayList.size() > 0 && (i = this.LIZLLL) > 0 && i % arrayList.size() == 0) {
                C1571430qt0.LIZJ("SettingManager");
                ReportUtil.LJIIIIZZ("host_schedule");
                this.LJ = 0;
                LJIIIIZZ();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0047  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIIIIZZ() {
        /*
            r6 = this;
            boolean r0 = r6.LJIIJJI
            if (r0 == 0) goto L5
            return
        L5:
            r0 = 1
            r6.LJIIJJI = r0
            X.0qWF r0 = r6.LIZIZ()
            if (r0 == 0) goto L47
            X.0qtJ r0 = r0.LIZ
            if (r0 == 0) goto L47
            java.util.List<java.lang.String> r2 = r0.LJII
            if (r2 == 0) goto L47
            java.util.ArrayList r2 = (java.util.ArrayList) r2
            boolean r0 = r2.isEmpty()
            if (r0 != 0) goto L47
            int r1 = r6.LIZJ
            int r0 = r2.size()
            int r1 = r1 % r0
            java.lang.Object r5 = r2.get(r1)
            java.lang.String r5 = (java.lang.String) r5
        L2b:
            long r3 = java.lang.System.currentTimeMillis()
            X.0qt9 r2 = new X.0qt9
            java.util.Map r1 = X.C1557310qWE.LIZ()
            X.0qtM r0 = new X.0qtM
            r0.<init>(r6, r3, r5)
            r2.<init>(r5, r1, r0)
            X.0qqx r0 = X.C1557220qW5.LIZ
            com.ss.android.ugc.bytex.async.stack.TransmitHandler r0 = r0.LIZIZ
            if (r0 == 0) goto L46
            r0.post(r2)
        L46:
            return
        L47:
            r5 = 0
            goto L2b
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C1571500qt7.LJIIIIZZ():void");
    }

    public final void LJIIIZ() {
        SharedPreferences sharedPreferences = this.LJFF;
        if (sharedPreferences == null || !sharedPreferences.getBoolean("need_update_setting", false)) {
            C1557320qWF c1557320qWF = this.LJII;
            if (c1557320qWF != null) {
                C1571630qtK c1571630qtK = c1557320qWF.LIZJ;
                if (c1571630qtK == null || (c1571630qtK.LIZ && c1571630qtK.LIZJ)) {
                    Map<String, C1571600qtH> map = c1557320qWF.LIZIZ;
                    if (map == null || ((HashMap) map).size() <= 0) {
                        return;
                    }
                    Iterator it = ((HashMap) this.LJII.LIZIZ).keySet().iterator();
                    while (it.hasNext()) {
                        C1571600qtH c1571600qtH = (C1571600qtH) ((HashMap) this.LJII.LIZIZ).get(it.next());
                        if (c1571600qtH == null || (c1571600qtH.LIZIZ && c1571600qtH.LIZLLL)) {
                        }
                    }
                    return;
                }
            } else {
                return;
            }
        }
        this.LJ = 0;
        LJIIIIZZ();
    }

    public static boolean LJII(String str) {
        C1557320qWF c1557320qWFLIZIZ = LIZJ().LIZIZ();
        if (c1557320qWFLIZIZ != null && c1557320qWFLIZIZ.LIZ != null) {
            C1571600qtH c1571600qtHLIZLLL = LIZJ().LIZLLL(str);
            if (c1571600qtHLIZLLL != null) {
                return c1571600qtHLIZLLL.LIZIZ;
            }
            if (!c1557320qWFLIZIZ.LIZJ.LIZ) {
                return false;
            }
            return true;
        }
        return true;
    }

    public final C1571600qtH LIZLLL(String str) {
        C1571600qtH c1571600qtH;
        C1557320qWF c1557320qWFLIZIZ;
        Map<String, C1571600qtH> map;
        Map<String, C1571600qtH> map2 = this.LJIIIZ;
        if (map2 != null && !((HashMap) map2).isEmpty()) {
            c1571600qtH = (C1571600qtH) ((HashMap) this.LJIIIZ).get(str);
            if (c1571600qtH != null) {
                return c1571600qtH;
            }
        } else {
            c1571600qtH = null;
        }
        if (!TextUtils.isEmpty(str) && (c1557320qWFLIZIZ = LIZIZ()) != null && (map = c1557320qWFLIZIZ.LIZIZ) != null && !((HashMap) map).isEmpty()) {
            return (C1571600qtH) ((HashMap) c1557320qWFLIZIZ.LIZIZ).get(str);
        }
        return c1571600qtH;
    }

    public final void LJI(C1557320qWF c1557320qWF) {
        C1571620qtJ c1571620qtJ;
        C1571620qtJ c1571620qtJ2;
        C1557320qWF c1557320qWFLIZIZ = LIZIZ();
        if ((c1557320qWFLIZIZ == null || (c1571620qtJ2 = c1557320qWFLIZIZ.LIZ) == null || !c1571620qtJ2.LJFF) && c1557320qWF != null && (c1571620qtJ = c1557320qWF.LIZ) != null) {
            int i = c1571620qtJ.LIZJ;
            long j = c1571620qtJ.LIZLLL * 1000;
            long j2 = c1571620qtJ.LJ * 1000;
            if (i > 0) {
                C1571530qtA.LJII = i;
            }
            if (j > 0) {
                C1571530qtA.LJIIIIZZ = j;
            }
            if (j2 > 0) {
                C1571530qtA.LJIIIZ = j2;
            }
        }
    }

    public final void LIZ(Object obj, String str) {
        try {
            if (this.LJFF == null) {
                this.LJFF = KevaSpAopHook.getSharedPreferences(SecLinkFacade.LIZ, "sec_link_config", 0);
            }
            if (this.LJFF != null && obj != null && !TextUtils.isEmpty(str)) {
                SharedPreferences.Editor editorEdit = this.LJFF.edit();
                if (obj instanceof String) {
                    editorEdit.putString(str, (String) obj);
                } else if (obj instanceof Boolean) {
                    editorEdit.putBoolean(str, ((Boolean) obj).booleanValue());
                } else if (obj instanceof Integer) {
                    editorEdit.putInt(str, ((Integer) obj).intValue());
                }
                editorEdit.commit();
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.webx.sec1.set.set13", "cacheConfig", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
        }
    }
}
