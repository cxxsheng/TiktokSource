package com.bytedance.android.live.effect.sticker.presenter;

import X.C1423670n2g;
import X.C1430760nE7;
import X.C1435430nLe;
import X.C1637570sbg;
import X.C638600OuV;
import X.C945080aal;
import X.InterfaceC1423370n2C;
import X.InterfaceC1423380n2D;
import X.InterfaceC1423430n2I;
import X.InterfaceC671050QDs;
import Y.AConsumerS117S0100000_30;
import com.bytedance.android.live.base.model.Extra;
import com.bytedance.android.live.core.utils.MainThreadPostUtils;
import com.bytedance.android.live.core.utils.rxutils.RxUtil;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.GetInteractStickerInfoResponse;
import com.bytedance.android.live.effect.api.ILiveEffectComposerManager;
import com.bytedance.android.live.effect.api.LiveCommonInteractStickerApi;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.api.NotifyInteractStickerInUseResponse;
import com.bytedance.android.live.effect.base.setting.LiveEffectSettings;
import com.bytedance.android.live.effect.sticker.presenter.LiveCommonInteractStickerManager;
import com.bytedance.android.live.network.LiveClient;
import com.bytedance.android.live.user.IUserService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.utils.IsNotNullOrEmptyKt;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONArrayProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import io.reactivex.Observable;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.ALambdaS253S0300000_30;
import kotlin.jvm.internal.ALambdaS503S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveCommonInteractStickerManager implements InterfaceC1423430n2I {
    public Sticker LIZJ;
    public boolean LJ;
    public long LJI;
    public final CompositeDisposable LIZ = new CompositeDisposable();
    public final Map<Long, String> LIZIZ = new LinkedHashMap();
    public final List<InterfaceC1423380n2D> LIZLLL = new ArrayList();
    public Long LJFF = LiveEffectSettings.LIVE_EFFECT_POLLING_INTERACT_INFO_INTERVAL.getValue();
    public String LJII = "";
    public final C1423670n2g LJIIIIZZ = new InterfaceC671050QDs() { // from class: X.0n2g
        @Override // X.InterfaceC671050QDs
        public final void qg(C638600OuV msg, ILiveEffectComposerManager.EffectInstanceType effectInstanceType) {
            String str;
            Intrinsics.checkNotNullParameter(msg, "msg");
            Intrinsics.checkNotNullParameter(effectInstanceType, "effectInstanceType");
            if (effectInstanceType == ILiveEffectComposerManager.EffectInstanceType.DEFAULT && msg.LIZ == 40 && msg.LIZIZ == 102 && msg.LIZJ == 999999 && (str = msg.LIZLLL) != null) {
                try {
                    if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                        JSONObject jSONObject = new JSONObject(str);
                        LiveCommonInteractStickerManager liveCommonInteractStickerManager = this.a;
                        JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("data");
                        if (jSONArrayOptJSONArray != null) {
                            int length = jSONArrayOptJSONArray.length();
                            for (int i = 0; i < length; i++) {
                                JSONObject jSONObject2 = JSONArrayProtectorUtils.getJSONObject(jSONArrayOptJSONArray, i);
                                Intrinsics.checkNotNullExpressionValue(jSONObject2, "getJSONObject(...)");
                                String strOptString = jSONObject2.optString("trigger_type");
                                Sticker sticker = liveCommonInteractStickerManager.LIZJ;
                                if (sticker != null) {
                                    if (Intrinsics.areEqual(strOptString, "interact")) {
                                        String strOptString2 = jSONObject2.optString("interact_count");
                                        Intrinsics.checkNotNull(strOptString2);
                                        C1423680n2h.LIZ(sticker, "", strOptString2);
                                    } else if (Intrinsics.areEqual(strOptString, "upgrade")) {
                                        String strOptString3 = jSONObject2.optString("effect_level");
                                        Intrinsics.checkNotNull(strOptString3);
                                        C1423680n2h.LIZ(sticker, strOptString3, "");
                                    }
                                }
                            }
                        }
                    }
                } catch (Exception e) {
                    CatcherTrace.reportThrowable(e, "c.b.a.li.ut.StringExt_androidKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
                }
            }
        }
    };
    public final LiveCommonInteractStickerManager$pollingJob$1 LJIIIZ = new Runnable() { // from class: com.bytedance.android.live.effect.sticker.presenter.LiveCommonInteractStickerManager$pollingJob$1
        public CallbackRunnable _d_p;

        @Override // java.lang.Runnable
        public final void run() {
            Sticker sticker;
            LiveCommonInteractStickerManager liveCommonInteractStickerManager = this.a;
            if (liveCommonInteractStickerManager.LJ && (sticker = liveCommonInteractStickerManager.LIZJ) != null) {
                LiveCommonInteractStickerApi liveCommonInteractStickerApi = (LiveCommonInteractStickerApi) LiveClient.get().getService(LiveCommonInteractStickerApi.class);
                long j = this.a.LJI;
                String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
                Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
                String interactRules = sticker.getInteractRules();
                if (interactRules == null) {
                    interactRules = "";
                }
                Observable<C1430760nE7<GetInteractStickerInfoResponse, Extra>> interactStickerInfo = liveCommonInteractStickerApi.getInteractStickerInfo(j, currentUserIdStr, interactRules, sticker.getId());
                C1637570sbg c1637570sbg = RxUtil.LIZ;
                RxUtilKt.LIZIZ(interactStickerInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS503S0200000_30(sticker, this.a, 93), 362), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(this.a, 808), 362)), this.a.LIZ);
            }
        }
    };

    @Override // X.InterfaceC1423430n2I
    public final String LIZJ() {
        return this.LJII;
    }

    @Override // X.InterfaceC1423430n2I
    public final void LIZIZ(Sticker sticker) throws JSONException {
        JSONObject jSONObject;
        Long lValueOf;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Sticker sticker2 = this.LIZJ;
        if (sticker2 != null && sticker.getId() == sticker2.getId()) {
            this.LJ = false;
            String str = this.LJII;
            try {
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.li.ut.StringExt_androidKt", "tjsonobornu", "java/lang/Exception", ProfileManager.VERSION);
            }
            if (IsNotNullOrEmptyKt.isNotNullOrEmpty(str)) {
                jSONObject = new JSONObject(str);
                jSONObject.put("is_dirty", true);
            } else {
                jSONObject = null;
            }
            String strValueOf = String.valueOf(jSONObject);
            StringBuilder sb = StringBuilderCache.get();
            sb.append("onInteractStickerRemove_");
            Sticker sticker3 = this.LIZJ;
            if (sticker3 != null) {
                lValueOf = Long.valueOf(sticker3.getId());
            } else {
                lValueOf = null;
            }
            sb.append(lValueOf);
            String strRelease = StringBuilderCache.release(sb);
            LiveEffectContextFactoryDelegate$Type liveEffectContextFactoryDelegate$Type = LiveEffectContextFactoryDelegate$Type.DEFAULT;
            C1435430nLe.LIZJ(liveEffectContextFactoryDelegate$Type).LLJILLL(new C638600OuV(40, 102, 1000000, strValueOf), ILiveEffectComposerManager.EffectInstanceType.DEFAULT, strRelease);
            this.LIZJ = null;
            this.LJII = "";
            C1435430nLe.LIZJ(liveEffectContextFactoryDelegate$Type).LLLLJ(this.LJIIIIZZ);
        }
    }

    public static void LJ(LiveCommonInteractStickerManager liveCommonInteractStickerManager, int i) {
        boolean z;
        long jLongValue;
        if ((i & 1) != 0) {
            z = true;
        } else {
            z = false;
        }
        if ((i & 2) != 0) {
            jLongValue = liveCommonInteractStickerManager.LJFF.longValue();
        } else {
            jLongValue = 0;
        }
        liveCommonInteractStickerManager.LJ = true;
        if (z) {
            MainThreadPostUtils.LIZJ(liveCommonInteractStickerManager.LJIIIZ, jLongValue);
        } else {
            MainThreadPostUtils.LIZIZ(liveCommonInteractStickerManager.LJIIIZ);
        }
    }

    @Override // X.InterfaceC1423430n2I
    public final void LIZLLL(Sticker sticker, InterfaceC1423380n2D listener) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        Intrinsics.checkNotNullParameter(listener, "listener");
        if (this.LIZIZ.containsKey(Long.valueOf(sticker.getId()))) {
            sticker.getId();
            String str = (String) ((LinkedHashMap) this.LIZIZ).get(Long.valueOf(sticker.getId()));
            if (str == null) {
                str = "";
            }
            listener.onInfo(str);
            return;
        }
        LiveCommonInteractStickerApi liveCommonInteractStickerApi = (LiveCommonInteractStickerApi) LiveClient.get().getService(LiveCommonInteractStickerApi.class);
        String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
        Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
        Observable<C1430760nE7<GetInteractStickerInfoResponse, Extra>> interactStickerInfo = liveCommonInteractStickerApi.getInteractStickerInfo(0L, currentUserIdStr, sticker.getInteractRules(), sticker.getId());
        C1637570sbg c1637570sbg = RxUtil.LIZ;
        RxUtilKt.LIZIZ(interactStickerInfo.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(this, sticker, listener, 27), 362), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(listener, 806), 362)), this.LIZ);
    }

    @Override // X.InterfaceC1423430n2I
    public final void LIZ(Sticker sticker, long j, InterfaceC1423370n2C interfaceC1423370n2C, boolean z) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        this.LIZJ = sticker;
        this.LJI = j;
        if (z) {
            LiveCommonInteractStickerApi liveCommonInteractStickerApi = (LiveCommonInteractStickerApi) LiveClient.get().getService(LiveCommonInteractStickerApi.class);
            long j2 = this.LJI;
            String currentUserIdStr = ((IUserService) ServiceManager.LJIIJ(IUserService.class)).user().getCurrentUserIdStr();
            Intrinsics.checkNotNullExpressionValue(currentUserIdStr, "getCurrentUserIdStr(...)");
            Observable<C1430760nE7<NotifyInteractStickerInUseResponse, Extra>> observableNotifyInteractStickerInUse = liveCommonInteractStickerApi.notifyInteractStickerInUse(j2, currentUserIdStr, sticker.getInteractRules(), sticker.getId());
            C1637570sbg c1637570sbg = RxUtil.LIZ;
            RxUtilKt.LIZIZ(observableNotifyInteractStickerInUse.compose(new C945080aal()).subscribe(new AConsumerS117S0100000_30((Function1) new ALambdaS253S0300000_30(sticker, this, interfaceC1423370n2C, 28), 362), new AConsumerS117S0100000_30((Function1) new ALambdaS914S0100000_30(interfaceC1423370n2C, 807), 362)), this.LIZ);
        } else {
            LJ(this, 2);
        }
        C1435430nLe.LIZJ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LLJJIJIIJIL(this.LJIIIIZZ);
    }
}
