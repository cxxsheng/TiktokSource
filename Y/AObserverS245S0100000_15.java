package Y;

import X.C0PBK;
import X.C0PCZ;
import X.C0PLG;
import X.C0PSZ;
import X.C0PTA;
import X.C0PTH;
import X.C0QBS;
import X.C0QBT;
import X.C644930PBg;
import X.C644940PBh;
import X.C645140PCb;
import X.C648410POq;
import X.C649180PRp;
import X.C649710PTq;
import X.C653970PeC;
import X.C656340Pi1;
import X.C670270QAs;
import X.InterfaceC639450Ovs;
import android.view.View;
import android.widget.FrameLayout;
import androidx.core.view.MotionEventCompat;
import androidx.lifecycle.Observer;
import com.bytedance.android.live.broadcast.liveexternalcast.LiveExternalByteSinkManager;
import com.bytedance.android.live.core.log.ALogger;
import com.bytedance.android.live.core.widget.HSImageView;
import com.bytedance.android.live.ktv.common.model.api.MidiConfig;
import com.bytedance.android.live.liveinteract.plantform.model.NewPlayerInfoListData;
import com.bytedance.android.live.utility.ServiceManager;
import com.bytedance.android.livesdk.api.IRoomModuleService;
import com.bytedance.android.livesdk.chatroom.event.BroadcastPauseEvent;
import com.bytedance.android.livesdk.chatroom.room.backend.ILiveRoomBackendUtils;
import com.bytedance.android.livesdk.ktvimpl.base.component.lyric.KaraokeLyricComponent;
import com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiScoreInfo;
import com.bytedance.android.livesdk.ktvimpl.base.component.midi.KaraokeMidiViewModel;
import com.bytedance.android.livesdk.ktvimpl.base.karaokestation.ktvmode.view.secondleveltab.PlayListContainerView;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.dialog.selected.KtvRoomSelectedMusicViewHolder;
import com.bytedance.android.livesdk.ktvimpl.ktvroom.view.midi.KtvComponentMidiView;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusFeedWidget;
import com.bytedance.android.livesdk.ktvimpl.realtimechorus.video.VideoChorusWidget;
import com.bytedance.android.livesdk.message.model.MusicPanel;
import com.bytedance.android.livesdkapi.depend.model.live.IRoom;
import com.bytedance.android.livesdkapi.roomplayer.LivePlayerView;
import com.bytedance.ies.sdk.widgets.KVData;
import com.bytedance.memoryx.StringBuilderCache;
import com.ss.android.ugc.aweme.R;
import com.ss.avframework.engine.AudioDeviceModule;
import com.ss.avframework.livestreamv2.core.LiveCore;
import defpackage.KaraokeLyricTimer;
import io.reactivex.disposables.Disposable;
import java.util.List;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.jvm.internal.AFLambdaS312S0000000_15;
import kotlin.jvm.internal.ALambdaS635S0200000_15;
import kotlin.jvm.internal.Intrinsics;
import org.json.JSONException;

/* loaded from: classes8.dex */
public class AObserverS245S0100000_15 implements Observer {
    public final int $t;
    public Object l0;

    @Override // androidx.lifecycle.Observer
    public final void onChanged(Object obj) throws JSONException {
        switch (this.$t) {
            case 0:
                onChanged$0(this, obj);
                break;
            case 1:
                onChanged$1(this, obj);
                break;
            case 2:
                onChanged$2(this, obj);
                break;
            case 3:
                onChanged$3(this, obj);
                break;
            case 4:
                onChanged$4(this, obj);
                break;
            case 5:
                onChanged$5(this, obj);
                break;
            case 6:
                onChanged$6(this, obj);
                break;
            case 7:
                onChanged$7(this, obj);
                break;
            case 8:
                onChanged$8(this, obj);
                break;
            case 9:
                onChanged$9(this, obj);
                break;
            case 10:
                onChanged$10(this, obj);
                break;
            case 11:
                onChanged$11(this, obj);
                break;
            case 12:
                onChanged$12(this, obj);
                break;
            case 13:
                onChanged$13(this, obj);
                break;
            case 14:
                onChanged$14(this, obj);
                break;
            case 15:
                onChanged$15(this, obj);
                break;
            case 16:
                onChanged$16(this, obj);
                break;
            case MotionEventCompat.AXIS_LTRIGGER /* 17 */:
                onChanged$17(this, obj);
                break;
        }
    }

