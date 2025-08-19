package X;

import Y.AObjectS152S0100000_14;
import Y.AObjectS71S0200000_14;
import android.content.Context;
import androidx.fragment.app.FragmentActivity;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.handler.IECRoomEventHub;
import com.bytedance.android.ec.adapter.api.model.ECLiveMode;
import com.bytedance.android.ec.adapter.api.player.ECLiveRequest;
import com.bytedance.android.ec.adapter.api.player.IECLivePlayerClient;
import com.bytedance.android.ec.base.service.ECServiceManager;
import com.bytedance.android.ec.core.utils.ECUIExtensionsKt;
import com.bytedance.android.ec.model.ECVideoFloatManagerListener;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECAppInfoService;
import com.bytedance.android.ec.store.common.headlive.StoreV3LiveRoomVO;
import com.bytedance.android.ec.store.shopping.floatlive.FloatScene;
import com.bytedance.android.ec.store.utils.SoundState;
import com.bytedance.android.shopping.api.host.IEShoppingHostService;
import com.ss.android.ugc.aweme.kiwi.viewmodel.QLiveData;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Set;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* renamed from: X.0Ndb, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes7.dex */
public final class C602640Ndb {
    public static final /* synthetic */ int LJIJ = 0;
    public final Function0<Boolean> LIZ;
    public boolean LIZIZ;
    public FloatScene LIZJ;
    public IECLivePlayerClient LIZLLL;
    public StoreV3LiveRoomVO LJ;
    public C602650Ndc LJFF;
    public C602660Ndd LJI;
    public Function0<? extends IECLivePlayerClient> LJII;
    public boolean LJIIIIZZ;
    public boolean LJIIIZ;
    public boolean LJIIJ;
    public boolean LJIIJJI;
    public final QLiveData<Boolean> LJIIL;
    public boolean LJIILIIL;
    public final Set<InterfaceC602730Ndk> LJIILJJIL;
    public final QLiveData<Boolean> LJIILL;
    public final C602630Nda LJIILLIIL;
    public final List<Runnable> LJIIZILJ;

    public final Integer LIZIZ() {
        IECLivePlayerClient iECLivePlayerClient = this.LIZLLL;
        if (iECLivePlayerClient != null) {
            return Integer.valueOf(iECLivePlayerClient.hashCode());
        }
        return null;
    }

    public final void LJIIJ() {
        if (LJFF()) {
            return;
        }
        this.LJIILIIL = true;
        LJIIIZ(this, false, false, 3);
    }

