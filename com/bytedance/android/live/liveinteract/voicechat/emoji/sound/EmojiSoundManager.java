package com.bytedance.android.live.liveinteract.voicechat.emoji.sound;

import X.C0C07;
import X.C0C7H;
import X.C0C9T;
import X.C0CB7;
import X.C0Q1A;
import X.C0Q4X;
import X.C0Q6W;
import X.C1795450wiK;
import X.C442650HHg;
import X.C668530Q4a;
import X.C668550Q4c;
import X.InterfaceC639450Ovs;
import Y.AConsumerS102S0100000_15;
import android.content.Context;
import android.media.AudioManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.liveinteract.videotalk.emoji.model.ITalkRoomDynamicEmojiFlex;
import com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager;
import com.bytedance.android.live.soloktv.IPlatformSoloKtvService;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.message.model.ILinkMicDynamicEmojiMessage;
import com.bytedance.android.livesdk.rxbus.RxBus;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.bytex.async.stack.broken_chain.CallbackRunnable;
import com.ss.avframework.livestreamv2.core.LiveCore;
import com.ss.avframework.player.IAVPlayer;
import com.ss.ttvideoengine.TTVideoEngine;
import com.ss.ttvideoengine.utils.Error;
import io.reactivex.Scheduler;
import io.reactivex.android.schedulers.AndroidSchedulers;
import io.reactivex.disposables.CompositeDisposable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt__StringsJVMKt;

/* loaded from: classes8.dex */
public final class EmojiSoundManager {
    public final Context LIZ;
    public final boolean LIZIZ;
    public final InterfaceC639450Ovs LIZJ;
    public TTVideoEngine LIZLLL;
    public IAVPlayer LJ;
    public boolean LJFF;
    public C0Q4X LJI;
    public final CompositeDisposable LJII;
    public final ArrayList<C0C9T> LJIIIIZZ;

