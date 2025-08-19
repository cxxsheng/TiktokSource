package com.bytedance.android.live.effect.soundeffect;

import X.C1425140n53;
import X.C1435400nLb;
import X.C1437600nP9;
import X.C1437620nPB;
import X.C1437760nPP;
import X.C1540105tk;
import X.C1627510sLS;
import X.C183P;
import X.InterfaceC1162204Zt;
import X.InterfaceC1425230n5C;
import X.InterfaceC1432320nGd;
import X.InterfaceC1434110nJW;
import X.InterfaceC1436400nND;
import X.InterfaceC1437680nPH;
import X.InterfaceC1437780nPR;
import android.os.Message;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.utils.rxutils.RxUtilKt;
import com.bytedance.android.live.effect.api.LiveEffectContext;
import com.bytedance.android.live.effect.api.LiveEffectContextFactoryDelegate$Type;
import com.bytedance.android.live.effect.soundeffect.LiveSoundEffectHelper;
import com.bytedance.android.live.effect.soundeffect.SoundRepelContext;
import com.bytedance.android.livesdkapi.depend.handler.WeakHandler;
import com.bytedance.android.livesdkapi.depend.model.Sticker;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.common.utility.Lists;
import com.bytedance.common.utility.Logger;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.mt.protector.impl.JSONObjectProtectorUtils;
import com.bytedance.qmi.handler.base.QmiHandler;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import com.ss.android.ugc.effectmanager.effect.model.EffectChannelResponse;
import com.ss.avframework.effect.IAudioStrangeVoice;
import com.ss.avframework.livestreamv2.filter.IAudioFilterManager;
import io.reactivex.Observable;
import io.reactivex.Single;
import io.reactivex.functions.BiConsumer;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt__MapsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ALambdaS606S0200000_30;
import kotlin.jvm.internal.ALambdaS914S0100000_30;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONObject;

/* loaded from: classes25.dex */
public final class LiveSoundEffectHelper implements WeakHandler.IHandler {
    public final LiveEffectContextFactoryDelegate$Type a;
    public IAudioFilterManager b;
    public boolean c;
    public final AtomicBoolean d;
    public IAudioStrangeVoice e;
    public final ArrayList<Sticker> f;
    public final ArrayList<InterfaceC1425230n5C> g;
    public int h;
    public Sticker i;
    public final SoundRepelContext j;
    public final WeakHandler k;
    public InterfaceC1437780nPR l;

    /* renamed from: m, reason: collision with root package name */
    public InterfaceC1437680nPH f5780m;

    public final void LJI() {
        InterfaceC1162204Zt<SoundRepelContext.SoundEffectState> soundEffectState;
        InterfaceC1162204Zt<SoundRepelContext.SoundEffectState> soundEffectState2;
        if (this.h < 0) {
            this.h = 0;
        }
        if (this.h == 0) {
            Sticker sticker = this.i;
            if (sticker != null) {
                LJ(false);
                LJ(true);
                IAudioStrangeVoice iAudioStrangeVoice = this.e;
                if (iAudioStrangeVoice != null) {
                    iAudioStrangeVoice.setAudioStrangeResource(null);
                }
                IAudioStrangeVoice iAudioStrangeVoice2 = this.e;
                if (iAudioStrangeVoice2 != null) {
                    iAudioStrangeVoice2.setAudioStrangeResource(sticker.getUnzipPath());
                }
                SoundRepelContext soundRepelContext = this.j;
                if (soundRepelContext != null && (soundEffectState2 = soundRepelContext.getSoundEffectState()) != null) {
                    soundEffectState2.setValue(SoundRepelContext.SoundEffectState.USING);
                }
                WeakHandler mHandler = this.k;
                Intrinsics.checkNotNullParameter(mHandler, "mHandler");
                C1425140n53.LIZIZ.put(sticker.getEffectId(), Long.valueOf(System.currentTimeMillis()));
                Message message = new Message();
                message.obj = sticker;
                message.what = 0;
                mHandler.sendMessageDelayed(message, C1540105tk.LIZ.getValue().longValue() * 1000);
                StringBuilder sb = StringBuilderCache.get();
                sb.append("add Sound Sticker, id = ");
                sb.append(sticker.getId());
                sb.append(",path = ");
                sb.append(sticker.getUnzipPath());
                ALogger.d("LiveSoundEffectHelper", StringBuilderCache.release(sb));
                return;
            }
            SoundRepelContext soundRepelContext2 = this.j;
            if (soundRepelContext2 != null && (soundEffectState = soundRepelContext2.getSoundEffectState()) != null) {
                soundEffectState.setValue(SoundRepelContext.SoundEffectState.ENABLE);
                return;
            }
            return;
        }
        LIZJ(SoundRepelContext.SoundEffectState.DISABLE_CAUSE_SOUNDSTICKER);
    }

