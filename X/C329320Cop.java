package X;

import Y.AComparatorS61S0000000_7;
import com.bytedance.android.ec.adapter.api.IAdapterService;
import com.bytedance.android.ec.adapter.api.IVideoFloatWindowAdapter;
import com.bytedance.android.ec.core.abtest.ECExperiments;
import com.bytedance.android.ec.core.utils.UIUtils;
import com.bytedance.android.ec.host.api.player.IHostAudioMuteService;
import com.bytedance.android.ec.host.api.player.IHostMuteStatusChangeListener;
import com.bytedance.android.ec.model.ECVideoFloatManagerListener;
import com.bytedance.android.ec.sdk.ECSdk;
import com.bytedance.android.ec.sdk.helper.ECBaseHostService;
import com.bytedance.android.shopping.anchorv4.video.VolumeBroadcastReceiver;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.Lazy;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.internal.ALambdaS891S0100000_7;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0Cop, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes53.dex */
public final class C329320Cop implements InterfaceC329490Cp6 {
    public static final Map<String, Boolean> LJIILJJIL = new LinkedHashMap();
    public static final IHostAudioMuteService LJIILL = ECBaseHostService.INSTANCE.getAudioMuteService();
    public static VolumeBroadcastReceiver LJIILLIIL;
    public final InterfaceC328430CnO LIZ;
    public boolean LIZIZ;
    public boolean LIZJ;
    public C329360Cot LIZLLL;
    public Boolean LJ;
    public final C329340Cor LJFF;
    public final C329350Cos LJI;
    public Object LJII;
    public final List<InterfaceC329310Coo> LJIIIIZZ;
    public Boolean LJIIIZ;
    public boolean LJIIJ;
    public final List<InterfaceC329310Coo> LJIIJJI;
    public List<? extends InterfaceC329310Coo> LJIIL;
    public Boolean LJIILIIL;

