package com.bytedance.android.livesdk.gift.platform.core.scope.service;

import X.C02GX;
import X.C07VH;
import X.C1148580fsz;
import X.C1148680ft9;
import X.C1419620mw9;
import X.C1421050myS;
import X.C1486800ogV;
import X.C1621630sBy;
import X.C1635670sYc;
import X.C1639390sec;
import X.C1640740sgn;
import X.C1640750sgo;
import X.C1640780sgr;
import X.C1640980shB;
import X.C1641000shD;
import X.C1641370sho;
import X.C1641740siP;
import X.C1641780siT;
import X.C1641980sin;
import X.C1643000skR;
import X.C1643170ski;
import X.C1643430sl8;
import X.C1644670sn8;
import X.C1645650soi;
import X.C1645710soo;
import X.C1645910sp8;
import X.C1649330sue;
import X.C1650630swk;
import X.C1651230sxi;
import X.C17HY;
import X.C17P7;
import X.C17P8;
import X.C20470614wf;
import X.C21126817fD;
import X.C21127317fI;
import X.C21128817fX;
import X.C21142517hk;
import X.C21201217rD;
import X.C21201317rE;
import X.C21201417rF;
import X.C21212317t0;
import X.C21212617t3;
import X.C21212817t5;
import X.C21213917tG;
import X.C21214017tH;
import X.C21216917tk;
import X.C21217017tl;
import X.C21223317um;
import X.C21236917wy;
import X.C21248617yr;
import X.C406200FpX;
import X.C658270Pl8;
import X.C946800adX;
import X.InterfaceC1162204Zt;
import X.InterfaceC1610706Cg;
import X.InterfaceC1639920sfT;
import X.InterfaceC1640970shA;
import X.InterfaceC1641890sie;
import X.InterfaceC1645930spA;
import X.InterfaceC1651240sxj;
import X.InterfaceC20867216eR;
import X.InterfaceC21097617aV;
import X.InterfaceC21128917fY;
import X.InterfaceC21141917he;
import X.InterfaceC21142417hj;
import X.InterfaceC21212917t6;
import X.InterfaceC21213017t7;
import X.InterfaceC21213117t8;
import X.InterfaceC21214317tK;
import X.InterfaceC21214417tL;
import X.InterfaceC21215117tS;
import Y.AActionS52S0201000_43;
import Y.AActionS602S0100000_43;
import Y.AConsumerS130S0100000_43;
import Y.AConsumerS288S0200000_43;
import android.os.Build;
import android.os.SystemClock;
import android.util.LongSparseArray;
import android.util.Pair;
import com.GlobalProxyLancet;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.AssetCleanStrategy;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.ResourceH265Model;
import com.bytedance.android.live.core.resources.ResourceH265SuperModel;
import com.bytedance.android.live.core.resources.ResourceModel;
import com.bytedance.android.live.core.utils.UtilityKotlinExtentionsKt;
import com.bytedance.android.live.network.response.ExtraResponse;
import com.bytedance.android.live.revenue.core.scope.RevenueGlobalScope;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.AssetsListResult;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.model.IGiftPage;
import com.bytedance.android.livesdk.gift.model.IImageTemplate;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager;
import com.bytedance.android.livesdk.gift.platform.core.GiftContext;
import com.bytedance.android.livesdk.gift.platform.core.download.TTDownloadException;
import com.bytedance.android.livesdk.gift.platform.core.manager.GiftManagerKt;
import com.bytedance.android.livesdk.gift.platform.core.scope.GiftScope;
import com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService;
import com.bytedance.android.livesdk.revenue.monitor.EventModule;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.scope.ScopeManager;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.Md5InvalidException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.NetworkException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.UnzipException;
import com.bytedance.kmp.livesdk.gift.platform.resourcemanager.exception.WriteStorageException;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.TransmitHandler;
import com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter;
import com.ss.android.ugc.quota.BDNetworkTagManager;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.SingleEmitter;
import io.reactivex.SingleOnSubscribe;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import io.reactivex.disposables.Disposable;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS341S0000000_43;
import kotlin.jvm.internal.AFLambdaS388S0000000_30;
import kotlin.jvm.internal.AFLambdaS402S0000000_43;
import kotlin.jvm.internal.ALambdaS132S0101000_32;
import kotlin.jvm.internal.ALambdaS874S0100000_43;
import kotlin.jvm.internal.ALambdaS916S0100000_32;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.TypesJVMKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class AssetsService implements C07VH, InterfaceC1610706Cg, IAssetsManager {
    public InterfaceC21141917he A;
    public InterfaceC1641890sie B;
    public InterfaceC21214317tK C;
    public InterfaceC21142417hj D;
    public final boolean E;
    public final boolean F;
    public final Lazy G;
    public final String[] H;
    public final String[] I;

    /* renamed from: J, reason: collision with root package name */
    public boolean f6547J;
    public final C21127317fI a;
    public final C21213917tG b;
    public final List<InterfaceC1640970shA> c;
    public final CopyOnWriteArrayList<IAssetsModel> d;
    public final LongSparseArray<IAssetsModel> e;
    public final JSONObject f;
    public Disposable g;
    public InterfaceC21213117t8 h;
    public final InterfaceC21128917fY i;
    public InterfaceC21214417tL j;
    public InterfaceC21213017t7 k;
    public final ConcurrentHashMap<Long, Boolean> l;

    /* renamed from: m, reason: collision with root package name */
    public boolean f6548m;
    public boolean n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public boolean s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f6549t;
    public final List<Long> u;
    public boolean v;
    public final ConcurrentHashMap<Long, C1651230sxi> w;
    public boolean x;
    public final CompositeDisposable y;
    public final List<IAssetsModel> z;

    @Override // X.C07VH
    public final void onStop() {
        this.y.clear();
    }

    @Override // X.InterfaceC1641570si8
    public final void G60() {
        InterfaceC1645930spA interfaceC1645930spALIZ;
        if (this.E && (interfaceC1645930spALIZ = C1645910sp8.LIZ()) != null) {
            interfaceC1645930spALIZ.cancelAllDownload();
        }
    }

    public final Pair<String, String> LJIIJ() {
        if (((Boolean) this.G.getValue()).booleanValue()) {
            return BDNetworkTagManager.getInstance().buildBDNetworkTag(new BDNetworkTagContextProviderAdapter() { // from class: com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService$generateHeaderTag$1
                @Override // com.ss.android.ugc.quota.BDNetworkTagContextProviderAdapter, com.ss.android.ugc.quota.IBDNetworkTagContextProvider
                public final int triggerType() {
                    return 1;
                }
            });
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final int aB0() {
        if (!this.o) {
            this.p = C21201317rE.LIZ();
        }
        if (this.p) {
            return this.e.size();
        }
        return this.d.size();
    }

    public final void LJIILL() {
        if (((Boolean) C21201317rE.LJII.getValue(null, C21201317rE.LIZ[6])).booleanValue() && C1641000shD.LIZIZ() && Build.VERSION.SDK_INT >= 26 && !this.v) {
            this.v = true;
            ALogger.e("zsben", "link so from host to ve");
            Single.create(new SingleOnSubscribe() { // from class: X.0oWB
                @Override // io.reactivex.SingleOnSubscribe
                public final void subscribe(SingleEmitter<Unit> it) {
                    Intrinsics.checkNotNullParameter(it, "it");
                    try {
                        ((InterfaceC1480300oW1) C658270Pl8.LIZ(InterfaceC1480300oW1.class)).getEffectSDKVersion();
                        ((InterfaceC1480300oW1) C658270Pl8.LIZ(InterfaceC1480300oW1.class)).initDownloadableModelSupport();
                        ((InterfaceC21215117tS) C658270Pl8.LIZ(InterfaceC21215117tS.class)).linkNSForLive();
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.co.sco.se.AssetsService$linkSoFromHostToVE$1", "sub1", "java/lang/Throwable", ProfileManager.VERSION);
                        ALogger.e("zsben", "link so error");
                    }
                }
            }).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) AFLambdaS402S0000000_43.get$arr$(162), 201), new AConsumerS130S0100000_43((Function1) AFLambdaS388S0000000_30.get$arr$(297), 201));
        }
    }

    public final boolean LJJIJL() {
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtSl1;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtSl12;
        InterfaceC1162204Zt<Boolean> interfaceC1162204ZtSl13;
        if (C1641000shD.LIZIZ()) {
            try {
                LJIILL();
                GiftContext giftContextLIZIZ = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ != null && (interfaceC1162204ZtSl12 = giftContextLIZIZ.sl1()) != null) {
                    interfaceC1162204ZtSl12.setValue(Boolean.valueOf(this.v));
                }
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.co.sco.se.ass6", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
                GiftContext giftContextLIZIZ2 = C1644670sn8.LIZIZ();
                if (giftContextLIZIZ2 != null && (interfaceC1162204ZtSl1 = giftContextLIZIZ2.sl1()) != null) {
                    interfaceC1162204ZtSl1.setValue(Boolean.FALSE);
                }
            }
        } else {
            GiftContext giftContextLIZIZ3 = C1644670sn8.LIZIZ();
            if (giftContextLIZIZ3 != null && (interfaceC1162204ZtSl13 = giftContextLIZIZ3.sl1()) != null) {
                interfaceC1162204ZtSl13.setValue(Boolean.TRUE);
            }
        }
        try {
            EffectSDKUtils.getSdkVersion();
            this.f6547J = true;
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.li.gi.pla.co.sco.se.ass6", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
            this.f6547J = false;
        }
        if (this.f6547J) {
            return true;
        }
        try {
            if (C1641000shD.LIZ() && !C1641000shD.LIZIZ()) {
                LJIIZILJ(1, this.I);
            } else if (!C1641000shD.LIZIZ()) {
                LJIIZILJ(2, this.H);
            }
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.li.gi.pla.co.sco.se.ass6", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            EffectSDKUtils.getSdkVersion();
            this.f6547J = true;
        } catch (Throwable th4) {
            CatcherTrace.reportThrowable(th4, "c.b.a.li.gi.pla.co.sco.se.ass6", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
            this.f6547J = false;
        }
        if (this.f6547J) {
            C21223317um.LIZ("BEFViewLogger", "try load effect so success");
        } else {
            C21223317um.LIZ("BEFViewLogger", "try load effect so fail");
        }
        return this.f6547J;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void XV() throws Throwable {
        IAssetsModel iAssetsModelWa;
        if (C1641370sho.LJ()) {
            return;
        }
        GiftManagerKt.LIZ.getClass();
        Iterator it = GiftManagerKt.LJIILLIIL().iterator();
        while (it.hasNext()) {
            for (IGift iGift : ((IGiftPage) it.next()).getGifts()) {
                if (iGift.isForLinkMic() && iGift.getType() == 4 && (iAssetsModelWa = Wa(iGift.getPrimaryEffectId())) != null) {
                    if (((Boolean) C21201317rE.LJIIJ.getValue(null, C21201317rE.LIZ[9])).booleanValue()) {
                        Completable.complete().observeOn(Schedulers.single()).subscribe(new AActionS52S0201000_43(this, iAssetsModelWa, 1));
                    }
                    if (iAssetsModelWa.getModelRequirements() != null && (!r0.isEmpty())) {
                        IRevBroadcastService iRevBroadcastService = (IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class);
                        List<String> modelRequirements = iAssetsModelWa.getModelRequirements();
                        Intrinsics.checkNotNull(modelRequirements);
                        iRevBroadcastService.downloadRequirements(modelRequirements);
                    }
                }
            }
        }
    }

    @Override // X.C07VH
    public final void onStart() {
        InterfaceC21214417tL c21214017tH;
        boolean z;
        InterfaceC21213117t8 interfaceC21213117t8LIZJ;
        if (C1641000shD.LIZIZ()) {
            c21214017tH = new C21217017tl();
        } else if (C1641000shD.LIZ()) {
            c21214017tH = new C21216917tk();
        } else {
            c21214017tH = new C21214017tH();
        }
        this.j = c21214017tH;
        boolean z2 = true;
        if (!C21201217rD.LIZLLL().getDownloadShowGiftEnable() && !C21201217rD.LIZLLL().getDownloadSpecialRowGiftEnable()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            interfaceC21213117t8LIZJ = this.b;
        } else {
            InterfaceC21214417tL interfaceC21214417tL = this.j;
            if (interfaceC21214417tL == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mDownloadPolicyFactory");
                interfaceC21214417tL = null;
            }
            interfaceC21213117t8LIZJ = interfaceC21214417tL.LIZJ(this);
        }
        this.h = interfaceC21213117t8LIZJ;
        InterfaceC21214417tL interfaceC21214417tL2 = this.j;
        if (interfaceC21214417tL2 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mDownloadPolicyFactory");
            interfaceC21214417tL2 = null;
        }
        this.k = interfaceC21214417tL2.LIZ();
        boolean zLIZ = C20470614wf.LIZ();
        this.n = zLIZ;
        if (zLIZ) {
            this.f6548m = ((Boolean) C21201317rE.LIZIZ.getValue(null, C21201317rE.LIZ[0])).booleanValue();
        }
        if (!C21201317rE.LIZJ().getSettingReadOpt()) {
            C21201417rF.LIZ.getClass();
            if (!((Boolean) C21201417rF.LJIJ.getValue()).booleanValue()) {
                z2 = false;
            }
        }
        this.o = z2;
        if (z2) {
            this.p = C21201317rE.LIZ();
        }
        this.q = ((InterfaceC1651240sxj) C21201217rD.LJIIJJI.getValue(null, C21201217rD.LIZ[10])).getEnableClean();
        ReadOnlyProperty readOnlyProperty = C21201317rE.LJ;
        KProperty<?>[] kPropertyArr = C21201317rE.LIZ;
        this.r = ((Boolean) readOnlyProperty.getValue(null, kPropertyArr[3])).booleanValue();
        this.s = ((Boolean) C21201317rE.LJFF.getValue(null, kPropertyArr[4])).booleanValue();
        ((Boolean) C21201317rE.LJI.getValue(null, kPropertyArr[5])).booleanValue();
        this.x = C21201217rD.LJI();
        InterfaceC21141917he interfaceC21141917heLJFF = C21201217rD.LJFF();
        this.A = interfaceC21141917heLJFF;
        this.D = interfaceC21141917heLJFF.getEffectApiAddParam();
        this.B = C21201217rD.LJ();
        this.C = C21201217rD.LIZJ();
        AssetsUtils.LIZ = -1L;
        AssetsUtils.LIZIZ = ((Boolean) C21201317rE.LJIIL.getValue(null, kPropertyArr[11])).booleanValue();
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void fJ(String str) {
        if (str == null) {
            return;
        }
        AssetsUtils.LIZLLL(str);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final String AY0(long j) {
        return Jf0(j, this.i.getAllowDownload());
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final boolean kG0(IAssetsModel iAssetsModel) {
        InterfaceC21213017t7 interfaceC21213017t7 = this.k;
        if (interfaceC21213017t7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAssetsManagerSupport");
            interfaceC21213017t7 = null;
        }
        return interfaceC21213017t7.LIZIZ(iAssetsModel);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final String Ui(long j) {
        InterfaceC21213017t7 interfaceC21213017t7 = this.k;
        if (interfaceC21213017t7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAssetsManagerSupport");
            interfaceC21213017t7 = null;
        }
        C21128817fX c21128817fXLIZ = interfaceC21213017t7.LIZ(Wa(j), 0);
        if (c21128817fXLIZ == null) {
            return null;
        }
        return c21128817fXLIZ.LIZJ;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final void jb(InterfaceC1640970shA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.c).contains(listener)) {
            ((ArrayList) this.c).add(listener);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final void jd(InterfaceC1640970shA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.c).contains(listener)) {
            ((ArrayList) this.c).remove(listener);
        }
    }

    public static long LJIJ(long j) {
        InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
        StringBuilder sb = StringBuilderCache.get();
        sb.append("repeat_download_time_");
        sb.append(j);
        String strRelease = StringBuilderCache.release(sb);
        InterfaceC21097617aV interfaceC21097617aV2 = C21126817fD.LIZ;
        long j2 = Long.parseLong(interfaceC21097617aV2.LJI(strRelease, "0")) + 1;
        StringBuilder sb2 = StringBuilderCache.get();
        sb2.append("repeat_download_time_");
        sb2.append(j);
        interfaceC21097617aV2.LJ(StringBuilderCache.release(sb2), String.valueOf(j2));
        return j2;
    }

    public final void LJJIJIIJIL(List<? extends IAssetsModel> list) {
        if (!this.A.getDiffCleanEnable() || Lists.isEmpty(list)) {
            return;
        }
        Single.just(1).observeOn(Schedulers.io()).subscribe(new AConsumerS288S0200000_43(this, list, 0), C1421050myS.a);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final IAssetsModel Wa(long j) {
        if (!this.o) {
            this.p = C21201317rE.LIZ();
        }
        IAssetsModel iAssetsModel = this.e.get(j);
        if (iAssetsModel != null) {
            return iAssetsModel;
        }
        CopyOnWriteArrayList<IAssetsModel> copyOnWriteArrayList = this.d;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        Iterator<IAssetsModel> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IAssetsModel next = it.next();
            if (next.getId() == j) {
                boolean z = AssetsUtils.LIZIZ;
                return next;
            }
        }
        return null;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final boolean V9(long j) {
        if (this.n) {
            if (this.f6548m && this.l.size() > 0 && this.l.containsKey(Long.valueOf(j))) {
                return true;
            }
        } else if (((Boolean) C21201317rE.LIZIZ.getValue(null, C21201317rE.LIZ[0])).booleanValue() && this.l.size() > 0 && this.l.containsKey(Long.valueOf(j))) {
            return true;
        }
        return LJIILJJIL(Wa(j));
    }

    public final void LIZ(List<Long> showGiftAssetId) {
        Intrinsics.checkNotNullParameter(showGiftAssetId, "showGiftAssetId");
        if (!C21201217rD.LIZLLL().getDownloadShowGiftEnable() && !C21201217rD.LIZLLL().getDownloadSpecialRowGiftEnable()) {
            return;
        }
        boolean z = AssetsUtils.LIZIZ;
        if (AssetsUtils.LIZIZ(C1641980sin.LJII())) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        for (Long l : showGiftAssetId) {
            long jLongValue = l.longValue();
            if (!((ArrayList) this.u).contains(Long.valueOf(jLongValue))) {
                arrayList.add(l);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            IAssetsModel iAssetsModelWa = Wa(((Number) it.next()).longValue());
            if (iAssetsModelWa != null) {
                arrayList2.add(iAssetsModelWa);
            }
        }
        List<IAssetsModel> listLIZLLL = LIZLLL(arrayList2);
        InterfaceC21213117t8 interfaceC21213117t8 = this.h;
        if (interfaceC21213117t8 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
            interfaceC21213117t8 = null;
        }
        interfaceC21213117t8.LIZ(CollectionsKt___CollectionsKt.toMutableList((Collection) listLIZLLL), C1641980sin.LJII());
    }

    public final List<IAssetsModel> LIZLLL(List<? extends IAssetsModel> list) {
        boolean zBooleanValue;
        String str;
        String str2;
        ArrayList arrayList = new ArrayList();
        if (!this.A.getDownloadBlackConfig().getEnable()) {
            arrayList.addAll(list);
            return arrayList;
        }
        C21127317fI c21127317fI = (C21127317fI) C1486800ogV.LIZ(C21127317fI.class);
        ArrayList arrayList2 = new ArrayList();
        if (c21127317fI.LIZLLL().getDownloadBlackConfig().getEnable()) {
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            for (Map.Entry<String, Long> entry : c21127317fI.c.entrySet()) {
                String key = entry.getKey();
                if (jCurrentTimeMillis - entry.getValue().longValue() < c21127317fI.LIZLLL().getDownloadBlackConfig().getExpireTime()) {
                    arrayList2.add(key);
                }
            }
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("黑名单内容: ");
        sb.append(arrayList2);
        C21223317um.LIZJ(4, "GiftAssetClean", StringBuilderCache.release(sb), null);
        Boolean value = c21127317fI.f.getValue();
        if (value != null) {
            zBooleanValue = value.booleanValue();
        } else {
            zBooleanValue = false;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            IAssetsModel iAssetsModel = (IAssetsModel) it.next();
            InterfaceC21213017t7 interfaceC21213017t7 = this.k;
            if (interfaceC21213017t7 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("mAssetsManagerSupport");
                interfaceC21213017t7 = null;
            }
            C21128817fX c21128817fXLIZ = interfaceC21213017t7.LIZ(iAssetsModel, 0);
            if (c21128817fXLIZ != null) {
                str = c21128817fXLIZ.LIZJ;
            } else {
                str = null;
            }
            if (C1419620mw9.LIZ(str)) {
                if (iAssetsModel.getDownloadType() != 4 || zBooleanValue) {
                    if (c21128817fXLIZ != null) {
                        str2 = c21128817fXLIZ.LIZJ;
                    } else {
                        str2 = null;
                    }
                    if (!CollectionsKt___CollectionsKt.contains(arrayList2, str2) || iAssetsModel.getDownloadType() == 1) {
                    }
                }
            }
            arrayList.add(iAssetsModel);
        }
        return arrayList;
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0054  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean LJIILJJIL(com.bytedance.android.live.core.resources.IAssetsModel r5) {
        /*
            r4 = this;
            X.17t7 r0 = r4.k
            if (r0 != 0) goto La
            java.lang.String r0 = "mAssetsManagerSupport"
            kotlin.jvm.internal.Intrinsics.throwUninitializedPropertyAccessException(r0)
            r0 = 0
        La:
            boolean r3 = r0.LIZJ(r5)
            if (r5 == 0) goto L7b
            int r1 = r5.getResourceType()
            r0 = 5
            if (r1 != r0) goto L54
            java.util.List r0 = r5.getModelRequirements()
            if (r0 == 0) goto L54
            java.util.List r0 = r5.getModelRequirements()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L54
            java.lang.Class<com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService> r0 = com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService.class
            X.0P7M r1 = X.C658270Pl8.LIZ(r0)
            com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService r1 = (com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService) r1
            java.util.List r0 = r5.getModelRequirements()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r1.J41(r0)
            if (r3 == 0) goto L80
            if (r0 == 0) goto L80
        L43:
            r3 = 1
        L44:
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Boolean> r2 = r4.l
            long r0 = r5.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.put(r1, r0)
        L53:
            return r3
        L54:
            int r1 = r5.getResourceType()
            r0 = 8
            if (r1 != r0) goto L7b
            X.0AKR r0 = r5.getLokiExtraModel()
            if (r0 == 0) goto L7b
            X.0AKR r0 = r5.getLokiExtraModel()
            if (r0 == 0) goto L79
            java.lang.Class<X.0oW1> r0 = X.InterfaceC1480300oW1.class
            X.0P7M r0 = X.C658270Pl8.LIZ(r0)
            X.0oW1 r0 = (X.InterfaceC1480300oW1) r0
            boolean r0 = r0.AS(r5)
        L74:
            if (r3 == 0) goto L80
            if (r0 == 0) goto L80
            goto L43
        L79:
            r0 = 1
            goto L74
        L7b:
            if (r3 == 0) goto L53
            if (r5 == 0) goto L53
            goto L44
        L80:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService.LJIILJJIL(com.bytedance.android.live.core.resources.IAssetsModel):boolean");
    }

    @Override // X.InterfaceC1641570si8
    public final boolean gU(IAssetsModel iAssetsModel, int i) {
        return u60(iAssetsModel, null, i, null);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void qp0(int i, String traceFlag) throws JSONException {
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        LJJIIZI(i, traceFlag, false);
    }

    public static List LJIIIZ(List list, List list2) {
        ArrayList arrayList = new ArrayList();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            IAssetsModel iAssetsModel = (IAssetsModel) it.next();
            if (!((ArrayList) list2).contains(Long.valueOf(iAssetsModel.getId()))) {
                arrayList.add(iAssetsModel);
            }
        }
        return arrayList;
    }

    public final void LJIIZILJ(int i, String[] strArr) {
        for (String str : strArr) {
            try {
                ((InterfaceC21215117tS) C658270Pl8.LIZ(InterfaceC21215117tS.class)).loadLibraryV2(i, C1621630sBy.LJI(), ((InterfaceC21215117tS) C658270Pl8.LIZ(InterfaceC21215117tS.class)).getHostPackageName(), str, AssetsService.class.getClassLoader());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.li.gi.pla.co.sco.se.ass6", "lolib3", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    public final void LJJIJIL(int i, boolean z) {
        if (i == 1006 && !((ArrayList) this.z).isEmpty()) {
            if (this.h == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
            }
            if (!AssetsUtils.LIZIZ(z)) {
                InterfaceC21213117t8 interfaceC21213117t8 = this.h;
                if (interfaceC21213117t8 == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                    interfaceC21213117t8 = null;
                }
                interfaceC21213117t8.LIZLLL(i, this.z, z);
            }
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final String Jf0(long j, boolean z) {
        long keepAliveTime;
        IAssetsModel iAssetsModelWa = Wa(j);
        String strLJIIIIZZ = null;
        if (iAssetsModelWa == null) {
            return null;
        }
        InterfaceC21213017t7 interfaceC21213017t7 = this.k;
        if (interfaceC21213017t7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAssetsManagerSupport");
            interfaceC21213017t7 = null;
        }
        C21128817fX c21128817fXLIZ = interfaceC21213017t7.LIZ(iAssetsModelWa, 0);
        if (c21128817fXLIZ == null) {
            return null;
        }
        InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
        if (interfaceC1645930spALIZ != null) {
            strLJIIIIZZ = interfaceC1645930spALIZ.LJIIIIZZ(c21128817fXLIZ, z);
        }
        if (C1419620mw9.LIZ(strLJIIIIZZ)) {
            C21127317fI c21127317fI = this.a;
            String str = c21128817fXLIZ.LIZJ;
            long jLIZIZ = C946800adX.LIZIZ() / 1000;
            AssetCleanStrategy cleanStrategy = iAssetsModelWa.getCleanStrategy();
            if (cleanStrategy != null) {
                keepAliveTime = cleanStrategy.getKeepAliveTime();
            } else {
                keepAliveTime = 0;
            }
            c21127317fI.LJIJ(jLIZIZ, 0L, j, keepAliveTime, str);
        }
        return strLJIIIIZZ;
    }

    public AssetsService(C21127317fI resourceRecordService, C21213917tG assetsDownloadPolicyService) {
        Intrinsics.checkNotNullParameter(resourceRecordService, "resourceRecordService");
        Intrinsics.checkNotNullParameter(assetsDownloadPolicyService, "assetsDownloadPolicyService");
        this.a = resourceRecordService;
        this.b = assetsDownloadPolicyService;
        this.c = new ArrayList();
        new ArrayList();
        this.d = new CopyOnWriteArrayList<>();
        this.e = new LongSparseArray<>();
        this.f = new JSONObject();
        ReadOnlyProperty readOnlyProperty = C21201217rD.LIZJ;
        KProperty<?>[] kPropertyArr = C21201217rD.LIZ;
        this.i = (InterfaceC21128917fY) readOnlyProperty.getValue(null, kPropertyArr[1]);
        this.l = new ConcurrentHashMap<>();
        this.f6549t = AssetsUtils.LIZIZ(false);
        this.u = new ArrayList();
        this.w = new ConcurrentHashMap<>();
        this.y = new CompositeDisposable();
        this.z = new ArrayList();
        this.A = (InterfaceC21141917he) C21248617yr.LIZLLL(InterfaceC21141917he.class);
        this.B = (InterfaceC1641890sie) C21248617yr.LIZLLL(InterfaceC1641890sie.class);
        this.C = (InterfaceC21214317tK) C21248617yr.LIZLLL(InterfaceC21214317tK.class);
        this.D = (InterfaceC21142417hj) C21248617yr.LIZLLL(InterfaceC21142417hj.class);
        this.E = ((Boolean) C21201217rD.LJIIIIZZ.getValue(null, kPropertyArr[7])).booleanValue();
        this.F = ((Boolean) C21201217rD.LJIIIZ.getValue(null, kPropertyArr[8])).booleanValue();
        this.G = LazyKt__LazyJVMKt.lazy(AFLambdaS341S0000000_43.get$arr$(75));
        this.H = new String[]{"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "audioeffect", "byteaudio", "gaia_lib", "effect"};
        this.I = new String[]{"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "IESSaliency", "audioeffect", "gaia_lib", "effect"};
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final boolean Hc0(IAssetsModel iAssetsModel, InterfaceC21212917t6 interfaceC21212917t6, int i) {
        return u60(iAssetsModel, interfaceC21212917t6, i, null);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final boolean Kg0(long j, InterfaceC21212917t6 interfaceC21212917t6, int i) {
        return u60(Wa(j), interfaceC21212917t6, i, null);
    }

    public final void LJJIIZI(int i, String traceFlag, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        LJJIJIIJI(i, "", traceFlag, z);
    }

    public final void LJJIIJZLJL(int i, String str, String traceFlag, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        if (str == null) {
            str = "";
        }
        LJJIJIIJI(i, str, traceFlag, z);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final boolean W3(long j, InterfaceC21212917t6 interfaceC21212917t6, int i, AssetDownloadPriority assetDownloadPriority) {
        return u60(Wa(j), interfaceC21212917t6, i, assetDownloadPriority);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void Mv0(int i, long j, String traceFlag, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(j));
        wa1(i, traceFlag, arrayList, z);
    }

    public final void LJJIJIIJI(final int i, String str, final String str2, final boolean z) throws JSONException {
        String str3;
        final int i2;
        long j;
        if (C20470614wf.LIZIZ()) {
            str3 = ProfileManager.VERSION;
        } else {
            str3 = "0";
        }
        Object objLJFF = null;
        if (this.f.length() < 500) {
            InterfaceC21213117t8 interfaceC21213117t8 = this.h;
            if (interfaceC21213117t8 == null) {
                Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                interfaceC21213117t8 = null;
            }
            interfaceC21213117t8.LJIIIZ(this.f);
        }
        String strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString = GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(this.f);
        Intrinsics.checkNotNullExpressionValue(strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString, "toString(...)");
        JSONObject jSONObject = new JSONObject();
        if (this.D.getEnable()) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C21142517hk.class);
            }
            C21142517hk c21142517hk = (C21142517hk) objLJFF;
            if (c21142517hk != null) {
                c21142517hk.LIZ();
                j = c21142517hk.a;
            } else {
                j = 0;
            }
            int size = this.D.getRankArray().size();
            for (int i3 = 0; i3 < size; i3++) {
                if (j < this.D.getRankArray().get(i3).longValue()) {
                    jSONObject.put("available_disk_rank", i3);
                }
            }
        }
        if (this.B.getAssetCdnOpt() && C17P8.LIZLLL) {
            i2 = 1;
        } else {
            i2 = 0;
        }
        Pair<String, String> pairLJIIJ = LJIIJ();
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("download_assets_from", Integer.valueOf(i).toString());
        if (LJJIJL()) {
            c1635670sYc.LIZ("effect_sdk_version", EffectSDKUtils.getSdkVersion());
            C1643000skR.LIZIZ();
        }
        c1635670sYc.LIZ("asset_265_supported", str3);
        c1635670sYc.LIZ("is_living", String.valueOf(z));
        Integer num = 1;
        c1635670sYc.LIZ("enable_effect_list_new", num.toString());
        c1635670sYc.LIZ("local_asset_info", strCom_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString);
        if (str.length() > 0) {
            c1635670sYc.LIZ("room_id", str);
        }
        c1635670sYc.LIZ("device_ctx", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        c1635670sYc.LIZ("image_template_type", Integer.valueOf(i2).toString());
        if (pairLJIIJ != null) {
            C1639390sec c1639390sec = new C1639390sec(c1643170ski.LIZ);
            Object first = pairLJIIJ.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            Object second = pairLJIIJ.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            c1639390sec.LIZ((String) first, (String) second);
        }
        Observable observableO1 = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/assets/effects/", TypesJVMKt.getJavaType(Reflection.typeOf(AssetsListResult.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI);
        final C1645710soo c1645710soo = new C1645710soo(0);
        final long jCurrentTimeMillis = System.currentTimeMillis();
        this.g = observableO1.subscribeOn(Schedulers.io()).doOnNext(new AConsumerS130S0100000_43((Function1) new Function1<ExtraResponse<AssetsListResult, Extra>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService$syncAssetsListV2$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExtraResponse<AssetsListResult, Extra> extraResponse) throws JSONException {
                List<IAssetsModel> assets;
                ResourceModel resourceModel;
                ResourceModel resourceModel2;
                IImageTemplate imageTemplate;
                ExtraResponse<AssetsListResult, Extra> extraResponse2 = extraResponse;
                if (this.this$0.C.getHandleTaskAsync()) {
                    AssetsService assetsService = this.this$0;
                    Intrinsics.checkNotNull(extraResponse2);
                    int i4 = i;
                    long j2 = jCurrentTimeMillis;
                    C1645710soo c1645710soo2 = c1645710soo;
                    assetsService.getClass();
                    C1640750sgo.LIZ(i4, System.currentTimeMillis() - j2);
                    if (extraResponse2 != null) {
                        AssetsListResult assetsListResult = extraResponse2.LIZJ;
                        if (assetsListResult != null && (imageTemplate = assetsListResult.getImageTemplate()) != null) {
                            C17P8.LIZ(imageTemplate);
                        }
                        AssetsListResult assetsListResult2 = extraResponse2.LIZJ;
                        if (assetsListResult2 != null && (assets = assetsListResult2.getAssets()) != null) {
                            for (IAssetsModel iAssetsModel : assets) {
                                iAssetsModel.setCdnDomainOpt(assetsService.B.getAssetCdnOpt());
                                if (iAssetsModel.getH265ResourceModel() != null) {
                                    ResourceH265Model h265ResourceModel = iAssetsModel.getH265ResourceModel();
                                    if (h265ResourceModel != null && (resourceModel2 = h265ResourceModel.getResourceModel()) != null) {
                                        C17P7.LIZ(resourceModel2);
                                    }
                                } else if (iAssetsModel.getH265SuperResourceModel() != null) {
                                    ResourceH265Model h265ResourceModel2 = iAssetsModel.getH265ResourceModel();
                                    if (h265ResourceModel2 != null && (resourceModel = h265ResourceModel2.getResourceModel()) != null) {
                                        C17P7.LIZ(resourceModel);
                                    }
                                } else {
                                    ResourceModel resourceModel3 = iAssetsModel.getResourceModel();
                                    if (resourceModel3 != null) {
                                        C17P7.LIZ(resourceModel3);
                                    }
                                }
                                c1645710soo2.LIZ(iAssetsModel);
                            }
                        }
                    }
                    if (assetsService.e.size() == 0) {
                        for (IAssetsModel iAssetsModel2 : extraResponse2.LIZJ.getAssets()) {
                            InterfaceC21213017t7 interfaceC21213017t7 = assetsService.k;
                            if (interfaceC21213017t7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAssetsManagerSupport");
                                interfaceC21213017t7 = null;
                            }
                            C21128817fX c21128817fXLIZ = interfaceC21213017t7.LIZ(iAssetsModel2, i4);
                            InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ != null && interfaceC1645930spALIZ.LJ(c21128817fXLIZ) && assetsService.f.length() < 500) {
                                assetsService.f.put(String.valueOf(iAssetsModel2.getId()), iAssetsModel2.getModifyVersion());
                            }
                        }
                    }
                }
                return Unit.INSTANCE;
            }
        }, 201)).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<ExtraResponse<AssetsListResult, Extra>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService$syncAssetsListV2$2
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExtraResponse<AssetsListResult, Extra> extraResponse) throws JSONException {
                Object objLJFF2;
                int i4;
                Object objLJFF3;
                String md5;
                String md52;
                List<IAssetsModel> assets;
                IImageTemplate imageTemplate;
                Object objLJFF4;
                int i5;
                String md53;
                String md54;
                ExtraResponse<AssetsListResult, Extra> extraResponse2 = extraResponse;
                if (this.this$0.C.getHandleTaskAsync()) {
                    AssetsService assetsService = this.this$0;
                    Intrinsics.checkNotNull(extraResponse2);
                    int i6 = i;
                    long j2 = jCurrentTimeMillis;
                    int i7 = i2;
                    String str4 = str2;
                    C1645710soo c1645710soo2 = c1645710soo;
                    assetsService.getClass();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ2 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF4 = ScopeManager.LJFF(giftScopeLIZIZ2, C1641740siP.class);
                    } else {
                        objLJFF4 = null;
                    }
                    C1641740siP c1641740siP = (C1641740siP) objLJFF4;
                    if (c1641740siP != null) {
                        c1641740siP.LJIIIZ(extraResponse2.LIZJ.getAssetPools());
                    }
                    AssetsListResult assetsListResult = extraResponse2.LIZJ;
                    List<Long> zipSweepMarkAssets = assetsListResult.getZipSweepMarkAssets();
                    if (assetsService.e.size() == 0) {
                        i5 = 1;
                    } else {
                        i5 = 0;
                    }
                    for (IAssetsModel iAssetsModel : assetsListResult.getAssets()) {
                        assetsService.e.put(iAssetsModel.getId(), iAssetsModel);
                        if (zipSweepMarkAssets.contains(Long.valueOf(iAssetsModel.getId()))) {
                            String md55 = iAssetsModel.getMD5();
                            ResourceH265Model h265ResourceModel = iAssetsModel.getH265ResourceModel();
                            if (h265ResourceModel != null) {
                                md53 = h265ResourceModel.getMd5();
                            } else {
                                md53 = null;
                            }
                            ResourceH265SuperModel h265SuperResourceModel = iAssetsModel.getH265SuperResourceModel();
                            if (h265SuperResourceModel != null) {
                                md54 = h265SuperResourceModel.getMd5();
                            } else {
                                md54 = null;
                            }
                            assetsService.w.put(Long.valueOf(iAssetsModel.getId()), new C1651230sxi(md55, md53, md54));
                        }
                    }
                    Iterator<T> it = assetsListResult.getDeleteAssets().iterator();
                    while (it.hasNext()) {
                        assetsService.e.remove(((Number) it.next()).longValue());
                    }
                    List<Long> zipSweepMarkAssets2 = assetsListResult.getZipSweepMarkAssets();
                    ((ArrayList) assetsService.u).clear();
                    ((ArrayList) assetsService.u).addAll(zipSweepMarkAssets2);
                    int size2 = assetsService.e.size();
                    ArrayList arrayList = new ArrayList(size2);
                    for (int i8 = 0; i8 < size2; i8++) {
                        IAssetsModel iAssetsModelValueAt = assetsService.e.valueAt(i8);
                        Intrinsics.checkNotNullExpressionValue(iAssetsModelValueAt, "valueAt(...)");
                        arrayList.add(iAssetsModelValueAt);
                    }
                    if (!assetsService.C.getCancelWriteSp()) {
                        AssetsUtils.LIZ();
                    }
                    C02GX.LIZ(new ALambdaS874S0100000_43(extraResponse2, (ExtraResponse<AssetsListResult, Extra>) 81), assetsService.C.getAsyncUpdateAssetsModel());
                    if (assetsService.h == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                    }
                    boolean z2 = AssetsUtils.LIZIZ;
                    if (!AssetsUtils.LIZIZ(C1641370sho.LJ())) {
                        ArrayList arrayList2 = new ArrayList();
                        if (assetsService.q) {
                            arrayList2.addAll(AssetsService.LJIIIZ(extraResponse2.LIZJ.getAssets(), assetsService.u));
                        } else {
                            arrayList2.addAll(extraResponse2.LIZJ.getAssets());
                        }
                        List<IAssetsModel> listLIZLLL = assetsService.LIZLLL(arrayList2);
                        arrayList2.clear();
                        arrayList2.addAll(listLIZLLL);
                        ((ArrayList) assetsService.z).clear();
                        if (i6 == 3) {
                            ((ArrayList) assetsService.z).addAll(arrayList2);
                        }
                        InterfaceC21213117t8 interfaceC21213117t82 = assetsService.h;
                        if (interfaceC21213117t82 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                            interfaceC21213117t82 = null;
                        }
                        interfaceC21213117t82.LIZLLL(i6, arrayList2, C1641370sho.LJ());
                    }
                    if (i5 != 0) {
                        assetsService.LJJIJIIJIL(extraResponse2.LIZJ.getAssets());
                    }
                    int size3 = ((ArrayList) assetsService.c).size() - 1;
                    if (size3 >= 0) {
                        while (true) {
                            int i9 = size3 - 1;
                            ((InterfaceC1640970shA) ((ArrayList) assetsService.c).get(size3)).LIZ(arrayList);
                            if (i9 < 0) {
                                break;
                            }
                            size3 = i9;
                        }
                    }
                    TransmitHandler transmitHandler = UtilityKotlinExtentionsKt.LIZ;
                    C1645650soi.LJJJJI(i6, j2, jCurrentTimeMillis2, i7, i5, assetsListResult.getAssets().size(), 2, str4, c1645710soo2);
                } else {
                    long jCurrentTimeMillis3 = System.currentTimeMillis();
                    C1640750sgo.LIZ(i, SystemClock.uptimeMillis() - jCurrentTimeMillis);
                    if (extraResponse2 != null) {
                        AssetsListResult assetsListResult2 = extraResponse2.LIZJ;
                        if (assetsListResult2 != null && (imageTemplate = assetsListResult2.getImageTemplate()) != null) {
                            C17P8.LIZ(imageTemplate);
                        }
                        AssetsListResult assetsListResult3 = extraResponse2.LIZJ;
                        if (assetsListResult3 != null && (assets = assetsListResult3.getAssets()) != null) {
                            AssetsService assetsService2 = this.this$0;
                            C1645710soo c1645710soo3 = c1645710soo;
                            for (IAssetsModel iAssetsModel2 : assets) {
                                iAssetsModel2.setCdnDomainOpt(assetsService2.B.getAssetCdnOpt());
                                c1645710soo3.LIZ(iAssetsModel2);
                            }
                        }
                    }
                    GiftScope giftScopeLIZIZ3 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ3 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ3, C1641740siP.class);
                    } else {
                        objLJFF2 = null;
                    }
                    C1641740siP c1641740siP2 = (C1641740siP) objLJFF2;
                    if (c1641740siP2 != null) {
                        c1641740siP2.LJIIIZ(extraResponse2.LIZJ.getAssetPools());
                    }
                    if (this.this$0.e.size() == 0) {
                        i4 = 1;
                        List<IAssetsModel> assets2 = extraResponse2.LIZJ.getAssets();
                        AssetsService assetsService3 = this.this$0;
                        int i10 = i;
                        for (IAssetsModel iAssetsModel3 : assets2) {
                            InterfaceC21213017t7 interfaceC21213017t7 = assetsService3.k;
                            if (interfaceC21213017t7 == null) {
                                Intrinsics.throwUninitializedPropertyAccessException("mAssetsManagerSupport");
                                interfaceC21213017t7 = null;
                            }
                            C21128817fX c21128817fXLIZ = interfaceC21213017t7.LIZ(iAssetsModel3, i10);
                            InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
                            if (interfaceC1645930spALIZ != null && interfaceC1645930spALIZ.LJ(c21128817fXLIZ) && assetsService3.f.length() < 500) {
                                assetsService3.f.put(String.valueOf(iAssetsModel3.getId()), iAssetsModel3.getModifyVersion());
                            }
                        }
                    } else {
                        i4 = 0;
                    }
                    AssetsListResult assetsListResult4 = extraResponse2.LIZJ;
                    List<Long> zipSweepMarkAssets3 = assetsListResult4.getZipSweepMarkAssets();
                    List<IAssetsModel> assets3 = assetsListResult4.getAssets();
                    AssetsService assetsService4 = this.this$0;
                    C1645710soo c1645710soo4 = c1645710soo;
                    for (IAssetsModel iAssetsModel4 : assets3) {
                        assetsService4.e.put(iAssetsModel4.getId(), iAssetsModel4);
                        if (zipSweepMarkAssets3.contains(Long.valueOf(iAssetsModel4.getId()))) {
                            String md56 = iAssetsModel4.getMD5();
                            ResourceH265Model h265ResourceModel2 = iAssetsModel4.getH265ResourceModel();
                            if (h265ResourceModel2 != null) {
                                md5 = h265ResourceModel2.getMd5();
                            } else {
                                md5 = null;
                            }
                            ResourceH265SuperModel h265SuperResourceModel2 = iAssetsModel4.getH265SuperResourceModel();
                            if (h265SuperResourceModel2 != null) {
                                md52 = h265SuperResourceModel2.getMd5();
                            } else {
                                md52 = null;
                            }
                            assetsService4.w.put(Long.valueOf(iAssetsModel4.getId()), new C1651230sxi(md56, md5, md52));
                        }
                        c1645710soo4.LIZ(iAssetsModel4);
                    }
                    List<Long> deleteAssets = assetsListResult4.getDeleteAssets();
                    AssetsService assetsService5 = this.this$0;
                    Iterator<T> it2 = deleteAssets.iterator();
                    while (it2.hasNext()) {
                        assetsService5.e.remove(((Number) it2.next()).longValue());
                    }
                    List<Long> zipSweepMarkAssets4 = assetsListResult4.getZipSweepMarkAssets();
                    AssetsService assetsService6 = this.this$0;
                    ((ArrayList) assetsService6.u).clear();
                    ((ArrayList) assetsService6.u).addAll(zipSweepMarkAssets4);
                    int size4 = this.this$0.e.size();
                    AssetsService assetsService7 = this.this$0;
                    ArrayList arrayList3 = new ArrayList(size4);
                    for (int i11 = 0; i11 < size4; i11++) {
                        IAssetsModel iAssetsModelValueAt2 = assetsService7.e.valueAt(i11);
                        Intrinsics.checkNotNullExpressionValue(iAssetsModelValueAt2, "valueAt(...)");
                        arrayList3.add(iAssetsModelValueAt2);
                    }
                    AssetsUtils.LIZ();
                    GiftScope giftScopeLIZIZ4 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ4 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF3 = ScopeManager.LJFF(giftScopeLIZIZ4, C1641740siP.class);
                    } else {
                        objLJFF3 = null;
                    }
                    C1641740siP c1641740siP3 = (C1641740siP) objLJFF3;
                    if (c1641740siP3 != null) {
                        c1641740siP3.LIZLLL(extraResponse2.LIZJ.getAssets());
                    }
                    if (this.this$0.h == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                    }
                    if (!AssetsUtils.LIZIZ(z)) {
                        ArrayList arrayList4 = new ArrayList();
                        if (this.this$0.q) {
                            arrayList4.addAll(AssetsService.LJIIIZ(extraResponse2.LIZJ.getAssets(), this.this$0.u));
                        } else {
                            arrayList4.addAll(extraResponse2.LIZJ.getAssets());
                        }
                        List<IAssetsModel> listLIZLLL2 = this.this$0.LIZLLL(arrayList4);
                        arrayList4.clear();
                        arrayList4.addAll(listLIZLLL2);
                        ((ArrayList) this.this$0.z).clear();
                        if (i == 3) {
                            ((ArrayList) this.this$0.z).addAll(arrayList4);
                        }
                        InterfaceC21213117t8 interfaceC21213117t83 = this.this$0.h;
                        if (interfaceC21213117t83 == null) {
                            Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                            interfaceC21213117t83 = null;
                        }
                        interfaceC21213117t83.LIZLLL(i, arrayList4, z);
                    }
                    if (i4 != 0) {
                        this.this$0.LJJIJIIJIL(extraResponse2.LIZJ.getAssets());
                    }
                    int size5 = ((ArrayList) this.this$0.c).size() - 1;
                    if (size5 >= 0) {
                        while (true) {
                            int i12 = size5 - 1;
                            ((InterfaceC1640970shA) ((ArrayList) this.this$0.c).get(size5)).LIZ(arrayList3);
                            if (i12 < 0) {
                                break;
                            }
                            size5 = i12;
                        }
                    }
                    int i13 = i;
                    long j3 = jCurrentTimeMillis;
                    int i14 = i2;
                    TransmitHandler transmitHandler2 = UtilityKotlinExtentionsKt.LIZ;
                    C1645650soi.LJJJJI(i13, j3, jCurrentTimeMillis3, i14, i4, assetsListResult4.getAssets().size(), 1, str2, c1645710soo);
                }
                return Unit.INSTANCE;
            }
        }, 201), new AConsumerS130S0100000_43((Function1) new ALambdaS132S0101000_32(i, this, 9), 201));
    }

    @Override // X.InterfaceC1641570si8
    public final boolean u60(IAssetsModel iAssetsModel, InterfaceC21212917t6 interfaceC21212917t6, int i, AssetDownloadPriority assetDownloadPriority) {
        boolean z;
        boolean z2;
        boolean zLIZIZ;
        boolean zLIZIZ2;
        long keepAliveTime;
        if (iAssetsModel == null) {
            if (interfaceC21212917t6 != null) {
                interfaceC21212917t6.onFailed(new Exception("can‘t find assets"));
            }
            return false;
        }
        long jCurrentTimeMillis = System.currentTimeMillis();
        InterfaceC21213017t7 interfaceC21213017t7 = this.k;
        if (interfaceC21213017t7 == null) {
            Intrinsics.throwUninitializedPropertyAccessException("mAssetsManagerSupport");
            interfaceC21213017t7 = null;
        }
        C21128817fX c21128817fXLIZ = interfaceC21213017t7.LIZ(iAssetsModel, i);
        if (c21128817fXLIZ == null) {
            if (interfaceC21212917t6 != null) {
                interfaceC21212917t6.onFailed(new Exception("AssetsManager.downloadAssets: GetResourceRequest is null"));
            }
            return false;
        }
        InterfaceC1645930spA interfaceC1645930spALIZ = C1645910sp8.LIZ();
        if (interfaceC1645930spALIZ != null && interfaceC1645930spALIZ.LJ(c21128817fXLIZ)) {
            z = true;
        } else {
            z = false;
        }
        if (interfaceC21212917t6 != null) {
            interfaceC21212917t6.LIZJ(z);
        }
        if (this.x) {
            this.y.add(Completable.complete().observeOn(Schedulers.single()).subscribe(new AActionS602S0100000_43(c21128817fXLIZ, 14)));
        } else {
            InterfaceC21097617aV interfaceC21097617aV = C21126817fD.LIZ;
            String md5 = c21128817fXLIZ.LIZJ;
            long jCurrentTimeMillis2 = System.currentTimeMillis() / 1000;
            Intrinsics.checkNotNullParameter(md5, "md5");
            StringBuilder sb = StringBuilderCache.get();
            sb.append("last_use_time_");
            sb.append(md5);
            C21126817fD.LIZ.LIZLLL(jCurrentTimeMillis2, StringBuilderCache.release(sb));
        }
        if (i != 4 && i != 1000 && i != 1010) {
            z2 = false;
        } else {
            z2 = true;
        }
        c21128817fXLIZ.LJFF = z2;
        c21128817fXLIZ.LJIIIIZZ = C21212817t5.LIZ(assetDownloadPriority, i).getPriority();
        String str = c21128817fXLIZ.LIZJ;
        if (str != null) {
            this.a.LJIILIIL(iAssetsModel.getId(), str, false);
        }
        if (z && ((i != 3 && i != 2) || iAssetsModel.getDownloadType() == 1)) {
            C21127317fI c21127317fI = this.a;
            String str2 = c21128817fXLIZ.LIZJ;
            long jLIZIZ = C946800adX.LIZIZ() / 1000;
            long id = iAssetsModel.getId();
            AssetCleanStrategy cleanStrategy = iAssetsModel.getCleanStrategy();
            if (cleanStrategy != null) {
                keepAliveTime = cleanStrategy.getKeepAliveTime();
            } else {
                keepAliveTime = 0;
            }
            c21127317fI.LJIJ(jLIZIZ, 0L, id, keepAliveTime, str2);
        }
        InterfaceC1645930spA interfaceC1645930spALIZ2 = C1645910sp8.LIZ();
        if (interfaceC1645930spALIZ2 != null) {
            interfaceC1645930spALIZ2.LJII(c21128817fXLIZ, new C21212317t0(c21128817fXLIZ, iAssetsModel, this, z, jCurrentTimeMillis, i, interfaceC21212917t6));
        }
        if (!z) {
            C1643430sl8.LIZ.getClass();
            boolean z3 = C1643430sl8.LJ;
            if (z3) {
                zLIZIZ = this.f6549t;
            } else {
                boolean z4 = AssetsUtils.LIZIZ;
                zLIZIZ = AssetsUtils.LIZIZ(C1641370sho.LJ());
            }
            if (zLIZIZ) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("resource: ");
                sb2.append(Long.valueOf(iAssetsModel.getId()));
                sb2.append("has not downloaded before since hit delay downloads policy");
                C21223317um.LIZ("AssetsUtils", StringBuilderCache.release(sb2));
            }
            if (!C1643430sl8.LJFF) {
                long id2 = iAssetsModel.getId();
                if (z3) {
                    zLIZIZ2 = this.f6549t;
                } else {
                    boolean z5 = AssetsUtils.LIZIZ;
                    zLIZIZ2 = AssetsUtils.LIZIZ(C1641370sho.LJ());
                }
                String strLIZ = C1640780sgr.LIZ("ttlive_gift_asset_download_source");
                C1640980shB c1640980shB = new C1640980shB();
                c1640980shB.LIZLLL.LIZ(EventModule.LIVE_GIFT);
                C406200FpX c406200FpX = new C406200FpX(c1640980shB.LIZJ);
                c406200FpX.LIZ("asset_id", Long.valueOf(id2));
                c406200FpX.LIZ("source_type", Integer.valueOf(i));
                c406200FpX.LIZ("is_delay_download", Boolean.valueOf(zLIZIZ2));
                InterfaceC1639920sfT interfaceC1639920sfT = (InterfaceC1639920sfT) C658270Pl8.LIZ(InterfaceC1639920sfT.class);
                C1641780siT c1641780siT = c1640980shB.LIZLLL;
                interfaceC1639920sfT.vi(strLIZ, c1641780siT.LIZLLL, c1640980shB.LIZ, c1640980shB.LIZIZ, c1640980shB.LIZJ, c1641780siT.LIZJ);
            }
        }
        return z;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void wa1(final int i, final String traceFlag, final List list, final boolean z) throws JSONException {
        String str;
        String string;
        int i2;
        Object objLJFF;
        long j;
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        final long jCurrentTimeMillis = System.currentTimeMillis();
        if (C20470614wf.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        if (list == null || (string = list.toString()) == null) {
            string = "";
        }
        JSONObject jSONObject = new JSONObject();
        if (this.D.getEnable()) {
            GiftScope giftScopeLIZIZ = C1650630swk.LIZIZ();
            if (giftScopeLIZIZ != null) {
                ScopeManager.LIZ.getClass();
                objLJFF = ScopeManager.LJFF(giftScopeLIZIZ, C21142517hk.class);
            } else {
                objLJFF = null;
            }
            C21142517hk c21142517hk = (C21142517hk) objLJFF;
            if (c21142517hk != null) {
                c21142517hk.LIZ();
                j = c21142517hk.a;
            } else {
                j = 0;
            }
            int size = this.D.getRankArray().size();
            for (int i3 = 0; i3 < size; i3++) {
                if (j < this.D.getRankArray().get(i3).longValue()) {
                    jSONObject.put("available_disk_rank", i3);
                }
            }
        }
        if (i != 1007 && i != 1008) {
            i2 = i;
        } else {
            i2 = 4;
        }
        Pair<String, String> pairLJIIJ = LJIIJ();
        C17HY c17hy = C17HY.LIZ;
        C1643170ski c1643170ski = new C1643170ski();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643170ski.LIZIZ);
        c1635670sYc.LIZ("download_assets_from", Integer.valueOf(i2).toString());
        c1635670sYc.LIZ("required_asset_ids", string);
        if (LJJIJL()) {
            c1635670sYc.LIZ("effect_sdk_version", EffectSDKUtils.getSdkVersion());
            C1643000skR.LIZIZ();
        }
        c1635670sYc.LIZ("asset_265_supported", str);
        c1635670sYc.LIZ("is_living", String.valueOf(z));
        c1635670sYc.LIZ("device_ctx", GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject));
        if (pairLJIIJ != null) {
            C1639390sec c1639390sec = new C1639390sec(c1643170ski.LIZ);
            Object first = pairLJIIJ.first;
            Intrinsics.checkNotNullExpressionValue(first, "first");
            Object second = pairLJIIJ.second;
            Intrinsics.checkNotNullExpressionValue(second, "second");
            c1639390sec.LIZ((String) first, (String) second);
        }
        this.g = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).o1(INetworkService.Biz.Revenue, "/webcast/assets/effects/", TypesJVMKt.getJavaType(Reflection.typeOf(AssetsListResult.class)), Extra.class, c1643170ski.LIZLLL, c1643170ski.LIZ, c1643170ski.LIZIZ, c1643170ski.LIZJ, c1643170ski.LJ, c1643170ski.LJFF, c1643170ski.LJI).subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new Function1<ExtraResponse<AssetsListResult, Extra>, Unit>() { // from class: com.bytedance.android.livesdk.gift.platform.core.scope.service.AssetsService$syncAssetsList$1
            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            {
                super(1);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(ExtraResponse<AssetsListResult, Extra> extraResponse) {
                boolean z2;
                Object objLJFF2;
                Disposable disposable;
                Object objLJFF3;
                String md5;
                String md52;
                IAssetsModel next;
                ExtraResponse<AssetsListResult, Extra> extraResponse2 = extraResponse;
                long jCurrentTimeMillis2 = System.currentTimeMillis();
                CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList(extraResponse2.LIZJ.getAssets());
                if (list != null && (!r0.isEmpty())) {
                    z2 = true;
                } else {
                    z2 = false;
                }
                if (z2) {
                    List<Long> list2 = list;
                    AssetsService assetsService = this;
                    Iterator<T> it = list2.iterator();
                    while (it.hasNext()) {
                        long jLongValue = ((Number) it.next()).longValue();
                        Iterator it2 = copyOnWriteArrayList.iterator();
                        while (true) {
                            if (it2.hasNext()) {
                                Object next2 = it2.next();
                                if (((IAssetsModel) next2).getId() == jLongValue) {
                                    if (next2 != null) {
                                        CopyOnWriteArrayList<IAssetsModel> copyOnWriteArrayList2 = assetsService.d;
                                        Iterator<IAssetsModel> it3 = copyOnWriteArrayList2.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                next = it3.next();
                                                if (next.getId() == jLongValue) {
                                                    break;
                                                }
                                            } else {
                                                next = null;
                                                break;
                                            }
                                        }
                                        copyOnWriteArrayList2.remove(next);
                                    }
                                }
                            }
                        }
                    }
                }
                GiftScope giftScopeLIZIZ2 = C1650630swk.LIZIZ();
                if (giftScopeLIZIZ2 != null) {
                    ScopeManager.LIZ.getClass();
                    objLJFF2 = ScopeManager.LJFF(giftScopeLIZIZ2, C1641740siP.class);
                } else {
                    objLJFF2 = null;
                }
                C1641740siP c1641740siP = (C1641740siP) objLJFF2;
                if (c1641740siP != null) {
                    c1641740siP.LJIIIZ(extraResponse2.LIZJ.getAssetPools());
                }
                this.d.addAll(copyOnWriteArrayList);
                AssetsUtils.LIZ();
                List<Long> zipSweepMarkAssets = extraResponse2.LIZJ.getZipSweepMarkAssets();
                AssetsService assetsService2 = this;
                ((ArrayList) assetsService2.u).clear();
                ((ArrayList) assetsService2.u).addAll(zipSweepMarkAssets);
                AssetsService assetsService3 = this;
                Iterator it4 = ((ArrayList) assetsService3.u).iterator();
                while (it4.hasNext()) {
                    long jLongValue2 = ((Number) it4.next()).longValue();
                    IAssetsModel iAssetsModelWa = assetsService3.Wa(jLongValue2);
                    if (iAssetsModelWa != null) {
                        ConcurrentHashMap<Long, C1651230sxi> concurrentHashMap = assetsService3.w;
                        Long lValueOf = Long.valueOf(jLongValue2);
                        String md53 = iAssetsModelWa.getMD5();
                        ResourceH265Model h265ResourceModel = iAssetsModelWa.getH265ResourceModel();
                        if (h265ResourceModel != null) {
                            md5 = h265ResourceModel.getMd5();
                        } else {
                            md5 = null;
                        }
                        ResourceH265SuperModel h265SuperResourceModel = iAssetsModelWa.getH265SuperResourceModel();
                        if (h265SuperResourceModel != null) {
                            md52 = h265SuperResourceModel.getMd5();
                        } else {
                            md52 = null;
                        }
                        concurrentHashMap.put(lValueOf, new C1651230sxi(md53, md5, md52));
                    }
                }
                if (this.h == null) {
                    Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                }
                boolean z3 = AssetsUtils.LIZIZ;
                if (!AssetsUtils.LIZIZ(z)) {
                    ArrayList arrayList = new ArrayList();
                    AssetsService assetsService4 = this;
                    if (assetsService4.q) {
                        arrayList.addAll(AssetsService.LJIIIZ(copyOnWriteArrayList, assetsService4.u));
                    } else {
                        arrayList.addAll(copyOnWriteArrayList);
                    }
                    List<IAssetsModel> listLIZLLL = this.LIZLLL(arrayList);
                    arrayList.clear();
                    arrayList.addAll(listLIZLLL);
                    ((ArrayList) this.z).clear();
                    if (i == 3) {
                        ((ArrayList) this.z).addAll(arrayList);
                    }
                    GiftScope giftScopeLIZIZ3 = C1650630swk.LIZIZ();
                    if (giftScopeLIZIZ3 != null) {
                        ScopeManager.LIZ.getClass();
                        objLJFF3 = ScopeManager.LJFF(giftScopeLIZIZ3, C1641740siP.class);
                    } else {
                        objLJFF3 = null;
                    }
                    C1641740siP c1641740siP2 = (C1641740siP) objLJFF3;
                    if (c1641740siP2 != null) {
                        c1641740siP2.LIZLLL(extraResponse2.LIZJ.getAssets());
                    }
                    StringBuilder sb = new StringBuilder("trigger resource download, ids = ");
                    ArrayList arrayList2 = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(arrayList, 10));
                    Iterator it5 = arrayList.iterator();
                    while (it5.hasNext()) {
                        arrayList2.add(Long.valueOf(((IAssetsModel) it5.next()).getId()));
                    }
                    sb.append(arrayList2);
                    sb.append(", source = ");
                    sb.append(i);
                    sb.append(", isAnchor = ");
                    sb.append(z);
                    sb.append(", policy =");
                    InterfaceC21213117t8 interfaceC21213117t8 = this.h;
                    if (interfaceC21213117t8 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                        interfaceC21213117t8 = null;
                    }
                    sb.append(interfaceC21213117t8);
                    C21223317um.LIZ("AssetsService", sb.toString());
                    InterfaceC21213117t8 interfaceC21213117t82 = this.h;
                    if (interfaceC21213117t82 == null) {
                        Intrinsics.throwUninitializedPropertyAccessException("downloadPolicy");
                        interfaceC21213117t82 = null;
                    }
                    interfaceC21213117t82.LIZLLL(i, arrayList, z);
                }
                int size2 = ((ArrayList) this.c).size() - 1;
                if (size2 >= 0) {
                    while (true) {
                        int i4 = size2 - 1;
                        ((InterfaceC1640970shA) ((ArrayList) this.c).get(size2)).LIZ(this.d);
                        if (i4 < 0) {
                            break;
                        }
                        size2 = i4;
                    }
                }
                AssetsService assetsService5 = this;
                if (!assetsService5.o) {
                    assetsService5.p = C21201317rE.LIZ();
                }
                AssetsService assetsService6 = this;
                if (assetsService6.p && (disposable = assetsService6.g) != null && !disposable.isDisposed()) {
                    Disposable disposable2 = this.g;
                    if (disposable2 != null) {
                        disposable2.dispose();
                    }
                    this.g = null;
                }
                C1645650soi.LJJJJI(i, jCurrentTimeMillis, jCurrentTimeMillis2, 0, 0, copyOnWriteArrayList.size(), 3, traceFlag, null);
                return Unit.INSTANCE;
            }
        }, 201), new AConsumerS130S0100000_43((Function1) new ALambdaS916S0100000_32(this, 419), 201));
    }

    public static void LJJII(IAssetsModel iAssetsModel, Exception exc, int i, int i2, String downloadedAssetMd5) {
        int iLIZ;
        Intrinsics.checkNotNullParameter(downloadedAssetMd5, "downloadedAssetMd5");
        if (iAssetsModel == null) {
            return;
        }
        if (exc instanceof NetworkException) {
            iLIZ = 1;
        } else if (exc instanceof WriteStorageException) {
            iLIZ = 2;
        } else if (exc instanceof Md5InvalidException) {
            iLIZ = 3;
        } else if (exc instanceof UnzipException) {
            iLIZ = 4;
        } else if (exc instanceof TTDownloadException) {
            iLIZ = 5;
        } else if (exc != null) {
            iLIZ = C21236917wy.LIZ(exc);
        } else {
            iLIZ = -1;
        }
        int iLIZ2 = C21212617t3.LIZ(iAssetsModel, downloadedAssetMd5);
        C1640740sgn c1640740sgn = C1640740sgn.LIZ;
        long id = iAssetsModel.getId();
        int resourceType = iAssetsModel.getResourceType();
        long j = i;
        String strValueOf = String.valueOf(exc);
        JSONObject jSONObject = new JSONObject();
        C1640740sgn.LJIJJ(jSONObject, "error_code", Integer.valueOf(iLIZ));
        C1640740sgn.LJIJJ(jSONObject, "error_msg", strValueOf);
        C1640740sgn.LJIJJ(jSONObject, "asset_id", Long.valueOf(id));
        C1640740sgn.LJIJJ(jSONObject, "asset_type", Integer.valueOf(resourceType));
        C1640740sgn.LJIJJ(jSONObject, "download_total_time", Integer.valueOf(i2));
        C1640740sgn.LJIJJ(jSONObject, "download_assets_from", Long.valueOf(j));
        C1640740sgn.LJIJJ(jSONObject, "video_asset_type", Integer.valueOf(iLIZ2));
        C1640740sgn.LJIJJ(jSONObject, "asset_size", Float.valueOf(0.0f));
        C1640740sgn.LJIJJ(jSONObject, "predownload_status", Integer.valueOf(((Number) C21201317rE.LJIIIZ.getValue(null, C21201317rE.LIZ[8])).intValue()));
        if (j == 1000) {
            C1640740sgn.LJIJJ(jSONObject, "free_display", 1);
        } else {
            C1640740sgn.LJIJJ(jSONObject, "free_display", 0);
        }
        c1640740sgn.LJIILL("ttlive_gift_asset_download_status", jSONObject);
    }

    public final void LJIILIIL(final long j, final String str, final String str2, final int i, final String str3, final long j2, final String str4, final String str5, final String str6, final int i2) {
        if (this.x) {
            this.y.add(Completable.complete().observeOn(Schedulers.single()).subscribe(new Action() { // from class: X.17t4
                @Override // io.reactivex.functions.Action
                public final void run() {
                    AssetsService assetsService = this.a;
                    long j3 = j;
                    assetsService.getClass();
                    long jLJIJ = AssetsService.LJIJ(j3);
                    AssetsService assetsService2 = this.a;
                    String strValueOf = String.valueOf(j);
                    String str7 = str;
                    String str8 = str2;
                    int i3 = i;
                    String str9 = str3;
                    long j4 = j2;
                    String str10 = str4;
                    String str11 = str5;
                    String str12 = str6;
                    int i4 = i2;
                    assetsService2.getClass();
                    AssetsService.LJJIIJ(strValueOf, str7, str8, i3, str9, j4, str10, str11, jLJIJ, str12, i4);
                }
            }));
        } else {
            LJJIIJ(String.valueOf(j), str, str2, i, str3, j2, str4, str5, LJIJ(j), str6, i2);
        }
    }

    public static void LJJIIJ(String assetId, String resourceType, String downloadFrom, int i, String totalTime, long j, String videoType, String size, long j2, String assetPoolType, int i2) {
        Intrinsics.checkNotNullParameter(assetId, "assetId");
        Intrinsics.checkNotNullParameter(resourceType, "resourceType");
        Intrinsics.checkNotNullParameter(downloadFrom, "downloadFrom");
        Intrinsics.checkNotNullParameter(totalTime, "totalTime");
        Intrinsics.checkNotNullParameter(videoType, "videoType");
        Intrinsics.checkNotNullParameter(size, "size");
        Intrinsics.checkNotNullParameter(assetPoolType, "assetPoolType");
        HashMap map = new HashMap();
        map.put("asset_id", assetId);
        map.put("resource_type", resourceType);
        map.put("download_from", downloadFrom);
        map.put("download_assets_from", downloadFrom);
        map.put("download_total_time", totalTime);
        map.put("video_asset_type", videoType);
        map.put("asset_size", size);
        map.put("real_download_time", String.valueOf(j));
        map.put("status", String.valueOf(i));
        String strValueOf = String.valueOf(C1649330sue.LJIL());
        if (strValueOf == null) {
            strValueOf = "0";
        }
        map.put("level", strValueOf);
        map.put("asset_pool_type", assetPoolType);
        map.put("download_type", String.valueOf(i2));
        if (j2 > 0) {
            map.put("redownload_times", String.valueOf(j2));
        }
        if (C1641370sho.LJ()) {
            map.put("is_anchor", ProfileManager.VERSION);
        } else {
            map.put("is_anchor", "0");
        }
        C1148580fsz c1148580fsz = new C1148580fsz();
        new C1148680ft9(c1148580fsz.LIZ).LIZIZ(map);
        RevenueGlobalScope.Companion companion = RevenueGlobalScope.Companion;
        ScopeManager.LIZ.getClass();
        Object objLJFF = ScopeManager.LJFF(companion, InterfaceC20867216eR.class);
        if (objLJFF != null) {
            ((InterfaceC20867216eR) objLJFF).LLIZLLLIL("livesdk_rd_gift_resource_download", c1148580fsz.LIZIZ, c1148580fsz.LIZ);
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type com.bytedance.android.live.revenue.platform.log.api.ITeaLogServiceInternal");
    }
}