    public final void LJIIL() {
        IECLivePlayerClient iECLivePlayerClient = this.LIZLLL;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.release();
        }
        this.LIZLLL = null;
    }

    public final void LIZLLL() {
        if (LJFF()) {
            LIZJ(false);
            LJIIIIZZ(this);
            this.LJIIJ = true;
        }
    }

    public final boolean LJFF() {
        Boolean value = this.LJIIL.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return false;
    }

    public final boolean LJI() {
        Boolean value = this.LJIILL.getValue();
        if (value != null) {
            return value.booleanValue();
        }
        return true;
    }

    public final void LIZ() {
        IAdapterService iAdapterService;
        if (!LJFF() && Intrinsics.areEqual(((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCurrentLivePlayerMute(), Boolean.TRUE) && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            iAdapterService.cancelMuteLiveRoom();
        }
    }

    public static void LJIIIIZZ(C602640Ndb c602640Ndb) {
        IECLivePlayerClient iECLivePlayerClient = c602640Ndb.LIZLLL;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.mute();
        }
        c602640Ndb.LJIILL.setValue(Boolean.TRUE);
        Iterator<InterfaceC602730Ndk> it = c602640Ndb.LJIILJJIL.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    public static void LJIILJJIL(C602640Ndb c602640Ndb) {
        IECLivePlayerClient iECLivePlayerClient = c602640Ndb.LIZLLL;
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.unmute();
        }
        c602640Ndb.LJIILL.setValue(Boolean.FALSE);
        Iterator<InterfaceC602730Ndk> it = c602640Ndb.LJIILJJIL.iterator();
        while (it.hasNext()) {
            it.next().LIZ();
        }
    }

    public final void LIZJ(final boolean z) {
        if (ECAppInfoService.INSTANCE.isSaas()) {
            return;
        }
        if (!this.LIZIZ) {
            ((ArrayList) this.LJIIZILJ).add(new Runnable() { // from class: X.0Ndg
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    this.a.LIZJ(z);
                }
            });
        } else if (LJFF() || z) {
            C0D5C.LIZ();
            this.LJIIL.setValue(Boolean.FALSE);
        }
    }

    public final void LJII(boolean z) {
        IAdapterService iAdapterService;
        if (((LJFF() && !Intrinsics.areEqual(((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCurrentLivePlayerMute(), Boolean.TRUE)) || z) && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            iAdapterService.muteLiveRoom();
        }
    }

    /* JADX WARN: Type inference failed for: r0v9, types: [X.0Nda] */
    public C602640Ndb(Function0<Boolean> couldLive) {
        Intrinsics.checkNotNullParameter(couldLive, "couldLive");
        this.LIZ = couldLive;
        QLiveData<Boolean> qLiveData = new QLiveData<>();
        Boolean bool = Boolean.FALSE;
        qLiveData.setValue(bool);
        this.LJIIL = qLiveData;
        this.LJIILJJIL = new LinkedHashSet();
        QLiveData<Boolean> qLiveData2 = new QLiveData<>();
        if (Intrinsics.areEqual(((IEShoppingHostService) ECServiceManager.INSTANCE.getService(IEShoppingHostService.class)).getCurrentLivePlayerMute(), bool)) {
            qLiveData2.setValue(bool);
        } else {
            qLiveData2.setValue(Boolean.TRUE);
        }
        this.LJIILL = qLiveData2;
        this.LJIILLIIL = new ECVideoFloatManagerListener() { // from class: X.0Nda
            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onReturnClick() {
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onShow() {
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClick() {
                String str;
                String str2;
                JSONObject jSONObjectLIZLLL;
                Context context;
                FragmentActivity fragmentActivityFindFragmentActivity;
                String str3;
                C0D5B.LIZ(null);
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                C602650Ndc c602650Ndc = this.LIZ.LJFF;
                if (c602650Ndc != null) {
                    str = c602650Ndc.LJIIIIZZ;
                } else {
                    str = null;
                }
                String str4 = "";
                if (C337620D5h.LIZJ(str)) {
                    C602650Ndc c602650Ndc2 = this.LIZ.LJFF;
                    if (c602650Ndc2 != null && (str3 = c602650Ndc2.LJIIIIZZ) != null) {
                        str4 = str3;
                    }
                    linkedHashMap.put("shop_id", str4);
                } else {
                    C602650Ndc c602650Ndc3 = this.LIZ.LJFF;
                    if (c602650Ndc3 != null && (str2 = c602650Ndc3.LJIIIZ) != null) {
                        str4 = str2;
                    }
                    linkedHashMap.put("uid", str4);
                }
                C602650Ndc c602650Ndc4 = this.LIZ.LJFF;
                if (c602650Ndc4 != null && (context = c602650Ndc4.LIZ) != null && (fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(context)) != null) {
                    jSONObjectLIZLLL = C0NYP.LIZLLL(fragmentActivityFindFragmentActivity);
                } else {
                    jSONObjectLIZLLL = null;
                }
                C0NU4.LJ("live_play", null, "shop_window_ad", linkedHashMap, jSONObjectLIZLLL);
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onMuteButtonClick(boolean z) {
                C602640Ndb c602640Ndb = this.LIZ;
                c602640Ndb.LJIIJ = z;
                Iterator<InterfaceC602730Ndk> it = c602640Ndb.LJIILJJIL.iterator();
                while (it.hasNext()) {
                    it.next().LIZ();
                }
            }

            @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
            public final void onClose(boolean z) {
                Context context;
                Lifecycle.State currentState;
                IECLivePlayerClient iECLivePlayerClientInvoke;
                Lifecycle lifecycle;
                C602650Ndc c602650Ndc = this.LIZ.LJFF;
                if (c602650Ndc != null) {
                    context = c602650Ndc.LIZ;
                } else {
                    context = null;
                }
                FragmentActivity fragmentActivityFindFragmentActivity = ECUIExtensionsKt.findFragmentActivity(context);
                if (fragmentActivityFindFragmentActivity != null && (lifecycle = fragmentActivityFindFragmentActivity.getLifecycle()) != null) {
                    currentState = lifecycle.getCurrentState();
                } else {
                    currentState = null;
                }
                if (currentState != Lifecycle.State.RESUMED) {
                    return;
                }
                C0D5B.LIZ(null);
                this.LIZ.LJIIL.setValue(Boolean.FALSE);
                Function0<? extends IECLivePlayerClient> function0 = this.LIZ.LJII;
                if (function0 != null && (iECLivePlayerClientInvoke = function0.invoke()) != null) {
                    this.LIZ.LIZLLL = iECLivePlayerClientInvoke;
                    iECLivePlayerClientInvoke.resumePlay();
                }
                if (z) {
                    C602640Ndb c602640Ndb = this.LIZ;
                    c602640Ndb.LJIIJ = true;
                    C602640Ndb.LJIIIIZZ(c602640Ndb);
                    Set<String> set = C601250NbM.LIZ;
                    FloatScene floatScene = this.LIZ.LIZJ;
                    if (floatScene != null) {
                        C601250NbM.LIZ.add(floatScene.getValue());
                        return;
                    }
                    return;
                }
                C602640Ndb c602640Ndb2 = this.LIZ;
                if (!c602640Ndb2.LJIIJ && !c602640Ndb2.LJIIJJI) {
                    C602640Ndb.LJIILJJIL(c602640Ndb2);
                } else {
                    C602640Ndb.LJIIIIZZ(c602640Ndb2);
                }
                this.LIZ.LJIIJJI = false;
            }
        };
        this.LJIIZILJ = new ArrayList();
    }

    public final void LJIILIIL(IECLivePlayerClient iECLivePlayerClient, String str, Function1<? super LifecycleOwner, Unit> function1) {
        String streamData;
        this.LIZLLL = iECLivePlayerClient;
        ECLiveRequest.Builder builder = new ECLiveRequest.Builder();
        StoreV3LiveRoomVO storeV3LiveRoomVO = this.LJ;
        if (storeV3LiveRoomVO == null || (streamData = storeV3LiveRoomVO.getStreamData()) == null) {
            streamData = "";
        }
        builder.streamData(streamData);
        if (str != null) {
            builder.resolution(str);
        }
        builder.streamType(ECLiveMode.MEDIA);
        builder.mute(LJI());
        builder.preview(true);
        ECLiveRequest eCLiveRequestBuild = builder.build();
        if (iECLivePlayerClient != null) {
            iECLivePlayerClient.stream(eCLiveRequestBuild, function1);
        }
    }

    public final void LJIIJJI(LifecycleOwner lifecycleOwner, Context context, InterfaceC602670Nde listener) {
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(listener, "listener");
        IECLivePlayerClient iECLivePlayerClient = this.LIZLLL;
        if (iECLivePlayerClient != null) {
            IECRoomEventHub eventHub = iECLivePlayerClient.getEventHub();
            eventHub.getPlayPrepared().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 377));
            eventHub.getFirstFrame().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 378));
            eventHub.getStopped().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 379));
            eventHub.getReleased().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 380));
            eventHub.getPlayComplete().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 381));
            eventHub.getLiveEnd().observe(lifecycleOwner, new AObjectS71S0200000_14(this, listener, 29));
            eventHub.getPlayerMediaError().observe(lifecycleOwner, new AObjectS152S0100000_14(listener, 382));
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:104:0x0155  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x0172  */
    /* JADX WARN: Removed duplicated region for block: B:112:0x01a0  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01d5  */
    /* JADX WARN: Removed duplicated region for block: B:125:0x020d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x0220  */
    /* JADX WARN: Removed duplicated region for block: B:130:0x022b  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x022d  */
    /* JADX WARN: Removed duplicated region for block: B:132:0x0231  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x0247  */
    /* JADX WARN: Removed duplicated region for block: B:139:0x0275  */
    /* JADX WARN: Removed duplicated region for block: B:142:0x027c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x028c  */
    /* JADX WARN: Removed duplicated region for block: B:162:0x0234 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00e1 A[PHI: r7
      0x00e1: PHI (r7v3 boolean) = (r7v0 boolean), (r7v4 boolean) binds: [B:84:0x0109, B:68:0x00df] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0106  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0108  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0134  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static void LJIIIZ(final X.C602640Ndb r22, boolean r23, boolean r24, int r25) {
        /*
            Method dump skipped, instructions count: 710
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: X.C602640Ndb.LJIIIZ(X.0Ndb, boolean, boolean, int):void");
    }

    public static void LJ(final C602640Ndb c602640Ndb, FloatScene floatScene, boolean z, StoreV3LiveRoomVO storeV3LiveRoomVO, boolean z2, C602650Ndc floatLiveContext, boolean z3, C602590NdW c602590NdW, int i) {
        if ((i & 32) != 0) {
            z3 = false;
        }
        if ((i & 64) != 0) {
            c602590NdW = null;
        }
        c602640Ndb.getClass();
        Intrinsics.checkNotNullParameter(floatLiveContext, "floatLiveContext");
        c602640Ndb.LIZJ = floatScene;
        c602640Ndb.LJIIIZ = z;
        c602640Ndb.LJ = storeV3LiveRoomVO;
        c602640Ndb.LJFF = floatLiveContext;
        c602640Ndb.LJII = null;
        c602640Ndb.LJIIIIZZ = z3;
        c602640Ndb.LJIILL.setValue(Boolean.valueOf(z2));
        if (c602590NdW != null) {
            c602590NdW.LIZ.put("shop_live_window", new C602600NdX() { // from class: X.0Ndf
                @Override // X.C602600NdX
                public final void LIZ() {
                    C602640Ndb.LJIIIIZZ(this.LIZ);
                }

                @Override // X.C602600NdX
                public final void LIZIZ() {
                    C602640Ndb.LJIILJJIL(this.LIZ);
                }
            });
            SoundState soundState = SoundState.MUTE;
        }
        c602640Ndb.LIZIZ = true;
        while (!((ArrayList) c602640Ndb.LJIIZILJ).isEmpty()) {
            ((Runnable) ((ArrayList) c602640Ndb.LJIIZILJ).remove(0)).run();
        }
    }
}