    public static boolean LIZ(Sticker sticker) {
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        try {
            return JSONObjectProtectorUtils.getBoolean(new JSONObject(sticker.getExtra()), "Original");
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.b.a.l.ef.sou3.liv252", "isori1sou", "java/lang/Exception", ProfileManager.VERSION);
            return false;
        }
    }

    public final void LIZJ(SoundRepelContext.SoundEffectState soundEffectState) {
        InterfaceC1162204Zt<SoundRepelContext.SoundEffectState> soundEffectState2;
        LJ(false);
        IAudioStrangeVoice iAudioStrangeVoice = this.e;
        if (iAudioStrangeVoice != null) {
            iAudioStrangeVoice.setAudioStrangeResource(null);
        }
        SoundRepelContext soundRepelContext = this.j;
        if (soundRepelContext != null && (soundEffectState2 = soundRepelContext.getSoundEffectState()) != null) {
            soundEffectState2.setValue(soundEffectState);
        }
        ALogger.d("LiveSoundEffectHelper", "remove All Sound Sticker ,audio Resources now null");
    }

    @Override // com.bytedance.android.livesdkapi.depend.handler.WeakHandler.IHandler
    public final void handleMsg(Message message) {
        if (message != null && message.what == 0) {
            Object obj = message.obj;
            Intrinsics.checkNotNull(obj, "null cannot be cast to non-null type com.bytedance.android.livesdkapi.depend.model.Sticker");
            Sticker sticker = (Sticker) obj;
            LiveEffectContextFactoryDelegate$Type type = this.a;
            Intrinsics.checkNotNullParameter(sticker, "sticker");
            Intrinsics.checkNotNullParameter(type, "type");
            C1425140n53.LIZIZ(sticker, "livesdk_live_take_voice_effective_use", type, new HashMap());
        }
    }

    public LiveSoundEffectHelper(LiveEffectContextFactoryDelegate$Type type) {
        InterfaceC1162204Zt<Boolean> effectGameState;
        Observable<Boolean> observableOnValueChanged;
        Intrinsics.checkNotNullParameter(type, "type");
        this.a = type;
        this.d = new AtomicBoolean(true);
        this.f = new ArrayList<>();
        this.g = new ArrayList<>();
        WeakHandler weakHandler = new WeakHandler(this);
        QmiHandler.setName2(weakHandler, "LiveSoundEffectHelper_<init>_mHandler");
        this.k = weakHandler;
        C1627510sLS c1627510sLSLJFF = C183P.LJFF("SoundRepelContext");
        SoundRepelContext soundRepelContext = (SoundRepelContext) (c1627510sLSLJFF instanceof SoundRepelContext ? c1627510sLSLJFF : null);
        this.j = soundRepelContext;
        if (soundRepelContext != null && (effectGameState = soundRepelContext.getEffectGameState()) != null && (observableOnValueChanged = effectGameState.onValueChanged()) != null) {
            RxUtilKt.LJII(observableOnValueChanged, new ALambdaS914S0100000_30(this, 803));
        }
    }

    public final void LJ(boolean z) {
        IAudioFilterManager iAudioFilterManager = this.b;
        IAudioStrangeVoice iAudioStrangeVoice = this.e;
        if (iAudioFilterManager != null && iAudioStrangeVoice != null) {
            if (z) {
                iAudioFilterManager.setEnable(z);
                iAudioStrangeVoice.setEnable(z);
            } else {
                iAudioStrangeVoice.setEnable(z);
                iAudioFilterManager.setEnable(z);
            }
            StringBuilder sb = StringBuilderCache.get();
            sb.append("set audioFilter(");
            sb.append(z);
            sb.append("), nowState:audioFilterManager:");
            sb.append(iAudioFilterManager.isEnable());
            sb.append(" , audioStrangeVoice = ");
            sb.append(iAudioStrangeVoice.isEnable());
            ALogger.d("LiveSoundEffectHelper", StringBuilderCache.release(sb));
        }
    }