    public AObserverS245S0100000_15(Object obj, int i) {
        this.$t = i;
        this.l0 = obj;
    }

    public static final void onChanged$12(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        ((C0PSZ) aObserverS245S0100000_15.l0).LJII((C645140PCb) obj);
    }

    public static final void onChanged$9(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        ((PlayListContainerView) aObserverS245S0100000_15.l0).LJIIJ((C645140PCb) obj);
    }

    public static final void onChanged$10(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        MusicPanel musicPanel;
        KtvRoomSelectedMusicViewHolder singingMusicItem = ((PlayListContainerView) aObserverS245S0100000_15.l0).getSingingMusicItem();
        if (singingMusicItem != null && (musicPanel = singingMusicItem.E) != null) {
            singingMusicItem.i2(0, musicPanel);
        }
    }

    public static final void onChanged$13(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        int i;
        C648410POq c648410POq = (C648410POq) obj;
        if (c648410POq != null && (i = c648410POq.LIZIZ) > 0) {
            C0PSZ c0psz = (C0PSZ) aObserverS245S0100000_15.l0;
            boolean z = true;
            if (i != 1) {
                z = false;
            }
            c0psz.LJ(z);
        }
    }

    public static final void onChanged$5(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        List list = (List) obj;
        if (list != null && !list.isEmpty()) {
            KaraokeMidiViewModel karaokeMidiViewModel = (KaraokeMidiViewModel) aObserverS245S0100000_15.l0;
            karaokeMidiViewModel.bl1(Long.valueOf(karaokeMidiViewModel.j));
        }
    }

    public static final void onChanged$7(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        MidiConfig midiConfig = (MidiConfig) obj;
        C0PTA c0pta = (C0PTA) aObserverS245S0100000_15.l0;
        if (midiConfig == null) {
            c0pta.getClass();
            return;
        }
        KtvComponentMidiView ktvComponentMidiView = c0pta.i;
        if (ktvComponentMidiView == null) {
            return;
        }
        ktvComponentMidiView.setConfig(midiConfig);
    }

    public static final void onChanged$0(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        KVData kVData = (KVData) obj;
        if (kVData != null && kVData.getKey() != null) {
            String key = kVData.getKey();
            Intrinsics.checkNotNullExpressionValue(key, "getKey(...)");
            if (Intrinsics.areEqual(key, "data_broadcast_pause_state")) {
                LiveExternalByteSinkManager liveExternalByteSinkManager = (LiveExternalByteSinkManager) aObserverS245S0100000_15.l0;
                BroadcastPauseEvent broadcastPauseEvent = (BroadcastPauseEvent) kVData.getData();
                liveExternalByteSinkManager.getClass();
                if (broadcastPauseEvent != null) {
                    int i = broadcastPauseEvent.LIZ;
                    if (i == 1) {
                        liveExternalByteSinkManager.LJFF = true;
                    } else {
                        if (i != 3) {
                            return;
                        }
                        liveExternalByteSinkManager.LJFF = false;
                        if (!liveExternalByteSinkManager.LJI) {
                            return;
                        }
                        liveExternalByteSinkManager.LJIIIZ();
                    }
                }
            }
        }
    }

