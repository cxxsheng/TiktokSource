package X;

import Y.AObserverS252S0100000_22;
import android.content.Context;
import android.os.Bundle;
import android.widget.FrameLayout;
import androidx.lifecycle.MutableLiveData;
import com.bytedance.android.livesdkapi.replay.IReplayPlayerHelper;
import com.bytedance.mt.protector.impl.GsonProtectorUtils;
import com.ss.android.ugc.aweme.feed.model.live.vs.Episode;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeHighLight;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideo;
import com.ss.android.ugc.aweme.feed.model.live.vs.EpisodeVideoModelContainer;
import com.ss.android.ugc.aweme.feed.model.live.vs.ReplayPaidInfo;
import com.ss.android.ugc.aweme.live.LiveOuterService;
import com.ss.android.ugc.aweme.video.simplayer.ISimPlayer;
import com.ss.android.videoshop.api.IVideoPlayListener;
import com.ss.android.videoshop.api.VideoStateInquirer;
import com.ss.android.videoshop.entity.PlayEntity;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;

/* renamed from: X.0aVo, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes16.dex */
public final class C942010aVo extends AbstractC942050aVs {
    public IReplayPlayerHelper n;
    public FrameLayout o;
    public Episode p;
    public final C942020aVp q;
    public final AObserverS252S0100000_22 r;
    public final AObserverS252S0100000_22 s;

    @Override // X.InterfaceC943460aY9
    public final void LJ(float f) {
    }

    @Override // X.InterfaceC943460aY9
    public final ISimPlayer getPlayer() {
        return null;
    }

