package Y;

import X.C2186041AaF;
import X.C2194581Ao1;
import X.C2198221Att;
import X.C2198281Atz;
import X.C2198381Au9;
import X.C2259781DQf;
import X.C2317381Fgb;
import android.os.SystemClock;
import android.text.TextUtils;
import androidx.collection.RenamedArrayMap;
import androidx.collection.RenamedLruCache;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.ui_for_d.utils.EventHelper;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.ss.android.ugc.aweme.dsp.playerservice.playlist.LunaDailyMixPlaylist;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricType;
import com.ss.android.ugc.aweme.miniluna.idl.media.NetLyricsLanguage;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackLyric;
import com.ss.android.ugc.aweme.miniluna.idl.media.TrackPlayable;
import com.ss.android.ugc.aweme.miniluna.lyric.LyricsEmptyError;
import com.ss.android.ugc.aweme.music.aimusic.AIChooseMusicManager;
import com.ss.android.ugc.aweme.music.api.MusicApi;
import com.ss.android.ugc.aweme.music.new_model.MusicBuzModel;
import com.ss.android.ugc.aweme.profile.ui.UpdateAvatarDialog;
import com.ss.android.ugc.effectmanager.EffectManager;
import com.ss.android.ugc.effectmanager.common.task.ExceptionResult;
import com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener;
import com.ss.android.ugc.effectmanager.effect.model.Effect;
import io.reactivex.Completable;
import io.reactivex.ObservableEmitter;
import io.reactivex.ObservableOnSubscribe;
import io.reactivex.functions.Action;
import io.reactivex.schedulers.Schedulers;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.AFLambdaS383S0000000_25;
import kotlin.jvm.internal.ALambdaS930S0100000_46;
import kotlin.jvm.internal.Intrinsics;

/* loaded from: classes42.dex */
public class AOSubscribeS782S0100000_46 implements ObservableOnSubscribe {
    public final int $t;
    public Object l0;

    public static final void subscribe$5(AOSubscribeS782S0100000_46 aOSubscribeS782S0100000_46, ObservableEmitter observableEmitter) {
        ((UpdateAvatarDialog) aOSubscribeS782S0100000_46.l0).lambda$updateUserInfo$1(observableEmitter);
    }

    @Override // io.reactivex.ObservableOnSubscribe
    public final void subscribe(ObservableEmitter<Effect> observableEmitter) throws Throwable {
        switch (this.$t) {
            case 0:
                subscribe$0(this, observableEmitter);
                break;
            case 1:
                subscribe$1(this, observableEmitter);
                break;
            case 2:
                subscribe$2(this, observableEmitter);
                break;
            case 3:
                subscribe$3(this, observableEmitter);
                break;
            case 4:
                subscribe$4(this, observableEmitter);
                break;
            case 5:
                subscribe$5(this, observableEmitter);
                break;
            case 6:
                subscribe$6(this, observableEmitter);
                break;
        }
    }