    public static final void onChanged$1(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) throws JSONException {
        InterfaceC639450Ovs interfaceC639450OvsLJIIIZ;
        LiveCore liveCore;
        AudioDeviceModule adm;
        ((LiveExternalByteSinkManager) aObserverS245S0100000_15.l0).getClass();
        if (LiveExternalByteSinkManager.LIZLLL()) {
            ALogger.i("LiveExternalByteSinkManager", "optVerticalLandScape switchToMute");
            C0PLG c0plg = ((LiveExternalByteSinkManager) aObserverS245S0100000_15.l0).LIZIZ;
            if (c0plg != null && (interfaceC639450OvsLJIIIZ = c0plg.LJIIIZ()) != null && (liveCore = interfaceC639450OvsLJIIIZ.getLiveCore()) != null && (adm = liveCore.getADM()) != null) {
                adm.setMicMute(true);
            }
        }
    }

    public static final void onChanged$11(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        C645140PCb c645140PCb = (C645140PCb) obj;
        C649180PRp c649180PRp = (C649180PRp) aObserverS245S0100000_15.l0;
        c649180PRp.getClass();
        if (c645140PCb != null) {
            if (c645140PCb.LIZ == 3) {
                HSImageView musicOperateIv = c649180PRp.getMusicOperateIv();
                if (musicOperateIv != null) {
                    musicOperateIv.setBackgroundResource(R.drawable.__res_0x7f086dcf);
                    return;
                }
                return;
            }
            HSImageView musicOperateIv2 = c649180PRp.getMusicOperateIv();
            if (musicOperateIv2 == null) {
                return;
            }
            musicOperateIv2.setBackgroundResource(R.drawable.__res_0x7f086dce);
        }
    }

    public static final void onChanged$15(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        C0PTH c0pth;
        C645140PCb value = (C645140PCb) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        VideoChorusFeedWidget videoChorusFeedWidget = (VideoChorusFeedWidget) aObserverS245S0100000_15.l0;
        videoChorusFeedWidget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSingProgressChange ktvSingStateData: ");
        sb.append(value);
        C644930PBg.LIZIZ("VideoChorusFeedWidget", StringBuilderCache.release(sb));
        videoChorusFeedWidget.LJFF(value);
        if (value.LIZ == 2 && (c0pth = videoChorusFeedWidget.c) != null) {
            c0pth.LJ(value.LIZIZ);
        }
    }

    public static final void onChanged$2(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        String key;
        KVData kVData = (KVData) obj;
        Object obj2 = null;
        if (kVData != null) {
            key = kVData.getKey();
        } else {
            key = null;
        }
        if (Intrinsics.areEqual(key, "cmd_interact_player_view_height_change")) {
            Object data = kVData.getData();
            if (data instanceof Integer) {
                obj2 = data;
            }
            Integer num = (Integer) obj2;
            if (num != null) {
                C0QBT c0qbt = (C0QBT) aObserverS245S0100000_15.l0;
                if (num.intValue() != 0) {
                    c0qbt.LJI = 0;
                }
            }
        }
    }

