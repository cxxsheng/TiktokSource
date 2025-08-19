package X;

import O.O;
import androidx.lifecycle.LifecycleOwner;
import com.GlobalProxyLancet;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.ToastUtil;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.livesdk.config.SSettingKey;
import com.bytedance.android.livesdk.sharedpref.LivePluginProperties;
import com.bytedance.android.livesdk.sharedpref.PluginProperty;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.R;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.android.ugc.effectmanager.common.utils.JsonExtKt;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.functions.BiConsumer;
import java.lang.ref.WeakReference;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS606S0200000_30;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt__StringNumberConversionsKt;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.0n33, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes25.dex */
public final class C1423900n33 {
    public WeakReference<InterfaceC639450Ovs> LIZ;
    public boolean LIZIZ;
    public LifecycleOwner LIZJ;
    public String LIZLLL = "";

    public static int LIZJ() {
        String str;
        long jLongValue;
        String str2;
        Long longOrNull;
        Map<String, String> mapLIZ = LivePluginProperties.LIVE_GIFT_CUP_RECOGNITION_TODAY_TIMES.LIZ();
        if (mapLIZ.containsKey("map_key_time_ms") && mapLIZ.containsKey("map_key_times") && (str = mapLIZ.get("map_key_time_ms")) != null) {
            SimpleDateFormat simpleDateFormat = C1911507Ty.LIZ;
            Long longOrNull2 = StringsKt__StringNumberConversionsKt.toLongOrNull(str);
            if (longOrNull2 != null) {
                jLongValue = longOrNull2.longValue();
            } else {
                jLongValue = 0;
            }
            if (C1911507Ty.LIZ(jLongValue) && (str2 = mapLIZ.get("map_key_times")) != null && (longOrNull = StringsKt__StringNumberConversionsKt.toLongOrNull(str2)) != null) {
                return (int) longOrNull.longValue();
            }
            return 0;
        }
        return 0;
    }

    public final boolean LIZ(String str) {
        if (str == null || str.length() == 0 || this.LIZLLL.length() == 0) {
            return false;
        }
        try {
            return JsonExtKt.toList(new JSONArray(new JSONObject(str).optString("owner_user_id", ""))).contains(this.LIZLLL);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.gi.rec4.cup", "canssti", "java/lang/Exception", ProfileManager.VERSION);
            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
            return false;
        }
    }

    public final void LIZIZ(Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        if (this.LIZIZ) {
            ALogger.w("CupRecognitionManager", "enableStickerThenSendConfig:already release");
        } else {
            List<String> list = LiveEffectContext.LJII;
            C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZ().addCurrentSticker("magicGestureActivity", sticker, "CupRecognitionManager_enableStickerThenSendConfig");
        }
    }

