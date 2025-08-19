package Y;

import X.C13J7;
import X.C13S7;
import X.C20098613dl;
import X.C20112713g2;
import X.C20114313gI;
import X.C21628419dv;
import X.InterfaceC1689710txm;
import com.ss.android.ugc.aweme.components.video.playbox.VideoEventReporter;
import com.ss.android.ugc.aweme.feed.model.Aweme;
import com.ss.android.ugc.aweme.feed.model.Video;
import com.ss.android.ugc.aweme.feed.model.VideoUrlModel;
import com.ss.android.ugc.aweme.feed.snapshot.SnapShotPlayer;
import com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.videoview.SurfaceViewWrapper;
import java.util.HashMap;
import java.util.concurrent.Callable;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Unit;
import org.json.JSONObject;

/* loaded from: classes36.dex */
public class ACallableS33S1200000_40 implements Callable {
    public final int $t;
    public Object l1;
    public Object l2;
    public String s0;

    @Override // java.util.concurrent.Callable
    public final Object call() {
        switch (this.$t) {
            case 0:
                return call$0(this);
            case 1:
                return call$1(this);
            case 2:
                return call$2(this);
            case 3:
                return call$3(this);
            case 4:
                return call$4(this);
            case 5:
                return call$5(this);
            default:
                return null;
        }
    }

    public static final Object call$3(ACallableS33S1200000_40 aCallableS33S1200000_40) {
        SnapShotPlayer.LIZLLL((Aweme) aCallableS33S1200000_40.l1, (SurfaceViewWrapper) aCallableS33S1200000_40.l2, aCallableS33S1200000_40.s0);
        return Unit.INSTANCE;
    }

    public static final Object call$2(ACallableS33S1200000_40 aCallableS33S1200000_40) {
        C21628419dv c21628419dv = (C21628419dv) aCallableS33S1200000_40.l1;
        c21628419dv.LJIILIIL((Aweme) aCallableS33S1200000_40.l2, c21628419dv.LIZIZ, aCallableS33S1200000_40.s0);
        return null;
    }

    public static final Object call$4(ACallableS33S1200000_40 aCallableS33S1200000_40) {
        long duration;
        HashMap<String, Object> mapOnReportPlayResponse;
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = (ISimPlayer.IVideoInfoProvider) aCallableS33S1200000_40.l1;
        String str = aCallableS33S1200000_40.s0;
        InterfaceC1689710txm interfaceC1689710txm = (InterfaceC1689710txm) aCallableS33S1200000_40.l2;
        HashMap map = new HashMap();
        if (iVideoInfoProvider != null) {
            duration = iVideoInfoProvider.getDuration(str);
        } else {
            duration = -1;
        }
        map.put("vduration", Long.valueOf(duration));
        BusinessType businessType = BusinessType.DEFAULT;
        if (interfaceC1689710txm != null && (mapOnReportPlayResponse = interfaceC1689710txm.onReportPlayResponse(str)) != null && !mapOnReportPlayResponse.isEmpty()) {
            map.putAll(mapOnReportPlayResponse);
        }
        IEventBusinessParamsSupplier iEventBusinessParamsSupplier = (IEventBusinessParamsSupplier) InjectedConfigManager.getConfig(IEventBusinessParamsSupplier.class);
        if (iEventBusinessParamsSupplier != null) {
            map.putAll(iEventBusinessParamsSupplier.getVideoPlayRequestResponseInfo(str, null));
        }
        return map;
    }