    @Override // X.InterfaceC943460aY9
    public final void pause() {
        IReplayPlayerHelper iReplayPlayerHelper = this.n;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.pause();
        }
    }

    @Override // X.InterfaceC943460aY9
    public final void resume() {
        FrameLayout frameLayout = this.o;
        if (frameLayout != null) {
            LIZJ(this.p, frameLayout, this.j);
        }
    }

    @Override // X.InterfaceC943460aY9
    public final void stop() {
        IReplayPlayerHelper iReplayPlayerHelper = this.n;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.pause();
        }
        InterfaceC942030aVq interfaceC942030aVq = this.a;
        if (interfaceC942030aVq != null) {
            interfaceC942030aVq.onStop();
        }
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [X.0aVp] */
    public C942010aVo() {
        super(0);
        this.q = new IVideoPlayListener.Stub() { // from class: X.0aVp
            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onRenderStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onRenderStart(videoStateInquirer, playEntity);
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoCompleted(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoCompleted(videoStateInquirer, playEntity);
                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                if (interfaceC942030aVq != null) {
                    interfaceC942030aVq.onEnded();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onVideoPause(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                super.onVideoPause(videoStateInquirer, playEntity);
                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                if (interfaceC942030aVq != null) {
                    interfaceC942030aVq.onPause();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onFirstPlayStart(VideoStateInquirer videoStateInquirer, PlayEntity playEntity) {
                String string;
                String string2;
                super.onFirstPlayStart(videoStateInquirer, playEntity);
                C942010aVo c942010aVo = this.a;
                if (c942010aVo.l != null && c942010aVo.f2739m != null) {
                    long jCurrentTimeMillis = System.currentTimeMillis();
                    Long l = this.a.l;
                    Intrinsics.checkNotNull(l);
                    long jLongValue = jCurrentTimeMillis - l.longValue();
                    long jCurrentTimeMillis2 = System.currentTimeMillis();
                    Long l2 = this.a.f2739m;
                    Intrinsics.checkNotNull(l2);
                    long jLongValue2 = jCurrentTimeMillis2 - l2.longValue();
                    LinkedHashMap linkedHashMap = new LinkedHashMap();
                    C942010aVo c942010aVo2 = this.a;
                    Map<String, Object> map = c942010aVo2.i;
                    String str = "";
                    if (map == null || (string = map.toString()) == null) {
                        string = "";
                    }
                    linkedHashMap.put("log_extra", string);
                    linkedHashMap.put("first_frame_duration", String.valueOf(jLongValue));
                    linkedHashMap.put("init_to_first_frame_duration", String.valueOf(jLongValue2));
                    Episode episode = c942010aVo2.p;
                    if (episode != null && (string2 = Long.valueOf(episode.id).toString()) != null) {
                        str = string2;
                    }
                    linkedHashMap.put("from_content_id", str);
                    linkedHashMap.put("player_type", "episode");
                    C1697090u9g.LJIILJJIL("ent-mix-player", "ent_video_player_invoke_play", linkedHashMap, null, null);
                    C942010aVo c942010aVo3 = this.a;
                    c942010aVo3.f2739m = null;
                    c942010aVo3.l = null;
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onBufferingUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i) {
                super.onBufferingUpdate(videoStateInquirer, playEntity, i);
                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                if (interfaceC942030aVq != null) {
                    interfaceC942030aVq.onLoading();
                }
            }

            @Override // com.ss.android.videoshop.api.IVideoPlayListener.Stub, com.ss.android.videoshop.api.IVideoEngineStateListener
            public final void onProgressUpdate(VideoStateInquirer videoStateInquirer, PlayEntity playEntity, int i, int i2) {
                super.onProgressUpdate(videoStateInquirer, playEntity, i, i2);
                InterfaceC942030aVq interfaceC942030aVq = this.a.a;
                if (interfaceC942030aVq != null) {
                    interfaceC942030aVq.onTimeUpdate(i);
                }
            }
        };
        this.r = new AObserverS252S0100000_22(this, 19);
        this.s = new AObserverS252S0100000_22(this, 20);
    }

    @Override // X.InterfaceC943460aY9
    public final void release() {
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        MutableLiveData<Long> replayPaidCountDown;
        IReplayPlayerHelper iReplayPlayerHelper;
        FrameLayout frameLayout = this.o;
        if (frameLayout != null && (iReplayPlayerHelper = this.n) != null) {
            Context context = frameLayout.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            iReplayPlayerHelper.LLIIIZ(context, this.q);
        }
        IReplayPlayerHelper iReplayPlayerHelper2 = this.n;
        if (iReplayPlayerHelper2 != null && (replayPaidCountDown = iReplayPlayerHelper2.getReplayPaidCountDown()) != null) {
            replayPaidCountDown.removeObserver(this.r);
        }
        IReplayPlayerHelper iReplayPlayerHelper3 = this.n;
        if (iReplayPlayerHelper3 != null && (mutableLiveDataLLIIIILZ = iReplayPlayerHelper3.LLIIIILZ()) != null) {
            mutableLiveDataLLIIIILZ.removeObserver(this.s);
        }
    }

    @Override // X.InterfaceC943460aY9
    public final void LIZ() {
        FrameLayout frameLayout;
        String str;
        List<EpisodeHighLight> list;
        long j;
        EpisodeHighLight episodeHighLight;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        if (this.p != null && (frameLayout = this.o) != null && frameLayout.getContext() != null) {
            LiveOuterService.LLLLLLIL().LJJLIL();
            C937470aOU c937470aOU = C620150ODy.LIZ;
            FrameLayout frameLayout2 = this.o;
            Intrinsics.checkNotNull(frameLayout2);
            Context context = frameLayout2.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            Episode episode = this.p;
            Intrinsics.checkNotNull(episode);
            C937490aOW c937490aOW = new C937490aOW(context, episode.id);
            c937490aOW.LIZJ = 25;
            EpisodeVideo episodeVideo = episode.video;
            if (episodeVideo != null && (episodeVideoModelContainer = episodeVideo.playInfo) != null) {
                str = episodeVideoModelContainer.json;
            } else {
                str = null;
            }
            c937490aOW.LIZLLL = str;
            Bundle bundle = new Bundle();
            bundle.putString("enter_method", "livesdk_replay_video_show");
            bundle.putString("previous_page", "");
            bundle.putInt("live.intent.extra.vs.room.type", 2);
            c937490aOW.LJI = bundle;
            Episode episode2 = this.p;
            Intrinsics.checkNotNull(episode2);
            Bundle bundle2 = new Bundle();
            if (episode2 != null && (list = episode2.highlights) != null && (!list.isEmpty())) {
                List<EpisodeHighLight> list2 = episode2.highlights;
                if (list2 != null && (episodeHighLight = list2.get(0)) != null) {
                    j = episodeHighLight.location;
                } else {
                    j = -1;
                }
                bundle2.putLong("live.intent.extra.VS_START_HIGHLIGHT_POSITION", j);
            }
            c937470aOU.LJI(c937490aOW, bundle2);
        }
    }

    @Override // X.InterfaceC943460aY9
    public final void mute(boolean z) {
        IReplayPlayerHelper iReplayPlayerHelper = this.n;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.setMute(z);
        }
    }

    @Override // X.InterfaceC943460aY9
    public final void LIZIZ(Map<String, Object> param) {
        int iIntValue;
        Integer numLIZ;
        Intrinsics.checkNotNullParameter(param, "param");
        Object obj = param.get("position");
        if (obj != null && (numLIZ = C099H.LIZ(obj)) != null) {
            iIntValue = numLIZ.intValue();
        } else {
            iIntValue = 1;
        }
        IReplayPlayerHelper iReplayPlayerHelper = this.n;
        if (iReplayPlayerHelper != null) {
            iReplayPlayerHelper.seek(iIntValue);
        }
    }

    @Override // X.AbstractC942050aVs
    public final void LJFF(Object playerData, FrameLayout container) {
        Episode episode;
        MutableLiveData<Integer> mutableLiveDataLLIIIILZ;
        MutableLiveData<Long> replayPaidCountDown;
        Intrinsics.checkNotNullParameter(playerData, "playerData");
        Intrinsics.checkNotNullParameter(container, "container");
        if ((playerData instanceof Episode) && (episode = (Episode) playerData) != null) {
            this.p = episode;
            super.LJFF(playerData, container);
            this.o = container;
            if (this.n == null) {
                IReplayPlayerHelper iReplayPlayerHelperLIZ = LiveOuterService.LLLLLLIL().LIZ(container);
                this.n = iReplayPlayerHelperLIZ;
                if (iReplayPlayerHelperLIZ != null) {
                    Context context = container.getContext();
                    Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
                    iReplayPlayerHelperLIZ.LLIIIL(context, this.q);
                }
                IReplayPlayerHelper iReplayPlayerHelper = this.n;
                if (iReplayPlayerHelper != null && (replayPaidCountDown = iReplayPlayerHelper.getReplayPaidCountDown()) != null) {
                    replayPaidCountDown.observeForever(this.r);
                }
                IReplayPlayerHelper iReplayPlayerHelper2 = this.n;
                if (iReplayPlayerHelper2 != null && (mutableLiveDataLLIIIILZ = iReplayPlayerHelper2.LLIIIILZ()) != null) {
                    mutableLiveDataLLIIIILZ.observeForever(this.s);
                }
            }
        }
    }

    @Override // X.AbstractC942050aVs, X.InterfaceC943460aY9
    public final void LIZJ(Object obj, FrameLayout viewContainer, Map<String, Object> propParam) {
        Episode episode;
        String str;
        String json;
        EpisodeVideoModelContainer episodeVideoModelContainer;
        Intrinsics.checkNotNullParameter(viewContainer, "viewContainer");
        Intrinsics.checkNotNullParameter(propParam, "propParam");
        super.LIZJ(obj, viewContainer, propParam);
        if ((obj instanceof Episode) && (episode = (Episode) obj) != null) {
            IReplayPlayerHelper iReplayPlayerHelper = this.n;
            if (iReplayPlayerHelper != null) {
                iReplayPlayerHelper.setMute(this.f);
            }
            IReplayPlayerHelper iReplayPlayerHelper2 = this.n;
            if (iReplayPlayerHelper2 != null) {
                iReplayPlayerHelper2.setLoop(this.e);
            }
            IReplayPlayerHelper iReplayPlayerHelper3 = this.n;
            if (iReplayPlayerHelper3 != null) {
                iReplayPlayerHelper3.setReleaseEnable(true);
            }
            IReplayPlayerHelper iReplayPlayerHelper4 = this.n;
            if (iReplayPlayerHelper4 != null) {
                EpisodeVideo episodeVideo = episode.video;
                String str2 = "";
                if (episodeVideo == null || (episodeVideoModelContainer = episodeVideo.playInfo) == null || (str = episodeVideoModelContainer.json) == null) {
                    str = "";
                }
                long j = episode.roomId;
                long j2 = episode.id;
                String strValueOf = String.valueOf(episode.ownerUserId);
                if (strValueOf == null) {
                    strValueOf = "";
                }
                ReplayPaidInfo replayPaidInfo = episode.replayPaidInfo;
                if (replayPaidInfo != null && (json = GsonProtectorUtils.toJson(C09E0.LIZ(), replayPaidInfo)) != null) {
                    str2 = json;
                }
                Map<String, Object> map = this.i;
                LinkedHashMap linkedHashMap = new LinkedHashMap();
                if (map != null) {
                    for (Map.Entry<String, Object> entry : map.entrySet()) {
                        String key = entry.getKey();
                        Object value = entry.getValue();
                        if (value instanceof String) {
                            linkedHashMap.put(key, value);
                        } else {
                            linkedHashMap.put(key, value.toString());
                        }
                    }
                }
                iReplayPlayerHelper4.LLII("lynx_view", str, 0L, j, j2, strValueOf, null, str2, linkedHashMap, false);
            }
            this.l = Long.valueOf(System.currentTimeMillis());
            IReplayPlayerHelper iReplayPlayerHelper5 = this.n;
            if (iReplayPlayerHelper5 != null) {
                C073G c073g = new C073G();
                Episode episode2 = (Episode) obj;
                int i = 2;
                if (episode2 != null && episode2.style == 2) {
                    i = 0;
                }
                c073g.b = i;
                iReplayPlayerHelper5.setPlayerConfiger(c073g);
            }
            InterfaceC942030aVq interfaceC942030aVq = this.a;
            if (interfaceC942030aVq != null) {
                interfaceC942030aVq.LJ();
            }
        }
    }
}
