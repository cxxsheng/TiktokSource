package Y;

import X.C0IOH;
import X.C13BB;
import X.C13US;
import X.C13XX;
import X.C200028138d;
import X.C200034138j;
import X.C200039138o;
import X.C20052813Rj;
import X.C20059413Tx;
import X.C20063513Vm;
import X.C20076813aF;
import X.C20149013lt;
import X.C20149213lv;
import X.C20149313lw;
import X.C20161813nx;
import X.C20177813qX;
import X.C903810ZQy;
import X.InterfaceC200033138i;
import X.InterfaceC20053613Rr;
import X.InterfaceC20093313cu;
import X.InterfaceC20178913qi;
import android.app.Activity;
import android.content.Context;
import android.os.Handler;
import android.view.Surface;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.jarvis.experiencemap.grading.LoadLevel;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.legoImp.inflate.BaseX2CParallelInflate;
import com.ss.android.ugc.aweme.player.sdk.PlayerLog;
import com.ss.android.ugc.aweme.video.preload.enginepreloader.EnginePreloader;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.videoview.SurfaceViewWrapper;
import com.ss.ttvideoengine.PreLoaderItemCallBackInfo;
import com.ss.ttvideoengine.model.IVideoModel;
import com.ss.ttvideoengine.model.VideoModel;
import com.ss.ttvideoengine.model.VideoRef;
import java.lang.ref.Reference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;

/* loaded from: classes36.dex */
public class ARunnableS90S0300000_40 implements Runnable {
    public final int $t;
    public Object l0;
    public Object l1;
    public Object l2;

    public static final void run$0(ARunnableS90S0300000_40 aRunnableS90S0300000_40) {
        ((BaseX2CParallelInflate) aRunnableS90S0300000_40.l0).lambda$inflate$1((Context) aRunnableS90S0300000_40.l1, (Activity) aRunnableS90S0300000_40.l2);
    }

    @Override // java.lang.Runnable
    public final void run() {
        switch (this.$t) {
            case 0:
                run$0(this);
                break;
            case 1:
                run$1(this);
                break;
            case 2:
                run$2(this);
                break;
            case 3:
                run$3(this);
                break;
            case 4:
                run$4(this);
                break;
            case 5:
                run$5(this);
                break;
            case 6:
                run$6(this);
                break;
        }
    }

    public String toString() {
        return this.$t + "_" + super.toString();
    }

    public static final void run$2(ARunnableS90S0300000_40 aRunnableS90S0300000_40) {
        C20076813aF c20076813aF = (C20076813aF) aRunnableS90S0300000_40.l0;
        InterfaceC20093313cu interfaceC20093313cu = (InterfaceC20093313cu) aRunnableS90S0300000_40.l1;
        Surface surface = (Surface) aRunnableS90S0300000_40.l2;
        c20076813aF.getClass();
        if (C13XX.LIZLLL(interfaceC20093313cu.LIZ())) {
            c20076813aF.a.setSurface(surface);
            c20076813aF.a.LJIIJ(surface);
        }
        if (c20076813aF.a.b != null && PlayerSettingCenter.isEnableCallStartAfterSetSurfaceForColdBoot().booleanValue()) {
            c20076813aF.a.b.start();
        }
    }

    public static final void run$4(ARunnableS90S0300000_40 aRunnableS90S0300000_40) {
        C20161813nx c20161813nx = (C20161813nx) aRunnableS90S0300000_40.l0;
        LoadLevel loadLevel = (LoadLevel) aRunnableS90S0300000_40.l1;
        LoadLevel loadLevel2 = (LoadLevel) aRunnableS90S0300000_40.l2;
        Iterator it = ((CopyOnWriteArrayList) c20161813nx.LJ).iterator();
        while (it.hasNext()) {
            C13BB c13bb = (C13BB) it.next();
            String str = c20161813nx.LIZ;
            c20161813nx.LIZLLL.getType();
            c13bb.LIZ(str, loadLevel, loadLevel2, "EMA");
        }
    }

