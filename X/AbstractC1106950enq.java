package X;

import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import androidx.lifecycle.OnLifecycleEvent;
import com.GlobalProxyLancet;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.ss.android.ugc.aweme.ByteXGenericLifecycleObserver;
import com.ss.android.ugc.aweme.campaign_api.api.ICampaignPendantAndDialogService;
import com.ss.android.ugc.aweme.campaign_impl.CampaignPendantAndDialogManager;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.campaign.log.CampaignLogger;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;

/* renamed from: X.0enq, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes19.dex */
public abstract class AbstractC1106950enq implements InterfaceC1106920enn, ByteXGenericLifecycleObserver {
    public final LifecycleOwner a;
    public boolean b;
    public TransmitHandler c;

    @OnLifecycleEvent(Lifecycle.Event.ON_PAUSE)
    public void onPause() {
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_RESUME)
    public void onResume() {
    }

    @Override // androidx.lifecycle.LifecycleEventObserver
    public void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        if (event == Lifecycle.Event.ON_DESTROY) {
            onDestroy();
        } else if (event == Lifecycle.Event.ON_RESUME) {
            onResume();
        } else if (event == Lifecycle.Event.ON_PAUSE) {
            onPause();
        }
    }

    @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
    public void onDestroy() {
        C1106940enp c1106940enp = C1106940enp.a;
        LifecycleOwner lifecycleOwner = this.a;
        c1106940enp.getClass();
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        C1106940enp.c.remove(this);
        lifecycleOwner.getLifecycle().removeObserver(c1106940enp);
        C1106930eno c1106930eno = C1106940enp.d;
        if (c1106930eno != null) {
            lifecycleOwner.getLifecycle().removeObserver(c1106930eno);
        }
        C1106940enp.d = null;
        this.a.getLifecycle().removeObserver(this);
        TransmitHandler transmitHandler = this.c;
        if (transmitHandler != null) {
            QmiHandler.removeCallbacksAndMessages2(transmitHandler, null);
        }
        this.c = null;
    }

    @Override // X.InterfaceC1106920enn
    public void onReady() {
        C1039703vE.LIZ.getClass();
        Object obj = C1039703vE.LIZIZ.get(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class));
        if (obj == null) {
            CampaignLogger campaignLogger = CampaignLogger.INSTANCE;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("inject not found: ");
            sb.append(Reflection.getOrCreateKotlinClass(InterfaceC1106530enA.class).getQualifiedName());
            campaignLogger.e("CampaignServiceManager", StringBuilderCache.release(sb));
        }
        if (!(obj instanceof InterfaceC1106530enA)) {
            obj = null;
        }
        InterfaceC1106530enA interfaceC1106530enA = (InterfaceC1106530enA) obj;
        if (interfaceC1106530enA != null && interfaceC1106530enA.LIZ()) {
            return;
        }
        this.b = true;
    }

    /* JADX WARN: Type inference failed for: r0v12, types: [X.0eno] */
    public AbstractC1106950enq(LifecycleOwner lifecycleOwner) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.a = lifecycleOwner;
        TransmitHandler transmitHandler = new TransmitHandler(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper());
        QmiHandler.setName2(transmitHandler, "BaseBusiness_<init>_handler");
        this.c = transmitHandler;
        ICampaignPendantAndDialogService iCampaignPendantAndDialogServiceLIZIZ = CampaignPendantAndDialogManager.LIZIZ();
        if (iCampaignPendantAndDialogServiceLIZIZ != null && iCampaignPendantAndDialogServiceLIZIZ.LIZ()) {
            C1106940enp c1106940enp = C1106940enp.a;
            synchronized (c1106940enp) {
                if (C1106940enp.b) {
                    onReady();
                } else {
                    C1106940enp.c.add(this);
                    if (C1106940enp.d == null) {
                        C1106940enp.d = new ByteXGenericLifecycleObserver(this) { // from class: X.0eno
                            public final /* synthetic */ InterfaceC1106920enn a;

                            @Override // androidx.lifecycle.LifecycleEventObserver
                            public final void onStateChanged(LifecycleOwner lifecycleOwner2, Lifecycle.Event event) {
                                if (event == Lifecycle.Event.ON_DESTROY) {
                                    onDestroy();
                                }
                            }

                            @OnLifecycleEvent(Lifecycle.Event.ON_DESTROY)
                            public final void onDestroy() {
                                C1106940enp.c.remove(this.a);
                            }

                            {
                                this.a = this;
                            }
                        };
                    }
                    C1106930eno c1106930eno = C1106940enp.d;
                    if (c1106930eno != null) {
                        lifecycleOwner.getLifecycle().addObserver(c1106930eno);
                    }
                }
                c1106940enp.LIZ();
            }
        } else {
            CampaignLogger.INSTANCE.i("BaseBusiness", "CampaignPendantAndDialogManager.canShowCampaignPendantAndDialog() check false");
        }
        lifecycleOwner.getLifecycle().addObserver(this);
    }
}
