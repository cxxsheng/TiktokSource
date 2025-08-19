package X;

import android.text.TextUtils;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simkit.api.IPlayListener;
import com.ss.android.ugc.aweme.video.preload.IVideoPreloadManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.ExecutorService;
import org.json.JSONObject;

/* renamed from: X.13eQ, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes36.dex */
public final class C20102713eQ extends AbstractC20103013eT {
    public final boolean LJI;
    public String LJII;
    public final C1675980tbd LJIIIZ;
    public final ExecutorService LJIIIIZZ = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThreadPoolLancet_newSingleThreadExecutor();
    public final C20103113eU LJIIJ = new C1312200k8t() { // from class: X.13eU
        @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
        public /* bridge */ /* synthetic */ void onPlayerInternalEvent(String str, int i, JSONObject jSONObject) {
            IPlayListener.CC.$default$onPlayerInternalEvent(this, str, i, jSONObject);
        }

        @Override // X.C1312200k8t, com.ss.android.ugc.aweme.simkit.api.IPlayListener
        public final void onCompleteLoaded(String str, boolean z) {
            List<C702702hy> listLIZIZ;
            String.format("onCompleteLoaded: sourceid:%s, isDash:%s", str, Boolean.valueOf(z));
            if (!((C20103313eW) this.a.LIZ).LIZIZ(str)) {
                return;
            }
            this.a.LJIIJJI(new InterfaceC19899312mi(str, z) { // from class: X.12mh
                public final String LIZ;
                public final boolean LIZIZ;

                public final String toString() {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("CompleteEvent{sourceID='");
                    sb.append(this.LIZ);
                    sb.append('\'');
                    sb.append(", isDash=");
                    sb.append(this.LIZIZ);
                    sb.append('}');
                    return StringBuilderCache.release(sb);
                }

                {
                    this.LIZ = str;
                    this.LIZIZ = z;
                }
            });
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onCompleteLoaded trigger preload, key:");
            sb.append(str);
            StringBuilderCache.release(sb);
            C20102713eQ c20102713eQ = this.a;
            c20102713eQ.getClass();
            ArrayList arrayList = new ArrayList();
            InterfaceC702602hx interfaceC702602hx = c20102713eQ.LJFF;
            if (interfaceC702602hx != null && (listLIZIZ = interfaceC702602hx.LIZIZ()) != null && listLIZIZ.size() > 0) {
                arrayList.addAll(listLIZIZ);
            }
            if (arrayList.isEmpty()) {
                return;
            }
            C20102713eQ c20102713eQ2 = this.a;
            c20102713eQ2.LJII = str;
            c20102713eQ2.LJIIIIZZ.submit(new RunnableC20102613eP(c20102713eQ2, arrayList));
        }
    };
    public final C20103513eY LJIIJJI = new InterfaceC20053613Rr() { // from class: X.13eY
        @Override // X.InterfaceC20053613Rr
        public final /* synthetic */ void onAllUrlInvalid(String str, boolean z) {
        }

        @Override // X.InterfaceC20053613Rr
        public /* bridge */ /* synthetic */ void onLogInfoEvent(long j, long j2, String str) {
            C1024360ced.LIZ(this, j, j2, str);
        }

        @Override // X.InterfaceC20053613Rr
        public /* bridge */ /* synthetic */ void onMdlInternalEvent(int i, JSONObject jSONObject) {
            C1024360ced.LIZIZ(this, i, jSONObject);
        }

        @Override // X.InterfaceC20053613Rr
        public /* bridge */ /* synthetic */ void onStrategyEvent(String str, int i, int i2, String str2) {
            C1024360ced.LIZJ(this, str, i, i2, str2);
        }

        @Override // X.InterfaceC20053613Rr
        public final void onDownloadProgress(String str, long j, long j2) {
            C20102713eQ c20102713eQ = this.a;
            if (!c20102713eQ.LJI) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("onDownloadProgress: not enable preload，return. key:");
                sb.append(str);
                StringBuilderCache.release(sb);
                return;
            }
            if (!((C20103313eW) c20102713eQ.LIZ).LIZIZ(str)) {
                return;
            }
            this.a.LJIIJJI(new C19899412mj(str, j, j2));
            this.a.LJII = str;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("trigger preload, key:");
            sb2.append(str);
            StringBuilderCache.release(sb2);
            this.a.LJIILIIL(j, j2);
        }
    };
    public final IVideoPreloadManager LJ = C13U1.LIZ();
    public final InterfaceC702602hx LJFF = C01VX.LIZ().getConfig().getVideoPreloaderManagerConfig().getPreloadStrategy();

    @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
    public final IPlayListener LIZJ() {
        return this.LJIIJ;
    }

    @Override // X.AbstractC20103013eT
    public final boolean LJIIL() {
        if (C01VX.LIZ().getConfig().getVideoPreloaderManagerConfig().canPreload()) {
            this.LJIIIZ.getClass();
            return true;
        }
        return false;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.13eU] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.13eY] */
    public C20102713eQ(C1675980tbd c1675980tbd) {
        this.LJIIIZ = c1675980tbd;
        boolean zCanPreload = C01VX.LIZ().getConfig().getVideoPreloaderManagerConfig().canPreload();
        this.LJI = zCanPreload;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("preload enable:");
        sb.append(zCanPreload);
        StringBuilderCache.release(sb);
    }

    public final void LJIILIIL(long j, long j2) {
        List<C702702hy> listLIZIZ;
        ArrayList arrayList = new ArrayList();
        InterfaceC702602hx interfaceC702602hx = this.LJFF;
        if (interfaceC702602hx != null && (listLIZIZ = interfaceC702602hx.LIZIZ()) != null && listLIZIZ.size() > 0) {
            arrayList.addAll(listLIZIZ);
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            C702702hy c702702hy = (C702702hy) it.next();
            if (100 * j2 >= c702702hy.LIZ * j) {
                arrayList2.add(c702702hy);
            }
        }
        if (arrayList2.isEmpty()) {
            return;
        }
        this.LJIIIIZZ.submit(new RunnableC20102613eP(this, arrayList2));
    }

    @Override // X.AbstractC20103013eT, X.InterfaceC20103613eZ
    public final void LJI(String str, List<InterfaceC20076613aD> list) {
        InterfaceC20076613aD interfaceC20076613aD;
        List<InterfaceC20079613ah> listLJIIIIZZ;
        SimVideoUrlModel simVideoUrlModelLIZLLL;
        if (this.LJI && list != null && list.size() != 0) {
            boolean z = false;
            if (C01VX.LIZ().getConfig().getVideoPreloaderManagerConfig().enableLoadMorePreload() && (interfaceC20076613aD = ((C20103313eW) this.LIZ).LIZJ) != null && (listLJIIIIZZ = interfaceC20076613aD.LJIIIIZZ()) != null && listLJIIIIZZ.size() != 0 && (simVideoUrlModelLIZLLL = C13ZU.LIZLLL(interfaceC20076613aD, listLJIIIIZZ.get(0))) != null && this.LJ.LJJIIZI(simVideoUrlModelLIZLLL)) {
                List<InterfaceC20076613aD> list2 = ((C20103313eW) this.LIZ).LIZIZ;
                if (list.size() != 0 && list2 != null && list2.size() != 0 && list.size() > list2.size() && TextUtils.equals(list.get(0).getKey(), list2.get(0).getKey())) {
                    z = true;
                }
            }
            this.LJ.LJJIJLIJ(this.LJIIJJI);
            if (z) {
                LJIILIIL(0L, 0L);
            }
        }
    }
}