    public static final void run$1(ARunnableS90S0300000_40 aRunnableS90S0300000_40) {
        final C20149213lv c20149213lv = (C20149213lv) aRunnableS90S0300000_40.l0;
        final C20149013lt c20149013lt = (C20149013lt) aRunnableS90S0300000_40.l1;
        final C20149313lw c20149313lw = (C20149313lw) aRunnableS90S0300000_40.l2;
        c20149213lv.getClass();
        if (!c20149013lt.LIZLLL()) {
            c20149313lw.LJI = "eupf connect info is valid";
            c20149013lt.LIZLLL = null;
            c20149313lw.LIZ().LIZ();
            return;
        }
        c20149313lw.LJII++;
        String strLIZIZ = c20149013lt.LIZIZ();
        HashMap map = new HashMap();
        map.put("x-ttnet-protocol-handler", ProfileManager.VERSION);
        map.put("x-ttnet-action-dns-query-host", strLIZIZ.trim());
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C20059413Tx.LIZIZ().getAppID());
        sb.append("");
        map.put("x-ttnet-action-dns_query-sdk-id", StringBuilderCache.release(sb));
        map.put("x-ttnet-dns-config", "{\"get_alias\":1}");
        c20149313lw.LJI = "start dns query";
        C20063513Vm.LJII().LJFF("https://dns-query", map, null, 0, new C13US() { // from class: X.13ls
            /* JADX WARN: Removed duplicated region for block: B:29:0x0096  */
            @Override // X.C13US
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct add '--show-bad-code' argument
            */
            public final void LIZ(org.json.JSONObject r9, java.util.Map<java.lang.String, java.lang.String> r10, com.ss.android.ugc.aweme.player.sdk.api.INetClient.NetError r11) {
                /*
                    Method dump skipped, instructions count: 302
                    To view this dump add '--comments-level debug' option
                */
                throw new UnsupportedOperationException("Method not decompiled: X.C20148913ls.LIZ(org.json.JSONObject, java.util.Map, com.ss.android.ugc.aweme.player.sdk.api.INetClient$NetError):void");
            }
        }, true);
    }

    public static final void run$3(ARunnableS90S0300000_40 aRunnableS90S0300000_40) {
        String videoRefStr;
        EnginePreloader enginePreloader = (EnginePreloader) aRunnableS90S0300000_40.l0;
        PreLoaderItemCallBackInfo preLoaderItemCallBackInfo = (PreLoaderItemCallBackInfo) aRunnableS90S0300000_40.l1;
        C20052813Rj c20052813Rj = (C20052813Rj) aRunnableS90S0300000_40.l2;
        int i = EnginePreloader.LJJIIJZLJL;
        enginePreloader.getClass();
        IVideoModel iVideoModel = c20052813Rj.LJFF;
        boolean z = false;
        if (iVideoModel instanceof C0IOH) {
            videoRefStr = ((C0IOH) iVideoModel).getVideoRefStr(2);
        } else {
            videoRefStr = "";
            if (iVideoModel instanceof VideoModel) {
                VideoRef videoRef = ((VideoModel) iVideoModel).getVideoRef();
                if (videoRef != null) {
                    videoRefStr = videoRef.mVideoId;
                }
                z = true;
            }
        }
        if (preLoaderItemCallBackInfo.getKey() == 9) {
            Iterator it = ((CopyOnWriteArrayList) enginePreloader.LJ).iterator();
            while (it.hasNext()) {
                InterfaceC20053613Rr interfaceC20053613Rr = (InterfaceC20053613Rr) ((Reference) it.next()).get();
                if (interfaceC20053613Rr != null) {
                    interfaceC20053613Rr.onAllUrlInvalid(videoRefStr, z);
                }
            }
        }
    }

    public static final void run$5(ARunnableS90S0300000_40 aRunnableS90S0300000_40) {
        C20177813qX c20177813qX = (C20177813qX) aRunnableS90S0300000_40.l0;
        Handler handler = (Handler) aRunnableS90S0300000_40.l1;
        InterfaceC20178913qi interfaceC20178913qi = (InterfaceC20178913qi) aRunnableS90S0300000_40.l2;
        if (c20177813qX.LJ.get() != null) {
            if (PlayerLog.LIZ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("refreshSurfaceDirectly, before, nativeObject = ");
                sb.append(SurfaceViewWrapper.LJJIIJZLJL(c20177813qX.LJ.get().getHolder().getSurface()));
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb));
            }
            C903810ZQy.LIZ(c20177813qX.LJ.get());
            if (PlayerLog.LIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("refreshSurfaceDirectly, after, nativeObject = ");
                sb2.append(SurfaceViewWrapper.LJJIIJZLJL(c20177813qX.LJ.get().getHolder().getSurface()));
                PlayerLog.LIZIZ("SurfaceView", StringBuilderCache.release(sb2));
            }
            if (handler == null) {
                interfaceC20178913qi.LIZ();
            } else {
                handler.post(new ARunnableS376S0100000_40(interfaceC20178913qi, 33));
            }
        }
    }

    public static final void run$6(ARunnableS90S0300000_40 aRunnableS90S0300000_40) {
        long jCurrentTimeMillis;
        boolean z;
        C200034138j c200034138j = (C200034138j) aRunnableS90S0300000_40.l0;
        float[] fArr = (float[]) aRunnableS90S0300000_40.l1;
        float[] fArr2 = (float[]) aRunnableS90S0300000_40.l2;
        c200034138j.getClass();
        if (C200039138o.LIZ) {
            jCurrentTimeMillis = System.currentTimeMillis();
        } else {
            jCurrentTimeMillis = 0;
        }
        InterfaceC200033138i interfaceC200033138i = c200034138j.LIZ.LIZLLL;
        if (interfaceC200033138i != null && interfaceC200033138i.isReady()) {
            z = true;
        } else {
            z = false;
        }
        if (C200039138o.LIZ) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("HARService predictRun begin canRun:");
            sb.append(z);
            sb.append(" >>>>");
            StringBuilderCache.release(sb);
        }
        if (z) {
            c200034138j.LIZ.LIZLLL.LIZ(fArr, new C200028138d(c200034138j, jCurrentTimeMillis, fArr2));
        } else {
            c200034138j.LIZ.LJIIIZ(false, -2, null, null, null);
            c200034138j.LIZ.getClass();
        }
        if (C200039138o.LIZ) {
            long jCurrentTimeMillis2 = System.currentTimeMillis() - jCurrentTimeMillis;
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("HARService predictRun end1 canRun:");
            sb2.append(z);
            sb2.append(" cost:");
            sb2.append(jCurrentTimeMillis2);
            sb2.append(" <<<<");
            StringBuilderCache.release(sb2);
        }
    }

    public ARunnableS90S0300000_40(Object obj, Object obj2, Object obj3, int i) {
        this.$t = i;
        this.l0 = obj;
        this.l1 = obj2;
        this.l2 = obj3;
    }

    public ARunnableS90S0300000_40(C20161813nx c20161813nx, LoadLevel loadLevel, LoadLevel loadLevel2, double d, double d2, int i) {
        this.$t = i;
        this.l0 = c20161813nx;
        this.l1 = loadLevel;
        this.l2 = loadLevel2;
    }
}
