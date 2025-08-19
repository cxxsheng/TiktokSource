package X;

import android.app.Application;
import android.os.Environment;
import android.os.StatFs;
import com.GlobalProxyLancet;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import java.lang.ref.Reference;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;

/* renamed from: X.1I33, reason: invalid class name */
/* loaded from: classes49.dex */
public class C1I33 implements C1I35 {
    public final /* synthetic */ C1I3B LIZ;

    public C1I33(C1I3B c1i3b) {
        this.LIZ = c1i3b;
    }

    public final void LIZ(String str) {
        HashMap<String, C1I3C> map;
        C1I3B c1i3b = this.LIZ;
        if (c1i3b.a != null && (map = c1i3b.d) != null) {
            C1I3C c1i3c = map.get(str);
            c1i3b.d.remove(str);
            if (c1i3c != null) {
                C1I3S c1i3s = c1i3c.LJIILIIL;
                c1i3s.LIZ = 0L;
                c1i3s.LIZJ = 0;
                c1i3b.a.remove(c1i3c.LIZ);
                ArrayList<WeakReference<C1I34>> arrayList = c1i3b.b.get(str);
                if (arrayList != null) {
                    Iterator<WeakReference<C1I34>> it = arrayList.iterator();
                    while (it.hasNext()) {
                        C1I34 c1i34 = it.next().get();
                        if (c1i34 != null) {
                            c1i34.onCancel();
                        }
                    }
                }
            }
        }
    }

    public final void LIZLLL(String str) {
        C1I3C c1i3c;
        C1I3B c1i3b = this.LIZ;
        if (c1i3b.a != null && (c1i3c = c1i3b.a.get(str)) != null) {
            c1i3c.LJIILIIL.LIZJ = 2;
            ArrayList<WeakReference<C1I34>> arrayList = c1i3b.b.get(str);
            if (arrayList != null) {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    C1I34 c1i34 = (C1I34) ((Reference) it.next()).get();
                    if (c1i34 != null) {
                        c1i34.LIZJ(c1i3c);
                    }
                }
            }
        }
    }

    public final void LJ(String str) {
        C1I3C c1i3c;
        C1I3B c1i3b = this.LIZ;
        if (c1i3b.a != null && (c1i3c = c1i3b.a.get(str)) != null) {
            c1i3c.LJIILIIL.LIZJ = 3;
            ArrayList<WeakReference<C1I34>> arrayList = c1i3b.b.get(str);
            if (arrayList != null) {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    C1I34 c1i34 = (C1I34) ((Reference) it.next()).get();
                    if (c1i34 != null) {
                        c1i34.LIZLLL(c1i3c);
                    }
                }
            }
        }
    }

    public final void LIZIZ(long j, String str) {
        C1I3C c1i3c;
        C1I3B c1i3b = this.LIZ;
        if (c1i3b.a != null && (c1i3c = c1i3b.a.get(str)) != null) {
            C1I3S c1i3s = c1i3c.LJIILIIL;
            c1i3s.LIZJ = 5;
            if (j > 0) {
                c1i3s.LIZIZ = j;
            }
            c1i3c.LJII();
            ArrayList<WeakReference<C1I34>> arrayList = c1i3b.b.get(str);
            if (arrayList != null) {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    C1I34 c1i34 = (C1I34) ((Reference) it.next()).get();
                    if (c1i34 != null) {
                        c1i34.LIZIZ(c1i3c);
                    }
                }
            }
        }
    }

    public final void LIZJ(String str, int i, float f, long j, long j2) {
        C1I3C c1i3c;
        long jLIZ;
        C1I3B c1i3b = this.LIZ;
        if (c1i3b.a != null && (c1i3c = c1i3b.a.get(str)) != null) {
            c1i3c.LJIILIIL.LIZIZ = j2;
            long j3 = j2 - j;
            Application applicationLIZ = C442650HHg.LIZ();
            if (applicationLIZ != null && Environment.getDataDirectory() != null) {
                try {
                    StatFs statFs = new StatFs(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getFilesDir(applicationLIZ).getParent());
                    jLIZ = C1927707a4.LIZ(statFs) * statFs.getBlockSizeLong();
                } catch (IllegalArgumentException e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ch.rep2.ca.EnvironmentUtils", "gdir2avasi", "java/lang/IllegalArgumentException", ProfileManager.VERSION);
                }
            } else {
                jLIZ = -1;
            }
            if (jLIZ < j3) {
                c1i3b.c.LIZLLL(str);
                c1i3b.LJFF(str, 32);
                return;
            }
            C1I3S c1i3s = c1i3c.LJIILIIL;
            c1i3s.LIZJ = 1;
            c1i3s.LIZ = j;
            c1i3c.LJII();
            ArrayList<WeakReference<C1I34>> arrayList = c1i3b.b.get(str);
            if (arrayList != null) {
                Iterator it = new ArrayList(arrayList).iterator();
                while (it.hasNext()) {
                    C1I34 c1i34 = (C1I34) ((Reference) it.next()).get();
                    if (c1i34 != null) {
                        c1i34.LIZ(c1i3c, f);
                    }
                }
            }
        }
    }
}
