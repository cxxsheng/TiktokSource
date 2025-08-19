package X;

import android.app.Activity;
import android.content.Context;
import androidx.lifecycle.Lifecycle;
import androidx.lifecycle.LifecycleOwner;
import com.bytedance.common.profilesdk.ProfileManager;
import com.bytedance.ies.ugc.appcontext.AppContextManager;
import com.bytedance.ies.web.jsbridge.IESJsBridge;
import com.bytedance.memoryx.StringBuilderCache;
import com.bytedance.qss.common.catcher.CatcherTrace;
import com.google.gson.reflect.TypeToken;
import com.ss.android.sdk.webview.DMTJsBridge;
import com.ss.android.ugc.aweme.apibean.miniluna.idl.IPlayable;
import com.ss.android.ugc.aweme.base.utils.ViewUtils;
import com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod;
import com.ss.android.ugc.aweme.optimize.dsp.base.impl.ServiceCenter;
import com.ss.android.ugc.aweme.player.IMusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.MusicPlayerServiceProvider;
import com.ss.android.ugc.aweme.player.player.LoadingState;
import com.ss.android.ugc.aweme.player.player.MusicPlayerService;
import com.ss.android.ugc.aweme.player.player.PlaybackState;
import com.ss.android.ugc.aweme.player.player.SeekState;
import com.ss.android.ugc.aweme.player.plugin.IAudioLoggerEventService;
import com.ss.android.ugc.aweme.utils.EventBusWrapper;
import com.ss.android.ugc.aweme.utils.GsonUtil;
import com.ss.android.ugc.aweme.web.jsbridge.musicaction.MusicActionBackgroundPlayableController;
import com.ss.android.ugc.aweme.web.jsbridge.musicaction.entity.MusicBridgeDataSource;
import com.ss.android.ugc.aweme.web.jsbridge.musicaction.entity.PlayStatus;
import java.lang.ref.WeakReference;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: X.1ApX, reason: invalid class name and case insensitive filesystem */
/* loaded from: classes42.dex */
public final class C2195521ApX extends BaseCommonJavaMethod implements InterfaceC2195641Apj {
    public boolean a;

    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod, androidx.lifecycle.LifecycleEventObserver
    public final void onStateChanged(LifecycleOwner lifecycleOwner, Lifecycle.Event event) {
        super.onStateChanged(lifecycleOwner, event);
    }

    public C2195521ApX() {
    }

    public static InterfaceC2194661Ao9 LJIIIIZZ() {
        ServiceCenter.LIZ.getClass();
        return (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, "music_action_bridge");
    }

    public final InterfaceC2194801AoN LJIIIZ() {
        ServiceCenter.LIZ.getClass();
        return (InterfaceC2194801AoN) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, "music_action_bridge");
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public C2195521ApX(DMTJsBridge dMTJsBridge) {
        IESJsBridge iesJsBridge;
        if (dMTJsBridge != null) {
            iesJsBridge = dMTJsBridge.getIesJsBridge();
        } else {
            iesJsBridge = null;
        }
        super(iesJsBridge);
    }

    @Override // X.InterfaceC2195641Apj
    public final void LIZLLL(C2195661Apl event) throws JSONException {
        Intrinsics.checkNotNullParameter(event, "event");
        Activity activity = ViewUtils.getActivity(getActContext());
        if (activity != null && !activity.isDestroyed()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("queue_id", event.LIZ);
            jSONObject.put("id", event.LIZIZ);
            jSONObject.put("current_time", event.LIZJ);
            sendEvent("H5_musicCurrentTime", jSONObject, 3);
        }
    }

