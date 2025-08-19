package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.gift.GiftEffectResourceServiceHolder;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.DownloadableModelSupport;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.IFetchModelListener;
import com.ss.android.ugc.effectmanager.common.model.UrlModel;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import java.util.ArrayList;
import java.util.List;
import kotlin.Lazy;

/* renamed from: X.0nri, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1455310nri implements C07VH, InterfaceC1095000eUZ {
    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.C07VH
    public final void onStart() {
        ALogger.i("BroadcastGlobalScope", "GlobalResourceDownloadService onStart ");
    }

    @Override // X.InterfaceC1095000eUZ
    public final void downloadRequirements(List<String> list) {
        try {
            if (DownloadableModelSupport.isInitialized() && list != null) {
                DownloadableModelSupport.getInstance().fetchResourcesNeededByRequirements((String[]) list.toArray(new String[0]), (IFetchModelListener) null);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.bro.sco.se.GlobalResourceDownloadService", "dowreq5", "java/lang/Exception", ProfileManager.VERSION);
        }
    }

    @Override // X.InterfaceC1095000eUZ
    public final boolean isRequirementsDownloaded(List<String> list) {
        DownloadableModelSupport downloadableModelSupportLIZIZ;
        List<String> arrayList = list;
        if (!DownloadableModelSupport.isInitialized()) {
            return false;
        }
        try {
            Effect effect = new Effect("", new ArrayList(), null, "", "", "", new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), new UrlModel(new ArrayList(), null, null, null), 0, new ArrayList(), null, new ArrayList(), "", null, new ArrayList(), null, 0, 0, "", "", "", "", null, null, "", "", "", false, "", false, "", null, 0L, "", null, 0L, null, null, null, "", "", false, "", "", null, "0.0.10.15", null, null, null, null, null, null, null, null, -1, -1L, null, -1L, new UrlModel(new ArrayList(), null, null, null), null, 0L, null, null, 0L, 0, 0L, false, "", null);
            if (arrayList == null) {
                arrayList = new ArrayList<>();
            }
            effect.setRequirements(arrayList);
            Lazy<InterfaceC1480150oVm> lazy = GiftEffectResourceServiceHolder.LIZ;
            InterfaceC1480150oVm interfaceC1480150oVmLIZ = C1455320nrj.LIZ();
            if (interfaceC1480150oVmLIZ == null || (downloadableModelSupportLIZIZ = interfaceC1480150oVmLIZ.LIZIZ()) == null) {
                return false;
            }
            List<String> list2 = LiveEffectContext.LJII;
            EffectManager effectManagerLIZLLL = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZLLL();
            effectManagerLIZLLL.markEffectUsed(effect);
            return downloadableModelSupportLIZIZ.areRequirementsReady(effectManagerLIZLLL, effect);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.bro.sco.se.GlobalResourceDownloadService", "isreq5dow3", "java/lang/Throwable", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            return false;
        }
    }
}
