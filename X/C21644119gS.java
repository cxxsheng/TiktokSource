package X;

import com.GlobalProxyLancet;
import com.bytedance.ies.im.core.exp.ImSdkSlowDbOpCostLimitSettings;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.common.TrackerAttributionWrapper;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.Map;
import kotlin.collections.MapsKt__MapsKt;

/* renamed from: X.19gS, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes40.dex */
public class C21644119gS<D> implements InterfaceC23649098i<D> {
    public final TransmitHandler a;

    public boolean LIZ() {
        throw null;
    }

    public void LIZIZ() {
        throw null;
    }

    public long LIZLLL() {
        throw null;
    }

    public C21644119gS() {
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseCoCreateDataManager_<init>_handler");
        this.a = transmitHandler;
    }

    public void LIZJ() {
        if (LIZ()) {
            long jMin = Math.min(ImSdkSlowDbOpCostLimitSettings.DEFAULT, Math.max(LIZLLL(), 0L));
            QmiHandler.removeCallbacksAndMessages2(this.a, null);
            this.a.postDelayed(new Runnable(this) { // from class: X.19gT
                public CallbackRunnable _d_p;
                public final /* synthetic */ C21644119gS<D> a;

                {
                    this.a = this;
                }

                @Override // java.lang.Runnable
                public final void run() {
                    C21644119gS<D> c21644119gS = this.a;
                    c21644119gS.getClass();
                    TrackerAttributionWrapper.mobClickHelperOnEventV3("co_creator_fetch_post_list", (Map<String, String>) MapsKt__MapsKt.emptyMap(), "com.ss.android.ugc.aweme.feed.cocreate.panel.data.BaseCoCreateDataManager", "com.ss.android.ugc.aweme.feed.cocreate.panel.data.BaseCoCreateDataManager", "preload", "()V", "0");
                    c21644119gS.LIZIZ();
                }
            }, jMin);
        }
    }
}