    public final void LIZLLL(Sticker sticker, boolean z) {
        long jLongValue;
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        InterfaceC1437680nPH interfaceC1437680nPH = this.f5780m;
        if (interfaceC1437680nPH != null) {
            interfaceC1437680nPH.LIZ(z, LIZ(sticker));
        }
        if (z) {
            InterfaceC1432320nGd.LJJIL.LIZJ(this.a, Long.valueOf(sticker.getId()));
            if (LIZ(sticker)) {
                LIZJ(SoundRepelContext.SoundEffectState.ENABLE);
                this.i = null;
                return;
            } else {
                this.i = sticker;
                if (!sticker.isDownloaded()) {
                    sticker.setDownloaded(true);
                }
                LJI();
                return;
            }
        }
        if (!LIZ(sticker)) {
            WeakHandler mHandler = this.k;
            LiveEffectContextFactoryDelegate$Type type = this.a;
            Intrinsics.checkNotNullParameter(mHandler, "mHandler");
            Intrinsics.checkNotNullParameter(type, "type");
            QmiHandler.removeMessages2(mHandler, 0);
            long jCurrentTimeMillis = System.currentTimeMillis();
            Map<String, Long> map = C1425140n53.LIZIZ;
            Long l = (Long) ((LinkedHashMap) map).get(sticker.getEffectId());
            if (l != null) {
                jLongValue = l.longValue();
            } else {
                jLongValue = 0;
            }
            C1425140n53.LIZIZ(sticker, "live_voice_use_time", type, MapsKt__MapsKt.hashMapOf(TuplesKt.to("use_time", String.valueOf((jCurrentTimeMillis - jLongValue) / 1000))));
            map.put(sticker.getEffectId(), 0L);
        }
        LIZJ(SoundRepelContext.SoundEffectState.ENABLE);
    }

    public static void LIZIZ(final LiveSoundEffectHelper liveSoundEffectHelper, final C1437600nP9 c1437600nP9, int i) {
        String panel = null;
        if ((i & 1) != 0) {
            c1437600nP9 = null;
        }
        if ((i & 2) != 0) {
            panel = "livesoundeffect";
        }
        Intrinsics.checkNotNullParameter(panel, "panel");
        List<String> list = LiveEffectContext.LJII;
        C1435400nLb.LIZ(liveSoundEffectHelper.a).LIZIZ().getLiveComposerPresenter().F4(panel, new InterfaceC1436400nND() { // from class: X.0nPD
            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersFailed() {
                liveSoundEffectHelper.c = false;
                InterfaceC1437650nPE interfaceC1437650nPE = c1437600nP9;
                if (interfaceC1437650nPE != null) {
                    interfaceC1437650nPE.onError();
                }
            }

            @Override // X.InterfaceC1436400nND
            public final void onSyncStickersSuccess(EffectChannelResponse effectChannelResponse) throws Throwable {
                if (effectChannelResponse != null && !Lists.isEmpty(effectChannelResponse.getAllCategoryEffects())) {
                    LiveSoundEffectHelper liveSoundEffectHelper2 = liveSoundEffectHelper;
                    List<Effect> list2 = effectChannelResponse.getAllCategoryEffects();
                    InterfaceC1437650nPE interfaceC1437650nPE = c1437600nP9;
                    liveSoundEffectHelper2.getClass();
                    Intrinsics.checkNotNullParameter(list2, "list");
                    liveSoundEffectHelper2.c = true;
                    liveSoundEffectHelper2.f.clear();
                    Single<List<Sticker>> singleLJ = C1434660nKP.LJ(list2);
                    final ALambdaS606S0200000_30 aLambdaS606S0200000_30 = new ALambdaS606S0200000_30(interfaceC1437650nPE, liveSoundEffectHelper2, 7);
                    singleLJ.subscribe(new BiConsumer(aLambdaS606S0200000_30) { // from class: X.0nPF
                        public final /* synthetic */ Function2 a;

                        {
                            Intrinsics.checkNotNullParameter(aLambdaS606S0200000_30, "function");
                            this.a = aLambdaS606S0200000_30;
                        }

                        @Override // io.reactivex.functions.BiConsumer
                        public final /* synthetic */ void accept(Object obj, Object obj2) {
                            this.a.invoke(obj, obj2);
                        }
                    });
                    return;
                }
                InterfaceC1437650nPE interfaceC1437650nPE2 = c1437600nP9;
                if (interfaceC1437650nPE2 != null) {
                    interfaceC1437650nPE2.onError();
                }
            }
        });
    }