    public final void LJFF() {
        this.LJI = null;
        TTVideoEngine tTVideoEngine = this.LIZLLL;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            return;
        }
        IAVPlayer iAVPlayer = this.LJ;
        if (iAVPlayer == null) {
            return;
        }
        iAVPlayer.stop();
    }

    public final void LIZJ() {
        this.LJFF = false;
        this.LJI = null;
        TTVideoEngine tTVideoEngine = this.LIZLLL;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            tTVideoEngine.release();
            this.LIZLLL = null;
        }
        IAVPlayer iAVPlayer = this.LJ;
        if (iAVPlayer != null) {
            iAVPlayer.stop();
            iAVPlayer.release();
            this.LJ = null;
        }
        CompositeDisposable compositeDisposable = this.LJII;
        if (compositeDisposable != null) {
            compositeDisposable.dispose();
        }
    }

    public final void LIZ() {
        InterfaceC639450Ovs interfaceC639450Ovs;
        IAVPlayer iAVPlayerCreatePlayer;
        if (!this.LIZIZ) {
            if (this.LIZLLL == null) {
                TTVideoEngine tTVideoEngine = new TTVideoEngine(C442650HHg.LIZ(), 0);
                this.LIZLLL = tTVideoEngine;
                tTVideoEngine.setListener(new C1795450wiK() { // from class: X.0Q4W
                    @Override // X.C1795450wiK, com.ss.ttvideoengine.VideoEngineListener
                    public final void onError(final Error error) {
                        Intrinsics.checkNotNullParameter(error, "error");
                        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                        final EmojiSoundManager emojiSoundManager = this.a;
                        schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Q4V
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                String str = null;
                                emojiSoundManager.LJI = null;
                                StringBuilder sb = StringBuilderCache.get();
                                sb.append("audienceAudioPlayer error ");
                                sb.append(error);
                                ALogger.e("emoji_sound", StringBuilderCache.release(sb));
                                C0Q4X c0q4x = emojiSoundManager.LJI;
                                if (c0q4x != null) {
                                    str = c0q4x.LIZIZ;
                                }
                                Error error2 = error;
                                int i = error2.code;
                                String string = error2.toString();
                                Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
                                C0Q4S.LIZ(i, str, string);
                            }
                        });
                    }

                    @Override // X.C1795450wiK, com.ss.ttvideoengine.VideoEngineListener
                    public final void onCompletion(TTVideoEngine engine) {
                        String str;
                        Intrinsics.checkNotNullParameter(engine, "engine");
                        Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                        final EmojiSoundManager emojiSoundManager = this.a;
                        schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Q4b
                            public CallbackRunnable _d_p;

                            @Override // java.lang.Runnable
                            public final void run() {
                                emojiSoundManager.LJI = null;
                            }
                        });
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("audience sound ");
                        C0Q4X c0q4x = this.a.LJI;
                        if (c0q4x != null) {
                            str = c0q4x.LIZIZ;
                        } else {
                            str = null;
                        }
                        sb.append(str);
                        sb.append(" complete");
                        ALogger.i("emoji_sound", StringBuilderCache.release(sb));
                    }
                });
                ALogger.i("emoji_sound", "init audience TTVideoEngine");
                this.LJ = null;
                return;
            }
            return;
        }
        if (this.LJ != null || (interfaceC639450Ovs = this.LIZJ) == null) {
            return;
        }
        LiveCore liveCore = interfaceC639450Ovs.getLiveCore();
        if (liveCore != null) {
            iAVPlayerCreatePlayer = liveCore.createPlayer();
        } else {
            iAVPlayerCreatePlayer = null;
        }
        this.LJ = iAVPlayerCreatePlayer;
        if (iAVPlayerCreatePlayer != null) {
            iAVPlayerCreatePlayer.setEventListener(new C668550Q4c() { // from class: X.0Q4U
                @Override // X.C668550Q4c, com.ss.avframework.player.IAVPlayer.EventListener
                public final void onCompletion(IAVPlayer iAVPlayer) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final EmojiSoundManager emojiSoundManager = this.LIZ;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Q4Z
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("anchor sound onCompletion ");
                            C0Q4X c0q4x = emojiSoundManager.LJI;
                            if (c0q4x != null) {
                                str = c0q4x.LIZIZ;
                            } else {
                                str = null;
                            }
                            sb.append(str);
                            ALogger.i("emoji_sound", StringBuilderCache.release(sb));
                            emojiSoundManager.LJI = null;
                        }
                    });
                }

                @Override // X.C668550Q4c, com.ss.avframework.player.IAVPlayer.EventListener
                public final void onPrepared(IAVPlayer iAVPlayer, int i) {
                    String str;
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("anchor avPlayer onPrepared ");
                    C0Q4X c0q4x = this.LIZ.LJI;
                    if (c0q4x != null) {
                        str = c0q4x.LIZIZ;
                    } else {
                        str = null;
                    }
                    sb.append(str);
                    ALogger.e("emoji_sound", StringBuilderCache.release(sb));
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final EmojiSoundManager emojiSoundManager = this.LIZ;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Pl7
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            IAVPlayer iAVPlayer2 = emojiSoundManager.LJ;
                            if (iAVPlayer2 != null) {
                                iAVPlayer2.start();
                            }
                        }
                    });
                }
            });
        }
        IAVPlayer iAVPlayer = this.LJ;
        if (iAVPlayer != null) {
            iAVPlayer.setErrorListener(new IAVPlayer.ErrorListener() { // from class: X.0Q4Y
                @Override // com.ss.avframework.player.IAVPlayer.ErrorListener
                public final void onError(IAVPlayer iAVPlayer2, final int i, final Exception exc) {
                    Scheduler schedulerMainThread = AndroidSchedulers.mainThread();
                    final EmojiSoundManager emojiSoundManager = this.LIZ;
                    schedulerMainThread.scheduleDirect(new Runnable() { // from class: X.0Q4T
                        public CallbackRunnable _d_p;

                        @Override // java.lang.Runnable
                        public final void run() {
                            String str;
                            StringBuilder sb = StringBuilderCache.get();
                            sb.append("anchor avPlayer error ");
                            sb.append(i);
                            sb.append(' ');
                            sb.append(exc);
                            ALogger.e("emoji_sound", StringBuilderCache.release(sb));
                            C0Q4X c0q4x = emojiSoundManager.LJI;
                            if (c0q4x != null) {
                                str = c0q4x.LIZIZ;
                            } else {
                                str = null;
                            }
                            C0Q4S.LIZ(i, str, exc.toString());
                            IAVPlayer iAVPlayer3 = emojiSoundManager.LJ;
                            if (iAVPlayer3 != null) {
                                iAVPlayer3.stop();
                            }
                            emojiSoundManager.LJI = null;
                        }
                    });
                }
            });
        }
        LiveCore liveCore2 = this.LIZJ.getLiveCore();
        if (liveCore2 != null) {
            liveCore2.startAudioPlayer();
        }
        this.LIZLLL = null;
        ALogger.i("emoji_sound", "init anchor AVPlayer");
    }

    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager$1, reason: invalid class name */
    public /* synthetic */ class AnonymousClass1 extends FunctionReferenceImpl implements Function1<C0Q1A, Unit> {
        public AnonymousClass1(Object obj) {
            super(1, obj, EmojiSoundManager.class, "onTalkRoomEmojiEvent", "onTalkRoomEmojiEvent(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/TalkRoomEmojiEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C0Q1A c0q1a) {
            invoke2(c0q1a);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C0Q1A p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((EmojiSoundManager) this.receiver).onTalkRoomEmojiEvent(p0);
        }
    }

    /* renamed from: com.bytedance.android.live.liveinteract.voicechat.emoji.sound.EmojiSoundManager$2, reason: invalid class name */
    public /* synthetic */ class AnonymousClass2 extends FunctionReferenceImpl implements Function1<C668530Q4a, Unit> {
        public AnonymousClass2(Object obj) {
            super(1, obj, EmojiSoundManager.class, "onTalkRoomSoundEvent", "onTalkRoomSoundEvent(Lcom/bytedance/android/live/liveinteract/videotalk/emoji/widget/TalkRoomSoundEvent;)V", 0);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C668530Q4a c668530Q4a) {
            invoke2(c668530Q4a);
            return Unit.INSTANCE;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(C668530Q4a p0) {
            Intrinsics.checkNotNullParameter(p0, "p0");
            ((EmojiSoundManager) this.receiver).onTalkRoomSoundEvent(p0);
        }
    }

    public final void LIZIZ(Context context) {
        boolean z;
        Object systemService = context.getSystemService("audio");
        Intrinsics.checkNotNull(systemService, "null cannot be cast to non-null type android.media.AudioManager");
        AudioManager audioManager = (AudioManager) systemService;
        boolean z2 = this.LJFF;
        if (!audioManager.isWiredHeadsetOn() && !audioManager.isBluetoothA2dpOn()) {
            z = false;
        } else {
            z = true;
        }
        if (z2 != z) {
            audioManager.setSpeakerphoneOn(this.LJFF);
            this.LJFF = !this.LJFF;
        }
    }

    public final void onTalkRoomSoundEvent(C668530Q4a c668530Q4a) {
        String str;
        String str2 = c668530Q4a.LIZ;
        C0Q4X c0q4x = this.LJI;
        if (c0q4x != null) {
            str = c0q4x.LIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            if (c668530Q4a.LIZJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept stop emoji sound ");
                sb.append(c668530Q4a);
                ALogger.i("emoji_sound", StringBuilderCache.release(sb));
                return;
            }
            LJFF();
        }
    }

    public final void onTalkRoomEmojiEvent(C0Q1A c0q1a) {
        String str;
        String str2 = c0q1a.LIZIZ.emojiSoundUrl;
        C0Q4X c0q4x = this.LJI;
        if (c0q4x != null) {
            str = c0q4x.LIZIZ;
        } else {
            str = null;
        }
        if (Intrinsics.areEqual(str2, str)) {
            if (c0q1a.LIZJ) {
                StringBuilder sb = StringBuilderCache.get();
                sb.append("intercept stop emoji sound ");
                sb.append(c0q1a.LIZIZ.emojiName);
                ALogger.i("emoji_sound", StringBuilderCache.release(sb));
                return;
            }
            int i = c0q1a.LIZ;
            if (i == 2 || i == 3) {
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("same emoji state=");
                sb2.append(c0q1a.LIZ);
                sb2.append(" of ");
                sb2.append(c0q1a.LIZIZ.emojiName);
                sb2.append(" stopAudio");
                ALogger.i("emoji_sound", StringBuilderCache.release(sb2));
                LJFF();
            }
        }
    }

    /* JADX WARN: Type inference failed for: r1v2, types: [boolean] */
    public final void LJ(ILinkMicDynamicEmojiMessage emojiMessage) {
        int i;
        String emojiSoundUrl;
        Intrinsics.checkNotNullParameter(emojiMessage, "emojiMessage");
        ReadOnlyProperty readOnlyProperty = C0Q6W.M0;
        KProperty<?>[] kPropertyArr = C0Q6W.LIZ;
        if (((Boolean) readOnlyProperty.getValue(null, kPropertyArr[322])).booleanValue() && C0C07.LLILIL.LIZ().booleanValue()) {
            if (((Boolean) C0Q6W.I0.getValue(null, kPropertyArr[318])).booleanValue()) {
                Iterator<C0C9T> it = this.LJIIIIZZ.iterator();
                while (it.hasNext()) {
                    C0C9T next = it.next();
                    if (next.LIZ().getFirst().booleanValue()) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("filter, cause=");
                        sb.append(next.LIZ().getSecond());
                        ALogger.e("emoji_sound", StringBuilderCache.release(sb));
                        return;
                    }
                }
            }
            ?? IsInteractEmoji = emojiMessage.isInteractEmoji();
            C0Q4X c0q4x = this.LJI;
            if (c0q4x != null) {
                i = c0q4x.LIZJ;
                if (IsInteractEmoji >= i) {
                    ALogger.e("emoji_sound", "stop current sound and play interact emoji sound");
                    ITalkRoomDynamicEmojiFlex dynamicEmojiFlex = emojiMessage.getDynamicEmojiFlex();
                    ITalkRoomDynamicEmojiFlex dynamicEmojiFlex2 = emojiMessage.getDynamicEmojiFlex();
                    if (!C0C7H.LJIIJ().LJIIJJI() && dynamicEmojiFlex != null && dynamicEmojiFlex2 != null) {
                        String currentUrl = dynamicEmojiFlex.getEmojiSoundUrl();
                        String currentEmoji = dynamicEmojiFlex.getEmojiName();
                        String newUrl = dynamicEmojiFlex2.getEmojiSoundUrl();
                        String newEmoji = dynamicEmojiFlex2.getEmojiName();
                        Intrinsics.checkNotNullParameter(currentUrl, "currentUrl");
                        Intrinsics.checkNotNullParameter(currentEmoji, "currentEmoji");
                        Intrinsics.checkNotNullParameter(newUrl, "newUrl");
                        Intrinsics.checkNotNullParameter(newEmoji, "newEmoji");
                        LinkedHashMap linkedHashMap = new LinkedHashMap();
                        linkedHashMap.put("current_url", currentUrl);
                        linkedHashMap.put("current_emoji", currentEmoji);
                        linkedHashMap.put("new_url", newUrl);
                        linkedHashMap.put("new_emoji", newEmoji);
                        C0CB7.LJLJL("emoji_sound_cover_current", linkedHashMap);
                    }
                } else {
                    ALogger.e("emoji_sound", "current sound is playing, won't play");
                    return;
                }
            } else {
                i = -1;
            }
            ITalkRoomDynamicEmojiFlex dynamicEmojiFlex3 = emojiMessage.getDynamicEmojiFlex();
            if (dynamicEmojiFlex3 != null && (emojiSoundUrl = dynamicEmojiFlex3.getEmojiSoundUrl()) != null) {
                this.LJI = new C0Q4X("defalut", emojiSoundUrl, i);
                StringBuilder sb2 = StringBuilderCache.get();
                sb2.append("play emoji sound ");
                sb2.append(emojiSoundUrl);
                ALogger.i("emoji_sound", StringBuilderCache.release(sb2));
                LIZ();
                LIZIZ(this.LIZ);
                TTVideoEngine tTVideoEngine = this.LIZLLL;
                if (tTVideoEngine != null) {
                    tTVideoEngine.stop();
                    tTVideoEngine.setDirectURL(emojiSoundUrl);
                    TTVideoEngine tTVideoEngine2 = this.LIZLLL;
                    if (tTVideoEngine2 != null) {
                        tTVideoEngine2.play();
                        return;
                    }
                    return;
                }
                IAVPlayer iAVPlayer = this.LJ;
                if (iAVPlayer != null) {
                    iAVPlayer.stop();
                    iAVPlayer.setDataSource(null, emojiSoundUrl);
                    iAVPlayer.prepareAsync();
                }
            }
        }
    }

    public EmojiSoundManager(Context context, boolean z, InterfaceC639450Ovs interfaceC639450Ovs) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.LIZ = context;
        this.LIZIZ = z;
        this.LIZJ = interfaceC639450Ovs;
        CompositeDisposable compositeDisposable = new CompositeDisposable();
        this.LJII = compositeDisposable;
        ArrayList<C0C9T> arrayList = new ArrayList<>();
        this.LJIIIIZZ = arrayList;
        C0C9T c0c9t = new C0C9T() { // from class: X.0C9S
            @Override // X.C0C9T
            public final Pair<Boolean, String> LIZ() {
                boolean zIsInSoloKtvPage;
                IPlatformSoloKtvService iPlatformSoloKtvService = (IPlatformSoloKtvService) ServiceManager.getService(IPlatformSoloKtvService.class);
                if (iPlatformSoloKtvService != null) {
                    zIsInSoloKtvPage = iPlatformSoloKtvService.isInSoloKtvPage();
                } else {
                    zIsInSoloKtvPage = false;
                }
                return new Pair<>(Boolean.valueOf(zIsInSoloKtvPage), "filter by SoloKtv");
            }
        };
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(C0Q1A.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new AnonymousClass1(this), 128)));
        compositeDisposable.add(RxBus.LIZJ().LIZIZ(C668530Q4a.class).observeOn(AndroidSchedulers.mainThread()).subscribe(new AConsumerS102S0100000_15((Function1) new AnonymousClass2(this), 128)));
        arrayList.add(c0c9t);
    }

    public final void LIZLLL(int i, String id, String url) {
        int i2;
        Intrinsics.checkNotNullParameter(id, "id");
        Intrinsics.checkNotNullParameter(url, "url");
        if (((Boolean) C0Q6W.I0.getValue(null, C0Q6W.LIZ[318])).booleanValue()) {
            Iterator<C0C9T> it = this.LJIIIIZZ.iterator();
            while (it.hasNext()) {
                C0C9T next = it.next();
                if (next.LIZ().getFirst().booleanValue()) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("filter, cause=");
                    sb.append(next.LIZ().getSecond());
                    ALogger.e("emoji_sound", StringBuilderCache.release(sb));
                    return;
                }
            }
        }
        C0Q4X c0q4x = this.LJI;
        if (c0q4x != null) {
            i2 = c0q4x.LIZJ;
        } else {
            i2 = -1;
        }
        if (c0q4x != null) {
            if (i > i2) {
                ALogger.e("emoji_sound", "stop current sound and play interact emoji sound");
            } else {
                ALogger.e("emoji_sound", "current sound is playing, won't play");
                return;
            }
        }
        this.LJI = new C0Q4X(id, url, i);
        LIZ();
        LIZIZ(this.LIZ);
        TTVideoEngine tTVideoEngine = this.LIZLLL;
        if (tTVideoEngine != null) {
            tTVideoEngine.stop();
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String lowerCase = url.toLowerCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (StringsKt__StringsJVMKt.startsWith$default(lowerCase, "file://", false, 2, null)) {
                tTVideoEngine.setLocalURL(url);
            } else {
                tTVideoEngine.setDirectURL(url);
            }
            TTVideoEngine tTVideoEngine2 = this.LIZLLL;
            if (tTVideoEngine2 != null) {
                tTVideoEngine2.play();
                return;
            }
            return;
        }
        IAVPlayer iAVPlayer = this.LJ;
        if (iAVPlayer == null) {
            return;
        }
        iAVPlayer.stop();
        iAVPlayer.setDataSource(null, url);
        iAVPlayer.prepareAsync();
    }
}
