package X;

import X.InterfaceC1434860nKj;
import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import com.google.gson.reflect.TypeToken;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.bytex.pthread.base.convergence.hook.ThreadMethodProxy;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.android.schedulers.AndroidSchedulers;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.BuildersKt__Builders_commonKt;
import kotlinx.coroutines.GlobalScope;

/* renamed from: X.0nK6, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434470nK6 {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final List<Sticker> LIZIZ;
    public final List<Sticker> LIZJ;
    public final List<InterfaceC1434540nKD> LIZLLL;
    public final C1437300nOf LJ;

    public C1434470nK6(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = new CopyOnWriteArrayList();
        this.LIZJ = new CopyOnWriteArrayList();
        this.LIZLLL = new CopyOnWriteArrayList();
        this.LJ = new C1437300nOf("live_adjustment");
    }

    @Deprecated(message = "")
    public final void LJ(Sticker sticker) {
        float fLIZJ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        long jLJFF = C1479200oUF.LJFF("av_adjust_updateLocalTagValue");
        List<String> list = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.LIZ).LIZ();
        List<Sticker> list2 = this.LIZJ;
        ArrayList arrayList = new ArrayList();
        Iterator it = ((CopyOnWriteArrayList) list2).iterator();
        while (it.hasNext()) {
            Object next = it.next();
            if (StringUtils.equal(((Sticker) next).getResourceId(), sticker.getResourceId())) {
                arrayList.add(next);
            }
        }
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Sticker sticker2 = (Sticker) it2.next();
            C1434790nKc smallItemConfig = sticker2.getSmallItemConfig();
            if (smallItemConfig != null && iLiveEffectComposerManagerLIZ.LLLZLL(sticker2.getEffectId(), smallItemConfig.LJFF()) == null) {
                iLiveEffectComposerManagerLIZ.LLLZZIL("live_adjustment", sticker2, "LiveSmallItemBeautyHelper_updateLocalTagValue", MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_restore", "")), null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                Float fLLLZLL = iLiveEffectComposerManagerLIZ.LLLZLL(sticker2.getEffectId(), smallItemConfig.LJFF());
                if (fLLLZLL != null) {
                    fLIZJ = fLLLZLL.floatValue();
                } else {
                    fLIZJ = C1434810nKe.LIZJ(smallItemConfig.LIZ(), sticker2);
                }
                iLiveEffectComposerManagerLIZ.LLLZIL("live_adjustment", sticker2, smallItemConfig.LJFF(), fLIZJ, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_restore", "")));
            }
        }
        C1479200oUF c1479200oUF2 = C1479200oUF.LIZ;
        C1479200oUF.LJI(jLJFF, "av_adjust_updateLocalTagValue");
    }

    public static final void LIZLLL(final InterfaceC1434540nKD interfaceC1434540nKD, final Sticker sticker, boolean z) {
        if (z) {
            if (sticker != null) {
                if (interfaceC1434540nKD != null) {
                    interfaceC1434540nKD.onSuccess();
                    return;
                }
                return;
            } else {
                if (interfaceC1434540nKD == null) {
                    return;
                }
                interfaceC1434540nKD.onError();
                return;
            }
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nK9
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                if (sticker != null) {
                    InterfaceC1434540nKD interfaceC1434540nKD2 = interfaceC1434540nKD;
                    if (interfaceC1434540nKD2 != null) {
                        interfaceC1434540nKD2.onSuccess();
                        return;
                    }
                    return;
                }
                InterfaceC1434540nKD interfaceC1434540nKD3 = interfaceC1434540nKD;
                if (interfaceC1434540nKD3 == null) {
                    return;
                }
                interfaceC1434540nKD3.onError();
            }
        });
    }

    public static void LIZIZ(final C1434470nK6 c1434470nK6, final C1436580nNV c1436580nNV, int i) {
        String str = null;
        if ((i & 1) != 0) {
            c1436580nNV = null;
        }
        String str2 = "live_adjustment";
        if ((i & 2) != 0) {
            str = "live_adjustment";
        }
        c1434470nK6.getClass();
        ALogger.i("LiveColorAdjustHelper", "loadAvAdjustData");
        InterfaceC1436350nN8 interfaceC1436350nN8 = new InterfaceC1436350nN8() { // from class: com.bytedance.android.live.effect.avadjust.LiveColorAdjustHelper$loadAvAdjustData$listener$1
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                InterfaceC1434860nKj interfaceC1434860nKj = c1436580nNV;
                if (interfaceC1434860nKj != null) {
                    interfaceC1434860nKj.onError();
                }
                ALogger.i("LiveColorAdjustHelper", "loadAvAdjustData onSyncStickersFailed");
            }

            @Override // X.InterfaceC1436350nN8
            public final void LIZ(EffectChannelResponse effectChannelResponse, EffectDataFetchCacheType cacheType) {
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                if (effectChannelResponse != null && !Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    ALogger.i("LiveColorAdjustHelper", "loadAvAdjustData start callback change thread");
                    BuildersKt__Builders_commonKt.launch$default(GlobalScope.INSTANCE, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_DispatcherLancet_hookIO(), null, new LiveColorAdjustHelper$loadAvAdjustData$listener$1$onSyncStickersSuccess$1(c1434470nK6, effectChannelResponse, c1436580nNV, null), 2, null);
                } else {
                    InterfaceC1434860nKj interfaceC1434860nKj = c1436580nNV;
                    if (interfaceC1434860nKj != null) {
                        interfaceC1434860nKj.onError();
                    }
                    ALogger.i("LiveColorAdjustHelper", "loadAvAdjustData error");
                }
            }
        };
        List<String> list = LiveEffectContext.LJII;
        InterfaceC1432230nGU interfaceC1432230nGULJIIJ = C1435400nLb.LIZ(c1434470nK6.LIZ).LIZIZ().LJIIJ();
        if (str != null) {
            str2 = str;
        }
        interfaceC1432230nGULJIIJ.LIZIZ(str2, interfaceC1436350nN8, true, true, false, true);
    }

    public static void LIZJ(final C1434470nK6 c1434470nK6, final Sticker sticker, final boolean z) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        final boolean zAreEqual = Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
        List<String> list = LiveEffectContext.LJII;
        final InterfaceC1434540nKD interfaceC1434540nKD = null;
        if (C1435400nLb.LIZ(c1434470nK6.LIZ).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
            if (z) {
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nKA
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJ(sticker);
                    }
                });
            }
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable(sticker) { // from class: X.0nKB
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1434540nKD interfaceC1434540nKD2 = this.a;
                    if (interfaceC1434540nKD2 != null) {
                        interfaceC1434540nKD2.onSuccess();
                    }
                }
            });
            Iterator it = ((CopyOnWriteArrayList) c1434470nK6.LIZLLL).iterator();
            while (it.hasNext()) {
                final InterfaceC1434540nKD interfaceC1434540nKD2 = (InterfaceC1434540nKD) it.next();
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable(sticker) { // from class: X.0nKC
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.onSuccess();
                    }
                });
            }
            return;
        }
        C1435400nLb.LIZ(c1434470nK6.LIZ).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1435540nLp() { // from class: X.0nK7
            @Override // X.InterfaceC1435540nLp
            public final void LLJJI(Sticker sticker2) {
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJZI(Sticker sticker2, String str) {
                if (Intrinsics.areEqual("live_adjustment", str)) {
                    if (sticker2 != null && z) {
                        c1434470nK6.LJ(sticker2);
                    }
                    C1434470nK6.LIZLLL(interfaceC1434540nKD, sticker2, zAreEqual);
                    List<InterfaceC1434540nKD> list2 = c1434470nK6.LIZLLL;
                    boolean z2 = zAreEqual;
                    Iterator<InterfaceC1434540nKD> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        C1434470nK6.LIZLLL(it2.next(), sticker2, z2);
                    }
                }
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJJLIIIJILLIZJL(String str, Sticker sticker2, ExceptionResult exceptionResult) {
                if (Intrinsics.areEqual("live_adjustment", str)) {
                    C1434470nK6.LIZLLL(interfaceC1434540nKD, null, zAreEqual);
                    List<InterfaceC1434540nKD> list2 = c1434470nK6.LIZLLL;
                    boolean z2 = zAreEqual;
                    Iterator<InterfaceC1434540nKD> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        C1434470nK6.LIZLLL(it2.next(), null, z2);
                    }
                }
            }
        }, sticker, "live_adjustment");
    }

    public static Sticker LIZ(C1434470nK6 c1434470nK6, List stickerList, Effect effect, boolean z, String str) {
        String asString;
        Intrinsics.checkNotNullParameter(stickerList, "stickerList");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
        stickerLIZIZ.setParentResId(str);
        try {
            JsonObject asJsonObject = new JsonParser().parse(effect.getExtra()).getAsJsonObject();
            JsonElement jsonElement = asJsonObject.get("video_tag");
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            List<C1434790nKc> list = (List) GsonHelper.get().fromJson(new JsonParser().parse(asJsonObject.get("adjustment").getAsString()).getAsJsonObject().getAsJsonArray("items"), new TypeToken<List<? extends C1434790nKc>>() { // from class: X.0nK8
            }.getType());
            Intrinsics.checkNotNull(list);
            stickerLIZIZ.setComposerConfigList(list);
            stickerLIZIZ.setVideoTag(asString);
            Iterator<T> it = list.iterator();
            while (it.hasNext()) {
                stickerLIZIZ.getUpdateKeys().add(((C1434790nKc) it.next()).LJFF());
            }
            Intrinsics.checkNotNull(stickerLIZIZ);
            ((CopyOnWriteArrayList) stickerList).add(stickerLIZIZ);
            Intrinsics.checkNotNull(stickerLIZIZ);
            LIZJ(c1434470nK6, stickerLIZIZ, z);
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.ava3.liv529", "hsma1itavadjef", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveSmallItemBeautyDialogFragment", th);
        }
        Intrinsics.checkNotNull(stickerLIZIZ);
        return stickerLIZIZ;
    }
}
