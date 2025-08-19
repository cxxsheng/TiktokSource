package com.bytedance.android.live.room.api.playopt.topspeed;

import X.C1621250sBM;
import X.InterfaceC1611180rv7;
import X.InterfaceC1620800sAd;
import X.InterfaceC282230Av4;
import com.bytedance.android.live.core.arch.mvvm.PropertyOwner;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.room.api.playopt.topspeed.TopSpeedModeManager;
import com.bytedance.android.live.room.api.playopt.topspeed.log.TopSpeedTrace;
import com.bytedance.android.livesdkapi.service.IPerfBalanceService;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.disposables.CompositeDisposable;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.jvm.internal.AFLambdaS330S0000000_32;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.ALambdaS969S0100000_32;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes27.dex */
public final class TopSpeedModeManager {
    public static final TopSpeedModeManager LJIIIZ = new TopSpeedModeManager();
    public final Lazy LIZ;
    public final Set<String> LIZIZ;
    public int LIZJ;
    public final PropertyOwner<Integer> LIZLLL;
    public final PropertyOwner<Integer> LJ;
    public final PropertyOwner<Boolean> LJFF;
    public final HashMap<String, List<InterfaceC1620800sAd>> LJI;
    public final PropertyOwner<Integer> LJII;
    public final PropertyOwner<String> LJIIIIZZ;

