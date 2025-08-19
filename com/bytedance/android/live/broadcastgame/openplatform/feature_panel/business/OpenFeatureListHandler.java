package com.bytedance.android.live.broadcastgame.openplatform.feature_panel.business;

import X.C04YG;
import X.C0A2T;
import X.C0C7G;
import X.C1428370nAG;
import X.C1431240nEt;
import X.C1462500o3J;
import X.C1463230o4U;
import X.C1464190o62;
import X.C1464270o6A;
import X.C1464280o6B;
import X.C1465310o7q;
import X.C1479200oUF;
import X.C1635900sYz;
import X.C2456309d8;
import X.C2477809gb;
import X.C263200ADb;
import X.C637580Osr;
import X.InterfaceC1162204Zt;
import X.InterfaceC1462480o3H;
import X.InterfaceC1463120o4J;
import X.InterfaceC1463480o4t;
import X.InterfaceC1463510o4w;
import X.InterfaceC1702306eo;
import X.InterfaceC1951207dr;
import Y.AConsumerS117S0100000_30;
import android.content.Context;
import com.GlobalProxyLancet;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.base.model.ImageModel;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell;
import com.bytedance.android.live.broadcastgame.api.model.InteractEntranceResponseV2;
import com.bytedance.android.live.broadcastgame.api.model.InteractID;
import com.bytedance.android.live.broadcastgame.api.openplatform.PluginType;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.AbsOpenFeaturePanelViewModel;
import com.bytedance.android.live.broadcastgame.openplatform.feature_panel.viewmodel.LiveOpenFeaturePanelViewModel;
import com.bytedance.android.livesdk.arch.DSLRequest;
import com.bytedance.android.livesdk.chatroom.RoomContext;
import com.bytedance.android.livesdkapi.depend.model.live.LiveMode;
import com.bytedance.android.livesdkapi.depend.model.live.Room;
import com.bytedance.bdp.live.livecontainer.LiveOpenContainerProvider;
import com.bytedance.bdp.live.livecontainer.miniapp.MiniAppStartParams;
import com.bytedance.ies.sdk.widgets.DataCenter;
import com.bytedance.memoryx.StringBuilderCache;
import io.reactivex.Observable;
import io.reactivex.disposables.Disposable;
import java.io.File;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.io.FilesKt__UtilsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS112S1200000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS555S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.TypeIntrinsics;

/* loaded from: classes25.dex */
public final class OpenFeatureListHandler implements InterfaceC1463120o4J {
    public final /* synthetic */ C1428370nAG LIZ;
    public final AbsOpenFeaturePanelViewModel LIZIZ;
    public final InterfaceC1463480o4t LIZJ;
    public InteractEntranceResponseV2 LIZLLL;
    public InteractEntranceCell LJ;
    public final AtomicBoolean LJFF;
    public final AtomicBoolean LJI;
    public final Map<String, InteractEntranceCell> LJII;

    @Override // X.InterfaceC1463120o4J
    public final void LJIIJ() {
        this.LJ = null;
    }

    public final void LJIIJJI(Disposable disposable) {
        Intrinsics.checkNotNullParameter(disposable, "<this>");
        this.LIZ.LIZ(disposable);
    }

    @Override // X.InterfaceC1463220o4T
    public final AbsOpenFeaturePanelViewModel getViewModel() {
        return this.LIZIZ;
    }

    @Override // X.InterfaceC1463220o4T
    public final void onDestroy() {
        this.LIZ.LIZIZ();
    }

    public final String LJIILJJIL() {
        String sdkVersion;
        if (!C1463230o4U.LIZ(this) || (sdkVersion = EffectSDKUtils.getSdkVersion()) == null) {
            return "";
        }
        return sdkVersion;
    }

    public final long LJIIZILJ() {
        if (C1463230o4U.LIZ(this)) {
            return 2L;
        }
        return 1L;
    }

    public final LiveMode LJIILL() {
        RoomContext roomContextLIZLLL;
        InterfaceC1702306eo<LiveMode> interfaceC1702306eoYl1;
        if (!C1463230o4U.LIZ(this) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (interfaceC1702306eoYl1 = roomContextLIZLLL.Yl1()) == null) {
            return null;
        }
        return interfaceC1702306eoYl1.getValue();
    }

    @Override // X.InterfaceC1463120o4J
    public final boolean LIZJ() {
        InteractEntranceResponseV2 interactEntranceResponseV2 = this.LIZLLL;
        if (interactEntranceResponseV2 != null && (!interactEntranceResponseV2.a.isEmpty())) {
            LJIL(interactEntranceResponseV2.a, interactEntranceResponseV2.b, interactEntranceResponseV2.c, interactEntranceResponseV2.d, interactEntranceResponseV2.g, true, false);
            return true;
        }
        return false;
    }

