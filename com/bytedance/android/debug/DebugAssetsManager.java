package com.bytedance.android.debug;

import X.C07VH;
import X.C1486680ogJ;
import X.C1486800ogV;
import X.C15979067i;
import X.C1621630sBy;
import X.C1635670sYc;
import X.C1636340sZh;
import X.C1637570sbg;
import X.C1640780sgr;
import X.C1641000shD;
import X.C1641370sho;
import X.C1643000skR;
import X.C1643020skT;
import X.C1643180skj;
import X.C1645910sp8;
import X.C17HY;
import X.C20470614wf;
import X.C21128817fX;
import X.C21198317qk;
import X.C21201217rD;
import X.C21212817t5;
import X.C21213417tB;
import X.C21215217tT;
import X.C21223317um;
import X.C21248617yr;
import X.C658270Pl8;
import X.C945080aal;
import X.C946760adT;
import X.InterfaceC15980067j;
import X.InterfaceC1640970shA;
import X.InterfaceC1642330sjM;
import X.InterfaceC1643320skx;
import X.InterfaceC1645930spA;
import X.InterfaceC21106717by;
import X.InterfaceC21128917fY;
import X.InterfaceC21212917t6;
import X.InterfaceC21215117tS;
import X.InterfaceC21236817wx;
import Y.AActionS52S0201000_43;
import Y.AConsumerS130S0100000_43;
import Y.AFunctionS475S0100000_43;
import android.os.SystemClock;
import com.GlobalProxyLancet;
import com.bef.effectsdk.EffectSDKUtils;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.resources.IAssetsModel;
import com.bytedance.android.live.core.resources.IMainAssetModel;
import com.bytedance.android.live.core.resources.ResourceModel;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.revenue.platform.network.api.INetworkService;
import com.bytedance.android.livesdk.gift.model.GiftsDetailResponse;
import com.bytedance.android.livesdk.gift.model.IGift;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetDownloadPriority;
import com.bytedance.android.livesdk.gift.platform.business.effect.assets.AssetsUtils;
import com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.bytedance.tools.kcp.modelx.runtime.FlexModel;
import com.ss.android.ugc.aweme.lego.experiment.EnvExperiment;
import com.xiaomi.mipush.sdk.Constants;
import io.reactivex.Completable;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.Disposable;
import io.reactivex.schedulers.Schedulers;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.collections.CollectionsKt__CollectionsJVMKt;
import kotlin.collections.CollectionsKt__CollectionsKt;
import kotlin.collections.CollectionsKt__IterablesKt;
import kotlin.collections.CollectionsKt__MutableCollectionsKt;
import kotlin.collections.CollectionsKt___CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS142S0101000_43;
import kotlin.jvm.internal.ALambdaS31S0000100_32;
import kotlin.jvm.internal.ALambdaS58S0100100_32;
import kotlin.jvm.internal.ALambdaS927S0100000_43;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.TypesJVMKt;
import kotlin.text.StringsKt__StringsKt;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes39.dex */
public final class DebugAssetsManager implements InterfaceC21236817wx, C07VH {
    public static final String[] h = {"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "audioeffect", "byteaudio", "gaia_lib", "effect"};
    public static final String[] i = {"yuv", "NailSLAM_jni", "ttffmpeg", "c++_shared", "AGFX", "bytenn", "IESSaliency", "audioeffect", "byteaudio", "gaia_lib", "effect"};
    public final List<InterfaceC1640970shA> a = new ArrayList();
    public CopyOnWriteArrayList<IAssetsModel> b;
    public Disposable c;
    public final Map<String, IAssetsModel> d;
    public final C21213417tB e;
    public final ConcurrentHashMap<Long, Boolean> f;
    public boolean g;

    @Override // X.InterfaceC1641570si8
    public final void G60() {
    }

    @Override // X.InterfaceC21236817wx
    public final void Qz0(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC21236817wx
    public final void mP(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.C07VH
    public final void onStart() {
    }

    @Override // X.C07VH
    public final void onStop() {
    }

    @Override // X.InterfaceC21236817wx
    public final void qH(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // X.InterfaceC21236817wx
    public final void w91(String url) {
        Intrinsics.checkNotNullParameter(url, "url");
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final int aB0() {
        return this.b.size();
    }

    public DebugAssetsManager() {
        new ArrayList();
        this.b = new CopyOnWriteArrayList<>();
        this.d = new LinkedHashMap();
        this.f = new ConcurrentHashMap<>();
        this.e = new C21213417tB();
    }

    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:14:0x002d -> B:24:0x0030). Please report as a decompilation issue!!! */
    public final boolean LJIIIZ() {
        boolean z;
        boolean z2 = false;
        try {
            EffectSDKUtils.getSdkVersion();
            z = true;
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.deb.deb8", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
            z = false;
        }
        this.g = z;
        if (z) {
            return true;
        }
        try {
            if (C1641000shD.LIZ()) {
                LIZ(1, i);
            } else {
                LIZ(2, h);
            }
        } catch (Throwable th2) {
            CatcherTrace.reportThrowable(th2, "c.b.a.deb.deb8", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
        }
        try {
            EffectSDKUtils.getSdkVersion();
            z2 = true;
        } catch (Throwable th3) {
            CatcherTrace.reportThrowable(th3, "c.b.a.deb.deb8", "trloef", "java/lang/Throwable", ProfileManager.VERSION);
        }
        this.g = z2;
        if (z2) {
            C21223317um.LIZ("BEFViewLogger", "try load effect so success");
        } else {
            C21223317um.LIZ("BEFViewLogger", "try load effect so fail");
        }
        return this.g;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void XV() throws Throwable {
        IAssetsModel iAssetsModelWa;
        if (C1641370sho.LJ()) {
            return;
        }
        Collection<LinkedHashMap<Integer, IGift>> collectionValues = ((InterfaceC1643320skx) C1486800ogV.LIZ(InterfaceC1643320skx.class)).LJJIL().values();
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = collectionValues.iterator();
        while (it.hasNext()) {
            Collection collectionValues2 = ((LinkedHashMap) it.next()).values();
            Intrinsics.checkNotNullExpressionValue(collectionValues2, "<get-values>(...)");
            CollectionsKt__MutableCollectionsKt.addAll(arrayList, collectionValues2);
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            Intrinsics.checkNotNullExpressionValue(next, "next(...)");
            IGift iGift = (IGift) next;
            if (iGift.isForLinkMic() && iGift.getType() == 4 && (iAssetsModelWa = Wa(iGift.getPrimaryEffectId())) != null) {
                Completable.complete().observeOn(Schedulers.single()).subscribe(new AActionS52S0201000_43(this, iAssetsModelWa, 0));
                if (iAssetsModelWa.getModelRequirements() != null && (!r0.isEmpty())) {
                    IRevBroadcastService iRevBroadcastService = (IRevBroadcastService) C658270Pl8.LIZ(IRevBroadcastService.class);
                    List<String> modelRequirements = iAssetsModelWa.getModelRequirements();
                    Intrinsics.checkNotNull(modelRequirements);
                    iRevBroadcastService.downloadRequirements(modelRequirements);
                }
            }
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void fJ(String str) {
        if (str == null) {
            return;
        }
        AssetsUtils.LIZLLL(str);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final boolean kG0(IAssetsModel iAssetsModel) {
        return this.e.LIZIZ(iAssetsModel);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final String AY0(long j) {
        return Jf0(j, ((InterfaceC21128917fY) C21201217rD.LIZJ.getValue(null, C21201217rD.LIZ[1])).getAllowDownload());
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final String Ui(long j) {
        C21128817fX c21128817fXLIZ = this.e.LIZ(Wa(j), 0);
        if (c21128817fXLIZ == null) {
            return null;
        }
        return c21128817fXLIZ.LIZJ;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final void jb(InterfaceC1640970shA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (!((ArrayList) this.a).contains(listener)) {
            ((ArrayList) this.a).add(listener);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final void jd(InterfaceC1640970shA listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (((ArrayList) this.a).contains(listener)) {
            ((ArrayList) this.a).remove(listener);
        }
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final IAssetsModel Wa(long j) {
        CopyOnWriteArrayList<IAssetsModel> copyOnWriteArrayList = this.b;
        if (copyOnWriteArrayList == null) {
            return null;
        }
        Iterator<IAssetsModel> it = copyOnWriteArrayList.iterator();
        Intrinsics.checkNotNullExpressionValue(it, "iterator(...)");
        while (it.hasNext()) {
            IAssetsModel next = it.next();
            if (next.getId() == j) {
                return next;
            }
        }
        return null;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0050  */
    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean V9(long r6) {
        /*
            r5 = this;
            com.bytedance.android.live.core.resources.IAssetsModel r3 = r5.Wa(r6)
            X.17tB r0 = r5.e
            boolean r4 = r0.LIZJ(r3)
            if (r3 == 0) goto L77
            int r1 = r3.getResourceType()
            r0 = 5
            if (r1 != r0) goto L50
            java.util.List r0 = r3.getModelRequirements()
            if (r0 == 0) goto L50
            java.util.List r0 = r3.getModelRequirements()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r0.isEmpty()
            r0 = r0 ^ 1
            if (r0 == 0) goto L50
            java.lang.Class<com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService> r0 = com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService.class
            X.0a6G r1 = X.C1486680ogJ.LIZ(r0)
            com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService r1 = (com.bytedance.android.livesdk.revenue.service.broadcast.IRevBroadcastService) r1
            java.util.List r0 = r3.getModelRequirements()
            kotlin.jvm.internal.Intrinsics.checkNotNull(r0)
            boolean r0 = r1.J41(r0)
            if (r4 == 0) goto L7c
            if (r0 == 0) goto L7c
        L3f:
            r4 = 1
        L40:
            java.util.concurrent.ConcurrentHashMap<java.lang.Long, java.lang.Boolean> r2 = r5.f
            long r0 = r3.getId()
            java.lang.Long r1 = java.lang.Long.valueOf(r0)
            java.lang.Boolean r0 = java.lang.Boolean.TRUE
            r2.put(r1, r0)
        L4f:
            return r4
        L50:
            int r1 = r3.getResourceType()
            r0 = 8
            if (r1 != r0) goto L77
            X.0AKR r0 = r3.getLokiExtraModel()
            if (r0 == 0) goto L77
            X.0AKR r0 = r3.getLokiExtraModel()
            if (r0 == 0) goto L75
            java.lang.Class<X.0oW1> r0 = X.InterfaceC1480300oW1.class
            X.0a6G r0 = X.C1486680ogJ.LIZ(r0)
            X.0oW1 r0 = (X.InterfaceC1480300oW1) r0
            boolean r0 = r0.AS(r3)
        L70:
            if (r4 == 0) goto L7c
            if (r0 == 0) goto L7c
            goto L3f
        L75:
            r0 = 1
            goto L70
        L77:
            if (r4 == 0) goto L4f
            if (r3 == 0) goto L4f
            goto L40
        L7c:
            r4 = 0
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.android.debug.DebugAssetsManager.V9(long):boolean");
    }

    @Override // X.InterfaceC21236817wx
    public final Observable<IGift> Km(long j) {
        long roomId;
        IRoom iRoomK6;
        InterfaceC15980067j.LJJLIL.getClass();
        InterfaceC1642330sjM interfaceC1642330sjM = (InterfaceC1642330sjM) C1486800ogV.LJ(C15979067i.LIZ(), InterfaceC1642330sjM.class);
        C17HY c17hy = C17HY.LIZ;
        C1643180skj c1643180skj = new C1643180skj();
        c17hy.getClass();
        C1635670sYc c1635670sYc = new C1635670sYc(c1643180skj.LIZIZ);
        c1635670sYc.LIZ("gift_ids", CollectionsKt___CollectionsKt.joinToString$default(CollectionsKt__CollectionsKt.mutableListOf(String.valueOf(j)), Constants.ACCEPT_TIME_SEPARATOR_SP, null, null, 0, null, null, 62, null));
        if (interfaceC1642330sjM != null && (iRoomK6 = interfaceC1642330sjM.k6()) != null) {
            roomId = iRoomK6.getRoomId();
        } else {
            roomId = 0;
        }
        c1635670sYc.LIZ("room_id", Long.valueOf(roomId).toString());
        Integer num = 2;
        c1635670sYc.LIZ("fetch_from", num.toString());
        Observable observableLJJIZ = ((INetworkService) C1486800ogV.LIZ(INetworkService.class)).LJJIZ(INetworkService.Biz.Revenue, "/webcast/gift/detail/", TypesJVMKt.getJavaType(Reflection.typeOf(GiftsDetailResponse.class)), Extra.class, c1643180skj.LIZLLL, c1643180skj.LIZ, c1643180skj.LIZIZ, c1643180skj.LIZJ);
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        Observable<IGift> map = observableLJJIZ.compose(new C945080aal()).map(new AFunctionS475S0100000_43((Function1) new ALambdaS31S0000100_32(j, 0), 10));
        Intrinsics.checkNotNullExpressionValue(map, "map(...)");
        return map;
    }

    @Override // X.InterfaceC1641570si8
    public final boolean gU(IAssetsModel iAssetsModel, int i2) {
        Hc0(iAssetsModel, null, i2);
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void qp0(int i2, String traceFlag) throws JSONException {
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        LIZLLL(i2, traceFlag, false);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final String Jf0(long j, boolean z) {
        InterfaceC1645930spA interfaceC1645930spALIZ;
        C21128817fX c21128817fXLIZ = this.e.LIZ(Wa(j), 0);
        if (c21128817fXLIZ == null || (interfaceC1645930spALIZ = C1645910sp8.LIZ()) == null) {
            return null;
        }
        return interfaceC1645930spALIZ.LJIIIIZZ(c21128817fXLIZ, z);
    }

    @Override // X.InterfaceC21236817wx
    public final void PZ(IGift iGift, long j) {
        Single.just(1).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS58S0100100_32(iGift, j, 0), 62), new AConsumerS130S0100000_43((Function1) AFLambdaS383S0000000_25.get$arr$(0), 62));
    }

    public final void LIZ(int i2, String[] strArr) {
        for (String str : strArr) {
            try {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("start load library:");
                sb.append(str);
                ALogger.e("AssetsManager", StringBuilderCache.release(sb), null);
                ((InterfaceC21215117tS) C1486680ogJ.LIZ(InterfaceC21215117tS.class)).loadLibraryV2(i2, C1621630sBy.LJI(), ((InterfaceC21215117tS) C1486680ogJ.LIZ(InterfaceC21215117tS.class)).getHostPackageName(), str, DebugAssetsManager.class.getClassLoader());
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.deb.deb8", "lolib3", "java/lang/Throwable", ProfileManager.VERSION);
                GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(th);
            }
        }
    }

    @Override // X.InterfaceC21236817wx
    public final void bX(String url, final C1636340sZh c1636340sZh) {
        int lastIndex;
        long jLongValue;
        Intrinsics.checkNotNullParameter(url, "url");
        if (StringsKt__StringsKt.contains$default((CharSequence) url, (CharSequence) ".zip", false, 2, (Object) null)) {
            lastIndex = StringsKt__StringsKt.lastIndexOf$default((CharSequence) url, ".zip", 0, false, 6, (Object) null);
        } else if (StringsKt__StringsKt.contains$default((CharSequence) url, '?', false, 2, (Object) null)) {
            lastIndex = StringsKt__StringsKt.lastIndexOf$default((CharSequence) url, "?", 0, false, 6, (Object) null);
        } else {
            lastIndex = StringsKt__StringsKt.getLastIndex(url) + 1;
        }
        final IMainAssetModel iMainAssetModel = (IMainAssetModel) ((FlexModel) C21248617yr.LIZLLL(IMainAssetModel.class));
        ResourceModel resourceModel = (ResourceModel) ((FlexModel) C21248617yr.LIZLLL(ResourceModel.class));
        resourceModel.setUrlList(CollectionsKt__CollectionsJVMKt.listOf(url));
        iMainAssetModel.setResourceModel(resourceModel);
        String strSubstring = url.substring(StringsKt__StringsKt.lastIndexOf$default((CharSequence) url, '/', 0, false, 6, (Object) null) + 1, lastIndex);
        Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
        iMainAssetModel.setMD5(strSubstring);
        Collection collectionValues = ((LinkedHashMap) this.d).values();
        ArrayList arrayList = new ArrayList(CollectionsKt__IterablesKt.collectionSizeOrDefault(collectionValues, 10));
        Iterator it = collectionValues.iterator();
        while (it.hasNext()) {
            arrayList.add(Long.valueOf(((IAssetsModel) it.next()).getId()));
        }
        Long l = (Long) CollectionsKt___CollectionsKt.maxOrNull((Iterable) arrayList);
        if (l != null) {
            jLongValue = l.longValue() + 1;
        } else {
            jLongValue = EnvExperiment.INTERVAL_MASK;
        }
        iMainAssetModel.setId(jLongValue);
        Hc0(iMainAssetModel, new InterfaceC21212917t6() { // from class: X.17t2
            @Override // X.InterfaceC21212917t6
            public final void LIZJ(boolean z) {
            }

            @Override // X.InterfaceC21212917t6
            public final void LIZ(long j) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadAssetByUrlNoCache#onCancel ");
                sb.append(j);
                ALogger.i("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
                InterfaceC21212917t6 interfaceC21212917t6 = c1636340sZh;
                if (interfaceC21212917t6 != null) {
                    interfaceC21212917t6.LIZ(j);
                }
            }

            @Override // X.InterfaceC21212917t6
            public final void onFailed(Throwable t2) {
                Intrinsics.checkNotNullParameter(t2, "t");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadAssetByUrlNoCache#onFailed ");
                sb.append(t2.getMessage());
                ALogger.i("GiftPreviewAutoTest", StringBuilderCache.release(sb));
                InterfaceC21212917t6 interfaceC21212917t6 = c1636340sZh;
                if (interfaceC21212917t6 != null) {
                    interfaceC21212917t6.onFailed(t2);
                }
            }

            @Override // X.InterfaceC21212917t6
            public final void LIZLLL(long j, String path) {
                Intrinsics.checkNotNullParameter(path, "path");
                StringBuilder sb = StringBuilderCache.get();
                sb.append("downloadAssetByUrlNoCache#onResult ");
                sb.append(iMainAssetModel);
                ALogger.i("LiveAnchorPushStreamMockManager", StringBuilderCache.release(sb));
                InterfaceC21212917t6 interfaceC21212917t6 = c1636340sZh;
                if (interfaceC21212917t6 != null) {
                    interfaceC21212917t6.LIZLLL(j, path);
                }
                String md5 = iMainAssetModel.getMD5();
                if (md5 != null) {
                    C1651820syf.LIZIZ(md5);
                }
            }
        }, 10);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final boolean Hc0(IAssetsModel iAssetsModel, InterfaceC21212917t6 interfaceC21212917t6, int i2) {
        u60(iAssetsModel, interfaceC21212917t6, i2, AssetDownloadPriority.NORMAL);
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final boolean Kg0(long j, InterfaceC21212917t6 interfaceC21212917t6, int i2) {
        Hc0(Wa(j), interfaceC21212917t6, i2);
        return false;
    }

    public final void LIZLLL(int i2, String traceFlag, boolean z) throws JSONException {
        String str;
        Observable observableLIZ;
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        SystemClock.uptimeMillis();
        if (C20470614wf.LIZIZ()) {
            str = ProfileManager.VERSION;
        } else {
            str = "0";
        }
        if (LJIIIZ()) {
            ((InterfaceC21106717by) C1486680ogJ.LIZ(InterfaceC21106717by.class)).GB0();
            try {
                observableLIZ = C1643020skT.LIZ(i2, str, LJIIIZ());
                C1643000skR.LIZIZ();
            } catch (Throwable th) {
                CatcherTrace.reportThrowable(th, "c.b.a.deb.deb8", "syassli", "java/lang/Throwable", ProfileManager.VERSION);
                observableLIZ = C1643020skT.LIZ(i2, str, false);
                JSONObject jSONObject = new JSONObject();
                String message = th.getMessage();
                if (message == null) {
                    message = "";
                }
                C946760adT.LIZIZ(jSONObject, "error_msg", message);
                C1643000skR.LIZJ(1, C1640780sgr.LIZ("ttlive_get_effect_sdk_version_status"), jSONObject);
                C1643000skR.LIZJ(1, C1640780sgr.LIZIZ("ttlive_get_effect_sdk_version_status"), jSONObject);
            }
        } else {
            observableLIZ = C1643020skT.LIZ(i2, str, false);
        }
        this.c = observableLIZ.subscribeOn(Schedulers.io()).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS130S0100000_43((Function1) new ALambdaS142S0101000_43(this, i2, 0), 62), new AConsumerS130S0100000_43((Function1) new ALambdaS927S0100000_43(this, 18), 62));
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager, X.InterfaceC1641570si8
    public final boolean W3(long j, InterfaceC21212917t6 interfaceC21212917t6, int i2, AssetDownloadPriority assetDownloadPriority) {
        Hc0(Wa(j), interfaceC21212917t6, i2);
        return false;
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void wa1(int i2, String traceFlag, List list, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        LIZLLL(i2, traceFlag, false);
    }

    @Override // com.bytedance.android.livesdk.gift.platform.business.effect.assets.IAssetsManager
    public final void Mv0(int i2, long j, String traceFlag, boolean z) throws JSONException {
        Intrinsics.checkNotNullParameter(traceFlag, "traceFlag");
        ArrayList arrayList = new ArrayList();
        arrayList.add(Long.valueOf(j));
        wa1(i2, traceFlag, arrayList, z);
    }

    @Override // X.InterfaceC1641570si8
    public final boolean u60(IAssetsModel iAssetsModel, InterfaceC21212917t6 interfaceC21212917t6, int i2, AssetDownloadPriority assetDownloadPriority) {
        ArrayList arrayList = new ArrayList();
        if (i2 != 10 && i2 != 20 && i2 != 30) {
            List<C21215217tT> listLJIIIIZZ = this.e.LJIIIIZZ(iAssetsModel, 2);
            Iterator<C21215217tT> it = listLJIIIIZZ.iterator();
            while (it.hasNext()) {
                it.next().LJIIIIZZ = C21212817t5.LIZ(assetDownloadPriority, i2).getPriority();
            }
            arrayList.addAll(listLJIIIIZZ);
            return false;
        }
        C21128817fX c21128817fXLIZ = this.e.LIZ(iAssetsModel, i2);
        if (c21128817fXLIZ != null) {
            c21128817fXLIZ.LJIIIIZZ = C21212817t5.LIZ(assetDownloadPriority, i2).getPriority();
            arrayList.add(c21128817fXLIZ);
            return false;
        }
        if (i2 != 10) {
            if (i2 != 20) {
                if (i2 == 30) {
                    C21198317qk.LIZIZ("该资源未配置H265超分", 0);
                }
                return false;
            }
            C21198317qk.LIZIZ("该资源未配置H265", 0);
            return false;
        }
        C21198317qk.LIZIZ("该资源未配置H264", 0);
        return false;
    }
}