    public TopSpeedModeManager() {
        new CompositeDisposable();
        this.LIZ = LazyKt__LazyJVMKt.lazy(AFLambdaS330S0000000_32.get$arr$(31));
        this.LIZIZ = new LinkedHashSet();
        this.LIZLLL = new PropertyOwner<>(0);
        this.LJ = new PropertyOwner<>(0);
        this.LJFF = new PropertyOwner<>(Boolean.FALSE);
        this.LJI = new HashMap<>();
        this.LJII = new PropertyOwner<>(0);
        this.LJIIIIZZ = new PropertyOwner<>("");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static int LIZ() {
        if (((Boolean) C1621250sBM.LIZJ.c).booleanValue() && TopSpeedModeUtils.LIZ()) {
            PropertyOwner propertyOwner = C1621250sBM.LJ;
            if (((Boolean) propertyOwner.c).booleanValue() && ((Boolean) C1621250sBM.LJI.c).booleanValue()) {
                return 4;
            }
            if (((Boolean) propertyOwner.c).booleanValue()) {
                return 3;
            }
            if (((Boolean) C1621250sBM.LJI.c).booleanValue()) {
                return 2;
            }
            return 1;
        }
        return 0;
    }

    public final void LIZIZ() {
        if (!TopSpeedModeUtils.LIZ()) {
            return;
        }
        this.LIZIZ.clear();
        this.LIZJ = LIZ();
        IPerfBalanceService iPerfBalanceService = (IPerfBalanceService) this.LIZ.getValue();
        if (iPerfBalanceService != null) {
            iPerfBalanceService.updateFastModePermission(this.LIZJ);
        }
        TopSpeedTrace topSpeedTrace = TopSpeedTrace.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("TopSpeedAuthCode init update:::  code :  ");
        sb.append(this.LIZJ);
        topSpeedTrace.LIZ(StringBuilderCache.release(sb));
        IPerfBalanceService iPerfBalanceService2 = (IPerfBalanceService) this.LIZ.getValue();
        if (iPerfBalanceService2 != null) {
            iPerfBalanceService2.subscribePerfCode(new ALambdaS969S0100000_32(this, 7));
        }
        IPerfBalanceService iPerfBalanceService3 = (IPerfBalanceService) this.LIZ.getValue();
        if (iPerfBalanceService3 != null) {
            iPerfBalanceService3.subscribeProcess(new ALambdaS916S0100000_32(this, 70));
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void LIZLLL() {
        int iLIZ = LIZ();
        if (iLIZ != this.LIZJ) {
            this.LIZJ = iLIZ;
            IPerfBalanceService iPerfBalanceService = (IPerfBalanceService) this.LIZ.getValue();
            if (iPerfBalanceService != null) {
                iPerfBalanceService.updateFastModePermission(this.LIZJ);
            }
            if (this.LIZJ == 0 || ((Boolean) C1621250sBM.LJI.c).booleanValue()) {
                this.LIZIZ.clear();
            }
            TopSpeedTrace topSpeedTrace = TopSpeedTrace.LIZ;
            StringBuilder sb = StringBuilderCache.get();
            sb.append("更新用户授权:::  ");
            sb.append(this.LIZJ);
            topSpeedTrace.LIZ(StringBuilderCache.release(sb));
        }
    }

    public final void LIZJ(InterfaceC1611180rv7 scene, InterfaceC1620800sAd listener) {
        Intrinsics.checkNotNullParameter(scene, "scene");
        Intrinsics.checkNotNullParameter(listener, "listener");
        StringBuilder sb = StringBuilderCache.get();
        sb.append("live_resource_");
        sb.append(scene.getKey());
        final String strRelease = StringBuilderCache.release(sb);
        if (this.LJI.containsKey(strRelease)) {
            List<InterfaceC1620800sAd> list = this.LJI.get(strRelease);
            if (list != null) {
                list.add(listener);
            }
            StringBuilder sb2 = StringBuilderCache.get();
            sb2.append("the scene ");
            sb2.append(strRelease);
            sb2.append(" add listener");
            ALogger.i("LiveTopSpeedLog", StringBuilderCache.release(sb2));
            return;
        }
        this.LJI.put(strRelease, CollectionsKt__CollectionsKt.mutableListOf(listener));
        StringBuilder sb3 = StringBuilderCache.get();
        sb3.append("the scene ");
        sb3.append(strRelease);
        sb3.append(" register");
        ALogger.i("LiveTopSpeedLog", StringBuilderCache.release(sb3));
        IPerfBalanceService iPerfBalanceService = (IPerfBalanceService) this.LIZ.getValue();
        if (iPerfBalanceService == null) {
            return;
        }
        iPerfBalanceService.registerAtomicAbility(strRelease, "community", new InterfaceC282230Av4(strRelease) { // from class: X.0sAc
            public final String a;

            @Override // X.InterfaceC282200Av1
            public final void onPropertyChange(Map<String, ? extends Object> property) {
                Intrinsics.checkNotNullParameter(property, "property");
            }

            {
                Intrinsics.checkNotNullParameter(strRelease, "scene");
                this.a = strRelease;
            }

            @Override // X.InterfaceC282230Av4
            public final boolean onLevelChange(int i) {
                Integer numValueOf;
                TopSpeedModeManager topSpeedModeManager = TopSpeedModeManager.LJIIIZ;
                List<InterfaceC1620800sAd> list2 = TopSpeedModeManager.LJIIIZ.LJI.get(this.a);
                StringBuilder sb4 = StringBuilderCache.get();
                sb4.append("the scene listeners size ");
                if (list2 != null) {
                    numValueOf = Integer.valueOf(list2.size());
                } else {
                    numValueOf = null;
                }
                sb4.append(numValueOf);
                ALogger.w("LiveTopSpeedLog", StringBuilderCache.release(sb4));
                boolean zLIZ = false;
                if (i < 0) {
                    if (list2 != null) {
                        Iterator<T> it = list2.iterator();
                        while (it.hasNext()) {
                            zLIZ = ((InterfaceC1620800sAd) it.next()).LIZJ();
                            StringBuilder sb5 = StringBuilderCache.get();
                            sb5.append("the scene ");
                            sb5.append(this.a);
                            sb5.append(" was degrade");
                            ALogger.w("LiveTopSpeedLog", StringBuilderCache.release(sb5));
                        }
                    }
                    TopSpeedModeManager topSpeedModeManager2 = TopSpeedModeManager.LJIIIZ;
                    TopSpeedModeManager topSpeedModeManager3 = TopSpeedModeManager.LJIIIZ;
                    String scene2 = this.a;
                    topSpeedModeManager3.getClass();
                    Intrinsics.checkNotNullParameter(scene2, "scene");
                    topSpeedModeManager3.LIZIZ.add(scene2);
                    return zLIZ;
                }
                if (list2 != null) {
                    Iterator<T> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        zLIZ = ((InterfaceC1620800sAd) it2.next()).LIZ();
                        StringBuilder sb6 = StringBuilderCache.get();
                        sb6.append("the scene ");
                        sb6.append(this.a);
                        sb6.append(" was origin");
                        ALogger.w("LiveTopSpeedLog", StringBuilderCache.release(sb6));
                    }
                }
                TopSpeedModeManager topSpeedModeManager4 = TopSpeedModeManager.LJIIIZ;
                TopSpeedModeManager topSpeedModeManager5 = TopSpeedModeManager.LJIIIZ;
                String scene3 = this.a;
                topSpeedModeManager5.getClass();
                Intrinsics.checkNotNullParameter(scene3, "scene");
                topSpeedModeManager5.LIZIZ.remove(scene3);
                return zLIZ;
            }
        });
    }
}