    public final void LJ(int i, String arg3) {
        int i2;
        Intrinsics.checkNotNullParameter(arg3, "arg3");
        if (i == 56) {
            try {
                i2 = JSONObjectProtectorUtils.getInt(new JSONObject(arg3), "play_status");
            } catch (Exception e) {
                CatcherTrace.reportThrowable(e, "c.b.a.l.ef.gi.rec4.cup", "omerec3", "java/lang/Exception", ProfileManager.VERSION);
                ALogger.e("CupRecognitionManager", "onMessageReceived error: parse arg3 err " + e.getMessage());
                i2 = -2;
            }
            if (i2 != -1) {
                if (i2 != 0) {
                    if (i2 != 1) {
                        if (i2 == 2) {
                            Intrinsics.checkNotNull(AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0mpG
                                public CallbackRunnable _d_p;

                                @Override // java.lang.Runnable
                                public final void run() {
                                    ToastUtil.centerToast(R.string.__res_0x7f119625);
                                }
                            }));
                            return;
                        }
                        ALogger.e("CupRecognitionManager", "unknown playStatus " + i2);
                        return;
                    }
                    Intrinsics.checkNotNull(AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.0mpF
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            ToastUtil.centerToast(R.string.__res_0x7f119625);
                        }
                    }));
                    return;
                }
                int iLIZJ = LIZJ() + 1;
                HashMap map = new HashMap();
                map.put("map_key_time_ms", String.valueOf(System.currentTimeMillis()));
                map.put("map_key_times", String.valueOf(iLIZJ));
                PluginProperty<Map<String, String>> pluginProperty = LivePluginProperties.LIVE_GIFT_CUP_RECOGNITION_TODAY_TIMES;
                pluginProperty.getClass();
                C289910BHu.LJ(pluginProperty, map);
                return;
            }
            Intrinsics.checkNotNull(AndroidSchedulers.mainThread().scheduleDirect(new Runnable() { // from class: X.04Ut
                public CallbackRunnable _d_p;

                @Override // java.lang.Runnable
                public final void run() throws JSONException {
                    InterfaceC639450Ovs interfaceC639450Ovs;
                    Integer numValueOf;
                    C1423900n33 c1423900n33 = this.a;
                    c1423900n33.getClass();
                    JSONObject jSONObject = new JSONObject();
                    int iIntValue = new SSettingKey<Integer>() { // from class: X.04Us
                    }.getValue().intValue() - C1423900n33.LIZJ();
                    if (iIntValue <= 0) {
                        iIntValue = 0;
                    }
                    jSONObject.put("limit_times_today", iIntValue);
                    Integer value = new SSettingKey<Integer>() { // from class: X.04Uj
                    }.getValue();
                    Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
                    jSONObject.put("limit_times_one_minute", value.intValue());
                    WeakReference<InterfaceC639450Ovs> weakReference = c1423900n33.LIZ;
                    InterfaceC639450Ovs interfaceC639450Ovs2 = null;
                    if (weakReference != null && (interfaceC639450Ovs = weakReference.get()) != null && (numValueOf = Integer.valueOf(interfaceC639450Ovs.sendEffectMsg(56, 0, 0, GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_MemoryOptLancet_toString(jSONObject)))) != null && numValueOf.intValue() == 0) {
                        return;
                    }
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("send EffectMsg failed liveStream:");
                    WeakReference<InterfaceC639450Ovs> weakReference2 = c1423900n33.LIZ;
                    if (weakReference2 != null) {
                        interfaceC639450Ovs2 = weakReference2.get();
                    }
                    sb.append(interfaceC639450Ovs2);
                    ALogger.w("CupRecognitionManager", StringBuilderCache.release(sb));
                }
            }));
        }
    }

    public final void LIZLLL(InterfaceC639450Ovs liveStream, LifecycleOwner lifecycleOwner, String str) {
        Intrinsics.checkNotNullParameter(liveStream, "liveStream");
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        this.LIZJ = lifecycleOwner;
        this.LIZ = new WeakReference<>(liveStream);
        if (str == null) {
            str = "";
        }
        this.LIZLLL = str;
        List<String> list = LiveEffectContext.LJII;
        final InterfaceC1432340nGf liveComposerPresenter = C1435400nLb.LIZ(LiveEffectContextFactoryDelegate$Type.DEFAULT).LIZIZ().getLiveComposerPresenter();
        liveComposerPresenter.G4("magicGestureActivity", new InterfaceC1436400nND() { // from class: X.0n36
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                ALogger.w("CupRecognitionManager", "onSyncStickersFailed ");
            }

            /* JADX WARN: Multi-variable type inference failed */
            /* JADX WARN: Type inference failed for: r0v7, types: [X.0n37] */
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) {
                ArrayList arrayList;
                List<Effect> allCategoryEffects;
                if (effectChannelResponse != null && (allCategoryEffects = effectChannelResponse.getAllCategoryEffects()) != null) {
                    C1423900n33 c1423900n33 = this;
                    arrayList = new ArrayList();
                    for (Object obj : allCategoryEffects) {
                        Effect effect = (Effect) obj;
                        try {
                            if (c1423900n33.LIZ(effect.getExtra())) {
                                arrayList.add(obj);
                            }
                        } catch (Exception e) {
                            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.gi.rec4.CupRecognitionManager$loadThenEnableSticker$1", "onSyncStickersSuccess", "java/lang/Exception", ProfileManager.VERSION);
                            GlobalProxyLancet.com_ss_android_ugc_aweme_lancet_ThrowableLancet_thrPrintStackTrace(e);
                            ALogger.e("CupRecognitionManager", O.C("error parse extra:", effect.getExtra(), " error:", e.getMessage()));
                        }
                    }
                } else {
                    arrayList = null;
                }
                C1423900n33 c1423900n332 = this;
                InterfaceC1432340nGf stickerComposerPresenter = liveComposerPresenter;
                Intrinsics.checkNotNull(stickerComposerPresenter);
                Intrinsics.checkNotNullParameter(stickerComposerPresenter, "stickerComposerPresenter");
                if (arrayList != null && !arrayList.isEmpty()) {
                    InterfaceC1419010mvA interfaceC1419010mvA = (InterfaceC1419010mvA) C1434660nKP.LIZJ((Effect) arrayList.get(0)).as(C1634230sWI.LJFF(c1423900n332.LIZJ));
                    final ALambdaS606S0200000_30 aLambdaS606S0200000_30 = new ALambdaS606S0200000_30(stickerComposerPresenter, c1423900n332, 6);
                    interfaceC1419010mvA.LIZIZ(new BiConsumer(aLambdaS606S0200000_30) { // from class: X.0n37
                        public final /* synthetic */ Function2 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS606S0200000_30, "function");
                            this.a = aLambdaS606S0200000_30;
                        }

                        @Override // io.reactivex.functions.BiConsumer
                        public final /* synthetic */ void accept(Object obj2, Object obj3) {
                            this.a.invoke(obj2, obj3);
                        }
                    });
                }
            }
        }, false, false);
    }
}
