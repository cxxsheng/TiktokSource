package Y;

import X.C13U1;
import X.C20059413Tx;
import X.C20075513a2;
import X.C20089913cM;
import X.InterfaceC1689710txm;
import X.RunnableC20122313ha;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.simkit.api.ISimReporterListener;
import com.ss.android.ugc.aweme.simkit.impl.player.OnUIPlayListenerImpl;
import com.ss.android.ugc.aweme.video.simplayer.IEventBusinessParamsSupplier;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.ugc.playerkit.config.BusinessType;
import com.ss.android.ugc.playerkit.exp.PlayerSettingCenter;
import com.ss.android.ugc.playerkit.injector.InjectedConfigManager;
import com.ss.android.ugc.playerkit.model.Config;
import com.ss.android.ugc.playerkit.model.PlayerFirstFrameEvent;
import com.ss.android.ugc.playerkit.session.SessionManager;
import com.ss.android.ugc.playerkit.simapicommon.model.SimVideoUrlModel;
import java.util.HashMap;
import java.util.concurrent.Callable;

/* loaded from: classes36.dex */
public class ACallableS0S1401000_40 implements Callable {
    public final int $t;
    public int i5;
    public Object l1;
    public Object l2;
    public Object l3;
    public Object l4;
    public String s0;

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

    public static final Object call$0(ACallableS0S1401000_40 aCallableS0S1401000_40) {
        long duration;
        HashMap<String, Object> mapOnReportPlayResponse;
        int urlProtocolType;
        int i;
        ISimPlayer.IVideoInfoProvider iVideoInfoProvider = (ISimPlayer.IVideoInfoProvider) aCallableS0S1401000_40.l1;
        String str = aCallableS0S1401000_40.s0;
        BusinessType businessType = (BusinessType) aCallableS0S1401000_40.l2;
        int i2 = aCallableS0S1401000_40.i5;
        PlayerFirstFrameEvent playerFirstFrameEvent = (PlayerFirstFrameEvent) aCallableS0S1401000_40.l3;
        InterfaceC1689710txm interfaceC1689710txm = (InterfaceC1689710txm) aCallableS0S1401000_40.l4;
        HashMap map = new HashMap();
        if (iVideoInfoProvider != null) {
            duration = iVideoInfoProvider.getDuration(str);
        } else {
            duration = -1;
        }
        map.put("vduration", Long.valueOf(duration));
        if (BusinessType.T_FEED == businessType) {
            if (!PlayerSettingCenter.getTurnOffSusPectedEvent()) {
                if (i2 > 0) {
                    i = 1;
                } else {
                    i = 0;
                }
                map.put("is_cache", Integer.valueOf(i));
            }
            if (playerFirstFrameEvent == null) {
                urlProtocolType = -1;
            } else {
                urlProtocolType = playerFirstFrameEvent.getUrlProtocolType();
            }
            map.put("url_type", Integer.valueOf(urlProtocolType));
        }
        if (interfaceC1689710txm != null && (mapOnReportPlayResponse = interfaceC1689710txm.onReportPlayResponse(str)) != null && !mapOnReportPlayResponse.isEmpty()) {
            map.putAll(mapOnReportPlayResponse);
        }
        IEventBusinessParamsSupplier iEventBusinessParamsSupplier = (IEventBusinessParamsSupplier) InjectedConfigManager.getConfig(IEventBusinessParamsSupplier.class);
        if (iEventBusinessParamsSupplier != null) {
            map.putAll(iEventBusinessParamsSupplier.getVideoPlayRequestResponseInfo(str, null));
        }
        return map;
    }

    public static final Object call$1(ACallableS0S1401000_40 aCallableS0S1401000_40) {
        String strRelease;
        int duration;
        int i = 0;
        C20059413Tx.LIZLLL.execute(new RunnableC20122313ha(false));
        C20089913cM c20089913cM = new C20089913cM();
        c20089913cM.LIZ.LIZIZ = aCallableS0S1401000_40.s0;
        StringBuilder sb = StringBuilderCache.get();
        sb.append(C20059413Tx.LIZIZ().getAppID());
        sb.append("");
        c20089913cM.LIZ.LIZ = StringBuilderCache.release(sb);
        c20089913cM.LIZ.LIZJ = C20059413Tx.LIZIZ().getAppVersion();
        if (PlayerSettingCenter.INSTANCE.getShouldUsePlaySessionIdV2()) {
            strRelease = SessionManager.LJJIIZ.LJIIJJI(aCallableS0S1401000_40.s0);
        } else {
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append((Long) aCallableS0S1401000_40.l1);
            sb2.append("");
            strRelease = StringBuilderCache.release(sb2);
        }
        c20089913cM.LIZ.LJFF = strRelease;
        int preloadType = Config.getInstance().getPreloadType();
        C20075513a2 c20075513a2 = c20089913cM.LIZ;
        c20075513a2.LJ = preloadType;
        if (aCallableS0S1401000_40.i5 > 0) {
            i = 1;
        }
        c20075513a2.LJII = i;
        boolean zLJJIIZI = C13U1.LIZ().LJJIIZI((SimVideoUrlModel) aCallableS0S1401000_40.l2);
        c20089913cM.LIZ.LJIIIIZZ = zLJJIIZI ? 1 : 0;
        SimVideoUrlModel simVideoUrlModel = (SimVideoUrlModel) aCallableS0S1401000_40.l2;
        if (simVideoUrlModel != null) {
            duration = (int) simVideoUrlModel.getDuration();
        } else {
            duration = -1;
        }
        c20089913cM.LIZ.LIZLLL = duration;
        String networkTypeDetail = C20059413Tx.LIZIZ().getNetworkTypeDetail(null);
        C20075513a2 c20075513a22 = c20089913cM.LIZ;
        c20075513a22.LJI = networkTypeDetail;
        ISimReporterListener iSimReporterListener = ((OnUIPlayListenerImpl) aCallableS0S1401000_40.l3).e;
        if (iSimReporterListener != null) {
            c20075513a22.LIZIZ(iSimReporterListener.onReportPreparePlay(aCallableS0S1401000_40.s0));
        }
        c20075513a22.LIZIZ((HashMap) aCallableS0S1401000_40.l4);
        return c20075513a22;
    }

    public ACallableS0S1401000_40(Object obj, String str, Object obj2, int i, Object obj3, Object obj4, int i2) {
        this.$t = i2;
        this.l1 = obj;
        this.s0 = str;
        this.l2 = obj2;
        this.i5 = i;
        this.l3 = obj3;
        this.l4 = obj4;
    }
}
