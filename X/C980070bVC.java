package X;

import Y.AObjectS127S0300000_23;
import androidx.lifecycle.ProcessLifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.ies.xbridge.event.EventCenter;
import com.bytedance.ies.xbridge.event.Js2NativeEvent;
import com.bytedance.ies.xbridge.event.JsEventSubscriber;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.base.MainThreadExecutor;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.campaign.coin.caption.DailyRedOpeningCaption;
import com.ss.android.ugc.campaign.coin.sidebar.DefaultRedOpeningEntranceComponent;
import com.ss.android.ugc.campaign.coin.sidebar.EnterFrom;
import com.ss.android.ugc.campaign.coin.sidebar.EnterTo;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0bVC, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes17.dex */
public final class C980070bVC extends DefaultRedOpeningEntranceComponent {
    public volatile JSONObject h;
    public final AtomicBoolean i;

    @Override // com.ss.android.ugc.campaign.coin.sidebar.DefaultRedOpeningEntranceComponent, com.ss.android.ugc.aweme.sidebar.component.BaseSideBarEntranceComponent
    public final void LJIILJJIL() {
        CampaignLogger.INSTANCE.i("BlessingsRedOpenEntranceComponent", "onCreate");
        LJIJJLI();
        LJJ();
    }

    @Override // com.ss.android.ugc.campaign.coin.sidebar.DefaultRedOpeningEntranceComponent
    public final void LJJ() {
        CampaignLogger.INSTANCE.i("BlessingsRedOpenEntranceComponent", "registerJsEventListener");
        EventCenter.registerJsEventSubscriber("blessingsRedBack", new JsEventSubscriber() { // from class: X.0bVA
            @Override // com.bytedance.ies.xbridge.event.JsEventSubscriber
            public void onReceiveJsEvent(Js2NativeEvent jsEvent) throws JSONException {
                Intrinsics.checkNotNullParameter(jsEvent, "jsEvent");
                this.a.getClass();
                DefaultRedOpeningEntranceComponent.LJIJJ(jsEvent);
                this.a.i.compareAndSet(false, true);
                this.a.h.put("js_params", jsEvent.getParams());
                this.a.h.put("event_time", C1153700g1F.LIZ());
            }
        });
    }

    /* JADX WARN: Type inference failed for: r3v0, types: [X.0bNQ] */
    @Override // com.ss.android.ugc.campaign.coin.sidebar.DefaultRedOpeningEntranceComponent
    public final void LJIJJLI() {
        CampaignLogger.INSTANCE.i("BlessingsRedOpenEntranceComponent", "registerFeedSceneListener");
        final String str = this.a.LIZIZ;
        final ?? r3 = new Runnable() { // from class: X.0bNQ
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                DailyRedOpeningCaption dailyRedOpeningCaption = DailyRedOpeningCaption.LIZ;
                EnterFrom enterFrom = EnterFrom.APPRENTICE;
                EnterTo enterTo = EnterTo.BLESSINGS;
                String str2 = str;
                dailyRedOpeningCaption.getClass();
                DailyRedOpeningCaption.LIZJ(enterFrom, enterTo, str2, DailyRedOpeningCaption.LIZIZ(str2, enterFrom), this.h);
                this.h = new JSONObject();
            }
        };
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BlessingsRedOpenEntranceComponent_registerFeedSceneListener_handler");
        final TransmitHandler transmitHandler2 = transmitHandler;
        MainThreadExecutor.INSTANCE.execute(new Runnable() { // from class: X.0cfc
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                C1039703vE.LIZ.getClass();
                Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class));
                if (obj == null) {
                    CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("inject not found: ");
                    sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1102640egt.class).getQualifiedName());
                    campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
                }
                if (!(obj instanceof InterfaceC1102640egt)) {
                    obj = null;
                }
                InterfaceC1103330ei0 interfaceC1103330ei0 = (InterfaceC1103330ei0) obj;
                if (interfaceC1103330ei0 != null) {
                    interfaceC1103330ei0.LJIIL(ProcessLifecycleOwner.Companion.get(), new AObjectS127S0300000_23(this.a, transmitHandler2, r3, 2));
                }
            }
        });
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public C980070bVC(C849520XEd context) {
        super(context);
        Intrinsics.checkNotNullParameter(context, "context");
        this.h = new JSONObject();
        this.i = new AtomicBoolean(false);
    }
}
