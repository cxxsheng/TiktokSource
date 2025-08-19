package X;

import com.ss.android.ugc.aweme.basic.monitor.NearbyFeedFMPManager;
import com.ss.android.ugc.aweme.bizmodule.diamond.api.NearbySettingResponse;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.api.NearbyFeedItemList;
import com.ss.android.ugc.aweme.bizmodule.fullfeed.skylight.NearbyFullScreenSkyLightManager;
import com.ss.android.ugc.aweme.container.full.NearByFullScreenFragment;
import com.ss.android.ugc.aweme.container.full.NearbyFullScreenFragmentPanel;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import kotlin.jvm.internal.Ref;

/* renamed from: X.0c0X, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class RunnableC999500c0X implements Runnable {
    public CallbackRunnable _d_p;
    public final /* synthetic */ NearByFullScreenFragment a;
    public final /* synthetic */ boolean b;
    public final /* synthetic */ Ref.ObjectRef<NearbySettingResponse> c;
    public final /* synthetic */ NearbyFeedItemList d;

    public RunnableC999500c0X(NearByFullScreenFragment nearByFullScreenFragment, boolean z, Ref.ObjectRef<NearbySettingResponse> objectRef, NearbyFeedItemList nearbyFeedItemList) {
        this.a = nearByFullScreenFragment;
        this.b = z;
        this.c = objectRef;
        this.d = nearbyFeedItemList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // java.lang.Runnable
    public final void run() {
        NearbySettingResponse nearbySettingResponse;
        NearByFullScreenFragment nearByFullScreenFragment = this.a;
        if (!nearByFullScreenFragment.T) {
            return;
        }
        NearbyFullScreenFragmentPanel nearbyFullScreenFragmentPanel = nearByFullScreenFragment.L;
        NearbyFullScreenSkyLightManager nearbyFullScreenSkyLightManager = nearbyFullScreenFragmentPanel.k4;
        if (nearbyFullScreenSkyLightManager != null) {
            nearbyFullScreenSkyLightManager.LJIILL = true;
        }
        if (this.b && (nearbySettingResponse = this.c.element) != null) {
            C999310c0E c999310c0E = nearbyFullScreenFragmentPanel.l4;
            if (c999310c0E != null) {
                C635702Tg.LIZ(c999310c0E.f, nearbySettingResponse);
            }
            this.a.L.Ls0(this.c.element);
        }
        NearbyFeedFMPManager.LJIILL = true;
        C1004220c89 c1004220c89 = this.a.N;
        if (c1004220c89 != null) {
            NearbyFeedItemList nearbyFeedItemList = this.d;
            c1004220c89.e = true;
            ((C1008340cEn) c1004220c89.mModel).handleData(nearbyFeedItemList);
            c1004220c89.onSuccess();
            AbstractC1023460cdB abstractC1023460cdB = (AbstractC1023460cdB) c1004220c89.getModel();
            if (abstractC1023460cdB != null) {
                abstractC1023460cdB.mListQueryType = 4;
            }
        }
        this.a.T = false;
    }
}