    public AOSubscribeS782S0100000_46(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void subscribe$0(AOSubscribeS782S0100000_46 aOSubscribeS782S0100000_46, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        boolean z = C2317381Fgb.LIZ;
        EffectManager effectManagerLIZJ = C2317381Fgb.LIZJ(AppContextManager.INSTANCE.getApplicationContext());
        final Effect effect = (Effect) aOSubscribeS782S0100000_46.l0;
        effectManagerLIZJ.fetchEffect(effect, new IFetchEffectListener() { // from class: X.1Abi
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                if (effect2 != null) {
                    emitter.onNext(effect2);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                Intrinsics.checkNotNullParameter(e, "e");
                C685560Qo3.LIZ();
                String effect_id = null;
                EventHelper.LJFF(1, "duet", "network error", null);
                InterfaceC2186971Abk interfaceC2186971Abk = C2317381Fgb.LJIIIIZZ;
                if (interfaceC2186971Abk != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchEffect_");
                    Effect effect3 = effect;
                    if (effect3 != null) {
                        effect_id = effect3.getEffect_id();
                    }
                    sb.append(effect_id);
                    interfaceC2186971Abk.LIZ(e, StringBuilderCache.release(sb));
                }
                if (!emitter.isDisposed()) {
                    emitter.onError(new Exception(e.toString()));
                }
            }
        });
    }

    public static final void subscribe$4(AOSubscribeS782S0100000_46 aOSubscribeS782S0100000_46, ObservableEmitter it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C2259781DQf c2259781DQf = ((AIChooseMusicManager) aOSubscribeS782S0100000_46.l0).LIZ;
        Intrinsics.checkNotNull(c2259781DQf);
        it.onNext(c2259781DQf.LIZ);
    }

    public static final void subscribe$1(AOSubscribeS782S0100000_46 aOSubscribeS782S0100000_46, final ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        boolean z = C2317381Fgb.LIZ;
        EffectManager effectManagerLIZJ = C2317381Fgb.LIZJ(AppContextManager.INSTANCE.getApplicationContext());
        Effect effect = ((C2186041AaF) aOSubscribeS782S0100000_46.l0).LIZ;
        Intrinsics.checkNotNull(effect);
        final C2186041AaF c2186041AaF = (C2186041AaF) aOSubscribeS782S0100000_46.l0;
        effectManagerLIZJ.fetchEffect(effect, new IFetchEffectListener() { // from class: X.1Abh
            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onStart(Effect effect2) {
            }

            @Override // com.ss.android.ugc.effectmanager.common.task.IEffectPlatformBaseListener
            public final void onSuccess(Effect effect2) {
                if (effect2 != null) {
                    emitter.onNext(effect2);
                }
            }

            @Override // com.ss.android.ugc.effectmanager.effect.listener.IFetchEffectListener
            public final void onFail(Effect effect2, ExceptionResult e) {
                String effect_id;
                Intrinsics.checkNotNullParameter(e, "e");
                InterfaceC2186971Abk interfaceC2186971Abk = C2317381Fgb.LJIIIIZZ;
                if (interfaceC2186971Abk != null) {
                    StringBuilder sb = StringBuilderCache.get();
                    sb.append("fetchEffect_");
                    Effect effect3 = c2186041AaF.LIZ;
                    if (effect3 != null) {
                        effect_id = effect3.getEffect_id();
                    } else {
                        effect_id = null;
                    }
                    sb.append(effect_id);
                    interfaceC2186971Abk.LIZ(e, StringBuilderCache.release(sb));
                }
                if (!emitter.isDisposed()) {
                    EventHelper.LJFF(1, "duet", "network error", null);
                    emitter.onError(new Exception(e.toString()));
                }
            }
        });
    }

    public static final void subscribe$2(AOSubscribeS782S0100000_46 aOSubscribeS782S0100000_46, ObservableEmitter emitter) {
        Intrinsics.checkNotNullParameter(emitter, "emitter");
        CopyOnWriteArrayList<C2194581Ao1> copyOnWriteArrayList = ((LunaDailyMixPlaylist) aOSubscribeS782S0100000_46.l0).LIZIZ;
        if ((copyOnWriteArrayList instanceof List) && copyOnWriteArrayList != null) {
            emitter.onNext(copyOnWriteArrayList);
            emitter.onComplete();
        } else {
            emitter.onError(new Throwable("cast dataset to List<IDataSource> failed"));
        }
    }

    public static final void subscribe$6(AOSubscribeS782S0100000_46 aOSubscribeS782S0100000_46, ObservableEmitter observableEmitter) {
        MusicBuzModel musicBuzModel = (MusicBuzModel) aOSubscribeS782S0100000_46.l0;
        try {
            if (TextUtils.isEmpty(musicBuzModel.getMusic().getMid())) {
                observableEmitter.onNext(musicBuzModel);
            } else {
                musicBuzModel.setMusic(MusicApi.LIZIZ(0, 0, musicBuzModel.getMusic().getMid()).getMusic());
                observableEmitter.onNext(musicBuzModel);
            }
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.mu.ui.mus34", "lam2dow8", "java/lang/Exception", ProfileManager.VERSION);
            observableEmitter.onError(e);
        }
    }

    public static final void subscribe$3(AOSubscribeS782S0100000_46 aOSubscribeS782S0100000_46, ObservableEmitter it) throws Throwable {
        TrackLyric trackLyric;
        String lyric;
        NetLyricType type;
        Map<NetLyricsLanguage, TrackLyric> langTranslations;
        TrackLyric value;
        String lyric2;
        Intrinsics.checkNotNullParameter(it, "it");
        RenamedLruCache<String, C2198281Atz> renamedLruCache = C2198381Au9.LIZ;
        TrackPlayable trackPlayable = (TrackPlayable) aOSubscribeS782S0100000_46.l0;
        RenamedArrayMap renamedArrayMap = null;
        if (trackPlayable != null && (trackLyric = trackPlayable.getTrack().getTrackLyric()) != null && (lyric = trackLyric.getLyric()) != null && lyric.length() != 0 && (type = trackLyric.getType()) != null) {
            NetLyricsLanguage originalLyricLang = trackLyric.getOriginalLyricLang();
            SystemClock.elapsedRealtime();
            C2198221Att c2198221Att = new C2198221Att(type, lyric, originalLyricLang, trackPlayable, new ALambdaS930S0100000_46(trackPlayable, 532));
            TrackLyric trackLyric2 = trackPlayable.getTrack().getTrackLyric();
            if (trackLyric2 != null && (langTranslations = trackLyric2.getLangTranslations()) != null && !langTranslations.isEmpty()) {
                renamedArrayMap = new RenamedArrayMap();
                for (Map.Entry<NetLyricsLanguage, TrackLyric> entry : langTranslations.entrySet()) {
                    NetLyricsLanguage key = entry.getKey();
                    if (key != null && (value = entry.getValue()) != null && (lyric2 = value.getLyric()) != null) {
                        RenamedLruCache<String, C2198281Atz> renamedLruCache2 = C2198381Au9.LIZ;
                        NetLyricType netLyricType = NetLyricType.LRC;
                        SystemClock.elapsedRealtime();
                        renamedArrayMap.put(key, new C2198221Att(netLyricType, lyric2, key, trackPlayable, new ALambdaS930S0100000_46(trackPlayable, 532)));
                    }
                }
                Completable.fromAction(new AActionS420S0200000_46(trackPlayable, c2198221Att, renamedArrayMap, 0)).subscribeOn(Schedulers.computation()).subscribe(new Action() { // from class: X.1AuA
                    @Override // io.reactivex.functions.Action
                    public final void run() {
                    }
                }, new AConsumerS133S0100000_46((Function1) AFLambdaS383S0000000_25.get$arr$(442), 87));
            }
            C2198281Atz c2198281Atz = new C2198281Atz(c2198221Att, renamedArrayMap);
            C2198381Au9.LIZ.put(((TrackPlayable) aOSubscribeS782S0100000_46.l0).getPlayableId(), c2198281Atz);
            it.onNext(c2198281Atz);
            it.onComplete();
            return;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("track lyric is null, track: ");
        sb.append((TrackPlayable) aOSubscribeS782S0100000_46.l0);
        it.onError(new LyricsEmptyError(StringBuilderCache.release(sb), null));
    }

    public AOSubscribeS782S0100000_46(LunaDailyMixPlaylist lunaDailyMixPlaylist, LunaDailyMixPlaylist.LunaRecommendDataLoader lunaRecommendDataLoader, int i) {
        this.$t = i;
        this.l0 = lunaDailyMixPlaylist;
    }
}