    public final long LJIILLIIL() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (!C1463230o4U.LIZ(this) || (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) == null || (room = roomContextLIZLLL.getRoom()) == null || (value = room.getValue()) == null) {
            return 0L;
        }
        return value.getId();
    }

    public final int LJIJ() {
        RoomContext roomContextLIZLLL;
        InterfaceC1162204Zt<Room> room;
        Room value;
        if (C1463230o4U.LIZ(this) && (roomContextLIZLLL = C04YG.LIZLLL(RoomContext.R9, null, 0L, 3)) != null && (room = roomContextLIZLLL.getRoom()) != null && (value = room.getValue()) != null) {
            return value.visibilityRange;
        }
        return -1;
    }

    @Override // X.InterfaceC1463120o4J
    public final void LJFF() {
        int iBW0;
        String str;
        Observable observableLJIIIZ;
        String str2;
        if (C1463230o4U.LIZ(this)) {
            InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
            if (interfaceC1951207drLJI != null) {
                iBW0 = interfaceC1951207drLJI.bW0();
            } else {
                iBW0 = 0;
            }
            if (C637580Osr.LIZ()) {
                InterfaceC1463480o4t interfaceC1463480o4t = this.LIZJ;
                long jLJIIZILJ = LJIIZILJ();
                long jLJIILLIIL = LJIILLIIL();
                int iLJIJ = LJIJ();
                String strLJIILJJIL = LJIILJJIL();
                InteractEntranceResponseV2 interactEntranceResponseV2 = this.LIZLLL;
                if (interactEntranceResponseV2 == null || (str2 = interactEntranceResponseV2.f) == null) {
                    str2 = "0";
                }
                observableLJIIIZ = interfaceC1463480o4t.LJII(iLJIJ, strLJIILJJIL, jLJIIZILJ, str2, jLJIILLIIL, iBW0, "create_room");
            } else {
                InterfaceC1463480o4t interfaceC1463480o4t2 = this.LIZJ;
                long jLJIIZILJ2 = LJIIZILJ();
                long jLJIILLIIL2 = LJIILLIIL();
                int iLJIJ2 = LJIJ();
                String strLJIILJJIL2 = LJIILJJIL();
                InteractEntranceResponseV2 interactEntranceResponseV22 = this.LIZLLL;
                if (interactEntranceResponseV22 == null || (str = interactEntranceResponseV22.f) == null) {
                    str = "0";
                }
                observableLJIIIZ = interfaceC1463480o4t2.LJIIIZ(iLJIJ2, strLJIILJJIL2, str, jLJIIZILJ2, jLJIILLIIL2, iBW0);
            }
            DSLRequest dSLRequest = new DSLRequest(observableLJIIIZ);
            dSLRequest.LIZJ = new ALambdaS914S0100000_30(this, 679);
            dSLRequest.LIZLLL = new ALambdaS914S0100000_30(this, 681);
            LJIIJJI(dSLRequest.LIZ());
        }
    }

    @Override // X.InterfaceC1463120o4J
    public final void LJIIIZ() {
        int iBW0;
        String str;
        Observable observableLJIIIZ;
        String str2;
        InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
        if (interfaceC1951207drLJI != null) {
            iBW0 = interfaceC1951207drLJI.bW0();
        } else {
            iBW0 = 0;
        }
        if (C637580Osr.LIZ()) {
            InterfaceC1463480o4t interfaceC1463480o4t = this.LIZJ;
            long jLJIIZILJ = LJIIZILJ();
            long jLJIILLIIL = LJIILLIIL();
            int iLJIJ = LJIJ();
            String strLJIILJJIL = LJIILJJIL();
            InteractEntranceResponseV2 interactEntranceResponseV2 = this.LIZLLL;
            if (interactEntranceResponseV2 == null || (str2 = interactEntranceResponseV2.f) == null) {
                str2 = "0";
            }
            observableLJIIIZ = interfaceC1463480o4t.LJII(iLJIJ, strLJIILJJIL, jLJIIZILJ, str2, jLJIILLIIL, iBW0, "refresh");
        } else {
            InterfaceC1463480o4t interfaceC1463480o4t2 = this.LIZJ;
            long jLJIIZILJ2 = LJIIZILJ();
            long jLJIILLIIL2 = LJIILLIIL();
            int iLJIJ2 = LJIJ();
            String strLJIILJJIL2 = LJIILJJIL();
            InteractEntranceResponseV2 interactEntranceResponseV22 = this.LIZLLL;
            if (interactEntranceResponseV22 == null || (str = interactEntranceResponseV22.f) == null) {
                str = "0";
            }
            observableLJIIIZ = interfaceC1463480o4t2.LJIIIZ(iLJIJ2, strLJIILJJIL2, str, jLJIIZILJ2, jLJIILLIIL2, iBW0);
        }
        DSLRequest dSLRequest = new DSLRequest(observableLJIIIZ);
        dSLRequest.LIZJ = new ALambdaS914S0100000_30(this, 682);
        dSLRequest.LIZLLL = new ALambdaS914S0100000_30(this, 684);
        LJIIJJI(dSLRequest.LIZ());
    }

    public final String LJIILIIL() {
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel;
        InterfaceC1462480o3H interfaceC1462480o3H;
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.LIZIZ;
        if ((absOpenFeaturePanelViewModel instanceof LiveOpenFeaturePanelViewModel) && (liveOpenFeaturePanelViewModel = (LiveOpenFeaturePanelViewModel) absOpenFeaturePanelViewModel) != null && (interfaceC1462480o3H = liveOpenFeaturePanelViewModel.B) != null && interfaceC1462480o3H.LIZIZ() != null && LJIILL() != null) {
            Context context = interfaceC1462480o3H.LIZIZ();
            Intrinsics.checkNotNull(context);
            Intrinsics.checkNotNullParameter(context, "context");
            File fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir(context);
            Intrinsics.checkNotNullExpressionValue(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "getCacheDir(...)");
            String absolutePath = FilesKt__UtilsKt.resolve(FilesKt__UtilsKt.resolve(fileCom_ss_android_ugc_aweme_lancet_ipc_FileDirLancet_getCacheDir, "broadcastgame"), "open_feature_data").getAbsolutePath();
            String strLIZ = C0C7G.LIZ(LJIILL());
            StringBuilder sb = StringBuilderCache.get();
            sb.append(absolutePath);
            sb.append(File.separator);
            sb.append(strLIZ);
            sb.append(".txt");
            return StringBuilderCache.release(sb);
        }
        return "";
    }

    @Override // X.InterfaceC1463120o4J
    public final void LJII() {
        int iBW0;
        String str;
        Observable observableLJIIIZ;
        String str2;
        Ref.BooleanRef booleanRef = new Ref.BooleanRef();
        InterfaceC1951207dr interfaceC1951207drLJI = C1635900sYz.LJI();
        if (interfaceC1951207drLJI != null) {
            iBW0 = interfaceC1951207drLJI.bW0();
        } else {
            iBW0 = 0;
        }
        if (C637580Osr.LIZ()) {
            InterfaceC1463480o4t interfaceC1463480o4t = this.LIZJ;
            long jLJIIZILJ = LJIIZILJ();
            long jLJIILLIIL = LJIILLIIL();
            int iLJIJ = LJIJ();
            String strLJIILJJIL = LJIILJJIL();
            InteractEntranceResponseV2 interactEntranceResponseV2 = this.LIZLLL;
            if (interactEntranceResponseV2 == null || (str2 = interactEntranceResponseV2.f) == null) {
                str2 = "0";
            }
            observableLJIIIZ = interfaceC1463480o4t.LJII(iLJIJ, strLJIILJJIL, jLJIIZILJ, str2, jLJIILLIIL, iBW0, "click");
        } else {
            InterfaceC1463480o4t interfaceC1463480o4t2 = this.LIZJ;
            long jLJIIZILJ2 = LJIIZILJ();
            long jLJIILLIIL2 = LJIILLIIL();
            int iLJIJ2 = LJIJ();
            String strLJIILJJIL2 = LJIILJJIL();
            InteractEntranceResponseV2 interactEntranceResponseV22 = this.LIZLLL;
            if (interactEntranceResponseV22 == null || (str = interactEntranceResponseV22.f) == null) {
                str = "0";
            }
            observableLJIIIZ = interfaceC1463480o4t2.LJIIIZ(iLJIJ2, strLJIILJJIL2, str, jLJIIZILJ2, jLJIILLIIL2, iBW0);
        }
        DSLRequest dSLRequest = new DSLRequest(observableLJIIIZ);
        dSLRequest.LIZIZ = new ALambdaS555S0200000_30(this, booleanRef, 51);
        dSLRequest.LIZJ = new ALambdaS914S0100000_30(this, 676);
        dSLRequest.LIZLLL = new ALambdaS503S0200000_30(this, booleanRef, 79);
        LJIIJJI(dSLRequest.LIZ());
    }

    @Override // X.InterfaceC1463120o4J
    public final boolean LJI(InteractEntranceCell interactEntranceCell) {
        Intrinsics.checkNotNullParameter(interactEntranceCell, "interactEntranceCell");
        if (getViewModel().isInLive()) {
            this.LJ = interactEntranceCell;
            return true;
        }
        return false;
    }

    public final List<List<C1462500o3J>> LJJI(List<List<InteractEntranceCell>> list) {
        ArrayList arrayList = new ArrayList();
        this.LIZIZ.al1().LIZJ();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            List list2 = (List) it.next();
            ArrayList arrayList2 = new ArrayList();
            Iterator it2 = list2.iterator();
            while (it2.hasNext()) {
                arrayList2.add(this.LIZIZ.Yk1().LIZIZ((InteractEntranceCell) it2.next(), getViewModel().isInLive(), 1, false));
            }
            arrayList.add(arrayList2);
        }
        return arrayList;
    }

    public final void LJIJJLI(List<InteractEntranceCell> list) {
        LiveOpenFeaturePanelViewModel liveOpenFeaturePanelViewModel;
        InterfaceC1462480o3H interfaceC1462480o3H;
        DataCenter dataCenterLIZ;
        Object next;
        C1464280o6B c1464280o6BLJ;
        String strLJJI;
        Boolean boolValueOf;
        String strLJJI2;
        boolean z;
        if (!this.LJFF.getAndSet(true)) {
            C1479200oUF.LIZ.startRecord("preload_first_mini_app");
            Iterator<T> it = list.iterator();
            while (true) {
                if (it.hasNext()) {
                    next = it.next();
                    C1464280o6B c1464280o6BLJ2 = ((InteractEntranceCell) next).LJ();
                    if (c1464280o6BLJ2 != null && (strLJJI2 = c1464280o6BLJ2.LJJI()) != null) {
                        PluginType.Companion.getClass();
                        if (C1431240nEt.LIZ(strLJJI2) == PluginType.MINI_APP) {
                            z = true;
                        } else {
                            z = false;
                        }
                        boolValueOf = Boolean.valueOf(z);
                    } else {
                        boolValueOf = null;
                    }
                    if (Intrinsics.areEqual(boolValueOf, Boolean.TRUE)) {
                        break;
                    }
                } else {
                    next = null;
                    break;
                }
            }
            InteractEntranceCell interactEntranceCell = (InteractEntranceCell) next;
            if (interactEntranceCell != null && (c1464280o6BLJ = interactEntranceCell.LJ()) != null && (strLJJI = c1464280o6BLJ.LJJI()) != null) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("预加载小程序, schema: ");
                sb.append(strLJJI);
                C1465310o7q.LJI(StringBuilderCache.release(sb), "");
                LiveOpenContainerProvider liveOpenContainerProvider = LiveOpenContainerProvider.INSTANCE;
                List<String> listListOf = CollectionsKt__CollectionsJVMKt.listOf(strLJJI);
                MiniAppStartParams miniAppStartParams = new MiniAppStartParams();
                miniAppStartParams.setScene(C1464270o6A.LIZ);
                liveOpenContainerProvider.preLoadMiniApp(listListOf, miniAppStartParams);
            }
            C1479200oUF.LIZ.LIZ("preload_first_mini_app");
        }
        AbsOpenFeaturePanelViewModel absOpenFeaturePanelViewModel = this.LIZIZ;
        if ((absOpenFeaturePanelViewModel instanceof LiveOpenFeaturePanelViewModel) && (liveOpenFeaturePanelViewModel = (LiveOpenFeaturePanelViewModel) absOpenFeaturePanelViewModel) != null && (interfaceC1462480o3H = liveOpenFeaturePanelViewModel.B) != null && (dataCenterLIZ = interfaceC1462480o3H.LIZ()) != null) {
            ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(list, 10));
            Iterator<T> it2 = list.iterator();
            while (it2.hasNext()) {
                arrayList.add(((InteractEntranceCell) it2.next()).LJII());
            }
            dataCenterLIZ.lambda$put$1("data_broadcast_game_list", arrayList);
        }
    }

    public OpenFeatureListHandler(AbsOpenFeaturePanelViewModel viewModel, InterfaceC1463480o4t model) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        Intrinsics.checkNotNullParameter(model, "model");
        this.LIZ = new C1428370nAG();
        this.LIZIZ = viewModel;
        this.LIZJ = model;
        this.LJFF = new AtomicBoolean(false);
        this.LJI = new AtomicBoolean(false);
        this.LJII = new LinkedHashMap();
    }

    @Override // X.InterfaceC1463120o4J
    public final void LIZIZ(String appid, C1464190o62 callBack) {
        Intrinsics.checkNotNullParameter(appid, "appid");
        Intrinsics.checkNotNullParameter(callBack, "callBack");
        DSLRequest dSLRequest = new DSLRequest(this.LIZJ.LIZJ(LJIILLIIL(), LJIILJJIL()));
        dSLRequest.LIZJ = new ALambdaS112S1200000_30(callBack, this, appid, 3);
        dSLRequest.LIZLLL = new ALambdaS914S0100000_30((InterfaceC1463510o4w) callBack, 675);
        dSLRequest.LIZ();
    }

    public static List LJIIL(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        int i = 0;
        for (Object obj : list) {
            int i2 = i + 1;
            if (i < 0) {
                CollectionsKt__CollectionsKt.throwIndexOverflow();
            }
            ArrayList arrayList2 = new ArrayList();
            for (Object obj2 : (List) obj) {
                if (((InteractEntranceCell) obj2).a != InteractID.OpenMicroApp.getValue()) {
                    arrayList2.add(obj2);
                }
            }
            if (arrayList2.isEmpty()) {
                arrayList.add(((ArrayList) list2).get(i));
            }
            ((ArrayList) list).set(i, TypeIntrinsics.asMutableList(arrayList2));
            i = i2;
        }
        ((ArrayList) list2).removeAll(arrayList);
        ArrayList arrayList3 = new ArrayList();
        for (Object obj3 : list) {
            if (!((List) obj3).isEmpty()) {
                arrayList3.add(obj3);
            }
        }
        return TypeIntrinsics.asMutableList(arrayList3);
    }

    public final void LJIJI(long j, Function1<? super InteractEntranceResponseV2, Unit> function1, Function0<Unit> function0) {
        Disposable disposableSubscribe;
        if (getViewModel().isInLive()) {
            Observable<InteractEntranceResponseV2> observableLJ = this.LIZJ.LJ(j, LJIILIIL());
            if (observableLJ != null && (disposableSubscribe = observableLJ.subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(this, (OpenFeatureListHandler) function1, (Function1<? super InteractEntranceResponseV2, Unit>) 80), 305), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(function0, (Function0<Unit>) 678), 305))) != null) {
                LJIIJJI(disposableSubscribe);
            } else {
                function0.invoke();
            }
        }
    }

    public final List LJIJJ(long j, long j2, List list) {
        InteractEntranceCell interactEntranceCell;
        ArrayList arrayList = new ArrayList();
        this.LIZIZ.Zk1().LIZLLL(list);
        for (Object obj : this.LIZIZ.Zk1().LIZ()) {
            if (arrayList.size() < j && (interactEntranceCell = (InteractEntranceCell) ((LinkedHashMap) this.LJII).get(obj)) != null) {
                if (interactEntranceCell.e != j2) {
                    int i = interactEntranceCell.a;
                    String title = interactEntranceCell.b;
                    String str = interactEntranceCell.c;
                    ImageModel imageModel = interactEntranceCell.d;
                    List<String> list2 = interactEntranceCell.f;
                    String str2 = interactEntranceCell.g;
                    List<C2477809gb> list3 = interactEntranceCell.h;
                    C0A2T c0a2t = interactEntranceCell.i;
                    String str3 = interactEntranceCell.j;
                    String str4 = interactEntranceCell.k;
                    String str5 = interactEntranceCell.l;
                    List<String> list4 = interactEntranceCell.f5710m;
                    String str6 = interactEntranceCell.n;
                    List<C2456309d8> list5 = interactEntranceCell.o;
                    List<C263200ADb> list6 = interactEntranceCell.p;
                    Intrinsics.checkNotNullParameter(title, "title");
                    interactEntranceCell = new InteractEntranceCell(i, title, str, imageModel, j2, list2, str2, list3, c0a2t, str3, str4, str5, list4, str6, list5, list6);
                }
                arrayList.add(interactEntranceCell);
            }
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:219:0x0427 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:224:0x03eb A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void LJIL(java.util.List<com.bytedance.android.live.broadcastgame.api.model.InteractEntranceCell> r28, java.util.Map<java.lang.Long, com.bytedance.android.live.broadcastgame.api.model.GroupProperty> r29, java.util.List<java.lang.Long> r30, java.util.List<java.lang.Long> r31, long r32, boolean r34, boolean r35) {
        /*
            Method dump skipped, instructions count: 1170
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.live.broadcastgame.openplatform.feature_panel.business.OpenFeatureListHandler.LJIL(java.util.List, java.util.Map, java.util.List, java.util.List, long, boolean, boolean):void");
    }
}