    public static final void onChanged$17(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        C0PTH c0pth;
        int i;
        C645140PCb value = (C645140PCb) obj;
        Intrinsics.checkNotNullParameter(value, "value");
        VideoChorusWidget videoChorusWidget = (VideoChorusWidget) aObserverS245S0100000_15.l0;
        videoChorusWidget.getClass();
        boolean z = value.LIZLLL.LIZ;
        if (!Intrinsics.areEqual(Boolean.valueOf(z), videoChorusWidget.f6805m)) {
            videoChorusWidget.f6805m = Boolean.valueOf(z);
            FrameLayout frameLayout = videoChorusWidget.l;
            if (frameLayout != null) {
                if (z) {
                    i = 0;
                } else {
                    i = 8;
                }
                frameLayout.setVisibility(i);
            }
            videoChorusWidget.Lg();
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleSingProgressChange ktvSingStateData: ");
        sb.append(value);
        C644930PBg.LIZIZ("VideoChorusWidget", StringBuilderCache.release(sb));
        videoChorusWidget.Jg(value);
        if (value.LIZ == 2 && (c0pth = videoChorusWidget.k) != null) {
            c0pth.LJ(value.LIZIZ);
        }
    }

    public static final void onChanged$3(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        String key;
        View view;
        KVData kVData = (KVData) obj;
        if (C670270QAs.LIZ()) {
            if (C0QBS.LJIILL(((C0QBT) aObserverS245S0100000_15.l0).LJI) || C0QBS.LJIILIIL(((C0QBT) aObserverS245S0100000_15.l0).LJI, 0)) {
                Object renderView = null;
                if (kVData != null) {
                    key = kVData.getKey();
                } else {
                    key = null;
                }
                if (Intrinsics.areEqual(key, "cmd_interact_player_view_diff_height")) {
                    Object data = kVData.getData();
                    if (!(data instanceof Integer)) {
                        data = null;
                    }
                    Integer num = (Integer) data;
                    if (num != null) {
                        C0QBT c0qbt = (C0QBT) aObserverS245S0100000_15.l0;
                        int iIntValue = num.intValue();
                        LivePlayerView livePlayerView = c0qbt.LJIIJ;
                        if (livePlayerView != null) {
                            renderView = livePlayerView.getRenderView();
                        }
                        if ((renderView instanceof View) && (view = (View) renderView) != null) {
                            view.setTranslationY(-iIntValue);
                        }
                        StringBuilder sb = StringBuilderCache.get();
                        sb.append("init ;; (mLivePlayView?.renderView as? View)?.translationY == ");
                        sb.append(-iIntValue);
                        ALogger.w("InteractPlayViewManager", StringBuilderCache.release(sb));
                    }
                }
            }
        }
    }

    public static final void onChanged$4(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        ILiveRoomBackendUtils liveRoomBackendUtils;
        IRoom iRoom = (IRoom) ((KVData) obj).getData();
        if (iRoom != null) {
            long roomId = iRoom.getRoomId();
            IRoomModuleService iRoomModuleService = (IRoomModuleService) ServiceManager.getService(IRoomModuleService.class);
            if (iRoomModuleService != null && (liveRoomBackendUtils = iRoomModuleService.getLiveRoomBackendUtils()) != null) {
                ILiveRoomBackendUtils.DefaultImpls.runBackend$default(liveRoomBackendUtils, roomId, null, NewPlayerInfoListData.class, AFLambdaS312S0000000_15.get$arr$(129), null, new ALambdaS635S0200000_15(iRoom, (C0QBT) aObserverS245S0100000_15.l0, 1), null, null, ((C0QBT) aObserverS245S0100000_15.l0).LJFF, false, true, false, 2640, null);
            }
        }
    }

    public static final void onChanged$6(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        boolean z;
        Pair<Integer, Integer> pair;
        List list = (List) obj;
        C0PTA c0pta = (C0PTA) aObserverS245S0100000_15.l0;
        c0pta.getClass();
        int iMax = 0;
        if (list != null && !list.isEmpty()) {
            z = false;
        } else {
            z = true;
        }
        if (z) {
            C644940PBh.LIZ("KaraokeMidiComponent", "handleMidiResDone fail");
            return;
        }
        KaraokeMidiViewModel karaokeMidiViewModel = c0pta.h;
        if (karaokeMidiViewModel != null) {
            List<C653970PeC> value = karaokeMidiViewModel.f6681m.getValue();
            int iMin = 100;
            if (value != null) {
                for (C653970PeC c653970PeC : value) {
                    iMin = Math.min(iMin, c653970PeC.LIZIZ);
                    iMax = Math.max(iMax, c653970PeC.LIZIZ);
                }
            }
            pair = TuplesKt.to(Integer.valueOf(iMin), Integer.valueOf(iMax));
        } else {
            pair = null;
        }
        StringBuilder sb = StringBuilderCache.get();
        sb.append("handleMidiResDone toneRange ");
        sb.append(pair);
        C644940PBh.LIZ("KaraokeMidiComponent", StringBuilderCache.release(sb));
        KtvComponentMidiView ktvComponentMidiView = c0pta.i;
        if (ktvComponentMidiView == null) {
            return;
        }
        ktvComponentMidiView.xa(pair);
    }

    public static final void onChanged$14(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        Integer numValueOf;
        C0PTH c0pth;
        KtvComponentMidiView ktvComponentMidiView;
        C645140PCb c645140PCb = (C645140PCb) obj;
        VideoChorusFeedWidget videoChorusFeedWidget = (VideoChorusFeedWidget) aObserverS245S0100000_15.l0;
        videoChorusFeedWidget.getClass();
        StringBuilder sb = StringBuilderCache.get();
        sb.append("VideoChorusFeedWidget ;; handleSingStateData, ktvSingStateData: ");
        sb.append(c645140PCb);
        C644930PBg.LIZIZ("VideoChorusFeedWidget", StringBuilderCache.release(sb));
        videoChorusFeedWidget.LJFF(c645140PCb);
        if (c645140PCb != null && (numValueOf = Integer.valueOf(c645140PCb.LIZ)) != null) {
            if (numValueOf.intValue() == 0) {
                C0PTH c0pth2 = videoChorusFeedWidget.c;
                if (c0pth2 != null) {
                    c0pth2.LJI = null;
                    KaraokeLyricComponent karaokeLyricComponent = c0pth2.LJ;
                    if (karaokeLyricComponent != null) {
                        C649710PTq c649710PTq = karaokeLyricComponent.k;
                        c649710PTq.LIZIZ.setVisibility(8);
                        KaraokeLyricTimer karaokeLyricTimer = c649710PTq.LJFF;
                        if (karaokeLyricTimer != null) {
                            Disposable disposable = karaokeLyricTimer.LIZIZ;
                            if (disposable != null && !disposable.isDisposed()) {
                                disposable.dispose();
                            }
                            karaokeLyricTimer.LIZLLL = 0L;
                            karaokeLyricTimer.LIZJ = 0L;
                        }
                        c649710PTq.LJI.release();
                    }
                    C0PTA c0pta = c0pth2.LJFF;
                    if (c0pta != null && (ktvComponentMidiView = c0pta.i) != null) {
                        ktvComponentMidiView.reset();
                    }
                    C0PTA c0pta2 = c0pth2.LJFF;
                    if (c0pta2 != null) {
                        c0pta2.onDestroy();
                    }
                    c0pth2.LJFF = null;
                    return;
                }
                return;
            }
            if (numValueOf.intValue() == 2) {
                C0PTH c0pth3 = videoChorusFeedWidget.c;
                if (c0pth3 != null) {
                    c0pth3.LIZLLL();
                }
                C0PTH c0pth4 = videoChorusFeedWidget.c;
                if (c0pth4 == null) {
                    return;
                }
                c0pth4.LJ(c645140PCb.LIZIZ);
                return;
            }
            if (numValueOf.intValue() != 3 || (c0pth = videoChorusFeedWidget.c) == null) {
                return;
            }
            c0pth.LIZJ();
        }
    }

    public static final void onChanged$16(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        KtvComponentMidiView ktvComponentMidiView;
        C0PTH c0pth;
        C645140PCb c645140PCb = (C645140PCb) obj;
        VideoChorusWidget videoChorusWidget = (VideoChorusWidget) aObserverS245S0100000_15.l0;
        videoChorusWidget.getClass();
        if (c645140PCb != null) {
            StringBuilder sb = StringBuilderCache.get();
            sb.append("VideoChorusWidget ;; handleSingStateData, ktvSingStateData: ");
            sb.append(c645140PCb);
            C644930PBg.LIZIZ("VideoChorusWidget", StringBuilderCache.release(sb));
            videoChorusWidget.Jg(c645140PCb);
            int i = c645140PCb.LIZ;
            if (i != 0) {
                if (i != 2) {
                    if (i == 3 && (c0pth = videoChorusWidget.k) != null) {
                        c0pth.LIZJ();
                        return;
                    }
                    return;
                }
                C0PTH c0pth2 = videoChorusWidget.k;
                if (c0pth2 != null) {
                    c0pth2.LIZLLL();
                }
                C0PTH c0pth3 = videoChorusWidget.k;
                if (c0pth3 == null) {
                    return;
                }
                c0pth3.LJ(c645140PCb.LIZIZ);
                return;
            }
            C0PTH c0pth4 = videoChorusWidget.k;
            if (c0pth4 == null) {
                return;
            }
            c0pth4.LJI = null;
            KaraokeLyricComponent karaokeLyricComponent = c0pth4.LJ;
            if (karaokeLyricComponent != null) {
                C649710PTq c649710PTq = karaokeLyricComponent.k;
                c649710PTq.LIZIZ.setVisibility(8);
                KaraokeLyricTimer karaokeLyricTimer = c649710PTq.LJFF;
                if (karaokeLyricTimer != null) {
                    Disposable disposable = karaokeLyricTimer.LIZIZ;
                    if (disposable != null && !disposable.isDisposed()) {
                        disposable.dispose();
                    }
                    karaokeLyricTimer.LIZLLL = 0L;
                    karaokeLyricTimer.LIZJ = 0L;
                }
                c649710PTq.LJI.release();
            }
            C0PTA c0pta = c0pth4.LJFF;
            if (c0pta != null && (ktvComponentMidiView = c0pta.i) != null) {
                ktvComponentMidiView.reset();
            }
            C0PTA c0pta2 = c0pth4.LJFF;
            if (c0pta2 != null) {
                c0pta2.onDestroy();
            }
            c0pth4.LJFF = null;
        }
    }

    public static final void onChanged$8(AObserverS245S0100000_15 aObserverS245S0100000_15, Object obj) {
        Long l;
        C0PCZ c0pczLIZJ;
        C0PBK c0pbkLIZJ;
        KtvComponentMidiView ktvComponentMidiView;
        Pair pair = (Pair) obj;
        C0PTA c0pta = (C0PTA) aObserverS245S0100000_15.l0;
        c0pta.getClass();
        C656340Pi1 c656340Pi1 = null;
        if (pair != null) {
            l = (Long) pair.getFirst();
            c656340Pi1 = (C656340Pi1) pair.getSecond();
        } else {
            l = null;
        }
        KtvComponentMidiView ktvComponentMidiView2 = c0pta.i;
        if (ktvComponentMidiView2 != null && ktvComponentMidiView2.getVisibility() == 0) {
            if (c656340Pi1 != null && (ktvComponentMidiView = c0pta.i) != null) {
                ktvComponentMidiView.p1(c656340Pi1, l, false);
            }
            if (l != null) {
                l.longValue();
                KtvComponentMidiView ktvComponentMidiView3 = c0pta.i;
                if (ktvComponentMidiView3 != null) {
                    ktvComponentMidiView3.V2(l.longValue());
                }
            }
        }
        if (c656340Pi1 != null) {
            int i = c656340Pi1.LJ;
            int i2 = c0pta.j;
            float fLongValue = 0.0f;
            if ((i > i2 || (i == 0 && c656340Pi1.LIZJ > 0.0f && i2 == -1)) && (c0pczLIZJ = c0pta.g.LIZJ()) != null && (c0pbkLIZJ = c0pczLIZJ.LIZJ()) != null) {
                float f = c656340Pi1.LIZJ;
                float f2 = c656340Pi1.LIZLLL;
                float f3 = c656340Pi1.LIZIZ;
                float f4 = c656340Pi1.LIZ;
                int i3 = c656340Pi1.LJ;
                if (l != null) {
                    fLongValue = l.longValue();
                }
                c0pbkLIZJ.LIZIZ(new KaraokeMidiScoreInfo(f, f2, f3, f4, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, 0.0f, i3, fLongValue));
            }
            c0pta.j = c656340Pi1.LJ;
        }
    }
}