    public static Boolean LJIIIZ() {
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null) {
            return iAdapterService.hasLivePlayingMute();
        }
        return null;
    }

    public final boolean LJIIIIZZ() {
        Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            InterfaceC329310Coo interfaceC329310Coo = (InterfaceC329310Coo) next;
            if (interfaceC329310Coo.isPlaying() && Intrinsics.areEqual(interfaceC329310Coo.getScene(), "head_video")) {
                if (next != null) {
                    return true;
                }
                return false;
            }
        }
        return false;
    }

    public final void LJIIJJI() {
        List<InterfaceC329310Coo> list = this.LJIIIIZZ;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC329310Coo interfaceC329310Coo : list) {
            InterfaceC329310Coo interfaceC329310Coo2 = interfaceC329310Coo;
            if (interfaceC329310Coo2.isPlaying() && interfaceC329310Coo2.LIZ() != null) {
                arrayList.add(interfaceC329310Coo);
            }
        }
        InterfaceC329310Coo interfaceC329310Coo3 = (InterfaceC329310Coo) CollectionsKt___CollectionsKt.lastOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS61S0000000_7(8)));
        if (interfaceC329310Coo3 != null) {
            interfaceC329310Coo3.LJFF(false);
        }
    }

    public final Boolean LJIIJ() {
        List<InterfaceC329310Coo> list = this.LJIIIIZZ;
        ArrayList arrayList = new ArrayList();
        for (InterfaceC329310Coo interfaceC329310Coo : list) {
            InterfaceC329310Coo interfaceC329310Coo2 = interfaceC329310Coo;
            if (interfaceC329310Coo2.isPlaying() && interfaceC329310Coo2.LIZ() != null && !C328910CoA.LIZ(interfaceC329310Coo2)) {
                arrayList.add(interfaceC329310Coo);
            }
        }
        InterfaceC329310Coo interfaceC329310Coo3 = (InterfaceC329310Coo) CollectionsKt___CollectionsKt.getOrNull(CollectionsKt___CollectionsKt.sortedWith(arrayList, new AComparatorS61S0000000_7(7)), 0);
        if (interfaceC329310Coo3 != null) {
            return Boolean.valueOf(interfaceC329310Coo3.LIZIZ());
        }
        return null;
    }

    public final void LJIIL() {
        Object objAddVideoFloatManagerListener;
        IVideoFloatWindowAdapter liveWindowService;
        IHostAudioMuteService iHostAudioMuteService = LJIILL;
        if (iHostAudioMuteService != null) {
            iHostAudioMuteService.addMuteStatusChangeListener(this.LJFF);
        }
        VolumeBroadcastReceiver volumeBroadcastReceiver = LJIILLIIL;
        if (volumeBroadcastReceiver != null) {
            C329350Cos listener = this.LJI;
            Intrinsics.checkNotNullParameter(listener, "listener");
            volumeBroadcastReceiver.LIZIZ(new ALambdaS891S0100000_7(listener, 183));
            volumeBroadcastReceiver.LIZ.add(new WeakReference<>(listener));
        }
        IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
        if (iAdapterService != null && (liveWindowService = iAdapterService.getLiveWindowService()) != null) {
            objAddVideoFloatManagerListener = liveWindowService.addVideoFloatManagerListener(new ECVideoFloatManagerListener() { // from class: X.0Co9
                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onClick() {
                }

                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onClose(boolean z) {
                }

                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onReturnClick() {
                }

                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onShow() {
                }

                @Override // com.bytedance.android.ec.model.ECVideoFloatManagerListener
                public final void onMuteButtonClick(boolean z) {
                    InterfaceC329310Coo next;
                    this.LIZ.LJ = Boolean.valueOf(z);
                    this.LIZ.LJIILIIL = Boolean.valueOf(z);
                    C329320Cop c329320Cop = this.LIZ;
                    Iterator<InterfaceC329310Coo> it = c329320Cop.LJIIIIZZ.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            next = it.next();
                            if (C328910CoA.LIZ(next)) {
                                break;
                            }
                        } else {
                            next = null;
                            break;
                        }
                    }
                    c329320Cop.LJII(next, z);
                }
            });
        } else {
            objAddVideoFloatManagerListener = null;
        }
        this.LJII = objAddVideoFloatManagerListener;
    }

    public final void LJIILIIL() {
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService;
        IHostAudioMuteService iHostAudioMuteService = LJIILL;
        if (iHostAudioMuteService != null) {
            iHostAudioMuteService.removeMuteStatusChangeListener(this.LJFF);
        }
        VolumeBroadcastReceiver volumeBroadcastReceiver = LJIILLIIL;
        if (volumeBroadcastReceiver != null) {
            C329350Cos listener = this.LJI;
            Intrinsics.checkNotNullParameter(listener, "listener");
            volumeBroadcastReceiver.LIZIZ(new ALambdaS891S0100000_7(listener, 184));
        }
        Object obj = this.LJII;
        if (obj != null) {
            IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService2 != null && (liveWindowService = iAdapterService2.getLiveWindowService()) != null) {
                liveWindowService.removeVideoFloatManagerListener(obj);
            }
            this.LJII = null;
        }
        if (this.LIZ.LIZIZ() && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null) {
            iAdapterService.cancelMuteLiveRoom();
        }
    }

    @Override // X.InterfaceC329490Cp6
    public final void LIZIZ(AbstractC329380Cov abstractC329380Cov) {
        ((ArrayList) this.LJIIIIZZ).add(abstractC329380Cov);
    }

    @Override // X.InterfaceC329490Cp6
    public final void LJI(AbstractC329380Cov abstractC329380Cov) {
        ((ArrayList) this.LJIIIIZZ).remove(abstractC329380Cov);
    }

    @Override // X.InterfaceC329490Cp6
    public final void LJ(AbstractC329380Cov abstractC329380Cov) {
        if (abstractC329380Cov == null) {
            return;
        }
        ((ArrayList) this.LJIIJJI).add(abstractC329380Cov);
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0Cor] */
    /* JADX WARN: Type inference failed for: r0v2, types: [X.0Cos] */
    public C329320Cop(C328390CnK stateProvider) {
        Intrinsics.checkNotNullParameter(stateProvider, "stateProvider");
        this.LIZ = stateProvider;
        this.LJFF = new IHostMuteStatusChangeListener() { // from class: X.0Cor
            @Override // com.bytedance.android.ec.host.api.player.IHostMuteStatusChangeListener
            public final void onMuteStatusChanged(int i) {
                C329320Cop c329320Cop = this.a;
                if (!c329320Cop.LIZIZ) {
                    if (i == 0) {
                        c329320Cop.LJIIJJI();
                        return;
                    }
                    Iterator<InterfaceC329310Coo> it = c329320Cop.LJIIIIZZ.iterator();
                    while (it.hasNext()) {
                        it.next().LJFF(true);
                    }
                }
            }
        };
        this.LJI = new InterfaceC329410Coy() { // from class: X.0Cos
            @Override // X.InterfaceC329410Coy
            public final void LIZ() {
                Map<String, Boolean> map = C329320Cop.LJIILJJIL;
                if (!C329330Coq.LIZ()) {
                    C329320Cop c329320Cop = this.LIZ;
                    if (c329320Cop.LIZJ) {
                        c329320Cop.LJIIJJI();
                    }
                }
            }
        };
        ArrayList arrayList = new ArrayList();
        this.LJIIIIZZ = arrayList;
        this.LJIIJJI = new ArrayList();
        arrayList.add(new AbstractC329380Cov() { // from class: X.0Con
            public Long LJII;

            @Override // X.InterfaceC329310Coo
            public final Object getPlayer() {
                return null;
            }

            @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
            public final Long LIZ() {
                return this.LJII;
            }

            @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
            public final boolean LJ() {
                if (!isPlaying()) {
                    return false;
                }
                this.LJIIIIZZ.LJIILJJIL(false);
                return true;
            }

            @Override // X.InterfaceC329310Coo
            public final boolean LIZIZ() {
                IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                if (iAdapterService != null) {
                    return Intrinsics.areEqual(iAdapterService.hasLivePlayingMute(), Boolean.TRUE);
                }
                return false;
            }

            @Override // X.InterfaceC329310Coo
            public final boolean isPlaying() {
                if (ECExperiments.LJIIZILJ()) {
                    IAdapterService iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                    if (iAdapterService != null && iAdapterService.hasLivePlayingMute() != null) {
                        return true;
                    }
                    return false;
                }
                Map<String, Boolean> map = C329320Cop.LJIILJJIL;
                return C329330Coq.LIZIZ();
            }

            @Override // X.AbstractC329380Cov
            public final void LJIIJJI(Long l) {
                this.LJII = l;
            }

            @Override // X.AbstractC329380Cov, X.InterfaceC329310Coo
            public final boolean LJFF(boolean z) {
                if (isPlaying()) {
                    this.LJIIIIZZ.LJIILJJIL(z);
                    return true;
                }
                return true;
            }

            {
                super("float_live", this.LJIIIIZZ, null, false, 28);
                this.LJII = 0L;
            }
        });
    }

    @Override // X.InterfaceC329490Cp6
    public final boolean LIZJ(InterfaceC329310Coo interfaceC329310Coo) {
        if (interfaceC329310Coo == null) {
            return C329330Coq.LIZ();
        }
        LinkedHashMap linkedHashMap = (LinkedHashMap) LJIILJJIL;
        Boolean boolLJII = interfaceC329310Coo.LJII((Boolean) linkedHashMap.get(interfaceC329310Coo.getScene()), C329330Coq.LIZ());
        if (boolLJII != null) {
            return boolLJII.booleanValue();
        }
        Boolean bool = (Boolean) linkedHashMap.get(interfaceC329310Coo.getScene());
        if (bool != null) {
            return bool.booleanValue();
        }
        if (C329330Coq.LIZ()) {
            return true;
        }
        Boolean boolLJIIIIZZ = interfaceC329310Coo.LJIIIIZZ();
        if (boolLJIIIIZZ != null) {
            return boolLJIIIIZZ.booleanValue();
        }
        return false;
    }

    public final void LJIILJJIL(boolean z) {
        IVideoFloatWindowAdapter liveWindowService;
        IAdapterService iAdapterService;
        IVideoFloatWindowAdapter liveWindowService2;
        if (ECExperiments.LJIIZILJ()) {
            if (C329330Coq.LIZIZ() && (iAdapterService = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class)) != null && (liveWindowService2 = iAdapterService.getLiveWindowService()) != null) {
                liveWindowService2.toggleLiveAudio(z);
            }
            if (this.LIZ.LIZIZ()) {
                if (z) {
                    IAdapterService iAdapterService2 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                    if (iAdapterService2 != null) {
                        iAdapterService2.muteLiveRoom();
                    }
                } else {
                    IAdapterService iAdapterService3 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
                    if (iAdapterService3 != null) {
                        iAdapterService3.cancelMuteLiveRoom();
                    }
                }
            }
        } else {
            IAdapterService iAdapterService4 = (IAdapterService) ECSdk.INSTANCE.getService(IAdapterService.class);
            if (iAdapterService4 != null && (liveWindowService = iAdapterService4.getLiveWindowService()) != null) {
                liveWindowService.toggleLiveAudio(z);
            }
        }
        this.LJ = Boolean.valueOf(z);
    }

    public final void LJII(InterfaceC329310Coo interfaceC329310Coo, boolean z) {
        if (interfaceC329310Coo != null && interfaceC329310Coo.isPlaying()) {
            for (InterfaceC329310Coo interfaceC329310Coo2 : this.LJIIIIZZ) {
                if (!Intrinsics.areEqual(interfaceC329310Coo2.getPlayer(), interfaceC329310Coo.getPlayer()) && interfaceC329310Coo2.isPlaying()) {
                    if (z) {
                        if (C328910CoA.LIZ(interfaceC329310Coo2) || !LIZJ(interfaceC329310Coo2)) {
                            interfaceC329310Coo2.LJFF(false);
                            return;
                        }
                    } else {
                        interfaceC329310Coo2.LJFF(true);
                    }
                }
            }
        }
    }

    @Override // X.InterfaceC329490Cp6
    public final void LIZLLL(InterfaceC329310Coo interfaceC329310Coo, boolean z, boolean z2) {
        IHostAudioMuteService iHostAudioMuteService;
        if (interfaceC329310Coo == null || this.LIZIZ) {
            return;
        }
        this.LIZIZ = true;
        if (z2) {
            LJIILJJIL.put(interfaceC329310Coo.getScene(), Boolean.valueOf(z));
            if (!z && (iHostAudioMuteService = LJIILL) != null && iHostAudioMuteService.isGlobalMute()) {
                iHostAudioMuteService.setGlobalMuteExternal(false);
            }
        }
        LJII(interfaceC329310Coo, z);
        this.LIZIZ = false;
    }

    @Override // X.InterfaceC329490Cp6
    public final void LJFF(AbstractC329380Cov abstractC329380Cov, boolean z, boolean z2) {
        if (abstractC329380Cov == null) {
            return;
        }
        if (!this.LIZJ && !z2) {
            return;
        }
        Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC329310Coo) it.next()).LJI(abstractC329380Cov, false);
        }
        if (z) {
            Iterator it2 = ((ArrayList) this.LJIIIIZZ).iterator();
            while (true) {
                if (!it2.hasNext()) {
                    break;
                }
                Object next = it2.next();
                InterfaceC329310Coo interfaceC329310Coo = (InterfaceC329310Coo) next;
                if (!Intrinsics.areEqual(interfaceC329310Coo, abstractC329380Cov) && interfaceC329310Coo.LIZJ() && interfaceC329310Coo.isPlaying() && !C328910CoA.LIZ(interfaceC329310Coo)) {
                    if (next != null) {
                        return;
                    }
                }
            }
            C329360Cot c329360Cot = this.LIZLLL;
            if (c329360Cot != null) {
                if (c329360Cot.LIZ != 1 || !Intrinsics.areEqual(abstractC329380Cov, c329360Cot.LIZJ)) {
                    return;
                }
                c329360Cot.LIZIZ.LJ();
                this.LIZLLL = null;
                return;
            }
            if (Intrinsics.areEqual(this.LJIILIIL, Boolean.TRUE)) {
                return;
            }
            LJIILJJIL(false);
        }
    }

    @Override // X.InterfaceC329490Cp6
    public final void LIZ(AbstractC329380Cov abstractC329380Cov, boolean z, boolean z2) {
        if (abstractC329380Cov == null) {
            return;
        }
        boolean zLIZJ = LIZJ(abstractC329380Cov);
        abstractC329380Cov.LJFF(zLIZJ);
        Iterator it = ((ArrayList) this.LJIIIIZZ).iterator();
        while (it.hasNext()) {
            ((InterfaceC329310Coo) it.next()).LJI(abstractC329380Cov, true);
        }
        if ((!this.LIZJ && !z2) || !z) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        Iterator it2 = ((ArrayList) this.LJIIIIZZ).iterator();
        InterfaceC329310Coo interfaceC329310Coo = null;
        while (it2.hasNext()) {
            final InterfaceC329310Coo interfaceC329310Coo2 = (InterfaceC329310Coo) it2.next();
            if (!Intrinsics.areEqual(abstractC329380Cov, interfaceC329310Coo2) && interfaceC329310Coo2.isPlaying()) {
                if (C328910CoA.LIZ(interfaceC329310Coo2)) {
                    if (!zLIZJ) {
                        Boolean boolLJIIIZ = LJIIIZ();
                        if ((boolLJIIIZ == null && (boolLJIIIZ = this.LJ) == null) || !boolLJIIIZ.booleanValue()) {
                            interfaceC329310Coo = interfaceC329310Coo2;
                        }
                        interfaceC329310Coo2.LJFF(true);
                    } else if (Intrinsics.areEqual(LJIIIZ(), Boolean.FALSE)) {
                        Lazy lazy = UIUtils.LIZ;
                        UIUtils.LIZIZ().post(new Runnable() { // from class: X.0Cou
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                interfaceC329310Coo2.LJFF(false);
                            }
                        });
                    }
                } else if (abstractC329380Cov.LJ && interfaceC329310Coo2.LIZJ() && abstractC329380Cov.getPlayer() != null && !Intrinsics.areEqual(interfaceC329310Coo2.getPlayer(), abstractC329380Cov.getPlayer())) {
                    arrayList.add(interfaceC329310Coo2);
                    interfaceC329310Coo2.LJIIIZ();
                }
            }
        }
        if (interfaceC329310Coo == null) {
            interfaceC329310Coo = (InterfaceC329310Coo) CollectionsKt___CollectionsKt.firstOrNull((List) arrayList);
        }
        this.LIZLLL = null;
        if (interfaceC329310Coo != null) {
            if (Intrinsics.areEqual(interfaceC329310Coo.getScene(), "head_video") && Intrinsics.areEqual(abstractC329380Cov.LIZ, "head_video")) {
                return;
            }
            this.LIZLLL = new C329360Cot(interfaceC329310Coo, abstractC329380Cov);
        }
    }
}