    @Override // X.InterfaceC2195641Apj
    public final void LIZIZ(C2195651Apk event) throws JSONException {
        Long lValueOf;
        Intrinsics.checkNotNullParameter(event, "event");
        Activity activity = ViewUtils.getActivity(getActContext());
        if (activity != null && !activity.isDestroyed()) {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("queue_id", event.LIZ);
            jSONObject.put("id", event.LIZIZ);
            jSONObject.put("status", event.LIZJ.getValue());
            sendEvent("H5_musicStatusChange", jSONObject, 3);
            if (event.LIZJ == PlayStatus.INITED) {
                InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ = LJIIIIZZ();
                if (interfaceC2194661Ao9LJIIIIZZ != null) {
                    lValueOf = Long.valueOf(interfaceC2194661Ao9LJIIIIZZ.getDuration());
                } else {
                    lValueOf = null;
                }
                JSONObject jSONObject2 = new JSONObject();
                jSONObject2.put("queue_id", event.LIZ);
                jSONObject2.put("id", event.LIZIZ);
                jSONObject2.put("duration", lValueOf);
                sendEvent("H5_musicDuration", jSONObject2, 3);
            }
        }
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    @Override // com.ss.android.ugc.aweme.fe.base.BaseCommonJavaMethod
    public final void handle(JSONObject jSONObject, BaseCommonJavaMethod.IReturn iReturn) throws JSONException {
        JSONObject jSONObject2;
        Object objFromJson;
        Object objFromJson2;
        Map<String, String> map;
        String id;
        Long lValueOf;
        C2194581Ao1 current;
        String id2;
        InterfaceC2195061Aon interfaceC2195061AonLJIILIIL;
        List<C2194581Ao1> listLIZIZ;
        Object next;
        String id3;
        C2194581Ao1 current2;
        if (jSONObject == null) {
            if (iReturn != null) {
                iReturn.onFailed(-1, "param is null");
            }
            return;
        }
        if (!this.a) {
            Context applicationContext = AppContextManager.INSTANCE.getApplicationContext();
            IMusicPlayerServiceProvider iMusicPlayerServiceProviderLJIIZILJ = MusicPlayerServiceProvider.LJIIZILJ();
            ServiceCenter serviceCenter = ServiceCenter.LIZ;
            MusicPlayerService musicPlayerServiceLJ = iMusicPlayerServiceProviderLJIIZILJ.LJ(applicationContext);
            final WeakReference weakReference = new WeakReference(this);
            musicPlayerServiceLJ.LJJJJI(new InterfaceC2199061AvF(weakReference) { // from class: X.1ApY
                public final String a;
                public final WeakReference<InterfaceC2195641Apj> b;

                @Override // X.InterfaceC2199061AvF
                public final void onBufferingUpdate(float f) {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlaybackTimeChangedFast(long j) {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onRenderStart() {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onVideoSizeChanged(int i, int i2) {
                }

                @Override // X.InterfaceC2199061AvF
                public final void onCompletion() {
                    LIZIZ(PlayStatus.FINISH);
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPrepare() {
                    LIZIZ(PlayStatus.INIT);
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPrepared() {
                    LIZIZ(PlayStatus.INITED);
                }

                public final MusicBridgeDataSource LIZ() {
                    C2194581Ao1 current3;
                    ServiceCenter serviceCenter2 = ServiceCenter.LIZ;
                    String str = this.a;
                    serviceCenter2.getClass();
                    InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                    if (interfaceC2194751AoI != null) {
                        current3 = interfaceC2194751AoI.getCurrent();
                    } else {
                        current3 = null;
                    }
                    if (!(current3 instanceof MusicBridgeDataSource)) {
                        return null;
                    }
                    return (MusicBridgeDataSource) current3;
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlayableChanged(C2194581Ao1 playable) {
                    Intrinsics.checkNotNullParameter(playable, "playable");
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlayerInfoSet(IPlayable playable) {
                    Intrinsics.checkNotNullParameter(playable, "playable");
                }

                {
                    Intrinsics.checkNotNullParameter(weakReference, "mCallback");
                    this.a = "music_action_bridge";
                    this.b = weakReference;
                }

                @Override // X.InterfaceC2199061AvF
                public final void onError(C2195581Apd errorCode) {
                    Intrinsics.checkNotNullParameter(errorCode, "errorCode");
                    LIZIZ(PlayStatus.FAIL);
                }

                @Override // X.InterfaceC2199061AvF
                public final void onLoadStateChanged(LoadingState loadingState) {
                    Intrinsics.checkNotNullParameter(loadingState, "loadingState");
                    if (loadingState == LoadingState.LOAD_STATE_STALLED) {
                        LIZIZ(PlayStatus.LOADING);
                    }
                }

                public final void LIZIZ(PlayStatus playStatus) {
                    InterfaceC2195641Apj interfaceC2195641Apj;
                    String id4;
                    InterfaceC2195061Aon interfaceC2195061AonLJIILIIL2;
                    MusicBridgeDataSource musicBridgeDataSourceLIZ = LIZ();
                    if (musicBridgeDataSourceLIZ != null && (interfaceC2195641Apj = this.b.get()) != null) {
                        ServiceCenter serviceCenter2 = ServiceCenter.LIZ;
                        String str = this.a;
                        serviceCenter2.getClass();
                        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                        if (interfaceC2194751AoI == null || (interfaceC2195061AonLJIILIIL2 = interfaceC2194751AoI.LJIILIIL()) == null || (id4 = interfaceC2195061AonLJIILIIL2.getId()) == null) {
                            id4 = "";
                        }
                        interfaceC2195641Apj.LIZIZ(new C2195651Apk(id4, musicBridgeDataSourceLIZ.getId(), playStatus));
                    }
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlaybackStateChanged(PlaybackState currentState) {
                    PlayStatus playStatus;
                    Intrinsics.checkNotNullParameter(currentState, "currentState");
                    int i = C1216490heW.LIZ[currentState.ordinal()];
                    if (i != 1 && i != 2) {
                        if (i != 3) {
                            if (i != 4) {
                                if (i == 5) {
                                    playStatus = PlayStatus.FAIL;
                                } else {
                                    throw new NoWhenBranchMatchedException();
                                }
                            } else {
                                playStatus = PlayStatus.STOP;
                            }
                        } else {
                            playStatus = PlayStatus.PAUSE;
                        }
                    } else {
                        playStatus = PlayStatus.PLAYING;
                    }
                    LIZIZ(playStatus);
                }

                @Override // X.InterfaceC2199061AvF
                public final void onSeekStateChanged(SeekState seekState) {
                    Intrinsics.checkNotNullParameter(seekState, "seekState");
                    if (seekState == SeekState.SEEK_SUCCESS) {
                        ServiceCenter serviceCenter2 = ServiceCenter.LIZ;
                        String str = this.a;
                        serviceCenter2.getClass();
                        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str);
                        if (interfaceC2194661Ao9 != null) {
                            onPlaybackTimeChanged(interfaceC2194661Ao9.getCurrentPlaybackTime());
                        }
                    }
                }

                @Override // X.InterfaceC2199061AvF
                public final void onPlaybackTimeChanged(long j) {
                    InterfaceC2195641Apj interfaceC2195641Apj;
                    String id4;
                    long currentPlaybackTime;
                    InterfaceC2195061Aon interfaceC2195061AonLJIILIIL2;
                    MusicBridgeDataSource musicBridgeDataSourceLIZ = LIZ();
                    if (musicBridgeDataSourceLIZ != null && (interfaceC2195641Apj = this.b.get()) != null) {
                        ServiceCenter serviceCenter2 = ServiceCenter.LIZ;
                        String str = this.a;
                        serviceCenter2.getClass();
                        InterfaceC2194751AoI interfaceC2194751AoI = (InterfaceC2194751AoI) ServiceCenter.LIZLLL(InterfaceC2194801AoN.class, str);
                        if (interfaceC2194751AoI == null || (interfaceC2195061AonLJIILIIL2 = interfaceC2194751AoI.LJIILIIL()) == null || (id4 = interfaceC2195061AonLJIILIIL2.getId()) == null) {
                            id4 = "";
                        }
                        String id5 = musicBridgeDataSourceLIZ.getId();
                        InterfaceC2194661Ao9 interfaceC2194661Ao9 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, this.a);
                        if (interfaceC2194661Ao9 != null) {
                            currentPlaybackTime = interfaceC2194661Ao9.getCurrentPlaybackTime();
                        } else {
                            currentPlaybackTime = 0;
                        }
                        interfaceC2195641Apj.LIZLLL(new C2195661Apl(id4, id5, currentPlaybackTime));
                    }
                    ServiceCenter serviceCenter3 = ServiceCenter.LIZ;
                    String str2 = this.a;
                    serviceCenter3.getClass();
                    InterfaceC2194661Ao9 interfaceC2194661Ao92 = (InterfaceC2194661Ao9) ServiceCenter.LIZLLL(InterfaceC2194661Ao9.class, str2);
                    if (interfaceC2194661Ao92 != null) {
                        onPlaybackStateChanged(interfaceC2194661Ao92.LIZ());
                    }
                }
            });
            serviceCenter.LIZIZ("music_action_bridge", InterfaceC2194661Ao9.class, musicPlayerServiceLJ);
            serviceCenter.LIZIZ("music_action_bridge", InterfaceC2194801AoN.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIJ());
            serviceCenter.LIZIZ("music_action_bridge", InterfaceC2197461Asf.class, iMusicPlayerServiceProviderLJIIZILJ.LJFF());
            serviceCenter.LIZIZ("music_action_bridge", InterfaceC2195411ApM.class, iMusicPlayerServiceProviderLJIIZILJ.LJIIL(applicationContext));
            serviceCenter.LIZIZ("music_action_bridge", InterfaceC2197421Asb.class, new MusicActionBackgroundPlayableController());
            serviceCenter.LIZIZ("music_action_bridge", IAudioLoggerEventService.class, iMusicPlayerServiceProviderLJIIZILJ.LJIILIIL());
            Context actContext = getActContext();
            Intrinsics.checkNotNullExpressionValue(actContext, "getActContext(...)");
            serviceCenter.LIZIZ("music_action_bridge", InterfaceC2192601Akp.class, iMusicPlayerServiceProviderLJIIZILJ.LIZLLL(actContext));
            serviceCenter.LIZIZ("music_action_bridge", InterfaceC2191971Ajo.class, iMusicPlayerServiceProviderLJIIZILJ.LJII());
            this.a = true;
        }
        String strOptString = jSONObject.optString("action", "");
        String strOptString2 = jSONObject.optString("data", "");
        Intrinsics.checkNotNull(strOptString2);
        try {
            jSONObject2 = new JSONObject(strOptString2);
        } catch (Exception e) {
            CatcherTrace.reportThrowable(e, "c.s.a.u.aw.web.j.mus17.mus28", "gjobsaf", "java/lang/Exception", ProfileManager.VERSION);
            jSONObject2 = new JSONObject();
        }
        if (strOptString == null) {
            return;
        }
        switch (strOptString.hashCode()) {
            case -1992012396:
                Long lValueOf2 = null;
                if (strOptString.equals("duration")) {
                    String strOptString3 = jSONObject2.optString("id", "");
                    InterfaceC2194801AoN interfaceC2194801AoNLJIIIZ = LJIIIZ();
                    if (interfaceC2194801AoNLJIIIZ != null && (current2 = interfaceC2194801AoNLJIIIZ.getCurrent()) != null) {
                        id3 = current2.getId();
                    } else {
                        id3 = null;
                    }
                    if (Intrinsics.areEqual(id3, strOptString3)) {
                        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ = LJIIIIZZ();
                        if (interfaceC2194661Ao9LJIIIIZZ != null) {
                            lValueOf2 = Long.valueOf(interfaceC2194661Ao9LJIIIIZZ.getDuration());
                        }
                        if (iReturn != null) {
                            JSONObject jSONObject3 = new JSONObject();
                            jSONObject3.put("id", strOptString3);
                            jSONObject3.put("duration", lValueOf2);
                            iReturn.onSuccess(jSONObject3);
                            break;
                        }
                    } else if (iReturn != null) {
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("duration exec failed. song id(");
                        sb.append(strOptString3);
                        sb.append(") is unmatched.");
                        iReturn.onFailed(-1, StringBuilderCache.release(sb));
                        break;
                    }
                }
                break;
            case -934426579:
                if (strOptString.equals("resume")) {
                    InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ2 = LJIIIIZZ();
                    if (interfaceC2194661Ao9LJIIIIZZ2 != null) {
                        interfaceC2194661Ao9LJIIIIZZ2.resume(null);
                    }
                    if (iReturn != null) {
                        iReturn.onSuccess(null);
                        break;
                    }
                }
                break;
            case 3443508:
                if (strOptString.equals("play")) {
                    String strOptString4 = jSONObject2.optString("id", "");
                    InterfaceC2194801AoN interfaceC2194801AoNLJIIIZ2 = LJIIIZ();
                    if (interfaceC2194801AoNLJIIIZ2 != null) {
                        C2194581Ao1 current3 = interfaceC2194801AoNLJIIIZ2.getCurrent();
                        if (current3 != null) {
                            id2 = current3.getId();
                        } else {
                            id2 = null;
                        }
                        if (!Intrinsics.areEqual(id2, strOptString4) && (interfaceC2195061AonLJIILIIL = interfaceC2194801AoNLJIIIZ2.LJIILIIL()) != null && (listLIZIZ = interfaceC2195061AonLJIILIIL.LIZIZ()) != null) {
                            Iterator<T> it = listLIZIZ.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    next = it.next();
                                    if (Intrinsics.areEqual(((C2194581Ao1) next).getId(), strOptString4)) {
                                    }
                                } else {
                                    next = null;
                                }
                            }
                            C2194581Ao1 c2194581Ao1 = (C2194581Ao1) next;
                            if (c2194581Ao1 != null) {
                                interfaceC2194801AoNLJIIIZ2.LJJIJ(c2194581Ao1);
                            }
                        }
                    }
                    InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ3 = LJIIIIZZ();
                    if (interfaceC2194661Ao9LJIIIIZZ3 != null) {
                        interfaceC2194661Ao9LJIIIIZZ3.play(null);
                    }
                    if (iReturn != null) {
                        iReturn.onSuccess(null);
                        break;
                    }
                }
                break;
            case 3526264:
                if (strOptString.equals("seek")) {
                    long jOptLong = jSONObject2.optLong("current_time", -1L);
                    if (jOptLong == -1) {
                        if (iReturn != null) {
                            iReturn.onFailed(-1, "get current time fail");
                            break;
                        }
                    } else {
                        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ4 = LJIIIIZZ();
                        if (interfaceC2194661Ao9LJIIIIZZ4 != null) {
                            interfaceC2194661Ao9LJIIIIZZ4.LIZIZ(jOptLong, null);
                        }
                        if (iReturn != null) {
                            iReturn.onSuccess(null);
                            break;
                        }
                    }
                }
                break;
            case 3540994:
                if (strOptString.equals("stop")) {
                    InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ5 = LJIIIIZZ();
                    if (interfaceC2194661Ao9LJIIIIZZ5 != null) {
                        interfaceC2194661Ao9LJIIIIZZ5.stop(new C18RH("STOP_FROM_PAGE_EXIT"));
                    }
                    InterfaceC2194801AoN interfaceC2194801AoNLJIIIZ3 = LJIIIZ();
                    if (interfaceC2194801AoNLJIIIZ3 != null) {
                        interfaceC2194801AoNLJIIIZ3.LJJJJZI(null);
                    }
                    ServiceCenter.LIZ.getClass();
                    IAudioLoggerEventService iAudioLoggerEventService = (IAudioLoggerEventService) ServiceCenter.LIZLLL(IAudioLoggerEventService.class, "music_action_bridge");
                    if (iAudioLoggerEventService != null) {
                        iAudioLoggerEventService.LJJIFFI();
                    }
                    if (iReturn != null) {
                        iReturn.onSuccess(null);
                        break;
                    }
                }
                break;
            case 106440182:
                if (strOptString.equals("pause")) {
                    InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ6 = LJIIIIZZ();
                    if (interfaceC2194661Ao9LJIIIIZZ6 != null) {
                        interfaceC2194661Ao9LJIIIIZZ6.pause(null);
                    }
                    if (iReturn != null) {
                        iReturn.onSuccess(null);
                        break;
                    }
                }
                break;
            case 601235430:
                if (strOptString.equals("currentTime")) {
                    String strOptString5 = jSONObject2.optString("id", "");
                    InterfaceC2194801AoN interfaceC2194801AoNLJIIIZ4 = LJIIIZ();
                    if (interfaceC2194801AoNLJIIIZ4 != null && (current = interfaceC2194801AoNLJIIIZ4.getCurrent()) != null) {
                        id = current.getId();
                    } else {
                        id = null;
                    }
                    if (Intrinsics.areEqual(id, strOptString5)) {
                        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ7 = LJIIIIZZ();
                        if (interfaceC2194661Ao9LJIIIIZZ7 != null) {
                            lValueOf = Long.valueOf(interfaceC2194661Ao9LJIIIIZZ7.getCurrentPlaybackTime());
                        } else {
                            lValueOf = null;
                        }
                        if (iReturn != null) {
                            JSONObject jSONObject4 = new JSONObject();
                            jSONObject4.put("id", strOptString5);
                            jSONObject4.put("current_time", lValueOf);
                            iReturn.onSuccess(jSONObject4);
                            break;
                        }
                    } else if (iReturn != null) {
                        StringBuilder sb2 = StringBuilderCache.get();
                        sb2.append("currentTime exec failed. song id(");
                        sb2.append(strOptString5);
                        sb2.append(") is unmatched.");
                        iReturn.onFailed(-1, StringBuilderCache.release(sb2));
                        break;
                    }
                }
                break;
            case 1236447899:
                if (strOptString.equals("updateEventData")) {
                    try {
                        Object objFromJson3 = GsonUtil.getGson().fromJson(strOptString2, new TypeToken<HashMap<String, String>>() { // from class: X.08BI
                        }.getType());
                        Intrinsics.checkNotNull(objFromJson3);
                        map = (Map) objFromJson3;
                    } catch (Exception e2) {
                        CatcherTrace.reportThrowable(e2, "c.s.a.u.aw.web.j.mus17.mus28", "gjmasaf", "java/lang/Exception", ProfileManager.VERSION);
                        map = new HashMap<>();
                    }
                    if (map.keySet().isEmpty()) {
                        if (iReturn != null) {
                            iReturn.onFailed(-1, "data is illegal");
                            break;
                        }
                    } else {
                        EventBusWrapper.post(new C801502xu(map));
                        ServiceCenter.LIZ.getClass();
                        IAudioLoggerEventService iAudioLoggerEventService2 = (IAudioLoggerEventService) ServiceCenter.LIZLLL(IAudioLoggerEventService.class, "music_action_bridge");
                        if (iAudioLoggerEventService2 != null) {
                            iAudioLoggerEventService2.LJJJJJ(map);
                        }
                        if (iReturn != null) {
                            iReturn.onSuccess(null);
                            break;
                        }
                    }
                }
                break;
            case 1878275326:
                if (strOptString.equals("playData")) {
                    try {
                        objFromJson2 = GsonUtil.fromJson(strOptString2, (Class<Object>) C2195571Apc.class);
                    } catch (Throwable th) {
                        CatcherTrace.reportThrowable(th, "c.s.a.u.aw.web.j.mus17.mus28", "fjsaf", "java/lang/Throwable", ProfileManager.VERSION);
                        objFromJson2 = null;
                    }
                    C2195571Apc c2195571Apc = (C2195571Apc) objFromJson2;
                    if (c2195571Apc == null) {
                        if (iReturn != null) {
                            iReturn.onFailed(-1, "dataSource is null");
                            break;
                        }
                    } else {
                        InterfaceC2194801AoN interfaceC2194801AoNLJIIIZ5 = LJIIIZ();
                        if (interfaceC2194801AoNLJIIIZ5 != null) {
                            interfaceC2194801AoNLJIIIZ5.LJJIZ(c2195571Apc.LIZ());
                            interfaceC2194801AoNLJIIIZ5.LJJJJZI(c2195571Apc.LIZIZ());
                        }
                        InterfaceC2194661Ao9 interfaceC2194661Ao9LJIIIIZZ8 = LJIIIIZZ();
                        if (interfaceC2194661Ao9LJIIIIZZ8 != null) {
                            interfaceC2194661Ao9LJIIIIZZ8.play(null);
                        }
                        if (iReturn != null) {
                            iReturn.onSuccess(null);
                            break;
                        }
                    }
                }
                break;
            case 1984503596:
                if (strOptString.equals("setData")) {
                    try {
                        objFromJson = GsonUtil.fromJson(strOptString2, (Class<Object>) C2195571Apc.class);
                    } catch (Throwable th2) {
                        CatcherTrace.reportThrowable(th2, "c.s.a.u.aw.web.j.mus17.mus28", "fjsaf", "java/lang/Throwable", ProfileManager.VERSION);
                        objFromJson = null;
                    }
                    C2195571Apc c2195571Apc2 = (C2195571Apc) objFromJson;
                    if (c2195571Apc2 == null) {
                        if (iReturn != null) {
                            iReturn.onFailed(-1, "dataSource is null");
                            break;
                        }
                    } else {
                        InterfaceC2194801AoN interfaceC2194801AoNLJIIIZ6 = LJIIIZ();
                        if (interfaceC2194801AoNLJIIIZ6 != null) {
                            interfaceC2194801AoNLJIIIZ6.LJJIZ(c2195571Apc2.LIZ());
                            interfaceC2194801AoNLJIIIZ6.LJJJJZI(c2195571Apc2.LIZIZ());
                        }
                        if (iReturn != null) {
                            iReturn.onSuccess(null);
                            break;
                        }
                    }
                }
                break;
        }
    }
}
