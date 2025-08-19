package X;

import com.GlobalProxyLancet;
import com.bytedance.android.live.GsonHelper;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.base.EffectDataFetchCacheType;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.StringUtils;
import com.bytedance.common.utility.concurrent.TTExecutors;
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
import java.util.concurrent.ExecutorService;
import kotlin.Deprecated;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0nJt, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1434340nJt {
    public final LiveEffectContextFactoryDelegate$Type LIZ;
    public final List<Sticker> LIZIZ;
    public final List<Sticker> LIZJ;
    public final List<InterfaceC1434390nJy> LIZLLL;
    public final C1437300nOf LJ;
    public final List<Sticker> LJFF;
    public final List<Sticker> LJI;

    public final void LIZ(InterfaceC1434390nJy callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (!((CopyOnWriteArrayList) this.LIZLLL).contains(callback)) {
            ((CopyOnWriteArrayList) this.LIZLLL).add(callback);
        }
    }

    public final void LJ(InterfaceC1434390nJy callback) {
        Intrinsics.checkNotNullParameter(callback, "callback");
        if (((CopyOnWriteArrayList) this.LIZLLL).contains(callback)) {
            ((CopyOnWriteArrayList) this.LIZLLL).remove(callback);
        }
    }

    public C1434340nJt(LiveEffectContextFactoryDelegate$Type type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.LIZ = type;
        this.LIZIZ = new CopyOnWriteArrayList();
        this.LIZJ = new CopyOnWriteArrayList();
        this.LIZLLL = new CopyOnWriteArrayList();
        this.LJ = new C1437300nOf("beauty");
        this.LJFF = new ArrayList();
        this.LJI = new CopyOnWriteArrayList();
    }

    @Deprecated(message = "")
    public final void LJIIIIZZ(Sticker sticker, boolean z) {
        List<Sticker> list;
        float fLIZJ;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        C1479200oUF c1479200oUF = C1479200oUF.LIZ;
        long jLJFF = C1479200oUF.LJFF("beauty_updateLocalTagValue");
        List<String> list2 = LiveEffectContext.LJII;
        ILiveEffectComposerManager iLiveEffectComposerManagerLIZ = C1435400nLb.LIZ(this.LIZ).LIZ();
        if (z) {
            list = this.LJFF;
        } else {
            list = this.LIZJ;
        }
        ArrayList arrayList = new ArrayList();
        for (Object obj : list) {
            if (StringUtils.equal(((Sticker) obj).getResourceId(), sticker.getResourceId())) {
                arrayList.add(obj);
            }
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            Sticker sticker2 = (Sticker) it.next();
            C1434790nKc smallItemConfig = sticker2.getSmallItemConfig();
            if (smallItemConfig != null && iLiveEffectComposerManagerLIZ.LLLZLL(sticker2.getEffectId(), smallItemConfig.LJFF()) == null) {
                String str = C1431860nFt.LJIIIIZZ;
                iLiveEffectComposerManagerLIZ.LLLZZIL(str, sticker2, "LiveSmallItemBeautyHelper_updateLocalTagValue", MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_restore", "")), null, ILiveEffectComposerManager.EffectInstanceType.DEFAULT);
                Float fLLLZLL = iLiveEffectComposerManagerLIZ.LLLZLL(sticker2.getEffectId(), smallItemConfig.LJFF());
                if (fLLLZLL != null) {
                    fLIZJ = fLLLZLL.floatValue();
                } else {
                    fLIZJ = C1434810nKe.LIZJ(smallItemConfig.LIZ(), sticker2);
                }
                iLiveEffectComposerManagerLIZ.LLLZIL(str, sticker2, smallItemConfig.LJFF(), fLIZJ, ILiveEffectComposerManager.EffectInstanceType.DEFAULT, MapsKt__MapsKt.hashMapOf(TuplesKt.to("is_restore", "")));
            }
        }
        C1479200oUF c1479200oUF2 = C1479200oUF.LIZ;
        C1479200oUF.LJI(jLJFF, "beauty_updateLocalTagValue");
    }

    public static final void LJII(final InterfaceC1434390nJy interfaceC1434390nJy, final Sticker sticker, boolean z) {
        if (z) {
            if (sticker != null) {
                if (interfaceC1434390nJy != null) {
                    interfaceC1434390nJy.LIZIZ(sticker);
                    return;
                }
                return;
            } else {
                if (interfaceC1434390nJy == null) {
                    return;
                }
                interfaceC1434390nJy.onError();
                return;
            }
        }
        AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJu
            public CallbackRunnable _d_p;

            @Override // java.lang.Runnable
            public final void run() {
                Sticker sticker2 = sticker;
                if (sticker2 != null) {
                    InterfaceC1434390nJy interfaceC1434390nJy2 = interfaceC1434390nJy;
                    if (interfaceC1434390nJy2 != null) {
                        interfaceC1434390nJy2.LIZIZ(sticker2);
                        return;
                    }
                    return;
                }
                InterfaceC1434390nJy interfaceC1434390nJy3 = interfaceC1434390nJy;
                if (interfaceC1434390nJy3 == null) {
                    return;
                }
                interfaceC1434390nJy3.onError();
            }
        });
    }

    public final void LIZJ(final InterfaceC1433880nJ9 interfaceC1433880nJ9, String str, boolean z) {
        String str2 = C1431860nFt.LJIIIIZZ;
        if (Intrinsics.areEqual(str, str2)) {
            if (LiveEffectSettings.LIVE_ENABLE_STICKER_BEAUTY_TEMPLATE.getValue().booleanValue()) {
                List<String> list = LiveEffectContext.LJII;
                C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIILLIIL().LIZJ("style", this.LIZ, null, false);
            }
            if (z) {
                List<String> list2 = LiveEffectContext.LJII;
                C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIILLIIL().LIZJ("beautyclassify", this.LIZ, null, false);
                if (interfaceC1433880nJ9 == null) {
                    return;
                }
            }
        }
        System.currentTimeMillis();
        InterfaceC1436350nN8 interfaceC1436350nN8 = new InterfaceC1436350nN8() { // from class: X.0nJq
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                InterfaceC1433880nJ9 interfaceC1433880nJ92 = interfaceC1433880nJ9;
                if (interfaceC1433880nJ92 != null) {
                    interfaceC1433880nJ92.onError();
                }
            }

            @Override // X.InterfaceC1436350nN8
            public final void LIZ(final EffectChannelResponse effectChannelResponse, EffectDataFetchCacheType cacheType) {
                Intrinsics.checkNotNullParameter(cacheType, "cacheType");
                if (effectChannelResponse != null && !Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    ExecutorService normalExecutor = TTExecutors.getNormalExecutor();
                    final C1434340nJt c1434340nJt = this;
                    final InterfaceC1433880nJ9 interfaceC1433880nJ92 = interfaceC1433880nJ9;
                    normalExecutor.submit(new Runnable() { // from class: X.0nJp
                        public CallbackRunnable _d_p;

                        /* JADX WARN: Removed duplicated region for block: B:27:0x00c4  */
                        /* JADX WARN: Removed duplicated region for block: B:92:0x00f3 A[SYNTHETIC] */
                        @Override // java.lang.Runnable
                        /*
                            Code decompiled incorrectly, please refer to instructions dump.
                            To view partially-correct add '--show-bad-code' argument
                        */
                        public final void run() throws org.json.JSONException {
                            /*
                                Method dump skipped, instructions count: 544
                                To view this dump add '--comments-level debug' option
                            */
                            throw new UnsupportedOperationException("Method not decompiled: X.RunnableC1434300nJp.run():void");
                        }
                    });
                    return;
                }
                InterfaceC1433880nJ9 interfaceC1433880nJ93 = interfaceC1433880nJ9;
                if (interfaceC1433880nJ93 != null) {
                    interfaceC1433880nJ93.onError();
                }
            }
        };
        List<String> list3 = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIIL().LIZ()) {
            InterfaceC1432230nGU interfaceC1432230nGULJIIJ = C1435400nLb.LIZ(this.LIZ).LIZIZ().LJIIJ();
            if (str != null) {
                str2 = str;
            }
            interfaceC1432230nGULJIIJ.LIZIZ(str2, interfaceC1436350nN8, true, true, false, true);
            return;
        }
        C1435400nLb.LIZ(this.LIZ).LIZIZ().getLiveComposerPresenter().G4(str, interfaceC1436350nN8, true, true);
    }

    public final void LJFF(final Sticker sticker, final boolean z, final InterfaceC1434390nJy interfaceC1434390nJy, final boolean z2) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        final boolean zAreEqual = Intrinsics.areEqual(ThreadMethodProxy.currentThread(), ThreadMethodProxy.getLooperThread(GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MainLooperLancet_getMainLooper()));
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(this.LIZ).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
            if (z) {
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0n4u
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        this.a.LJIIIIZZ(sticker, z2);
                    }
                });
            }
            AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJw
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() {
                    InterfaceC1434390nJy interfaceC1434390nJy2 = interfaceC1434390nJy;
                    if (interfaceC1434390nJy2 != null) {
                        interfaceC1434390nJy2.LIZIZ(sticker);
                    }
                }
            });
            Iterator it = ((CopyOnWriteArrayList) this.LIZLLL).iterator();
            while (it.hasNext()) {
                final InterfaceC1434390nJy interfaceC1434390nJy2 = (InterfaceC1434390nJy) it.next();
                AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0nJx
                    public CallbackRunnable _d_p;

                    @Override // java.lang.Runnable
                    public final void run() {
                        interfaceC1434390nJy2.LIZIZ(sticker);
                    }
                });
            }
            return;
        }
        C1435400nLb.LIZ(this.LIZ).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1435540nLp() { // from class: X.0n4v
            @Override // X.InterfaceC1435540nLp
            public final void LLJJI(Sticker sticker2) {
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJZI(Sticker sticker2, String str) {
                if (Intrinsics.areEqual(C1431860nFt.LJIIIIZZ, str)) {
                    if (sticker2 != null && z) {
                        this.LJIIIIZZ(sticker2, z2);
                    }
                    C1434340nJt.LJII(interfaceC1434390nJy, sticker2, zAreEqual);
                    List<InterfaceC1434390nJy> list2 = this.LIZLLL;
                    boolean z3 = zAreEqual;
                    Iterator<InterfaceC1434390nJy> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        C1434340nJt.LJII(it2.next(), sticker2, z3);
                    }
                }
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJJLIIIJILLIZJL(String str, Sticker sticker2, ExceptionResult exceptionResult) {
                if (Intrinsics.areEqual(C1431860nFt.LJIIIIZZ, str)) {
                    C1434340nJt.LJII(interfaceC1434390nJy, null, zAreEqual);
                    List<InterfaceC1434390nJy> list2 = this.LIZLLL;
                    boolean z3 = zAreEqual;
                    Iterator<InterfaceC1434390nJy> it2 = list2.iterator();
                    while (it2.hasNext()) {
                        C1434340nJt.LJII(it2.next(), null, z3);
                    }
                }
            }
        }, sticker, C1431860nFt.LJIIIIZZ);
    }

    public final Sticker LIZIZ(List<Sticker> stickerList, Effect effect, boolean z, String str, boolean z2, boolean z3) {
        String str2;
        String asString;
        String asString2;
        Intrinsics.checkNotNullParameter(stickerList, "stickerList");
        Intrinsics.checkNotNullParameter(effect, "effect");
        Sticker stickerLIZIZ = C1434660nKP.LIZIZ(effect);
        stickerLIZIZ.setParentResId(str);
        try {
            JsonObject asJsonObject = new JsonParser().parse(effect.getExtra()).getAsJsonObject();
            JsonElement jsonElement = asJsonObject.get("video_tag");
            str2 = "";
            if (jsonElement == null || (asString = jsonElement.getAsString()) == null) {
                asString = "";
            }
            JsonElement jsonElement2 = asJsonObject.get("beautyConfig");
            if (jsonElement2 != null && (asString2 = jsonElement2.getAsString()) != null) {
                str2 = asString2;
            }
        } catch (Throwable th) {
            CatcherTrace.reportThrowable(th, "c.b.a.l.ef.liv639", "hsma1itbeaef", "java/lang/Throwable", ProfileManager.VERSION);
            ALogger.e("LiveSmallItemBeautyDialogFragment", th);
        }
        if (str2.length() == 0) {
            Intrinsics.checkNotNull(stickerLIZIZ);
            return stickerLIZIZ;
        }
        List<C1434790nKc> list = (List) GsonHelper.get().fromJson(new JsonParser().parse(str2).getAsJsonObject().getAsJsonArray("items"), new TypeToken<List<? extends C1434790nKc>>() { // from class: X.0nJv
        }.getType());
        Intrinsics.checkNotNull(list);
        stickerLIZIZ.setComposerConfigList(list);
        stickerLIZIZ.setVideoTag(asString);
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            stickerLIZIZ.getUpdateKeys().add(((C1434790nKc) it.next()).LJFF());
        }
        if (!z2 || !stickerList.contains(stickerLIZIZ)) {
            Intrinsics.checkNotNull(stickerLIZIZ);
            stickerList.add(stickerLIZIZ);
        }
        Intrinsics.checkNotNull(stickerLIZIZ);
        LJFF(stickerLIZIZ, z, null, z3);
        Intrinsics.checkNotNull(stickerLIZIZ);
        return stickerLIZIZ;
    }
}