    public static void LJFF(final LiveSoundEffectHelper liveSoundEffectHelper, Sticker sticker, final C1437620nPB c1437620nPB, final C1437760nPP c1437760nPP, int i) {
        if ((i & 2) != 0) {
            c1437620nPB = null;
        }
        if ((i & 4) != 0) {
            c1437760nPP = null;
        }
        Intrinsics.checkNotNullParameter(sticker, "sticker");
        List<String> list = LiveEffectContext.LJII;
        if (C1435400nLb.LIZ(liveSoundEffectHelper.a).LIZIZ().getLiveComposerPresenter().H4(sticker)) {
            sticker.setDownloaded(true);
            if (c1437620nPB != null) {
                c1437620nPB.LIZIZ(sticker);
            }
            Iterator<InterfaceC1425230n5C> it = liveSoundEffectHelper.g.iterator();
            while (it.hasNext()) {
                it.next().LIZIZ(sticker);
            }
            return;
        }
        C1435400nLb.LIZ(liveSoundEffectHelper.a).LIZIZ().getLiveComposerPresenter().E4(new InterfaceC1434110nJW() { // from class: X.0n5B
            @Override // X.InterfaceC1435540nLp
            public final void LLJJI(Sticker sticker2) {
                if (sticker2 != null) {
                    C1425140n53.LIZ.put(sticker2.getEffectId(), Long.valueOf(System.currentTimeMillis()));
                }
            }

            @Override // X.InterfaceC1434110nJW
            public final void onProgress(int i2, long j) {
                ArrayList<InterfaceC1425230n5C> arrayList = liveSoundEffectHelper.g;
                C1437760nPP c1437760nPP2 = c1437760nPP;
                Iterator<InterfaceC1425230n5C> it2 = arrayList.iterator();
                while (it2.hasNext()) {
                    it2.next().LJLJJLL(i2, c1437760nPP2);
                }
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJZI(Sticker sticker2, String str) {
                if (Intrinsics.areEqual("livesoundeffect", str)) {
                    if (sticker2 == null) {
                        InterfaceC1425230n5C interfaceC1425230n5C = c1437620nPB;
                        if (interfaceC1425230n5C != null) {
                            interfaceC1425230n5C.LIZLLL();
                        }
                        Iterator<InterfaceC1425230n5C> it2 = liveSoundEffectHelper.g.iterator();
                        while (it2.hasNext()) {
                            it2.next().LIZLLL();
                        }
                        return;
                    }
                    C1425140n53.LIZ(sticker2, liveSoundEffectHelper.a);
                    sticker2.setDownloaded(true);
                    InterfaceC1425230n5C interfaceC1425230n5C2 = c1437620nPB;
                    if (interfaceC1425230n5C2 != null) {
                        interfaceC1425230n5C2.LIZIZ(sticker2);
                    }
                    Iterator<InterfaceC1425230n5C> it3 = liveSoundEffectHelper.g.iterator();
                    while (it3.hasNext()) {
                        it3.next().LIZIZ(sticker2);
                    }
                }
            }

            @Override // X.InterfaceC1435540nLp
            public final void LJJLIIIJILLIZJL(String str, Sticker sticker2, ExceptionResult exceptionResult) {
                Long lValueOf;
                if (Intrinsics.areEqual("livesoundeffect", str)) {
                    String simpleName = C1425220n5B.class.getSimpleName();
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("sound effect download fail response: sticker: ");
                    String unzipPath = null;
                    if (sticker2 != null) {
                        lValueOf = Long.valueOf(sticker2.getId());
                    } else {
                        lValueOf = null;
                    }
                    sb.append(lValueOf);
                    sb.append(" path: ");
                    if (sticker2 != null) {
                        unzipPath = sticker2.getUnzipPath();
                    }
                    sb.append(unzipPath);
                    Logger.d(simpleName, StringBuilderCache.release(sb));
                    InterfaceC1425230n5C interfaceC1425230n5C = c1437620nPB;
                    if (interfaceC1425230n5C != null) {
                        interfaceC1425230n5C.LIZLLL();
                    }
                    Iterator<InterfaceC1425230n5C> it2 = liveSoundEffectHelper.g.iterator();
                    while (it2.hasNext()) {
                        it2.next().LIZLLL();
                    }
                }
            }
        }, sticker, "livesoundeffect");
    }
}
