package X;

import Y.ARunnableS376S0100000_40;
import android.text.TextUtils;
import com.ss.android.ugc.aweme.video.preload.VideoCachePreloader;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import java.lang.ref.Reference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

/* renamed from: X.13UT, reason: invalid class name */
/* loaded from: classes36.dex */
public class C13UT implements InterfaceC20059713Ua {
    public final /* synthetic */ VideoCachePreloader LIZ;

    public C13UT(VideoCachePreloader videoCachePreloader) {
        this.LIZ = videoCachePreloader;
    }

    public final void LIZJ(C13UV c13uv) {
        int i;
        C13UU c13uu;
        List<C13UU> list;
        String str = c13uv.LIZ;
        if (str != null && c13uv.LIZJ >= 0 && (i = c13uv.LIZIZ) > 0) {
            if (c13uv.LIZLLL == 0) {
                c13uv.LIZLLL = 1L;
            }
            VideoCachePreloader videoCachePreloader = this.LIZ;
            videoCachePreloader.LIZLLL += i;
            videoCachePreloader.LIZJ = i / (c13uv.LIZLLL / 1000000.0d);
            C13UU c13uu2 = videoCachePreloader.LJIILL;
            if (c13uu2 == null || !TextUtils.equals(c13uu2.LIZ, str)) {
                VideoCachePreloader videoCachePreloader2 = this.LIZ;
                String str2 = c13uv.LIZ;
                videoCachePreloader2.getClass();
                if (!TextUtils.isEmpty(str2) && (list = videoCachePreloader2.LJIIIZ.get(str2)) != null && list.size() > 0) {
                    c13uu = list.get(list.size() - 1);
                } else {
                    c13uu = null;
                }
                videoCachePreloader2.LJIILL = c13uu;
            }
            C13UU c13uu3 = this.LIZ.LJIILL;
            if (c13uu3 == null) {
                return;
            }
            C13UX c13ux = new C13UX();
            c13ux.LIZ = c13uv.LIZIZ;
            c13ux.LIZIZ = c13uv.LIZJ;
            if (c13uu3.LIZIZ == null) {
                c13uu3.LIZIZ = new ArrayList<>();
            }
            ArrayList<C13UX> arrayList = c13uu3.LIZIZ;
            if (arrayList != null) {
                arrayList.add(c13ux);
            }
            List<C13UV> arrayList2 = this.LIZ.LJIIIIZZ.get(c13uv.LIZ);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList<>();
                this.LIZ.LJIIIIZZ.put(c13uv.LIZ, arrayList2);
            }
            arrayList2.add(c13uv);
        }
    }

    public final void LIZ(int i, int i2, String str) {
        C20059413Tx.LIZIZ().isDebug();
        Iterator it = ((CopyOnWriteArrayList) this.LIZ.LJIIJJI).iterator();
        while (it.hasNext()) {
            InterfaceC20053613Rr interfaceC20053613Rr = (InterfaceC20053613Rr) ((Reference) it.next()).get();
            if (interfaceC20053613Rr != null) {
                interfaceC20053613Rr.onDownloadProgress(str, i, i2);
            }
        }
    }

    /* JADX WARN: Type inference failed for: r3v2, types: [X.13TS] */
    public final void LIZIZ(int i, long j, long j2) {
        long j3 = j;
        if (i > 0) {
            PlayerSettingCenter playerSettingCenter = PlayerSettingCenter.INSTANCE;
            if (playerSettingCenter.getOpenInternetSpeedFilterSwitch() && (i < playerSettingCenter.getInternetSpeedFilterMinValue() || i > 20971520)) {
                return;
            }
            if (j3 > 0 && this.LIZ.LJ.getExperiment().VideoNetworkSpeedAlgorithmExperiment() == 2) {
                this.LIZ.LJ.getSpeedManager().LIZ();
                return;
            }
            if (this.LIZ.LJ.getExperiment().VideoDownloadSpeedCostTimeExperiment() != 1) {
                j3 = j2;
            }
            if (j3 <= 0) {
                return;
            }
            double d = i;
            this.LIZ.LJ.getSpeedManager().monitorVideoSpeed((8.0d * d) / (j3 / 1000.0d), d, j3);
            Integer refreshInterval = this.LIZ.LJ.getMLServiceSpeedModel().getRefreshInterval();
            if (refreshInterval != null) {
                VideoCachePreloader videoCachePreloader = this.LIZ;
                if (videoCachePreloader.LIZ == null) {
                    videoCachePreloader.LIZ = new C0H4O(this.LIZ.LJ.getSpeedManager(), refreshInterval.intValue()) { // from class: X.13TS
                        public CallbackRunnable _d_p;

                        {
                            super(new ARunnableS376S0100000_40(c13rt, 26), i);
                        }
                    };
                }
                C13TS c13ts = this.LIZ.LIZ;
                if (!c13ts.d) {
                    c13ts.c.post(c13ts);
                    c13ts.d = true;
                } else {
                    c13ts.e = true;
                }
            }
            C20059413Tx.LIZIZ().isDebug();
        }
    }
}