    public static final Object call$5(ACallableS33S1200000_40 aCallableS33S1200000_40) {
        long duration;
        HashMap<String, Object> mapOnReportPlayResponse;
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = (ISimPlayer.IVideoInfoProvider) aCallableS33S1200000_40.l1;
        String str = aCallableS33S1200000_40.s0;
        InterfaceC1689710txm interfaceC1689710txm = (InterfaceC1689710txm) aCallableS33S1200000_40.l2;
        HashMap map = new HashMap();
        if (iVideoInfoProvider != null) {
            duration = iVideoInfoProvider.getDuration(str);
        } else {
            duration = -1;
        }
        map.put("vduration", Long.valueOf(duration));
        BusinessType businessType = BusinessType.DEFAULT;
        if (interfaceC1689710txm != null && (mapOnReportPlayResponse = interfaceC1689710txm.onReportPlayResponse(str)) != null && !mapOnReportPlayResponse.isEmpty()) {
            map.putAll(mapOnReportPlayResponse);
        }
        IEventBusinessParamsSupplier iEventBusinessParamsSupplier = (IEventBusinessParamsSupplier) InjectedConfigManager.getConfig(IEventBusinessParamsSupplier.class);
        if (iEventBusinessParamsSupplier != null) {
            map.putAll(iEventBusinessParamsSupplier.getVideoPlayRequestResponseInfo(str, null));
        }
        return map;
    }

    public static final Object call$0(ACallableS33S1200000_40 aCallableS33S1200000_40) {
        VideoUrlModel playAddr;
        Video video;
        boolean zOptBoolean = ((JSONObject) aCallableS33S1200000_40.l1).optBoolean("is_super_resolution");
        long jOptLong = ((JSONObject) aCallableS33S1200000_40.l1).optLong("play_bitrate");
        C20114313gI c20114313gI = new C20114313gI(0);
        c20114313gI.LIZ.LIZLLL = ((VideoEventReporter) aCallableS33S1200000_40.l2).j;
        c20114313gI.LIZ.LJ = C13J7.LIZ().LJJJJZ();
        Aweme aweme = ((VideoEventReporter) aCallableS33S1200000_40.l2).b;
        if (aweme != null && (video = aweme.getVideo()) != null) {
            playAddr = video.getPlayAddr();
        } else {
            playAddr = null;
        }
        long jLIZLLL = C13S7.LIZLLL(playAddr);
        C20112713g2 c20112713g2 = c20114313gI.LIZ;
        c20112713g2.LIZ = jLIZLLL;
        c20112713g2.LIZIZ = zOptBoolean ? 1 : 0;
        c20112713g2.LJFF = jOptLong;
        int iLJI = ((VideoEventReporter) aCallableS33S1200000_40.l2).LJI(aCallableS33S1200000_40.s0);
        C20112713g2 c20112713g22 = c20114313gI.LIZ;
        c20112713g22.LIZJ = iLJI;
        c20112713g22.LIZ(1, "EnableIesRouteExperiment");
        ConcurrentHashMap<String, Object> concurrentHashMap = ((VideoEventReporter) aCallableS33S1200000_40.l2).e;
        if (concurrentHashMap != null) {
            for (String str : concurrentHashMap.keySet()) {
                Object obj = concurrentHashMap.get(str);
                if (obj != null) {
                    c20112713g22.LJI.put(str, obj);
                }
            }
        }
        C20098613dl.LIZJ.LIZJ(aCallableS33S1200000_40.s0, c20112713g22);
        return Unit.INSTANCE;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:33:0x00e3  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object call$1(Y.ACallableS33S1200000_40 r8) {
        /*
            Method dump skipped, instructions count: 242
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: Y.ACallableS33S1200000_40.call$1(Y.ACallableS33S1200000_40):java.lang.Object");
    }

    public ACallableS33S1200000_40(Object obj, Object obj2, String str, int i) {
        this.$t = i;
        this.l1 = obj;
        this.l2 = obj2;
        this.s0 = str;
    }

    public ACallableS33S1200000_40(ISimPlayer.IVideoInfoProvider iVideoInfoProvider, String str, BusinessType businessType, InterfaceC1689710txm interfaceC1689710txm, int i) {
        this.$t = i;
        this.l1 = iVideoInfoProvider;
        this.s0 = str;
        this.l2 = interfaceC1689710txm;
    }
}
